package com.mycompany.crud;

import java.util.*;

public class CRUDConsola {
    private final Scanner sc;
    private final CRUDMétodos metodos;
    
    public CRUDConsola(CRUDMétodos metodos) {
        this.sc = new Scanner(System.in);
        this.metodos= metodos;
    }

    public void mostrarMenu() {
        boolean salir = false;

        while (!salir) {
            System.out.println("\n==== MENÚ AGENDA ====");
            System.out.println("1. Listar personas");
            System.out.println("2. Insertar persona");
            System.out.println("3. Eliminar persona");
            System.out.println("4. Modificar persona");
            System.out.println("5. Salir");
            String opcion = sc.nextLine();

            switch (opcion) {
                case "1" -> metodos.listarPersonasConsola();
                case "2" -> metodos.insertarPersonaConsola(sc);
                case "3" -> metodos.eliminarPersonaConsola(sc);
                case "4" -> metodos.modificarPersonaConsola(sc);
                case "5" -> {
                    salir = true;
                    System.out.println("Saliendo...");
                }
                default -> System.out.println("Opción inválida");
            }
        }
        sc.close();
    }
}
