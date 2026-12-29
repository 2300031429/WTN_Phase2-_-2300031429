import React,{useState,useEffect,useRef} from 'react'
import {createRoot} from 'react-dom/client'
import './styles.css'

const api=async(path,method='GET',body)=>{
  const token=sessionStorage.token
  const response=await fetch('/api/'+path,{
    method,headers:{'Content-Type':'application/json',...(token?{Authorization:'Bearer '+token}:{})},
    body:JSON.stringify(body)
  })
  const data=await response.json()
  if(!response.ok)throw Error(data.error||'Request failed')
  return data
}
const warn=e=>alert(e.message)
const date=t=>new Date(t).toLocaleString()
const local=t=>new Date(t-new Date(t).getTimezoneOffset()*60000).toISOString().slice(0,16)
function Field({label,...props}){
  return <label className="field">{label}<input required {...props}/></label>
}
function Account({admin=false,done}){
  const [register,set]=useState(false)
  const form=useRef()
  async function submit(e){
    e.preventDefault()
    const data=Object.fromEntries(new FormData(e.currentTarget))
    try{
      if(admin||register){
        await api(admin?'auth/users':'auth/register','POST',data)
        alert('Account created')
        form.current.reset()
        if(admin)done()
        else set(false)
      }else{
        const r=await api('auth/login','POST',data)
        sessionStorage.token=r.token
        done(r.user)
      }
    }catch(err){warn(err)}
  }
  return <form ref={form} onSubmit={submit} className="login-form">
    <h2>{admin?'Add user':register?'Student registration':'Welcome back'}</h2>
    {(register||admin)&&<Field name="name" label="Full name"/>}
    <Field name="email" type="email" label="Email"/>
    <Field type="password" name="password" minLength={8} label="Password"/>
    {admin&&<select name="role"><option>FACULTY</option><option>STUDENT</option><option>ADMIN</option></select>}
    <button className="btn primary">{register||admin?'Create account':'Sign in'}</button>
    {!admin&&<button type="button" className="link" onClick={()=>set(!register)}>{register?'Back to login':'Register as a student'}</button>}
    {!admin&&!register&&<div className="demo-buttons">{['Faculty','Student','Admin'].map(r=><button key={r} className="btn" type="button" onClick={()=>{
      form.current.elements.email.value=r.toLowerCase()+'@exam.com'
      form.current.elements.password.value=r+'123!'
    }}>{r} demo</button>)}</div>}
  </form>
}

function Bank({bank,refresh}){
  const [q,edit]=useState(null),[filter,search]=useState('')
  async function save(e){
    e.preventDefault()
    const b=Object.fromEntries(new FormData(e.target))
    if(b.type==='MCQ')b.options=[0,1,2,3].map(i=>b['opt'+i])
    try{
      await api('questions'+(q.id?'/'+q.id:''),q.id?'PUT':'POST',b)
      edit(null);refresh()
    }catch(err){warn(err)}
  }
  return <>
    <div className="row between"><input className="search" style={{maxWidth:350}} placeholder="Search by subject or question" value={filter} onChange={e=>search(e.target.value)}/><button className="btn primary" onClick={()=>edit({type:'MCQ'})}>Add question</button></div>
    {q&&<form key={q.id||'new'} className="card stack" onSubmit={save}>
      <select name="type" value={q.type} onChange={e=>edit({...q,type:e.target.value})}><option>MCQ</option><option>PROGRAMMING</option></select>
      <Field label="Subject" name="subject" defaultValue={q.subject}/>
      <label className="field">Question<textarea name="text" required defaultValue={q.text}/></label>
      <Field label="Marks" type="number" min="1" max="100" name="marks" defaultValue={q.marks||1}/>
      {q.type==='MCQ'?<>{['A','B','C','D'].map((x,i)=><Field key={x} label={'Option '+x} name={'opt'+i} defaultValue={q.options?.[i]}/>)}
      <label className="field">Correct option<select name="correctIndex" defaultValue={q.correctIndex}>{['A','B','C','D'].map((x,i)=><option key={x} value={i}>{x}</option>)}</select></label></>:<label className="field">Grading rubric<textarea required name="rubric" defaultValue={q.rubric}/></label>}
      <div className="row"><button className="btn primary">Save question</button><button type="button" className="btn" onClick={()=>edit(null)}>Cancel</button></div>
    </form>}
    <section className="card">{bank.filter(x=>(x.text+x.subject).toLowerCase().includes(filter.toLowerCase())).map(x=><div key={x.id} className="notice"><p className="muted small">{x.subject} · {x.type} · {x.marks} marks</p><h3>{x.text}</h3>
      <button className="link" onClick={()=>{edit(x);window.scrollTo(0,0)}}>Edit</button>
      <button className="link danger" onClick={()=>confirm('Delete question?')&&api('questions/'+x.id,'DELETE').then(refresh).catch(warn)}>Delete</button></div>)}</section>
  </>
}

