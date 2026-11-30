package ups.poo.repository;
import org.junit.jupiter.api.Test;import org.junit.jupiter.api.io.TempDir;import ups.poo.model.*;import java.nio.file.Path;import static org.junit.jupiter.api.Assertions.*;
class CsvCatalogoRepositoryTest{
 @TempDir Path temp;
 @Test void guardaYCargaContenidoYRelaciones()throws Exception{
  Catalogo c=new Catalogo();Pelicula p=new Pelicula("Cine, vida",2020,90);p.agregarActor(new Actor("Ana \"Luz\" Ruiz","Ecuador"));c.agregar(p);
  SerieDeTV s=new SerieDeTV("Planeta azul",2022,45);s.agregarTemporada(1,2022);c.agregar(s);
  Documental d=new Documental("Agua",2023,50);d.agregarInvestigador(new Investigador("Luis","UPS"));c.agregar(d);
  var repo=new CsvCatalogoRepository(temp);repo.guardar(c);Catalogo loaded=repo.cargar();
  assertEquals(3,loaded.getContenidos().size());
  assertEquals(1,((Pelicula)loaded.buscar("vida").get(0)).getActores().size());
  assertEquals(1,((SerieDeTV)loaded.buscar("Planeta").get(0)).getTemporadas().size());
  assertEquals(1,((Documental)loaded.buscar("Agua").get(0)).getInvestigadores().size());
 }
}