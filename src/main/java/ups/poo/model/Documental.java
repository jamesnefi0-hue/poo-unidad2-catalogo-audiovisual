package ups.poo.model;
import java.util.*;
public class Documental extends ContenidoAudiovisual{
 private final List<Investigador> investigadores=new ArrayList<>();
 public Documental(String titulo,int anio,int duracion){super(titulo,anio,duracion);}
 public String tipo(){return "DOCUMENTAL";}
 public void agregarInvestigador(Investigador i){if(i!=null&&!investigadores.contains(i))investigadores.add(i);}
 public List<Investigador> getInvestigadores(){return List.copyOf(investigadores);}
 public String resumen(){return super.resumen()+" | investigadores: "+investigadores.size();}
}