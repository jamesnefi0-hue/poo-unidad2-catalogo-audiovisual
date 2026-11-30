package ups.poo.model;
public class Cortometraje extends ContenidoAudiovisual{
 private final String director;
 public Cortometraje(String titulo,int anio,int duracion,String director){super(titulo,anio,duracion);if(director==null||director.isBlank())throw new IllegalArgumentException("Director requerido");this.director=director.trim();}
 public String getDirector(){return director;} public String tipo(){return "CORTOMETRAJE";}
 public String resumen(){return super.resumen()+" | dirección: "+director;}
}