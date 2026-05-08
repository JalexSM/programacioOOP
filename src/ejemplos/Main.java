package ejemplos;

import java.util.Scanner;

import academico.Docente;
import academico.Estudiante;
import ejemplos.Enums.Dia;
import pasovalorreferencia.Pasovalor;

public class Main {
	static Scanner sc= new Scanner(System.in);
	public static void main( String [] args) {
		
		 int opcion = 0;

         while (opcion != 8) {
        	 System.out.println("\n===== MENÚ PRINCIPAL =====");
             System.out.println(" 1.TypeCasting");
             System.out.println(" 2.Atributos y Metodos ");
             System.out.println(" 3.Enumeradores(Enum) ");
             System.out.println(" 4.Inicilizador	");
             System.out.println(" 5.Herencia ");
             System.out.println(" 6.Paso por valor / Paso por referencia ");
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
                    	 mostrarDia(Dia.VIERNES);
                    	 ;
                         break;
                     case 4:
                    	 ejemploIni();
                     	;
                         break;
                     case 5:
                    	 ejemploHerencia()
                     	;
                     break;
                     case 6:
                    	 ejemploValorReferencia();  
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
	
	
	
	
	public static void ejecutarEjemploTypeCasting() {

        Typecasting obj = new Typecasting(15, 15.75);
        obj.mostrarResultados();
    }
	
	
	
	
	public static void ejecutarEjemploAtributosMetodos() {
	    AtributosMetodos am = new AtributosMetodos();
	    am.mostrarInfo();
	}
	
	 public static void mostrarDia(Dia dia) {

	        System.out.println("Hoy es: " + dia);

	        switch (dia) {
	            case LUNES:
	                System.out.println("Inicio de semana");
	                break;
	            case VIERNES:
	                System.out.println("Casi fin de semana");
	                break;
	            case SABADO:
	            case DOMINGO:
	                System.out.println("Es fin de semana");
	                break;

	            default:
	                System.out.println("Día normal");
	        }
	    }
	
	 public static void ejemploIni() {
		 Inicializador obj = new Inicializador();

	     obj.mostrarNombre();
		 
	 }
		public static void ejemploHerencia() {

			Docente doc1 = new Docente("armenio", 44, "anatomia");
			Estudiante est1 = new Estudiante("leyver", 18, 1243412);

			doc1.mostrar();
			est1.mostrar();

		}

		public static void ejemploValorReferencia() {

		    Pasovalor vr = new Pasovalor();

		    vr.ejemploValorReferencia();
		}


	    }
		
