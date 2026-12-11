/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l9p1_ikergarcia;

/**
 *
 * @author CLT
 */
public class mascotas {

    private String n;
    private String esp;
    private int edad;
    private int peso;
    private int a;

    public mascotas() {

    }

    public mascotas(String n, String esp, int edad, int peso, int a) {
        this.n = n;
        this.esp = esp;
        this.edad = edad;
        this.peso = peso;
        this.a = a;
    }

    public String getNombre() {
        return n;
    }

    public void setNombre(String nombre) {
        this.n = nombre;
    }

    public String getEsp() {
        return esp;
    }

    public void setEsp(String esp) {
        this.esp = esp;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(char sexo) {
        this.peso = sexo;
    }
    public int getAltura(){
        return a;
    }

   
    public String toString() {
        return this.n+ "\n" + this.esp + "\n " + this.edad + "\n " + this.peso+"\n"+this.a;
    }
}
