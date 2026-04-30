import java.io.*;
import java.util.*;

public class Persona {
    private
    int dni;
    int edad;
    String nombre;

    public
    Persona(){
        dni = 0;
        edad = 0;
        nombre = "";
    }
    
    Persona(int dni, int edad, String nombre){
        this.dni = dni;
        this.edad = edad;
        this.nombre = nombre;
    }

    void setDni(int dni){
        if(dni < 8999999 || dni > 99999999) throw new IllegalArgumentException("Dni ("+ dni +") invalido");
        this.dni = dni;
    }

    void setEdad(int edad){
        if(edad < 17 || edad > 100) throw new IllegalArgumentException("Edad (" + edad + ") invalida. Rango permitido: (17-100)");
        this.edad = edad;
    }
    
    void setNombre(String nombre){
        if(nombre == null) throw new IllegalArgumentException("Nombre no puede quedar vacio");
        this.nombre = nombre;
    }
    
    int getDni(){
        return dni;
    }

    int getEdad(){
        return edad;
    }

    String getNombre(){
        return nombre;
    }
}