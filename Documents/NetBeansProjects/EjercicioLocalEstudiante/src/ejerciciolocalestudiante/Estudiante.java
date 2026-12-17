/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciolocalestudiante;

import java.util.Scanner;

/**
 *
 * @author Nicolas
 */
public class Estudiante {
    private final int MAYOR_EDAD = 18;
    private String nombre;
    private String apellidos;
    private String ciclo;
    private int edad;
    
    public Estudiante(){
        nombre = "Nicolás";
        apellidos = "Merchán Kaburugamuwa";
        ciclo = "DAM";
        edad = 19;
    }
    
    public boolean EsMayorDeEdad(){
        return this.edad >= this.MAYOR_EDAD;
    }
    
    //--MÉTODOS GETTERS--
    public String getNombre(){
        return nombre;
    }
    
    public String getApellidos(){
        return apellidos;
    }
    
    public String getCiclo(){
        return ciclo;
    }
    
    public int getEdad(){
        return edad;
    }
    
    //--MÉTODOS SETTERS--
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public void setApellidos(String apellidos){
        this.apellidos = apellidos;
    }
    
    public void setCiclo(String ciclo){
        this.ciclo = ciclo;
    }
    
    public void setEdad(int edad){
        this.edad = edad;
    }
}
