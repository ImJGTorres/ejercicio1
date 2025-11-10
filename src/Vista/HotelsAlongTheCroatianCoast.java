/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;

import Modelo.Hotels;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.time.StopWatch;

/**
 *
 * @author Gabriel Torres
 */
public class HotelsAlongTheCroatianCoast {

    public static void main(String[] args) {
        Hotels h = new Hotels();
        StopWatch tiempo = new StopWatch();
        int cantHoteles = 1;
        int dinero = 1;
        int []hoteles = {1};
        System.out.println("\nINSTANCIA 1:");
        System.out.println("CANTIDAD DE HOTELES: 1 ");
        System.out.println("CANTIDAD DE DINERO: 1 ");
        System.out.println("PRECIO DE LOS HOTELES: 1 \n");


        System.out.print("RESULTADO METODO CANDIDO: ");
        tiempo.start();
        System.out.println(h.metodoCandido(cantHoteles, dinero, hoteles));
        tiempo.stop();
        long mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:"+mili+" microsegundos \n");
        

        System.out.print("RESULTADO METODO OPTIMO: ");
        tiempo.reset();
        tiempo.start();
        System.out.println(h.metodoOptimo(cantHoteles, dinero, hoteles));
        tiempo.stop();
        long mili2 = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:"+mili2+" microsegundos");

         cantHoteles = 8;
         dinero = 63;
         hoteles = new int[]{8, 32, 1, 5, 4, 9, 12, 3};
 
         System.out.println("\n");
         System.out.println("\nINSTANCIA 2:");
         System.out.println("CANTIDAD DE HOTELES: 8 ");
         System.out.println("CANTIDAD DE DINERO: 63");
         System.out.println("PRECIO DE LOS HOTELES: 8, 32, 1, 5, 4, 9, 12, 3\n");

         System.out.print("RESULTADO METODO CANDIDO: ");
         tiempo.reset();
         tiempo.start();
         System.out.println(h.metodoCandido(cantHoteles, dinero, hoteles));
         tiempo.stop();
         mili = tiempo.getTime(TimeUnit.MICROSECONDS);
         System.out.println("Tiempo del proceso:"+mili+" microsegundos \n");


         System.out.print("RESULTADO METODO OPTIMO: ");
         tiempo.reset();
         tiempo.start();
         System.out.println(h.metodoOptimo(cantHoteles, dinero, hoteles));
         tiempo.stop();
         mili = tiempo.getTime(TimeUnit.MICROSECONDS);
         System.out.println("Tiempo del proceso:"+mili+" microsegundos");

        cantHoteles = 1000;
        dinero = 242000;
        hoteles = new int[1000];

        for (int i = 0; i < hoteles.length; i++) {
            hoteles[i] = (int)(Math.random() * 5000) + 5000;
        }

        System.out.println("\n");
        System.out.println("\nINSTANCIA 3:");
        System.out.println("CANTIDAD DE HOTELES: 1.000 ");
        System.out.println("CANTIDAD DE DINERO: $242.000");
        System.out.println("PRECIO DE LOS HOTELES: ....\n");

        System.out.print("RESULTADO METODO CANDIDO: ");
        tiempo.reset();
        tiempo.start();
        System.out.println(h.metodoCandido(cantHoteles, dinero, hoteles));
        tiempo.stop();
        mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:"+mili+" microsegundos \n");


        System.out.print("RESULTADO METODO OPTIMO: ");
        tiempo.reset();
        tiempo.start();
        System.out.println(h.metodoOptimo(cantHoteles, dinero, hoteles));
        tiempo.stop();
        mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:"+mili+" microsegundos");

    }
}