function Schedule({bank,refresh}){
  const [open,set]=useState(false),[ids,select]=useState([])
  async function publish(e){
    e.preventDefault()
    const b=Object.fromEntries(new FormData(e.target))
    try{
      await api('exams','POST',{...b,opensAt:Date.parse(b.opensAt),closesAt:Date.parse(b.closesAt),questionIds:ids})
      set(false);select([]);refresh()
    }catch(err){warn(err)}
  }
  return <><div className="banner"><div><h3>Computer Science Fundamentals</h3>60 MCQs · 60 minutes · 60 marks</div>
    <button className="btn primary" onClick={()=>api('exams/demo','POST',{}).then(refresh).catch(warn)}>Create demo exam</button>
    <button className="btn" onClick={()=>set(!open)}>{open?'Cancel':'Custom exam'}</button></div>
    {open&&<form onSubmit={publish} className="card stack">
      <Field label="Exam title" name="title"/>
      <div className="grid grid3"><Field name="durationMinutes" type="number" min="1" max="240" label="Minutes" defaultValue="60"/>
      <Field name="opensAt" type="datetime-local" label="Opens" defaultValue={local(Date.now())}/>
      <Field name="closesAt" type="datetime-local" label="Closes" defaultValue={local(Date.now()+86400000)}/></div>
      <h3>{ids.length} questions selected</h3>
      <div className="checkboxlist">{bank.map(q=><label className="checkrow" key={q.id}><input type="checkbox" checked={ids.includes(q.id)} onChange={e=>select(e.target.checked?[...ids,q.id]:ids.filter(id=>id!==q.id))}/>{q.type} · {q.text}</label>)}</div>
      <button disabled={!ids.length} className="btn primary">Publish examination</button>
    </form>}</>
}

