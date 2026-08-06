/*
Documentación Interna
Nombre: Andrés Morataya
Correo: mor26497@uvg.edu.gt
Programa: Archivo que contiene la clase de avion
Procesos pendientes:---
Recursos: Compilador de java
Lenguaje: Java
 */

public class Avion {
    private String modelo;
    private int capacidad;
    private Piloto piloto;

    public Avion(){
    }

    public Avion(String modelo){
        this.modelo=modelo;
        this.capacidad=0;
        this.piloto=null;
    }
    public Avion(String modelo, int capacidad){
        this.modelo=modelo;
        this.capacidad=capacidad;
        this.piloto=null;
    }

    public Avion(String modelo, int capacidad, Piloto piloto){
        this.modelo=modelo;
        this.capacidad=capacidad;
        this.piloto=piloto;
    }

    public String getmodelo(){
        return modelo;
    }

    public int getcapacidad(){
        return capacidad;
    }

    public Piloto getpiloto(){
        return piloto;
    }

    public void setmodelo(String newmodelo){
        modelo=newmodelo;
    }

    public void setcapacidad(int newcapacidad){
        capacidad=newcapacidad;
    }

    public void setcapacidad(int newcapacidad,boolean sumar){
        if (sumar){
            capacidad+=newcapacidad;
        }
    }

    @Override
    public String toString(){
        return "Modelo:"+modelo+" Capacidad:"+capacidad+" Datos Piloto: ("+piloto+")";
    }

    @Override
    public boolean equals(Object obj){
        if (this==obj){
            return true;
        }
        if (!(obj instanceof Avion)){
            return false;
        }
        Avion newobj= (Avion) obj;
        if (this.modelo.equals(newobj.modelo) && this.capacidad == newobj.capacidad){
            return true;
        }
        return false;
    }





}
