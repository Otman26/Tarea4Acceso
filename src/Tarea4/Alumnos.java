package Tarea4;

import java.io.*;
import java.time.LocalDate;
import java.util.Scanner;

/**
* @author Otman
* @version 1.0
*/

public class Alumnos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Se solicita el nombre del archivo con su ruta
        System.out.print("Introduce el nombre del archivo con su correspondiente ruta: ");
        String archivo = sc.nextLine();

        try (DataOutputStream salidaAlumnos = new DataOutputStream(new FileOutputStream(archivo))) {

        	//Se introducen todos los datos de los 5 alumnos
            for (int i = 1; i <= 5; i++) {
                System.out.println("\nIntroduce los datos del alumno " + i + ":");

                System.out.print("NIA: ");
                int nia = Integer.parseInt(sc.nextLine());

                System.out.print("Nombre: ");
                String nombre = sc.nextLine();

                System.out.print("Apellidos: ");
                String apellidos = sc.nextLine();

                System.out.print("Genero(M/F): ");
                char genero = sc.nextLine().charAt(0);

                System.out.println("Fecha de nacimiento: ");
                System.out.print("Anyo: ");
                int anyo = Integer.parseInt(sc.nextLine());
                System.out.print("Mes: ");
                int mes = Integer.parseInt(sc.nextLine());
                System.out.print("Dia: ");
                int dia = Integer.parseInt(sc.nextLine());
                LocalDate fechaNacimiento = LocalDate.of(anyo, mes, dia);

                System.out.print("Ciclo: ");
                String ciclo = sc.nextLine();

                System.out.print("Curso: ");
                String curso = sc.nextLine();

                System.out.print("Grupo: ");
                String grupo = sc.nextLine();

                //Se guardan los datos de los 5 alumnos en el archivo binario
                salidaAlumnos.writeInt(nia);
                salidaAlumnos.writeUTF(nombre);
                salidaAlumnos.writeUTF(apellidos);
                salidaAlumnos.writeChar(genero);
                salidaAlumnos.writeInt(fechaNacimiento.getYear());
                salidaAlumnos.writeInt(fechaNacimiento.getMonthValue());
                salidaAlumnos.writeInt(fechaNacimiento.getDayOfMonth());
                salidaAlumnos.writeUTF(ciclo);
                salidaAlumnos.writeUTF(curso);
                salidaAlumnos.writeUTF(grupo);

            }
            
            System.out.println();
            System.out.println("Todos los alumnos se han guardado correctamente en el archivo.");

        } catch (IOException e) {
            System.err.println(e.getMessage());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        sc.close();
    }
}

