package service;

import model.Direccion;
import model.Empleado;
import model.Persona;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class TourService {

    private ArrayList<Persona> listaPersonas;

    public TourService() {
        this.listaPersonas = new ArrayList<>();
    }


    public void cargarDatosDesdeArchivo(String rutaArchivo) {

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {

                if (linea.trim().isEmpty()) continue;


                String[] datos = linea.split(";");

                String tipo = datos[0];
                String rut = datos[1];
                String nombre = datos[2];
                String correo = datos[3];


                Direccion dir = new Direccion(datos[4], datos[5], datos[6]);

                if (tipo.equalsIgnoreCase("CLIENTE")) {
                    Persona cliente = new Persona(rut, nombre, correo, dir);
                    listaPersonas.add(cliente);
                } else if (tipo.equalsIgnoreCase("EMPLEADO")) {
                    String cargo = datos[7];

                    double sueldo = 0;
                    try {
                        sueldo = Double.parseDouble(datos[8]);
                    } catch (NumberFormatException e) {
                        System.out.println("Error al parsear el sueldo de: " + nombre + ". Se asignará 0.");
                    }

                    Empleado empleado = new Empleado(rut, nombre, correo, dir, cargo, sueldo);
                    listaPersonas.add(empleado);
                }
            }
            System.out.println(">>> Datos cargados exitosamente desde " + rutaArchivo + " <<<\n");
        } catch (IOException e) {

            System.out.println("Error crítico al intentar leer el archivo: " + e.getMessage());
        }
    }

    // Método para mostrar toda la colección por consola
    public void mostrarTodos() {
        System.out.println("=== LISTADO GENERAL DE REGISTROS ===");
        for (Persona p : listaPersonas) {
            System.out.println(p.toString());
        }
        System.out.println();
    }

    // busqueda simple y aplicación de filtros
    public void buscarPorRut(String rutBuscar) {
        System.out.println("--- Buscando registro con RUT: " + rutBuscar + " ---");
        boolean encontrado = false;
        for (Persona p : listaPersonas) {
            if (p.getRut().equalsIgnoreCase(rutBuscar)) {
                System.out.println("Resultado: " + p.toString());
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró ninguna persona con el RUT especificado.");
        }
        System.out.println();
    }
}