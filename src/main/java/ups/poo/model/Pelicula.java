package ups.poo.model;
import java.util.*;
public class Pelicula extends ContenidoAudiovisual{
 private final List<Actor> actores=new ArrayList<>();
 public Pelicula(String titulo,int anio,int duracion){super(titulo,anio,duracion);}
 public String tipo(){return "PELICULA";}
 public void agregarActor(Actor a){if(a!=null&&!actores.contains(a))actores.add(a);}
 public List<Actor> getActores(){return List.copyOf(actores);}
 public String resumen(){return super.resumen()+" | actores: "+actores.size();}
}