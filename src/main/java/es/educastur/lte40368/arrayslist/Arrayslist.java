/*
 Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package es.educastur.lte40368.arrayslist;

import java.awt.BorderLayout;
import java.lang.reflect.Array;
import java.security.spec.NamedParameterSpec;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Scanner;
import javax.swing.text.StyledEditorKit;

/**
 * Esto es la documentacion de JavaDoc para la clase de Agenda2025
 *
 * @author Ezequiel
 * @version 1.0
 *
 */
public class Arrayslist {
    private static ArrayList<Contacto> contactos = new ArrayList();
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        cargaDatos();
        listarContactos();
        menuOpciones();
        //contactos.stream().sorted(Comparator.comparing(Contacto::getNombre)).forEach(System.out::println);
        /**
         * Sirve para añadir un nuevo contacto al Arraylist contactos
         *
         *
         */
    }
    public static void nuevoContacto() {
        System.out.print("\nNombre del nuevo contacto: ");
        String nombre = sc.next();
        System.out.print("\nNumero de telefon: ");
        String telefono = sc.next();
        System.out.print("\nEmail: ");
        String email = sc.next();
        System.out.print("\nFecha de Nacimiento: ");
        String fechaNac = sc.next();
        System.out.print("\nGrupo al que pertenece: ");
        String grupo = sc.next();
        contactos.add(new Contacto(nombre, telefono, email, LocalDate.parse(fechaNac), grupo));
    }
    /**
     * Sirve para ver la lista del Arraylist contactos
     */
    public static void listarContactos() {

        for (Contacto c : contactos) {
            System.out.print("\n" + c.getNombre() + "-" + c.getTelefono() + "-" + c.getEmail() + "-" + c.getFechaNac() + "-" + c.getGrupo());
        }
    }
    public static void cargaDatos() {
        Contacto c1 = new Contacto("ANA", "666666666", "ana666@gmail.com", LocalDate.parse("2000-01-01"), "Familia");
        Contacto c2 = new Contacto("PABLO", "555555555", LocalDate.parse("2003-10-10"), "Familia");
        Contacto c3 = new Contacto("NOE", "777777777", LocalDate.parse("1999-06-11"), "Familia");
        contactos.add(c1);
        contactos.add(c2);
        contactos.add(c3);
        contactos.add(new Contacto("Ana", "666666000", "ana@hotmail.com ", LocalDate.parse("2000-01-01"), "Estudios"));
        contactos.add(new Contacto("Pepe", "666666111", "pepe@hotmail.com", LocalDate.parse("2001-12-02"), "Familia"));
        contactos.add(new Contacto("Eva", "666666222", "eva@hotmail.com ", LocalDate.parse("2002-11-28"), "Ocia"));
        contactos.add(new Contacto("Julia", "666666333", "julia@hotmail.com", LocalDate.parse("2000-11-28"), "Internet"));
        contactos.add(new Contacto("Luis", "666666444", "luis@hotmail.com", LocalDate.parse("2004-12-02"), "Familia"));
        contactos.add(new Contacto("Bea", "666666555", "bea@hotmail.com ", LocalDate.parse("2005-05-05"), "Deporte"));
        contactos.add(new Contacto("Lucas", "666666666", "lucas@hotmail.com", LocalDate.parse("2006-12-02"), "Deporte"));
        contactos.add(new Contacto("Olivia", "666666777", "olivia@hotmail.com", LocalDate.parse("2007-02-28"), "Familia"));
        contactos.add(new Contacto("Tomas", "666666888", "tomas@hotmail.com", LocalDate.parse("2008-12-02"), "Ocio"));
        contactos.add(new Contacto("Marta", "666666999", "marta@hotmail.com", LocalDate.parse("2009-11-27"), "Ocio"));
        System.out.println(c1);
        System.out.println(c2);

        c2.setNombre("PAULA");
        c2.setEmail("paula@gmail.com");
    }
    /**
     * Calcula el area de un rectamgulo
     *
     * @param lado1 lado 1 del rectangulo
     * @param lado2 lado 2 del rectangulo
     * @return double area calculada
     */
    public static double areaRectangulo(double lado1, double lado2) {
        return lado1 * lado2;
    }

    public static void menuOpciones() {
        int opcion;
        do {
            System.out.println("\n\n\n\n\n\t\t\t\tMENU DE OPCIONES\n");
            System.out.println("\t\t\t\t1 - NUEVO CONTACTO");
            System.out.println("\t\t\t\t2 - LISTA DE CONTACTO");
            System.out.println("\t\t\t\t3 - MODIFICAR CONTACTO");
            System.out.println("\t\t\t\t4 - BORRAR CONTACTO");
            System.out.println("\t\t\t\t5 - CUMPLE AÑOS HOY");
            System.out.println("\t\t\t\t6 - CONTAR LOS CONTACTOS POR GRUPO");
            System.out.println("\t\t\t\t7 - CUMPLE DE PERSONAS DE UN GRUPO");
            System.out.println("\t\t\t\t8 - PERSONAS DE UN GRUPO DE CONTACTOS");
            System.out.println("\t\t\t\t9 - SALIR");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    nuevoContacto();
                    break;
                case 2:
                    listarContactos();
                    break;
                case 3:
                    modificarContacto();
                    break;
                case 4:
                    borrarContacto();
                    break;
                case 5:
                    cumpleAños();
                    break;
                case 6:
                    cuentaGrupos();
                    break;
                case 7:
                    cumpleGrupos();
                    break;
                case 8:
                    groposDeContactos();
                    break;
                    case 10:
                    borraGrupo();
                    break;
                default:
                    throw new AssertionError();
            }
        } while (opcion != 9);
    }
    public static void borrarContacto() {
        System.out.println("\nTeclea el nombre del contacto a borrar");
        String nombre = sc.next();
        int p = buscaContacto(nombre);

        if (p == -1) {
            System.out.println("Ese nombre no existe en la agenda");
        } else {
            contactos.remove(p);
            System.out.println("El contacto ha sido borrado");
        }
    }
    /**
     * Sirve para buscar la posicion de un nombre de un contacto en el ArrayList
     *
     * @param nombre Strin nombre de la persona que tiene que buscar
     * @return int -1 si no encuetra o posicion de ese contacto
     */
    public static int buscaContacto(String nombre) {
        int pos = -1;
        int i = 0;
        for (Contacto c : contactos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                pos = i;
                break;
            }
            i++;
        }
        return pos;
        /*      for (int i = 0; i < contactos.size(); i++) {
            if (contactos.get(i).getNombre().equalsIgnoreCase(nombre)) {
                pos=i;
                break;
            }
        }
         */
    }
    public static void modificarContacto() {
        String nombre = sc.next();
        int p = buscaContacto(nombre);
        int i = 0;
        for (Contacto c : contactos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                p = i;
                break;
            }
            i++;
        }
        if (p == -1) {
            System.out.println("Ese nombre no exixte");
        } else {
            System.out.println("\n\nNombre del nuevo Contacto");
            nombre = sc.next();
            System.out.print("\nNumero de telefon: ");
            String telefono = sc.next();
            System.out.print("\nEmail: ");
            String email = sc.next();
            contactos.get(p).setNombre(nombre);
            contactos.get(p).setTelefono(telefono);
            contactos.get(p).setEmail(email);
        }
    }
    public static void cumpleAños() {
        /*
         Manejar fecha con una variable de local data
         */
        LocalDate hoy = LocalDate.now();
        for (Contacto c : contactos) {
            if (c.getFechaNac().getDayOfMonth() == hoy.getDayOfMonth()
                    && c.getFechaNac().getMonthValue() == hoy.getMonthValue()) {
                int años = hoy.getYear() - c.getFechaNac().getYear();
                System.out.println(c.getNombre() + " Cumple hoy " + años + " años");
            }
        }
    }
    public static void groposDeContactos() {
        System.out.println("\nTeclea un grupo de contacto");
        String grupo = sc.next();
        int i = 0;
        for (Contacto c : contactos) {
            if (c.getGrupo().equalsIgnoreCase(grupo)) {
            System.out.println(c.getGrupo() + "-" + c.getTelefono() + "-" + c.getEmail() + "-" + c.getFechaNac() + "-" + c.getGrupo());
            }
        }
    }
    public static void cumpleGrupos() {
        /*
        Para Ahorrar una linea de codigo no se declara el 
        String grupo 
        y en el if en la condicion de c.getGrupo(). equals() se coloca el grupo familiar directamente 
         */
        System.out.println("\nEstas son las personas que cumplen años hoy");
        String grupo = "Familia";
        int años = 0;
        LocalDate hoy = LocalDate.now();
        for (Contacto c : contactos) {
            if (c.getGrupo().equals(grupo) && c.getFechaNac().getDayOfMonth() == hoy.getDayOfMonth()
                    && c.getFechaNac().getMonthValue() == hoy.getMonthValue()) {
                años = hoy.getYear() - c.getFechaNac().getYear();
                System.out.println(c.getNombre() + " Cumple hoy " + años + " años");
            }
        }
    }
    public static void cuentaGrupos() {
         /*
        Para mejora este codigo se quita los String y dentro de los parentesis de 
        equals se ecribe el grupo del contacto directamente 
         */
        int a = 0;
        int b = 0;
        int i = 0;
        int d = 0;
        int e = 0;
        for (Contacto c : contactos) {
            if (c.getGrupo().equals("Familia")) {
                a++;
            } else if (c.getGrupo().equals("Estudios")) {
                b++;
            } else if (c.getGrupo().equals("Deporte")) {
                i++;
            } else if (c.getGrupo().equals("Ocio")) {
                d++;
            } else if (c.getGrupo().equals("Internet")) {
                e++;
            }
        }
        System.out.println("\nEl numero de grupos de los contactos");
        System.out.println("Familia" + " " + a);
        System.out.println("Estudios" + " " + b);
        System.out.println("Deporte" + " " + i);
        System.out.println("Ocio" + " " + d);
        System.out.println("Internet" + " " + e);

    }
    public static void borraGrupo() {
        ArrayList<Contacto> contactosBorrar = new ArrayList();
        System.out.println("Teclea el grupo que desas eliminar");
        String grupo=sc.next();
        for (Contacto c : contactos) {
            if (c.getGrupo().equalsIgnoreCase(grupo)) {
                contactosBorrar.add(c);
            }
        }
        contactosBorrar.removeAll(contactosBorrar);
    }
}