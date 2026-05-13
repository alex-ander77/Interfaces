# Interfaces
Las interfaces en Java son un mecanismo utilizado para definir métodos que deben ser implementados por otras clases. Funcionan como un contrato que establece qué comportamientos tendrá una clase, sin especificar cómo se implementan internamente.

El uso de interfaces permite aplicar principios de programación orientada a objetos como abstracción, polimorfismo y reutilización de código.

Definición de una Interface

Una interface se declara utilizando la palabra reservada interface.

Ejemplo:

public interface Pagable {
    void procesarPago(double monto);
}

La interface anterior obliga a que cualquier clase que la implemente defina el método:

procesarPago(double monto)
Implementación de Interfaces

Para implementar una interface se utiliza la palabra reservada implements.

Ejemplo:

public class PagoTarjeta implements Pagable {

  @Override
    public void procesarPago(double monto){
        System.out.println("Pago realizado");
    }
}

En este caso, la clase PagoTarjeta implementa la interface Pagable y define el comportamiento del método procesarPago.

Uso de @Override

La anotación @Override se utiliza para indicar que un método está sobrescribiendo un método definido en una interface o clase padre.

Ejemplo:

@Override
public void procesarPago(double monto){
}

El uso de esta anotación mejora la legibilidad del código y permite detectar errores durante la compilación.

Interfaces utilizadas en los ejercicios
Interface Pagable
public interface Pagable {
    void procesarPago(double monto);
}

Clases que implementan esta interface:

PagoTarjeta
Transferencia

Cada clase implementa el método procesarPago de acuerdo con su propia lógica.

Interface Imprimible
public interface Imprimible {
    void imprimir();
}

Clase que implementa esta interface:

HorarioAcademico
Ejemplo de implementación
Interface
public interface Imprimible {
    void imprimir();
}
Clase
public class HorarioAcademico implements Imprimible {

  private int periodoAcademico;

  public HorarioAcademico(int periodoAcademico){
        this.periodoAcademico = periodoAcademico;
    }

  @Override
  public void imprimir(){
      System.out.println("Horario Academico: " + periodoAcademico);
    }
}
Uso en el método main
HorarioAcademico h1 = new HorarioAcademico(2026);
h1.imprimir();
Constructores

Los constructores permiten inicializar objetos al momento de crearlos.

Ejemplo:

public PagoTarjeta(double comision){
    this.comision = comision;
}

También es posible utilizar setters dentro del constructor:

public PagoTarjeta(double comision){
    setComision(comision);
}

Ambas formas son válidas.

Uso de this

La palabra reservada this hace referencia al objeto actual de la clase.

Ejemplo:

this.comision = comision;

Se utiliza principalmente para diferenciar atributos de parámetros cuando tienen el mismo nombre.

Encapsulamiento: Getters y Setters

El encapsulamiento consiste en proteger los atributos utilizando modificadores de acceso privados y permitiendo su acceso mediante métodos públicos.

Getter
public double getComision(){
    return comision;
}
Setter
public void setComision(double comision){
    this.comision = comision;
}
Comparación de Strings

En Java los objetos de tipo String no deben compararse utilizando ==.

Incorrecto:

if(opcion == "1")

Correcto:

if(opcion.equals("1"))

El método equals() compara el contenido de las cadenas.

Uso de Scanner

La clase Scanner permite capturar datos ingresados por el usuario.

Ejemplo:

Scanner sc = new Scanner(System.in);

String opcion = sc.nextLine();
Métodos booleanos para validación

Se implementó un método de inicio de sesión que retorna un valor booleano.

Ejemplo:

public boolean iniciarSesion(String usuario, String clave){

  if(usuario.equals("admin") && clave.equals("1234")){
      return true;
  } else {
       return false;
    }
}

Uso:

if(a1.iniciarSesion(usuario, clave)){
    a1.generarReporte();
}

De esta manera, ciertos métodos solo se ejecutan si la validación es correcta.

Polimorfismo

Las interfaces permiten aplicar polimorfismo, ya que distintas clases pueden implementar los mismos métodos de manera diferente.

Ejemplo:

PagoTarjeta
Transferencia

Ambas clases implementan el método:

procesarPago()

pero cada una posee una lógica distinta.

Conclusión

Las interfaces son una herramienta fundamental en Java para estructurar programas orientados a objetos. Permiten definir comportamientos comunes entre distintas clases, mejorar la organización del código y facilitar el mantenimiento de aplicaciones.

En los ejercicios desarrollados se aplicaron conceptos como:

Creación de interfaces
Implementación mediante implements
Sobrescritura de métodos con @Override
Constructores
Uso de this
Encapsulamiento con getters y setters
Comparación correcta de Strings
Captura de datos con Scanner
Validaciones mediante métodos booleanos
Polimorfismo mediante interfaces
