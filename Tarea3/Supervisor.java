package Tarea3;

public class Supervisor implements Autenticable, Reportable{
    @Override
    public boolean iniciarSesion(String usuario, String clave){
        if (usuario.equals("usuario") && clave.equals("1234")){
            return true;
        } else {
            System.out.println("usuario/clave incorrectos");
            return false;
        }
    }
    @Override
    public void generarReporte(){
        System.out.println("Gestionaras Reporte como Supervisor 2026");
    }
}
