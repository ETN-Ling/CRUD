package com.mycompany.crud;

import java.util.List;

public interface AgendaInterfaz {
    List<Persona> obtenerPersonas();
    Persona obtenerPersona(int id);
    void insertarPersona(String nombre, List<String> direcciones, List<String> telefonos);
    boolean eliminarPersona(int id);
    void modificarDatosPersona(int id, String nuevoNombre, String nuevaDireccion);
    void modificarTelefonos(int id, List<String> nuevosTelefonos);
    boolean modificarPersonaCompleta(int id, String nuevoNombre, String nuevaDireccion, List<String> nuevosTelefonos);
}
