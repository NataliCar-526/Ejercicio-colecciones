package com.mycompany.colecciones;

import java.util.HashMap;

public class Colecciones {

    public static void main(String[] args) {
        // Crear diccionario
        HashMap<String, Integer> estudiantes = new HashMap<>();
        
        // Agregar datos
        estudiantes.put("- Ana", 9);
        estudiantes.put("- Luis", 8);
        estudiantes.put("- Pedro", 10);
        
        // Mostrar todos
        System.out.println("Lista de estudiantes y notas:");
        for (String nombre: estudiantes.keySet()) {
            System.out.println(nombre + ": " + estudiantes.get(nombre));
        }
        // Buscar estudiante
        System.out.println("\nNota de Luis: " + estudiantes.get("- Luis"));
    }
}
