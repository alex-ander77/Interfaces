package Tarea2;

public class MainPagos {
    public static void main(String[]args){
        PagoEfectivo p1 = new PagoEfectivo();
        p1.procesarPago(100);
        PagoTarjeta p2 = new PagoTarjeta(0.41);
        p2.procesarPago(5.80);
        Transferencia p3 = new Transferencia(0.35);
        p3.procesarPago(18.2);
    }
}
