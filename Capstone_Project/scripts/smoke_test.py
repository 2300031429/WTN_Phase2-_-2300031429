"""Integration test for the single local app. Uses unique demo data.
Run against a clean data directory for a repeatable isolated test.
Python 3 is optional; not needed to run the app.
"""
import json, time, urllib.request, urllib.error, uuid

def call(port, path, method="GET", data=None, token=None):
    headers={"Content-Type":"application/json"}
    if token: headers["Authorization"]="Bearer "+token
    req=urllib.request.Request("http://127.0.0.1:%d%s"%(port,path),data=json.dumps(data).encode() if data is not None else None,headers=headers,method=method)
    with urllib.request.urlopen(req,timeout=15) as r: return json.load(r)
def denied(port,path,method="GET",data=None,token=None,status=403):
    try: call(port,path,method,data,token)
    except urllib.error.HTTPError as e: assert e.code==status,(e.code,e.read())
    else: raise AssertionError("Expected HTTP "+str(status))
def login(email,password):
    return call(8080,"/api/auth/login","POST",{"email":email,"password":password})["token"]
for p in [8080]:
    assert call(p,"/health")["status"]=="UP"
print("PASS: single listener health check")
faculty=login("faculty@exam.com","Faculty123!")
admin=login("admin@exam.com","Admin123!")
student_email="smoke-"+uuid.uuid4().hex[:8]+"@example.com"
call(8080,"/api/auth/register","POST",{"name":"Integration Student","email":student_email,"password":"Student123!","role":"ADMIN"})
student=login(student_email,"Student123!")
assert call(8080,"/api/auth/me",token=student)["role"]=="STUDENT"
denied(8080,"/api/questions",token=student)
denied(8080,"/api/auth/users",token=faculty)
assert len(call(8080,"/api/auth/users",token=admin))>=4
print("PASS: authentication and authorization")
bank=call(8080,"/api/questions",token=faculty)
demo=call(8080,"/api/exams/demo","POST",{},faculty)
assert demo["questionCount"]==60 and demo["durationMinutes"]==60
assert call(8080,"/api/notifications",token=student)
attempt=call(8080,"/api/attempts/start","POST",{"examId":demo["id"]},student)
assert len(attempt["questions"])==60 and all("correctIndex" not in q for q in attempt["questions"])
assert 3590000<attempt["deadline"]-attempt["startedAt"]<=3600000
keys={q["id"]:q["correctIndex"] for q in bank if q["type"]=="MCQ"}
for i,q in enumerate(attempt["questions"][:45]):
    answer=keys[q["id"]] if i<40 else (keys[q["id"]]+1)%4
    call(8080,"/api/attempts/"+attempt["id"]+"/answer","PUT",{"questionId":q["id"],"answer":str(answer)},student)
assert call(8080,"/api/attempts/start","POST",{"examId":demo["id"]},student)["id"]==attempt["id"]
r=call(8080,"/api/attempts/"+attempt["id"]+"/submit","POST",{},student)["result"]
assert r["score"]==40 and r["totalMarks"]==60 and r["correct"]==40 and r["incorrect"]==5 and r["unanswered"]==15,r
assert call(8080,"/api/attempts/"+attempt["id"]+"/submit","POST",{},student)["result"]["score"]==40
assert len([x for x in call(8080,"/api/results",token=student) if x["examId"]==demo["id"]])==1
assert any(x["examId"]==demo["id"] and x["average"]==66.7 for x in call(8080,"/api/analytics",token=faculty))
print("PASS: faculty demo exam, 60-minute timer, resume, answer key hiding, 40/60 automatic score, idempotent result, analytics")
program=call(8080,"/api/questions","POST",{"type":"PROGRAMMING","subject":"Java","text":"Write a method that adds two integers.","rubric":"Correct method and return","marks":5},faculty)
call(8080,"/api/questions/"+program["id"],"PUT",{"type":"PROGRAMMING","subject":"Java","text":"Write a method that adds two integers.","rubric":"Correct method signature and return","marks":5},faculty)
t=int(time.time()*1000)
mixed=call(8080,"/api/exams","POST",{"title":"Smoke mixed","durationMinutes":1,"opensAt":t-120000,"closesAt":t+120000,"questionIds":[program["id"],bank[0]["id"]]},faculty)
a=call(8080,"/api/attempts/start","POST",{"examId":mixed["id"]},student)
assert all("rubric" not in q for q in a["questions"])
call(8080,"/api/attempts/"+a["id"]+"/answer","PUT",{"questionId":program["id"],"answer":"int add(int a,int b) { return a+b; }"},student)
call(8080,"/api/attempts/"+a["id"]+"/answer","PUT",{"questionId":bank[0]["id"],"answer":str(keys[bank[0]["id"]])},student)
result=call(8080,"/api/attempts/"+a["id"]+"/submit","POST",{},student)["result"]
assert result["score"]==1 and result["pending"]==1
final=call(8080,"/api/results/"+a["id"]+"/grade","POST",{"questionId":program["id"],"grade":5,"feedback":"Correct"},faculty)
assert final["score"]==6 and final["pending"]==0
assert any(x["id"]==a["id"] and x["score"]==6 for x in call(8080,"/api/results",token=student))
call(8080,"/api/questions/"+program["id"],"DELETE",token=faculty)
print("PASS: programming question create/edit/delete, answer submission, faculty grade, updated score")
t=int(time.time()*1000)
expiry=call(8080,"/api/exams","POST",{"title":"Smoke expiry","durationMinutes":1,"opensAt":t-65000,"closesAt":t+2500,"questionIds":[bank[0]["id"]]},faculty)
a=call(8080,"/api/attempts/start","POST",{"examId":expiry["id"]},student)
time.sleep(5)
results=call(8080,"/api/results",token=student)
assert any(x["id"]==a["id"] and x["submissionReason"]=="TIME_EXPIRED" for x in results)
denied(8080,"/api/attempts/"+a["id"]+"/answer","PUT",{"questionId":bank[0]["id"],"answer":"0"},student,status=409)
print("PASS: automatic server-side timer expiry, late answer rejection")
print("ALL INTEGRATION TESTS PASSED")
