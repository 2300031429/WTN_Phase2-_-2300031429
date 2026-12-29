import http from 'node:http'
import {readFile,createReadStream} from 'node:fs'
import {fileURLToPath} from 'node:url'
const dataPath=fileURLToPath(new URL('./students.json',import.meta.url))
const server=http.createServer((req,res)=>{
 if(req.method!=='GET'){res.writeHead(405,{'Content-Type':'application/json'});return res.end(JSON.stringify({message:'Method not allowed'}))}
 if(req.url==='/students'){readFile(dataPath,(error,data)=>{if(error){res.writeHead(500);return res.end('Unable to load records')}res.writeHead(200,{'Content-Type':'application/json','Content-Length':Buffer.byteLength(data)});res.end(data)})}
 else if(req.url==='/students/stream'){res.writeHead(200,{'Content-Type':'application/json'});const stream=createReadStream(dataPath);stream.on('error',()=>res.destroy());stream.pipe(res)}
 else{res.writeHead(200,{'Content-Type':'text/plain'});res.end('CampusFlow Node lab: GET /students or /students/stream')}
})
server.listen(3001,'127.0.0.1',()=>console.log('Node lab: http://localhost:3001/students'))
