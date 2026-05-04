package ejemplos;

import java.util.Scanner;

public class Main {
	static Scanner sc= new Scanner(System.in);
	public static void main( String [] args) {
		
		 int opcion = 0;

         while (opcion != 8) {
        	 System.out.println("\n===== MENÚ PRINCIPAL =====");
             System.out.println(" 1.TypeCasting");
             System.out.println(" 2.  ");
             System.out.println(" 3. ");
             System.out.println(" 4.	");
             System.out.println(" 5. ");
             System.out.println(" 6. ");
             System.out.println(" 7.	");
             System.out.println(" 8. ");
             System.out.print("Seleccione una opción: ");
             
             try {
                 opcion = sc.nextInt();

                 switch (opcion) {
                     case 1:
                    	 ejecutarEjemploTypeCasting(); 
                         break;
                     case 2:
                    	 ejecutarEjemploAtributosMetodos();
                         break;
                     case 3:
                    	 ;
                         break;
                     case 4:
                     	;
                         break;
                     case 5:
    
                     	;
                     break;
                     case 6:
                    	    
                      	;
                      break;
                     case 7:
                    	    
                      	;
                      break;
                     case 8:
                    	    
                      	;
                      break;
                     default:
                         System.out.println("Opción inválida.");
                 }
             
                 } catch (Exception e) {
                     System.out.println("Debe ingresar un número válido.");
                     sc.nextLine(); 
                 }
             }
		
		
		
		
	}
	
	
	
	// typecasting 
	public static void ejecutarEjemploTypeCasting() {

        Typecasting obj = new Typecasting(15, 15.75);
        obj.mostrarResultados();
    }
	
	
	// Atributes and methods 
	
	public static void ejecutarEjemploAtributosMetodos() {
	    AtributosMetodos am = new AtributosMetodos();
	    am.mostrarInfo();
	}

		
		
	}
	
	


