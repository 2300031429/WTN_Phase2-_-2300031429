import React,{createContext,useContext,useState} from 'react'
import {Navigate,useLocation,useNavigate} from 'react-router-dom'
import {request,secured} from './api'
const AuthContext=createContext(null)
export const useAuth=()=>useContext(AuthContext)
export function AuthProvider({children}){
 const [user,setUser]=useState(null)
 async function login(username,password){
   if(secured){setUser(await request('/auth/login',{method:'POST',body:{username,password}}))}
   else{if(!['admin','faculty','student'].includes(username)||password!=='demo')throw new Error('Use admin, faculty or student with password demo.');setUser({username,role:username.toUpperCase(),token:null})}
 }
 return <AuthContext.Provider value={{user,login,logout:()=>setUser(null)}}>{children}</AuthContext.Provider>
}
export function Protected({children}){const {user}=useAuth(),location=useLocation();return user?children:<Navigate to="/login" state={{from:location.pathname}} replace/>}
export function Login(){const {user,login}=useAuth(),nav=useNavigate(),location=useLocation();const [username,setName]=useState('admin'),[password,setPassword]=useState(''),[error,setError]=useState(''),[busy,setBusy]=useState(false);
 if(user)return <Navigate to="/"/>
 async function onSubmit(e){e.preventDefault();setError('');setBusy(true);try{await login(username,password);nav(location.state?.from||'/',{replace:true})}catch(e){setError(e.message)}finally{setBusy(false)}}
 return <div className="login-page"><div className="login-art"><span className="eyebrow">CAMPUSFLOW</span><h1>Academic work, beautifully organized.</h1><p>Registration, courses and performance in one workspace.</p><div className="art-orb"/></div><form className="login-card" onSubmit={onSubmit}><span className="brand-mark">CF</span><h2>Welcome back</h2><p>{secured?'Sign in to the secure capstone.':'Local practice mode • no backend authentication'}</p><label>Username<input required value={username} onChange={e=>setName(e.target.value)} autoComplete="username"/></label><label>Password<input type="password" required value={password} onChange={e=>setPassword(e.target.value)} autoComplete="current-password"/></label>{error&&<p className="error">{error}</p>}<button disabled={busy} className="primary">{busy?'Signing in…':'Sign in'}</button><small>{secured?'Demo credentials are in START_HERE.md.':'Try admin / demo (training mode).'} Tokens are kept in memory.</small></form></div>
}
