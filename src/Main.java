/*
Documentación Interna
Nombre: Andrés Morataya
Correo: mor26497@uvg.edu.gt
Programa: Archivo main de aerovalle
Procesos pendientes:---
Recursos: Compilador de java
Lenguaje: Java
 */

public class Main {
    public static void main(String[] args){
        Piloto piloto1= new Piloto("Luis Suárez","1Q23A6");
        Piloto piloto2 = new Piloto("Andres Morataya","F54KLG8",200.0);
        piloto1.sethorasvuelo(235.5);
        piloto2.sethorasvuelo(100,true);
        piloto1.sethorasvuelo(40.0,50,true);

        Avion avion1 = new Avion("A380",350,piloto1);
        Avion avion2 = new Avion("F560",150);
        Avion avion3 = new Avion("A380",350,piloto2);

        avion1.setcapacidad(400);
        avion3.setcapacidad(50, true);

        System.out.println(piloto1);
        System.out.println(piloto2);
        System.out.println(avion1);
        System.out.println(avion2);
        System.out.println(avion3);
        System.out.println(avion1.equals(avion3));
        System.out.println(avion1.equals(avion2));
        


    }
}