function Take({a,exit}){
  const [i,go]=useState(0),[answers,set]=useState(a.answers),[time,tick]=useState(Date.now()),[status,report]=useState(''),[busy,lock]=useState(false)
  const queue=useRef(Promise.resolve()),pending=useRef({}),sending=useRef(false)
  const seconds=Math.max(0,Math.ceil((a.deadline-time)/1000)),q=a.questions[i]
  useEffect(()=>{const t=setInterval(()=>tick(Date.now()),500);return ()=>clearInterval(t)},[])
  function save(id,value){
    pending.current[id]=value
    set(prev=>({...prev,[id]:value}))
    report('Saving…')
    queue.current=queue.current.then(async()=>{
      if(pending.current[id]!==value)return
      await api('attempts/'+a.id+'/answer','PUT',{questionId:id,answer:value})
      if(pending.current[id]===value)delete pending.current[id]
      if(!Object.keys(pending.current).length)report('Saved')
    }).catch(()=>report('Save failed. Check your connection and retry.'))
  }
  async function finish(submit){
    if(sending.current)return
    sending.current=true;lock(true)
    try{
      await queue.current
      if(Date.now()<a.deadline&&Object.keys(pending.current).length)throw Error('Retry saving before leaving.')
      if(submit)await api('attempts/'+a.id+'/submit','POST',{})
      exit(submit)
    }catch(e){report(e.message);lock(false);sending.current=false}
  }
  useEffect(()=>{if(!seconds)finish(true)},[seconds])
  return <main className="exam-shell"><header className="exam-head"><h1>{a.examTitle}</h1><strong className="timer">{Math.floor(seconds/60)}:{String(seconds%60).padStart(2,'0')}</strong></header>
    <div className="take-layout"><section className="card question"><p>Question {i+1} of {a.questions.length} · {q.marks} marks</p><h2>{q.text}</h2>
      {q.type==='MCQ'?q.options.map((x,j)=><label key={j} className="option"><input disabled={busy||!seconds} type="radio" name="choice" checked={answers[q.id]===String(j)} onChange={()=>save(q.id,String(j))}/>{x}</label>):<textarea className="code-box" disabled={!seconds||busy} placeholder="Enter code for faculty review" value={answers[q.id]||''} onChange={e=>save(q.id,e.target.value)}/>}
      <div className="row"><button className="btn" disabled={!i} onClick={()=>go(i-1)}>Previous</button><button className="btn" disabled={busy||!seconds} onClick={()=>save(q.id,'')}>Clear</button><button className="btn primary" disabled={i===a.questions.length-1} onClick={()=>go(i+1)}>Next</button></div>
      <p>{status}</p>{Object.keys(pending.current).length>0&&<button className="link" disabled={busy} onClick={()=>Object.entries(pending.current).forEach(([k,v])=>save(k,v))}>Retry save</button>}
    </section><aside className="card"><h3>{a.questions.filter(x=>answers[x.id]?.trim()).length} answered</h3>
    <div className="qnav">{a.questions.map((x,j)=><button key={x.id} className={j===i?'current':answers[x.id]?'answered':''} onClick={()=>go(j)}>{j+1}</button>)}</div>
    <button className="btn primary" disabled={busy} onClick={()=>confirm('Submit permanently?')&&finish(true)}>Submit exam</button>
    <button className="btn" disabled={busy} onClick={()=>finish(false)}>Save & exit</button><p className="small muted">The timer continues after exit.</p></aside></div></main>
}

function Results({rows,refresh}){
  return rows.length?rows.slice().reverse().map(r=><section className="card stack" key={r.id}><div className="row between"><h2>{r.examTitle}</h2><span className="pill blue">{r.status}</span></div>
    <p>{r.studentName} · {date(r.submittedAt)}</p><h2>{r.score}/{r.totalMarks} · {r.percentage}%</h2>
    <p>{r.correct} correct · {r.incorrect} incorrect · {r.unanswered} unanswered MCQs</p>
    {r.programming?.map(p=><form key={p.questionId} className="stack" onSubmit={e=>{
      e.preventDefault()
      api('results/'+r.id+'/grade','POST',{questionId:p.questionId,...Object.fromEntries(new FormData(e.target))}).then(refresh).catch(warn)
    }}><h3>{p.question}</h3><pre className="review">{p.answer||'Unanswered'}</pre><p>{p.rubric}</p>
      <Field label={'Score out of '+p.maxMarks} type="number" name="grade" min="0" max={p.maxMarks} defaultValue={p.grade??0}/>
      <Field name="feedback" label="Feedback" required={false} defaultValue={p.feedback}/>
      <button className="btn primary">Save grade</button></form>)}
  </section>):<p>No submissions yet.</p>
}

