public class Gerente extends Empleados{
    private String departamento;
    
    public Gerente (){}

    public Gerente (String nombre, double sueldo, String departamento){
        super(nombre, sueldo);
        this.departamento = departamento;
    }

    public String getDepartamento(){
        return this.departamento;
    }
    public void setDepartamento(String departamento){
        this.departamento=departamento;
    }
    @Override
    public void mostrarDatos(){
        System.out.println("Gerente: " + getNombre()+ "| Departamento: "+ getDepartamento()+ "| Sueldo: " + getSueldo()); 
    }
}
