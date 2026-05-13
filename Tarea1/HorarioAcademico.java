package Tarea1;

public class HorarioAcademico implements Imprimible{

    private int periodoAcademico;

    public HorarioAcademico(int periodoAcademico){
        this.periodoAcademico = periodoAcademico;
    }

    public int getPeriodoAcademico() {
        return periodoAcademico;
    }

    public void setPeriodoAcademico(int periodoAcademico) {
        this.periodoAcademico = periodoAcademico;
    }

    @Override
    public void imprimir(){
        System.out.println("Se imprimio el Horario Academico: " + getPeriodoAcademico());
    }
}
