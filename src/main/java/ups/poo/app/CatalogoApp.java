package ups.poo.app;
import ups.poo.controller.CatalogoController;import ups.poo.repository.CsvCatalogoRepository;import ups.poo.service.CatalogoService;import ups.poo.view.ConsolaView;import java.nio.file.Path;
public final class CatalogoApp{
 private CatalogoApp(){}
 public static void main(String[] args)throws Exception{var service=new CatalogoService(new CsvCatalogoRepository(Path.of("data")));new CatalogoController(service,new ConsolaView()).ejecutar();}
}