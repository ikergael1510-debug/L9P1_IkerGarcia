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
static Scanner leer = new Scanner (System.in);
    static ArrayList<mascotas> mascota = new ArrayList<mascotas>();
    static ArrayList<citas>cita=new ArrayList<citas>();
    
    public static void main(String[] args) {
        // TODO code application logic here
         int opcion;
do {
    opcion = Integer.parseInt(JOptionPane.showInputDialog(
        "--- MENÚ ---\n" +
        "1. crear mascota\n" +
        "2. imprimir lista\n" +
        "3. Buscar empleado\n" +
        "4. modificar\n" +
        "5.eliminar\n"+
        "6.add capacitacion\n"+
        "7.imprimir capacitaciones"+
        "Elija una opción:"));
       
        
        switch (opcion) {
        case 1:{
            System.out.println("ingrese nombre");
            String n= leer.next();
            System.out.println("ingrese especie");
            String esp= leer.next();
            System.out.println("ingrese edad");
            int edad = leer.nextInt();
            System.out.println("ingrese peso");
            int peso= leer.nextInt();
            System.out.println("ingrese altura");
            int a = leer.nextInt();
            mascotas temp = new mascotas(n,esp,edad,peso,a);
            mascota.add(temp);
            break;
        }
        case 2: {System.out.println("ingres que deseas modificar :");
            System.out.println("nombre");
            System.out.println("especie");
            System.out.println("edad");
            System.out.println("peso");
            System.out.println("altura");
            String mod = leer.next();
            if(mod =="nombre"){
                System.out.println("ingrese nombre para remplazar: ");
                String r=leer.next();
                System.out.println("ingrese reemplazo : ");
                String n= leer.next();
                modificarnombre(mascota,n,r);
            }
            else if(mod == "especie"){
                System.out.println("ingrese nombre para remplazar: ");
                String r=leer.next();
                System.out.println("ingrese reemplazo : ");
                String n= leer.next();
                modificarEspecie(mascota,n,r);
            }
            else if(mod == "edad"){
                System.out.println("ingrese edad para remplazar: ");
                String r=leer.next();
                System.out.println("ingrese reemplazo : ");
                String n= leer.next();
                modificarnombre(mascota,n,r);   
            }
            else if (mod == "peso"){
                System.out.println("ingrese peso para remplazar: ");
                String r=leer.next();
                System.out.println("ingrese reemplazo : ");
                String n= leer.next();
                modificarnombre(mascota,n,r);
            }
            else if (mod == "altura"){
                System.out.println("ingrese peso para remplazar: ");
                String r=leer.next();
                System.out.println("ingrese reemplazo : ");
                String n= leer.next();
                modificarnombre(mascota,n,r);
            }
            break;
            
        
    }
        case 3:{ imprimir_lista(mascota);
            
            
        }
        
        
}
}while (opcion != 7);
}
    
    
public static void modificarnombre(ArrayList<mascotas> mascota, String n, String r){
    for (int i = 0; i < mascota.size(); i++) {
        if (mascota.get(i).getNombre().equals(n) ){
            mascota.get(i).setNombre(r);
        }
    }
}
public static void modificarEspecie(ArrayList<mascotas> mascota, String n, String r){
    for (int i = 0; i < mascota.size(); i++) {
        if (mascota.get(i).getNombre().equals(n) ){
            mascota.get(i).setNombre(r);
        }
    }
}
public static void modificarEdad(ArrayList<mascotas> mascota, String n, String r){
    for (int i = 0; i < mascota.size(); i++) {
        if (mascota.get(i).getNombre().equals(n) ){
            mascota.get(i).setNombre(r);
        }
    }
}
public static void modificarPeso(ArrayList<mascotas> mascota,String n , String r){
    for (int i = 0; i < mascota.size(); i++) {
        if (mascota.get(i).getNombre().equals(n) ){
            mascota.get(i).setNombre(r);
        }
    }
}
public static void modificarAltura(ArrayList<mascotas> mascota, String n, String r){
    for (int i = 0; i < mascota.size(); i++) {
        if (mascota.get(i).getNombre().equals(n) ){
            mascota.get(i).setNombre(r);
            }
        }
    }
public static void imprimir_lista(ArrayList<mascotas> mascota){
    for (int i = 0; i < mascota.size(); i++) {
        mascota.get(i).toString();
        
    }
}
}


