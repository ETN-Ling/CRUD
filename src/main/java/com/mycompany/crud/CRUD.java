package com.mycompany.crud;

public class CRUD {
    public static void main(String[] args) {
        AgendaDB agenda = new AgendaDB();
        CRUDMétodos metodos = new CRUDMétodos(agenda);
        CRUDConsola consola = new CRUDConsola(metodos);
        consola.mostrarMenu();
    }
}
