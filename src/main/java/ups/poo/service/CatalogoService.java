package ups.poo.service;
import ups.poo.model.*;import ups.poo.repository.CatalogoRepository;import java.io.IOException;import java.util.List;
public final class CatalogoService{
 private final CatalogoRepository repositorio;private Catalogo catalogo;
 public CatalogoService(CatalogoRepository repositorio){this.repositorio=repositorio;}
 public void cargar()throws IOException{catalogo=repositorio.cargar();}
 public void guardar()throws IOException{repositorio.guardar(getCatalogo());}
 public Catalogo getCatalogo(){if(catalogo==null)catalogo=new Catalogo();return catalogo;}
 public void agregar(ContenidoAudiovisual c){getCatalogo().agregar(c);}
 public List<ContenidoAudiovisual> buscar(String q){return getCatalogo().buscar(q);}
}