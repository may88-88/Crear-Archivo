

package com.mycompany.crearunarchivo;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class CrearUnArchivo {

    public static void main(String[] args) throws IOException {

        // --- 1. Crear y escribir en el archivo ---
        FileWriter escritor = new FileWriter("my_notes.txt"); // crea o sobrescribe el archivo
        escritor.write("Estudiar para el examen de manejo.\n");
        escritor.write("Hacer ejercicio en la tarde.\n");
        escritor.write("Llamar a mama.\n");
        escritor.close(); // cerramos para guardar los cambios
        System.out.println("Notas escritas en el archivo.");

        // --- 2. Leer el archivo ---
        FileReader lector = new FileReader("my_notes.txt");
        int c = lector.read(); // leemos caracter por caracter
        System.out.println("\nContenido del archivo:");
        while (c != -1) { // mientras no llegue al final del archivo
            System.out.print((char)c); // mostramos el caracter
            c = lector.read(); // leemos el siguiente caracter
        }
        lector.close(); // cerramos el archivo
    }
}