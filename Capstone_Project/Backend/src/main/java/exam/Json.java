package exam;

import java.util.*;

public final class Json {
    private Json() {}
    public static String stringify(Object value) {
        if(value == null) return "null";
        if(value instanceof String s) {
            StringBuilder out=new StringBuilder("\"");
            for(char c:s.toCharArray()) {
                switch(c) {
                    case '"' -> out.append("\\\"");
                    case '\\' -> out.append("\\\\");
                    case '\n' -> out.append("\\n");
                    case '\r' -> out.append("\\r");
                    case '\t' -> out.append("\\t");
                    default -> { if(c<32) out.append(String.format("\\u%04x",(int)c)); else out.append(c); }
                }
            }
            return out.append('"').toString();
        }
        if(value instanceof Number || value instanceof Boolean) return value.toString();
        if(value instanceof Map<?,?> m) {
            StringJoiner j=new StringJoiner(",","{","}");
            m.forEach((k,v)->j.add(stringify(k.toString())+":"+stringify(v))); return j.toString();
        }
        if(value instanceof Iterable<?> list) {
            StringJoiner j=new StringJoiner(",","[","]"); for(Object v:list) j.add(stringify(v)); return j.toString();
        }
        throw new IllegalArgumentException("Unsupported JSON type");
    }
    public static Object parse(String source) { Parser p=new Parser(source); Object v=p.value(); p.ws(); if(p.i!=source.length()) throw new IllegalArgumentException("Invalid JSON"); return v; }
    private static final class Parser {
        final String s; int i; Parser(String s){this.s=s;}
        void ws(){while(i<s.length() && Character.isWhitespace(s.charAt(i)))i++;}
        char peek(){ws();return i<s.length()?s.charAt(i):'\0';}
        boolean take(char c){if(peek()==c){i++;return true;}return false;}
        void need(char c){if(!take(c))throw new IllegalArgumentException("Invalid JSON at "+i);}
        Object value(){
            char c=peek();
            if(c=='"')return string();
            if(c=='{'){i++;Map<String,Object> m=new LinkedHashMap<>();if(take('}'))return m;do{String k=string();need(':');m.put(k,value());}while(take(','));need('}');return m;}
            if(c=='['){i++;List<Object> a=new ArrayList<>();if(take(']'))return a;do{a.add(value());}while(take(','));need(']');return a;}
            for(String lit:List.of("true","false","null"))if(s.startsWith(lit,i)){i+=lit.length();return lit.equals("null")?null:Boolean.valueOf(lit);}
            int start=i;while(i<s.length() && "-+0123456789.eE".indexOf(s.charAt(i))>=0)i++;
            if(start==i)throw new IllegalArgumentException("Invalid JSON");
            String n=s.substring(start,i); if(n.contains(".")||n.contains("e")||n.contains("E"))return Double.parseDouble(n);return Long.parseLong(n);
        }
        String string(){
            need('"');StringBuilder out=new StringBuilder();
            while(i<s.length()){
                char c=s.charAt(i++);if(c=='"')return out.toString();
                if(c!='\\'){out.append(c);continue;}
                if(i>=s.length())break;
                char e=s.charAt(i++);switch(e){
                    case '"' -> out.append('"');case '\\' -> out.append('\\');case '/' -> out.append('/');case 'n' -> out.append('\n');case 'r' -> out.append('\r');case 't' -> out.append('\t');case 'b' -> out.append('\b');case 'f' -> out.append('\f');
                    case 'u' -> {out.append((char)Integer.parseInt(s.substring(i,i+4),16));i+=4;}default -> throw new IllegalArgumentException("Invalid escape");
                }
            }throw new IllegalArgumentException("Unterminated string");
        }
    }
}
