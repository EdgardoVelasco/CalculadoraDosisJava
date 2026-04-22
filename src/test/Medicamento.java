package test;


public class Medicamento {
    private String nombre;
    private double dosisRecomendada;
    private double concentracion;

    public Medicamento(String nombre, double dosisRecomendada, double concentracion) {
        this.nombre = nombre;
        this.dosisRecomendada = dosisRecomendada;
        this.concentracion = concentracion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getDosisRecomendada() {
        return dosisRecomendada;
    }

    public void setDosisRecomendada(double dosisRecomendada) {
        this.dosisRecomendada = dosisRecomendada;
    }

    public double getConcentracion() {
        return concentracion;
    }

    public void setConcentracion(double concentracion) {
        this.concentracion = concentracion;
    }
    
    public void imprimirInformacion(){
        System.out.println("-*-*-*Medicamento-*-*-*-*");
        System.out.println("Nombre: "+nombre);
        System.out.println("Dosis recomendada x Kg: "+dosisRecomendada+" mg x 1kg");
        System.out.println("Concentración: "+concentracion+" mg x 1ml");
        System.out.println("-*-*-*-*-*-*-*-*-*-*-*-*-*");
    }
    
    public double getDosisTotal(double pesoPaciente){
       return dosisRecomendada*pesoPaciente;
    }
    
    public double getCantidadAdministrada(double dosisTotal){
        return dosisTotal/concentracion;
    }
   
}
