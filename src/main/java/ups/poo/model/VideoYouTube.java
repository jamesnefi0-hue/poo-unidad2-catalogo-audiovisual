package ups.poo.model;
public class VideoYouTube extends ContenidoAudiovisual{
 private final String canal;
 public VideoYouTube(String titulo,int anio,int duracion,String canal){super(titulo,anio,duracion);if(canal==null||canal.isBlank())throw new IllegalArgumentException("Canal requerido");this.canal=canal.trim();}
 public String getCanal(){return canal;} public String tipo(){return "VIDEO_YOUTUBE";}
 public String resumen(){return super.resumen()+" | canal: "+canal;}
}