/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l9p1_ikergarcia;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.util.Scanner;

/**
 *
 * @author CLT
 */
public class L9P1_IkerGarcia {

    static Scanner leer = new Scanner(System.in);
    static ArrayList<mascotas> mascota = new ArrayList<mascotas>();
    static ArrayList<citas> cita = new ArrayList<citas>();

    public static void main(String[] args) {
        // TODO code application logic here
        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "--- MENÚ ---\n"
                    + "1. crear mascota\n"
                    + "2. modificar mascota\n"
                    + "3. listar mascotas\n"
                    + "4. eliminat mascota\n"
                    + "5. administrar citas\n"
                    + "6. salir\n"
            ));

            switch (opcion) {
                case 1: {
                    System.out.println("ingrese nombre");
                    String n = leer.next();
                    System.out.println("ingrese especie");
                    String esp = leer.next();
                    System.out.println("ingrese edad");
                    int edad = leer.nextInt();
                    System.out.println("ingrese peso");
                    int peso = leer.nextInt();
                    System.out.println("ingrese altura");
                    int a = leer.nextInt();
                    mascotas temp = new mascotas(n, esp, edad, peso, a);
                    mascota.add(temp);
                    break;
                }
                case 2: {
                    System.out.println("ingres que deseas modificar :");
                    System.out.println("1.nombre");
                    System.out.println("2.especie");
                    System.out.println("3.edad");
                    System.out.println("4.peso");
                    System.out.println("5.altura");
                    int mod = leer.nextInt();
                    if (mod == 1) {
                        System.out.println("ingrese nombre para remplazar: ");
                        String r = leer.next();
                        System.out.println("ingrese reemplazo : ");
                        String n = leer.next();
                        modificarnombre(mascota, n, r);
                    } else if (mod == 2) {
                        System.out.println("ingrese nombre para remplazar: ");
                        String r = leer.next();
                        System.out.println("ingrese reemplazo : ");
                        String n = leer.next();
                        modificarEspecie(mascota, n, r);
                    } else if (mod == 3) {
                        System.out.println("ingrese edad para remplazar: ");
                        String r = leer.next();
                        System.out.println("ingrese reemplazo : ");
                        String n = leer.next();
                        modificarnombre(mascota, n, r);
                    } else if (mod == 4) {
                        System.out.println("ingrese peso para remplazar: ");
                        String r = leer.next();
                        System.out.println("ingrese reemplazo : ");
                        String n = leer.next();
                        modificarnombre(mascota, n, r);
                    } else if (mod == 5) {
                        System.out.println("ingrese peso para remplazar: ");
                        String r = leer.next();
                        System.out.println("ingrese reemplazo : ");
                        String n = leer.next();
                        modificarnombre(mascota, n, r);
                    }
                    break;

                }
                case 3: {
                    imprimir_lista(mascota);

                }
                break;
                case 4:
                    System.out.println("Desea eliminar algún usuario? (s/n): ");
                    char el = leer.next().charAt(0);
                    while (el == 's' || el == 'S') {
                        System.out.println("Ingrese el nombre del empleado que desea eliminar: ");
                        String nam = leer.next();
                        boolean re = EliminarMascota(mascota, nam);
                        if (re == true) {
                            System.out.println("Usuario eliminado");
                            imprimir_lista(mascota);

                        }

                    }
                case 5: {
                    System.out.println("1. crear cita ");
                    System.out.println("2. eliminar cita citas");
                    System.out.println("3. listar citas");
                    int op = leer.nextInt();
                    switch (op) {
                        case 1: {
                            System.out.println("ingrese nombre");
                            String n = leer.next();
                            System.out.println("ingrese mascota");
                            String masc = leer.next();
                            System.out.println("ingrese edad");
                            int horas = leer.nextInt();
                            System.out.println("ingrese peso");
                            int precio = addcita(horas,masc,mascota);

                        }
                    }
                }

            }
        } while (opcion != 6);
    }

    public static void modificarnombre(ArrayList<mascotas> mascota, String n, String r) {
        for (int i = 0; i < mascota.size(); i++) {
            if (mascota.get(i).getNombre().equals(n)) {
                mascota.get(i).setNombre(r);
            }
        }
    }

    public static void modificarEspecie(ArrayList<mascotas> mascota, String n, String r) {
        for (int i = 0; i < mascota.size(); i++) {
            if (mascota.get(i).getNombre().equals(n)) {
                mascota.get(i).setNombre(r);
            }
        }
    }

    public static void modificarEdad(ArrayList<mascotas> mascota, String n, String r) {
        for (int i = 0; i < mascota.size(); i++) {
            if (mascota.get(i).getNombre().equals(n)) {
                mascota.get(i).setNombre(r);
            }
        }
    }

    public static void modificarPeso(ArrayList<mascotas> mascota, String n, String r) {
        for (int i = 0; i < mascota.size(); i++) {
            if (mascota.get(i).getNombre().equals(n)) {
                mascota.get(i).setNombre(r);
            }
        }
    }

    public static void modificarAltura(ArrayList<mascotas> mascota, String n, String r) {
        for (int i = 0; i < mascota.size(); i++) {
            if (mascota.get(i).getNombre().equals(n)) {
                mascota.get(i).setNombre(r);
            }
        }
    }

    public static void imprimir_lista(ArrayList<mascotas> mascota) {
        for (int i = 0; i < mascota.size(); i++) {
            System.out.println(mascota.get(i).toString());

        }
    }

    public static boolean EliminarMascota(ArrayList<mascotas> lista, String nombre) {
        boolean ver = true;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getNombre().equals(nombre)) {
                lista.remove(i);
                break;
            } else {
                ver = false;
            }
        }
        return ver;
    }

    public static int addcita(int edad, String nombre, ArrayList<mascotas> lista) {
        for (int i = 0; i < lista.size(); i++) {
            lista.get(i).getNombre()
            
        }
    }
}
