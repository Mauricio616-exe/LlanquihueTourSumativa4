package app;

import service.TourService;

public class Main {
    public static void main(String[] args) {
        System.out.println("=============================================");
        System.out.println("             LLANQUIHUE TOUR APP -           ");
        System.out.println("=============================================\n");


        TourService servicio = new TourService();

        servicio.cargarDatosDesdeArchivo("datos.txt");

        servicio.mostrarTodos();

        // filtro
        servicio.buscarPorRut("18.765.432-1");

        // busqueda sin coincidencias
        servicio.buscarPorRut("11.313.121-1");
    }
}