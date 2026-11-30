package ups.poo.repository;
import ups.poo.model.*;import java.io.IOException;import java.nio.charset.StandardCharsets;import java.nio.file.*;import java.util.*;
public final class CsvCatalogoRepository implements CatalogoRepository{
 private final Path directorio;
 public CsvCatalogoRepository(Path directorio){this.directorio=directorio;}
 private Path archivo(String n){return directorio.resolve(n+".csv");}
 private List<List<String>> filas(String nombre)throws IOException{Path p=archivo(nombre);if(!Files.exists(p))return List.of();List<String> lineas=Files.readAllLines(p,StandardCharsets.UTF_8);List<List<String>> r=new ArrayList<>();for(String l:lineas)if(!l.isBlank())r.add(CsvCodec.leer(l));if(!r.isEmpty())r.remove(0);return r;}
 private void escribir(String nombre,String cabecera,List<String> datos)throws IOException{Files.createDirectories(directorio);List<String> lineas=new ArrayList<>();lineas.add(cabecera);lineas.addAll(datos);Files.write(archivo(nombre),lineas,StandardCharsets.UTF_8);}
 private static String clave(String tipo,String titulo,int anio){return tipo+"|"+titulo.toLowerCase(Locale.ROOT)+"|"+anio;}
 public Catalogo cargar()throws IOException{
  Catalogo c=new Catalogo();Map<String,ContenidoAudiovisual> porClave=new HashMap<>();
  for(List<String> f:filas("contenidos")){String tipo=f.get(0),titulo=f.get(1),extra=f.size()>4?f.get(4):"";int anio=Integer.parseInt(f.get(2)),dur=Integer.parseInt(f.get(3));ContenidoAudiovisual v=switch(tipo){case "PELICULA"->new Pelicula(titulo,anio,dur);case "SERIE_TV"->new SerieDeTV(titulo,anio,dur);case "DOCUMENTAL"->new Documental(titulo,anio,dur);case "VIDEO_YOUTUBE"->new VideoYouTube(titulo,anio,dur,extra);case "CORTOMETRAJE"->new Cortometraje(titulo,anio,dur,extra);default->throw new IOException("Tipo de contenido desconocido: "+tipo);};c.agregar(v);porClave.put(clave(tipo,titulo,anio),v);}
  for(List<String> f:filas("actores")){ContenidoAudiovisual v=porClave.get(clave("PELICULA",f.get(0),Integer.parseInt(f.get(1))));if(v instanceof Pelicula p)p.agregarActor(new Actor(f.get(2),f.get(3)));}
  for(List<String> f:filas("temporadas")){ContenidoAudiovisual v=porClave.get(clave("SERIE_TV",f.get(0),Integer.parseInt(f.get(1))));if(v instanceof SerieDeTV s)s.agregarTemporada(Integer.parseInt(f.get(2)),Integer.parseInt(f.get(3)));}
  for(List<String> f:filas("investigadores")){ContenidoAudiovisual v=porClave.get(clave("DOCUMENTAL",f.get(0),Integer.parseInt(f.get(1))));if(v instanceof Documental d)d.agregarInvestigador(new Investigador(f.get(2),f.get(3)));}
  return c;
 }
 public void guardar(Catalogo catalogo)throws IOException{
  List<String> contenidos=new ArrayList<>(),actores=new ArrayList<>(),temporadas=new ArrayList<>(),investigadores=new ArrayList<>();
  for(ContenidoAudiovisual c:catalogo.getContenidos()){
   String extra="",tipo=c.tipo();if(c instanceof VideoYouTube v)extra=v.getCanal();if(c instanceof Cortometraje v)extra=v.getDirector();
   contenidos.add(CsvCodec.escribir(List.of(tipo,c.getTitulo(),""+c.getAnio(),""+c.getDuracionMinutos(),extra)));
   if(c instanceof Pelicula p)for(Actor a:p.getActores())actores.add(CsvCodec.escribir(List.of(c.getTitulo(),""+c.getAnio(),a.nombre(),a.nacionalidad())));
   if(c instanceof SerieDeTV s)for(Temporada t:s.getTemporadas())temporadas.add(CsvCodec.escribir(List.of(c.getTitulo(),""+c.getAnio(),""+t.numero(),""+t.anio())));
   if(c instanceof Documental d)for(Investigador i:d.getInvestigadores())investigadores.add(CsvCodec.escribir(List.of(c.getTitulo(),""+c.getAnio(),i.nombre(),i.institucion())));
  }
  escribir("contenidos","tipo,titulo,anio,duracionMinutos,detalle",contenidos);
  escribir("actores","peliculaTitulo,peliculaAnio,nombre,nacionalidad",actores);
  escribir("temporadas","serieTitulo,serieAnio,numero,anio",temporadas);
  escribir("investigadores","documentalTitulo,documentalAnio,nombre,institucion",investigadores);
 }
}