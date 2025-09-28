package com.mycompany.crud;

import java.util.*;

public class CRUDMétodos implements InterfazAux {
    private final AgendaInterfaz agenda;

    public CRUDMétodos(AgendaDB agenda) {
        this.agenda = agenda;
    }

    // Métodos usados por la consola
    public void listarPersonasConsola() {
        List<Persona> personas = agenda.obtenerPersonas();
        for (Persona p : personas) {
            System.out.println(p.getId() + " - " + p.getNombre() + " - " + p.getDireccion() + " - " + String.join(", ", p.getTelefonos()));
        }
    }

    public void insertarPersonaConsola(Scanner sc) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        List<String> direcciones = new ArrayList<>();
        System.out.println("Agregar dirección (enter para terminar):");
        while (true) {
            String dir = sc.nextLine();
            if (dir.isEmpty()) break;
            direcciones.add(dir);
        }

        List<String> telefonos = new ArrayList<>();
        System.out.println("Agregar teléfono (enter para terminar):");
        while (true) {
            String tel = sc.nextLine();
            if (tel.isEmpty()) break;
            telefonos.add(tel);
        }

        agenda.insertarPersona(nombre, direcciones, telefonos);
        System.out.println("Persona insertada correctamente.");
    }

    public void eliminarPersonaConsola(Scanner sc) {
        System.out.print("ID a eliminar: ");
        int id = Integer.parseInt(sc.nextLine());
        boolean eliminado = agenda.eliminarPersona(id);
        System.out.println(eliminado ? "Eliminado con éxito" : "No se encontró la persona.");
    }

    public void modificarPersonaConsola(Scanner sc) {
        System.out.print("ID a modificar: ");
        int id = Integer.parseInt(sc.nextLine());
        Persona p = agenda.obtenerPersona(id);
        if (p == null) {
            System.out.println("Persona no encontrada.");
            return;
        }

        System.out.println("1. Modificar nombre/dirección");
        System.out.println("2. Modificar teléfonos");
        String opcion = sc.nextLine();

        if ("1".equals(opcion)) {
            System.out.print("Nuevo nombre: ");
            String nuevoNombre = sc.nextLine();
            System.out.print("Nueva dirección: ");
            String nuevaDireccion = sc.nextLine();
            agenda.modificarDatosPersona(id, nuevoNombre, nuevaDireccion);
        } else if ("2".equals(opcion)) {
            List<String> nuevosTel = new ArrayList<>();
            System.out.println("Nuevo teléfono (enter para terminar):");
            while (true) {
                String tel = sc.nextLine();
                if (tel.isEmpty()) break;
                nuevosTel.add(tel);
            }
            agenda.modificarTelefonos(id, nuevosTel);
        }
    }

    // ------------------------------
    // Implementación de InterfazAux
    // ------------------------------

    @Override
    public List<Persona> obtenerPersonas() {
        return agenda.obtenerPersonas();
    }

    @Override
    public Persona obtenerPersona(int id) {
        return agenda.obtenerPersona(id);
    }

    @Override
    public void insertarPersona(String nombre, List<String> direcciones, List<String> telefonos) {
        agenda.insertarPersona(nombre, direcciones, telefonos);
    }

    @Override
    public boolean eliminarPersona(int id) {
        return agenda.eliminarPersona(id);
    }

    @Override
    public void modificarDatosPersona(int id, String nombre, String direccion) {
        agenda.modificarDatosPersona(id, nombre, direccion);
    }

    @Override
    public void modificarTelefonos(int id, List<String> telefonos) {
        agenda.modificarTelefonos(id, telefonos);
    }
}