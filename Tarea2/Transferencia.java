package Tarea2;

public class Transferencia implements Pagable{

    private double comision;
    public Transferencia(double comision){
        setComision(comision);
    }
    public double getComision(){
        return comision;
    }

    public void setComision(double comision) {
        this.comision = comision;
    }

    @Override
    public void procesarPago(double monto){
        if (monto > 0){
            System.out.println("Se pago con transferencia: " + (monto + getComision()));
        } else{
            System.out.println("Monto invalido ");
        }
    }
}