function Dashboard({user,logout}){
  const staff=user.role!=='STUDENT',admin=user.role==='ADMIN'
  const [page,nav]=useState('Exams'),[data,set]=useState(null),[err,error]=useState(''),[active,take]=useState(null),[version,update]=useState(0)
  const refresh=()=>update(v=>v+1)
  useEffect(()=>{
    let live=true
    error('')
    Promise.all([api('exams'),staff?api('questions'):api('attempts'),api('results'),staff?api('analytics'):[],api('notifications'),admin?api('auth/users'):[]])
      .then(d=>{if(live)set(d)}).catch(e=>{if(live)error(e.message)})
    return ()=>{live=false}
  },[version,page,active])
  if(active)return <Take a={active} exit={submit=>{take(null);nav(submit?'Results':'Exams')}}/>
  const [exams=[],bank=[],results=[],stats=[],notes=[],users=[]]=data||[]
  const pages=['Exams',...(staff?['Question bank','Analytics']:[]),'Results','Notifications',...(admin?['Users']:[])]
  return <div className="shell"><aside className="side"><div className="brand"><span className="mark">E</span>ExamFlow</div><nav className="nav">{pages.map(x=><button key={x} className={page===x?'active':''} onClick={()=>nav(x)}>{x}</button>)}</nav></aside>
    <main className="main"><header className="topbar"><strong>{user.name} · {user.role}</strong><button className="btn" onClick={logout}>Sign out</button></header>
    <div className="page"><div className="row between"><h1>{page}</h1><button className="btn" onClick={refresh}>Refresh</button></div>
    {err&&<p className="error">{err} Check the Spring Boot console.</p>}
    {!data?'Loading…':<>
      {page==='Exams'&&<>{staff&&<Schedule bank={bank} refresh={refresh}/>}
        {!exams.length&&<p>No examinations scheduled yet.</p>}
        <div className="grid">{exams.slice().reverse().map(x=>{
          const a=!staff&&bank.find(v=>v.examId===x.id)
          const closed=Date.now()>=x.closesAt,early=Date.now()<x.opensAt
          return <article className="card exam-card" key={x.id}><h2>{x.title}</h2><p>{x.questionCount} questions · {x.durationMinutes} minutes · {x.totalMarks} marks</p>
            <p className="muted">Opens {date(x.opensAt)}<br/>Closes {date(x.closesAt)}</p>
            {!staff&&<button className="btn primary" disabled={early||closed||a?.state==='SUBMITTED'} onClick={()=>api('attempts/start','POST',{examId:x.id}).then(r=>r.state==='SUBMITTED'?nav('Results'):take(r)).catch(warn)}>{a?.state==='SUBMITTED'?'Submitted':early?'Scheduled':closed?'Closed':a?'Resume exam':'Start exam'}</button>}</article>
        })}</div></>}
      {page==='Question bank'&&<Bank bank={bank} refresh={refresh}/>}
      {page==='Results'&&<Results rows={results} refresh={refresh}/>}
      {page==='Analytics'&&<>{!stats.length&&'No submissions yet.'}{stats.map(r=><section className="card stack" key={r.examId}><h2>{r.examTitle}</h2><p>{r.submissions} submissions · {r.pending} pending reviews</p>{r.finalized>0&&[['Average',r.average],['Highest',r.highest],['Pass rate (40% threshold)',r.passRate]].map(([k,v])=><div key={k}>{k} · {v}%<div className="chartbar"><span style={{width:v+'%'}}/></div></div>)}</section>)}</>}
      {page==='Notifications'&&<>{!notes.length&&'No messages yet.'}{notes.map(n=><article className="card" key={n.id}>{n.message}<p className="muted">{date(n.createdAt)}</p></article>)}</>}
      {page==='Users'&&<><Account admin done={refresh}/>{users.map(u=><p key={u.id}>{u.name} · {u.email} · {u.role}</p>)}</>}
    </>}</div></main></div>
}
function App(){
  const [user,set]=useState(null)
  useEffect(()=>{if(sessionStorage.token)api('auth/me').then(set).catch(()=>sessionStorage.removeItem('token'))},[])
  if(user)return <Dashboard user={user} logout={()=>{api('auth/logout','POST',{}).catch(()=>{});sessionStorage.removeItem('token');set(null)}}/>
  return <div className="login-layout"><section className="hero"><div className="brand"><span className="mark">E</span>ExamFlow</div><div><h1>Online examination portal</h1><p>Schedule assessments, take timed exams and review your results.</p></div><div>Student & faculty access</div></section><section className="login-panel"><Account done={set}/></section></div>
}
createRoot(document.getElementById('root')).render(<App/>)
