package ups.poo.controller;
import ups.poo.model.*;import ups.poo.service.CatalogoService;import ups.poo.view.ConsolaView;import java.io.IOException;
public final class CatalogoController{
 private final CatalogoService service;private final ConsolaView view;
 public CatalogoController(CatalogoService service,ConsolaView view){this.service=service;this.view=view;}
 public void ejecutar()throws IOException{service.cargar();boolean continuar=true;while(continuar){switch(view.menu()){
 case "1"->pelicula();case "2"->serie();case "3"->documental();case "4"->video();case "5"->corto();
 case "6"->view.mostrar(service.getCatalogo().getContenidos());case "7"->view.mostrar(service.buscar(view.texto("Texto a buscar: ")));
 case "8"->{service.guardar();view.mensaje("Datos guardados.");}case "0"->{service.guardar();view.mensaje("Datos guardados.");continuar=false;}default->view.mensaje("Opci�n no v�lida.");}}}
 private void pelicula(){Pelicula p=new Pelicula(view.texto("T�tulo: "),view.entero("A�o: "),view.entero("Duraci�n en minutos: "));while(view.siNo("�A�adir actor?"))p.agregarActor(new Actor(view.texto("Nombre: "),view.texto("Nacionalidad: ")));service.agregar(p);view.mensaje("Pel�cula registrada.");}
 private void serie(){SerieDeTV s=new SerieDeTV(view.texto("T�tulo: "),view.entero("A�o: "),view.entero("Duraci�n promedio por episodio: "));while(view.siNo("�A�adir temporada?"))s.agregarTemporada(view.entero("N�mero: "),view.entero("A�o: "));service.agregar(s);view.mensaje("Serie registrada.");}
 private void documental(){Documental d=new Documental(view.texto("T�tulo: "),view.entero("A�o: "),view.entero("Duraci�n en minutos: "));while(view.siNo("�A�adir investigador?"))d.agregarInvestigador(new Investigador(view.texto("Nombre: "),view.texto("Instituci�n: ")));service.agregar(d);view.mensaje("Documental registrado.");}
 private void video(){service.agregar(new VideoYouTube(view.texto("T�tulo: "),view.entero("A�o: "),view.entero("Duraci�n: "),view.texto("Canal: ")));view.mensaje("Video registrado.");}
 private void corto(){service.agregar(new Cortometraje(view.texto("T�tulo: "),view.entero("A�o: "),view.entero("Duraci�n: "),view.texto("Director: ")));view.mensaje("Cortometraje registrado.");}
}