/*
Documentación Interna
Nombre: Andrés Morataya
Correo: mor26497@uvg.edu.gt
Programa: Archivo que contiene la clase de piloto
Procesos pendientes:---
Recursos: Compilador de java
Lenguaje: Java
 */

public class Piloto {
    private String nombre;
    private String licencia;
    private double horasvuelo;

    public Piloto(){
    }

    public Piloto(String nombre, String licencia, double horasvuelo){
        this.nombre=nombre;
        this.licencia=licencia;
        this.horasvuelo=horasvuelo;
    }

    public Piloto(String nombre, String licencia){
        this.nombre=nombre;
        this.licencia=licencia;
    }

    public String getnombre(){
        return nombre;
    }
    public String getlicencia(){
        return licencia;
    }
    public double gethorasvuelo(){
        return horasvuelo;
    }

    public void setnombre(String newnombre){
        nombre=newnombre;
    }

    public void setlicencia(String newlicencia){
        licencia=newlicencia;
    }
    public void sethorasvuelo(double newhoras){
        horasvuelo=newhoras;
    }
    public void sethorasvuelo(double newhoras,boolean sumar){
        if (sumar){
            horasvuelo+=newhoras;
        }
        else{
            horasvuelo=newhoras;
        }
    }
    public void sethorasvuelo(double newhoras,double porcentaje){
        horasvuelo=newhoras*(porcentaje/100);

    }

    public void sethorasvuelo(double newhoras,double porcentaje,boolean sumar){
        if (sumar){
            horasvuelo+=(newhoras*(porcentaje/100));
        }
        else{
            horasvuelo=newhoras*(porcentaje/100);
        }

    }

    @Override
    public String toString(){
        return "Nombre:"+nombre+" Licencia:"+licencia+" Horas:"+horasvuelo;
    }

    @Override
    public boolean equals(Object obj){
        if (this==obj){
            return true;
        }
        if (!(obj instanceof Piloto)){
            return false;
        }
        Piloto newobj= (Piloto) obj;
        if (this.nombre.equals(newobj.nombre) && this.licencia.equals(newobj.licencia)){
            return true;
        }
        return false;
    }

}
