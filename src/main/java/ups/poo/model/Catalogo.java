package ups.poo.model;
import java.util.*;
public final class Catalogo{
 private final List<ContenidoAudiovisual> contenidos=new ArrayList<>();
 public void agregar(ContenidoAudiovisual c){Objects.requireNonNull(c);boolean dup=contenidos.stream().anyMatch(x->x.getClass()==c.getClass()&&x.getTitulo().equalsIgnoreCase(c.getTitulo())&&x.getAnio()==c.getAnio());if(dup)throw new IllegalArgumentException("Ya existe un contenido del mismo tipo, título y año");contenidos.add(c);}
 public List<ContenidoAudiovisual> getContenidos(){return List.copyOf(contenidos);}
 public List<ContenidoAudiovisual> buscar(String termino){if(termino==null||termino.isBlank())return getContenidos();String q=termino.toLowerCase(Locale.ROOT);return contenidos.stream().filter(c->c.getTitulo().toLowerCase(Locale.ROOT).contains(q)).toList();}
}