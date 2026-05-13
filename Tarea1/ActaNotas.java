package Tarea1;

public class ActaNotas implements Imprimible{
    private int documento;

    public ActaNotas(int documento){
        this.documento = documento;
    }

    public int getDocumento() {
        return documento;
    }
    public void setDocumento(int documento){
        this.documento = documento;
    }


    @Override
    public void imprimir(){
        System.out.println("Se imprimio " + getDocumento() +  " Acta de notas");
    }
}
