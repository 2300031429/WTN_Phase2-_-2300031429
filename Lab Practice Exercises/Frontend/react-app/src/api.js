export const secured=import.meta.env.VITE_AUTH_REQUIRED==='true'
export const gateway=import.meta.env.VITE_BACKEND_MODE==='gateway'
export async function request(path, {token,method='GET',body,signal}={}) {
  const res=await fetch('/api'+path,{method,signal,headers:{...(body?{'Content-Type':'application/json'}:{}),...(token?{Authorization:'Bearer '+token}:{})},...(body?{body:JSON.stringify(body)}:{})})
  if(res.status===204)return null
  const result=await res.json().catch(()=>({message:res.statusText||'Unexpected server response'}))
  if(!res.ok){const fields=result.fields?Object.values(result.fields).join('; '):'';throw new Error(fields||result.message||'HTTP '+res.status)}
  return result
}
