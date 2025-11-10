/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Gabriel Torres
 */
public class Hotels {

    public Hotels() {
    }

    public int metodoCandido(int cantHoteles, int dinero, int []hoteles) {
        int suma, max = 0;
        
        for(int i = 0; i<cantHoteles; i++) {
            suma = hoteles[i];
            
            for(int j = i; j<cantHoteles; j++) {
                if (j!=i) {
                    suma += hoteles[j];
                }
                if(suma<=dinero && suma > max) {
                    max = suma;
                }
            }
        }
        return max;
    }
    

    public int metodoOptimo(int cantHoteles, int dinero, int []hoteles) {
        int izq = 0, der = 0, suma = 0, max = 0;
        
        while (der < cantHoteles) {
            if (suma + hoteles[der] <= dinero) {
                suma += hoteles[der];
                if(suma > max) {
                    max = suma;
                }
                der++;
            } else {
                suma -= hoteles[izq];
                izq++;
            }
        }
        
        return max;
    }
}
