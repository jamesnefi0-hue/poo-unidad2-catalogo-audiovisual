package ups.poo.model;
public abstract class ContenidoAudiovisual {
 private final String titulo; private final int anio,duracionMinutos;
 protected ContenidoAudiovisual(String titulo,int anio,int duracionMinutos){
  if(titulo==null||titulo.isBlank())throw new IllegalArgumentException("Título requerido");
  if(anio<1888||anio>2100||duracionMinutos<=0)throw new IllegalArgumentException("Año o duración inválidos");
  this.titulo=titulo.trim();this.anio=anio;this.duracionMinutos=duracionMinutos;
 }
 public String getTitulo(){return titulo;} public int getAnio(){return anio;} public int getDuracionMinutos(){return duracionMinutos;}
 public abstract String tipo();
 public String resumen(){return tipo()+": "+titulo+" ("+anio+"), "+duracionMinutos+" min";}
}