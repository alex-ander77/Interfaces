package Tarea1;

public class MainAcademico {
    public static void main(String[]args){
        Certificado c1 = new Certificado("Desarrollo de Software");
        c1.imprimir();
        ActaNotas a1 = new ActaNotas(1);
        a1.imprimir();
        HorarioAcademico h1 = new HorarioAcademico(2026);
        h1.imprimir();


    }
}
