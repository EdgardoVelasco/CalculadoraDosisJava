
package test;

/**
 *
 * @author egar2
 */
public class Paciente {
    private String nombre;
    private int edad;
    private double altura;
    private double peso;

    public Paciente(String nombre, int edad, double altura, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
        this.peso = peso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
    
    public void imprimirInformacion(){
        System.out.println("-*-*-*-*Paciente-*-*-*");
        System.out.println("Nombre: "+nombre);
        System.out.println("Edad: "+edad);
        System.out.println("Peso: "+peso);
        System.out.println("Altura: "+altura);
        System.out.println("-*-*-*-*-*-*-*-*-*-*-*");
    }
    
    public double getIMC(){
       return peso/(altura*altura);
    }

}
