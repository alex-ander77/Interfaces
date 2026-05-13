package Tarea2;

public class PagoTarjeta implements Pagable{
    private double comision = 0.35;

    public PagoTarjeta(double comision){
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
            System.out.println("Se pago con tarjeta: " + (monto + getComision()));
        } else{
            System.out.println("Monto invalido ");
        }
    }
}
