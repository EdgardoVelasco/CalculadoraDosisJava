
package test;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        Scanner scc = new Scanner(System.in);
        ArrayList<Paciente> pacientes = new ArrayList<>();
        ArrayList<Medicamento> medicamentos = new ArrayList<>();
        
        int opc;

        do{
            System.out.println("-*-*Calculadora dosis-*-*"); 
            System.out.println("1. Calcular dosis");
            System.out.println("2. Historial pacientes");
            System.out.println("3. Historial medicamentos");
            System.out.println("4. Salir");
            System.out.print("Selecciona opción: ");
            opc = scn.nextInt();
            System.out.println("");
            
            switch(opc){
                case 1:
                    System.out.println("-*-*Datos de paciente-*-*-*");
                    System.out.print ("Nombre: ");
                    String nombre=scc.nextLine();
                    System.out.println();
                    
                    System.out.print("Edad: ");
                    int edad =scn.nextInt();
                    System.out.println();
                    
                    System.out.print("Altura: ");
                    double altura=scn.nextDouble();
                    System.out.println();
                    
                    System.out.println("Peso: ");
                    double peso=scn.nextDouble();
                    System.out.println();
                    
                    /*almaceno el paciente*/
                    Paciente p1=new Paciente(nombre, edad, altura, peso);
                    pacientes.add(p1);
                    
                    System.out.println("-*-*-*Datos medicamento-*-*-*-*");
                    System.out.print("Nombre: ");
                    String nombreMedicamento=scc.nextLine();
                    System.out.println();
                    
                    System.out.print("Dosis recomendada mg x 1kg: ");
                    double dosisRecomendada=scn.nextDouble();
                    System.out.println();
                    
                    System.out.print("Concentración mg x 1ml: ");
                    double concentracion=scn.nextDouble();
                    System.out.println();
                    
                    /*almacenando medicamento*/
                    Medicamento m1= new Medicamento(nombreMedicamento, dosisRecomendada, concentracion);
                    medicamentos.add(m1);
                    
                    /*Cálculos*/
                    System.out.println("-*-*-*información de dosis-*-*-*");
                    System.out.println("Nombre paciente: "+p1.getNombre());
                    double imc=p1.getIMC();
                    System.out.println("IMC: "+imc);
                    if (imc<18.5){
                        System.out.println("peso bajo");
                    }else if (imc>=18.5 && imc<25){
                        System.out.println("peso normal");
                    }else if (imc>=25 && imc<30){
                        System.out.println("sobrepeso");
                    }else if(imc>30){
                        System.out.println("Obesidad");
                    }
                    System.out.println("Medicamento: "+m1.getNombre());
                    double dosisTotal=m1.getDosisTotal(p1.getPeso());
                    System.out.println("Dosis total para el paciente: "+dosisTotal+" mg");
                    System.out.println("Medicamento a administrar: "+m1.getCantidadAdministrada(dosisTotal)+" ml");
                    break;
                case 2:
                    System.out.println("-*-*-*-*Historial de pacientes-*-*-*-*");
                    for(Paciente tmp:pacientes){
                         tmp.imprimirInformacion();
                         System.out.println();
                    }
                    break;
                case 3:
                    System.out.println("-*-*-*-*Historial de medicamentos-*-*-*-*-");
                    for(Medicamento tmp:medicamentos){
                        tmp.imprimirInformacion();
                        System.out.println();
                    }
                    break;
                case 4:
                    System.out.println("Saliendo del sistema");
                    break;
                default:
                    System.out.println("opción inválida intenta de nuevo!!!!!!!");
            
            }
            
        
        }while(opc!=4);

    }
    
}
