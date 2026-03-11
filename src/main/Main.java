package main;

import java.util.Scanner;

public class Main {

    static Scanner teclado = new Scanner(System.in);
    static boolean Verificado = false;
    static boolean VerificadoF = false;

    public static void main(String[] args) {
        String[] Email = new String[10];
        int[] telefono = new int[10];
        int op = 0;
        do {
            System.out.println("//// bienvenido al menu /////");
            System.out.println(">. OP-1 Llenar Emails");
            System.out.println(">. OP-2 Llenar telefonos");
            System.out.println(">. OP-3 Mostrar datos");
            System.out.println(">. OP-4 Actualizar por valor Emails");
            System.out.println(">. OP-5 Actualizar por Indice Telefonos");
            System.out.println(">. OP-6 Salir");
            op = teclado.nextInt();

            switch (op) {
                case 1:
                    LlenarEmanil(Email);
                    break;
                case 2:
                    Llenartelefonos(telefono);
                    break;
                case 3:
                    Mostrardatos(Email, telefono);
                    break;
                case 4:
                    ActualizarEmails(Email);
                    break;
                case 5:
                    Actualizartelefono(telefono);
                    break;

            }

        } while (op != 6);
        System.out.println("Estas saliendo del programa Mi pana,  Adios...");
        System.exit(0);
    }

    public static void LlenarEmanil(String[] Email) {
        System.out.println("----Llenar Emails----");
        for (int i = 0; i < Email.length; i++) {
            System.out.println(">. Ingrese su Gmail en [" + i + "]=");
            String valor = teclado.next();
            Email[i] = valor;
        }
        Verificado = true;
    }

    public static void Llenartelefonos(int[] telefono) {
        if (Verificado == true) {
            System.out.println("----Llenar telefonos----");
            for (int i = 0; i < telefono.length; i++) {
                System.out.println(">. Ingrese su Numero de telefono en [" + i + "]=");
                int Valor2 = teclado.nextInt();
                telefono[i] = Valor2;
            }
        } else {
            System.out.println("Error: primero debes de llenar los datos de Email para llenar los datos de Telefono :D");
        }
        VerificadoF = true;
    }

  public static void Mostrardatos(String[] Email, int[] telefono) {
    if (Verificado && VerificadoF) {
        System.out.println("---- Datos completos ----");
        for (int i = 0; i < Email.length; i++) {
            System.out.println("[" + i + "] Email: " + Email[i] + " | Telefono: " + telefono[i]);
        }
    } else if (!Verificado) {
        System.out.println("️ Error: primero debe llenar los Emails.");
    } else if (!VerificadoF) {
        System.out.println("️ Error: primero debe llenar los Teléfonos.");
    }
}
    public static void ActualizarEmails(String[] Email) {
    System.out.println("\n--- Actualizar por Valor en Gmail ---");
    System.out.print("Ingrese el Email a actualizar: ");
    String actual = teclado.next();
    System.out.print("Ingrese el nuevo Gmail: ");
    String nuevo = teclado.next();

    boolean encontrado = false;
    for (int i = 0; i < Email.length; i++) {
        if (Email[i] != null && Email[i].equals(actual)) {
            Email[i] = nuevo;
            System.out.println(" Email actualizado en posición [" + i + "]");
            encontrado = true;
        }
    }

    if (!encontrado) {
        System.out.println("Email '" + actual + "' no encontrado.");
    }
   }
    
public static void Actualizartelefono(int[] telefono) {
    System.out.println("--- Actualizar por Índice el Teléfono ---");
    System.out.print(">. Ingrese el índice (0-9): ");
    int indice = teclado.nextInt();

    if (indice >= 0 && indice < telefono.length) {
        System.out.print(">. Ingrese el nuevo número: ");
        int nuevo = teclado.nextInt();
        telefono[indice] = nuevo;
        System.out.println("Teléfono actualizado en índice [" + indice + "]");
    } else {
        System.out.println("Índice fuera de rango. Debe ser entre 0 y " + (telefono.length - 1));
    }
}
    }

       
