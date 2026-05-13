package Tarea1;

public class Certificado implements Imprimible{
    private String carrera;

    public Certificado(String carrera){
        this.carrera = carrera;
    }
    public String getCarrera(){
        return carrera;
    }
    public void setCarrera(String carrera){
        this.carrera = carrera;
    }


    @Override
    public void imprimir(){
        System.out.println("Se imprimio el certificado: " + getCarrera());
    }
}
