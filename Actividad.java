import java.io.*;
import java.util.*;

public class Actividad {
    private
    String actividad;
    Fecha fecha;
    
    public
    Actividad(){
        actividad = "";
        fecha = new Fecha();
    }
    Actividad(int dia, int mes, String actividad){
        this.actividad = actividad;
        this.fecha = new Fecha(dia, mes);
    }

    void setFecha(int dia, int mes){
        fecha.setDia(dia);
        fecha.setMes(mes);
    }
    void setActividad(String actividad){
        this.actividad = actividad;
    }

    String getActividad(){
        return actividad;
    }

    Fecha getFecha(){
        return fecha;
    }
    
}
