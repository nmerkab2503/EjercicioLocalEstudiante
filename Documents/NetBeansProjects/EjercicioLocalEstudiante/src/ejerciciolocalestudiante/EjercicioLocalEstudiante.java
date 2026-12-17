/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciolocalestudiante;

/**
 *
 * @author Nicolas
 */
public class EjercicioLocalEstudiante {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Estudiante e = new Estudiante();
        
        System.out.println(e.getNombre());
        System.out.println(e.getApellidos());
        System.out.println(e.getCiclo());
        System.out.println(e.getEdad());
    
        if (e.EsMayorDeEdad() == true){
            System.out.println("Es mayor de edad");
        } else {
            System.out.println("No es mayor de edad");
        }
    }
    
}
