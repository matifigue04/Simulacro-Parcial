import java.util.Scanner;

public class App {
    public static void main(String[] args){
        Empresa empresa = new Empresa();
        
        Gerente empleado1 = new Gerente();
        Desarrollador empleado2 = new Desarrollador();
        Empleados empleado3 = new Empleados();

        empleado1.setNombre("Franco Sibona");
        empleado1.setSueldo(2500000);
        empleado1.setDepartamento("Sistemas");
        
        empleado2.setNombre("Emilio Carballo");
        empleado2.setSueldo(150000);
        empleado2.setLenguaje("Java");

        empleado3.setNombre("Matias Figue");
        empleado3.setSueldo(1500000);

        Empleados[] empleados = {empleado1, empleado2, empleado3};

        empresa.ordenarXSueldo(empleados);
        

        for (Empleados empleado : empleados) {
            empresa.mostrarInformacion(empleado);
        }

       
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nIngrese el nombre del empleado que desea buscar: ");
        String nombreBuscado = scanner.nextLine();

        
        Empleados encontrado = empresa.buscarPorNombre(empleados, nombreBuscado);

        if (encontrado != null) {
            System.out.println("\nEmpleado encontrado:");
            empresa.mostrarInformacion(encontrado);
        } else {
            System.out.println("\nNo se encontró ningún empleado con ese nombre.");
        }

        scanner.close();
    }   

    
}
