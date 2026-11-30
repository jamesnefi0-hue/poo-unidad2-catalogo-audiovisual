package ups.poo.repository;
import ups.poo.model.Catalogo;import java.io.IOException;
public interface CatalogoRepository{Catalogo cargar()throws IOException;void guardar(Catalogo catalogo)throws IOException;}