package ups.poo.repository;
import java.util.*;
final class CsvCodec{
 private CsvCodec(){}
 static String escribir(List<String> campos){return String.join(",",campos.stream().map(CsvCodec::escapar).toList());}
 private static String escapar(String s){String v=s==null?"":s;if(v.contains(",")||v.contains("\"")||v.contains("\n")||v.contains("\r"))return "\""+v.replace("\"","\"\"")+"\"";return v;}
 static List<String> leer(String linea){List<String> r=new ArrayList<>();StringBuilder b=new StringBuilder();boolean comillas=false;for(int i=0;i<linea.length();i++){char c=linea.charAt(i);if(c=='"'&&comillas&&i+1<linea.length()&&linea.charAt(i+1)=='"'){b.append('"');i++;}else if(c=='"')comillas=!comillas;else if(c==','&&!comillas){r.add(b.toString());b.setLength(0);}else b.append(c);}if(comillas)throw new IllegalArgumentException("CSV inválido: comillas sin cerrar");r.add(b.toString());return r;}
}