package com.mycompany.crud;

import java.util.List;

public interface InterfazAux {

    List<Persona> obtenerPersonas();

    Persona obtenerPersona(int id);

    void insertarPersona(String nombre, List<String> direcciones, List<String> telefonos);

    boolean eliminarPersona(int id);

    void modificarDatosPersona(int id, String nombre, String direccion);

    void modificarTelefonos(int id, List<String> telefonos);
}
