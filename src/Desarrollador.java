public class Desarrollador extends Empleados{
    private String lenguaje;

    public Desarrollador (){}

    public Desarrollador (String nombre, double sueldo,String lenguaje){
        super(nombre, sueldo);
        this.lenguaje = lenguaje;   
    }
    public String getLenguaje(){
        return this.lenguaje;
    }
    public void setLenguaje(String lenguaje){
        this.lenguaje=lenguaje;
    }
    
    @Override
    public void mostrarDatos(){
        System.out.println("Desarrollador: " + getNombre()+ "| Lenguaje: "+ getLenguaje()+ "| Sueldo: " + getSueldo()); 
    }
}
