package ups.poo.view;
import ups.poo.model.ContenidoAudiovisual;import java.util.List;import java.util.Scanner;
public final class ConsolaView{
 private final Scanner in=new Scanner(System.in);
 public String menu(){System.out.println("\nCATÁLOGO AUDIOVISUAL\n1. Registrar película\n2. Registrar serie\n3. Registrar documental\n4. Registrar video de YouTube\n5. Registrar cortometraje\n6. Mostrar catálogo\n7. Buscar por título\n8. Guardar\n0. Guardar y salir");System.out.print("Opción: ");return in.nextLine().trim();}
 public String texto(String p){System.out.print(p);return in.nextLine().trim();}
 public int entero(String p){while(true){System.out.print(p);try{return Integer.parseInt(in.nextLine().trim());}catch(NumberFormatException e){System.out.println("Ingresa un número entero.");}}}
 public boolean siNo(String p){return texto(p+" (s/n): ").equalsIgnoreCase("s");}
 public void mostrar(List<ContenidoAudiovisual> items){if(items.isEmpty()){System.out.println("No hay resultados.");return;}items.forEach(i->System.out.println(i.resumen()));}
 public void mensaje(String m){System.out.println(m);}
}