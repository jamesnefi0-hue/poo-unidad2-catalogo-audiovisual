package ups.poo.model;
import java.util.*;
public class SerieDeTV extends ContenidoAudiovisual{
 private final List<Temporada> temporadas=new ArrayList<>();
 public SerieDeTV(String titulo,int anio,int duracionPromedio){super(titulo,anio,duracionPromedio);}
 public String tipo(){return "SERIE_TV";}
 public void agregarTemporada(int numero,int anio){Temporada t=new Temporada(numero,anio);if(!temporadas.contains(t))temporadas.add(t);}
 public List<Temporada> getTemporadas(){return List.copyOf(temporadas);}
 public String resumen(){return super.resumen()+" | temporadas: "+temporadas.size();}
}