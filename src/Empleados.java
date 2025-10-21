public class Empleados {
    private String nombre;
    private double sueldo;


public Empleados(){}

public Empleados(String nombre, double sueldo ){
    this.nombre = nombre;
    this.sueldo = sueldo;


    

}
public String getNombre(){
        return this.nombre;
    }
void setNombre (String nombre){
        this.nombre = nombre;
    }
public double getSueldo (){
    return this.sueldo;
}
void setSueldo (double sueldo){
    this.sueldo = sueldo;
}

public void mostrarDatos (){
    System.out.println("Empleado: " + getNombre() + " |Sueldo: "+ getSueldo());

}



    }
