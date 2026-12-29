import {defineConfig, loadEnv} from 'vite'
import react from '@vitejs/plugin-react'
export default defineConfig(({mode})=>{
  const env=loadEnv(mode,process.cwd(),'')
  const gateway=env.VITE_BACKEND_MODE==='gateway'
  return {plugins:[react()],server:{port:5173,proxy:{'/api':{target:'http://localhost:8080',changeOrigin:true,rewrite:gateway?undefined:path=>path.replace(/^\/api/,'')}}}}
})
