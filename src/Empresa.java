public class Empresa {

    public void mostrarInformacion (Empleados empleado){

        empleado.mostrarDatos();
    }
    public void ordenarXSueldo(Empleados [] empleados){
        for (int i = 0; i < empleados.length - 1; i++) {
    for (int j = 0; j < empleados.length - 1 - i; j++) {
        if (empleados[j].getSueldo() < empleados[j + 1].getSueldo()) {
            Empleados aux = empleados[j];
            empleados[j] = empleados[j + 1];
            empleados[j + 1] = aux;
        }
    }
}
    }

    public Empleados buscarPorNombre(Empleados[] empleados, String nombreBuscado){
        for (Empleados empleado : empleados) {
            if (empleado.getNombre().equalsIgnoreCase(nombreBuscado)) {
                return empleado;
            }
        }
        return null;
    }}
