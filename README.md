# Ejercicio 1 – Hotels Along the Croatian Coast (SPOJ HOTELS)

Este repositorio contiene dos soluciones al problema [HOTELS - Hotels Along the Croatian Coast](https://www.spoj.com/problems/HOTELS/) de la plataforma SPOJ. 

## 🧠 Enunciado Resumido

Dado un arreglo que representa el precio de hospedaje de una serie de hoteles alineados a lo largo de la costa y una cantidad de dinero disponible, se debe encontrar el valor máximo que se puede gastar hospedándose en hoteles consecutivos sin exceder el dinero disponible.

**Entrada:**
- Un número `n` (número de hoteles)
- Un número `m` (máximo número de dinero a gastar)
- Una secuencia de `n` enteros positivos (precio de los hoteles)

**Salida:**
- Un solo número: la suma máxima posible de hoteles consecutivos sin exceder `m`.



## 🚀 Soluciones Implementadas

### ✅ Solución Cándida

- **Enfoque:** Doble bucle anidado recorriendo todas las posibles subcadenas.
- **Complejidad:** `O(n^2)`
- **Ventaja:** Fácil de entender y verificar.
- **Desventaja:** Ineficiente para valores grandes de `n`.

### ⚡ Solución Óptima

- **Enfoque:** Técnica de ventana deslizante (`sliding window`).
- **Complejidad:** `O(n)`
- **Ventaja:** Eficiente incluso con grandes volúmenes de datos.
- **Desventaja:** Requiere un poco más de lógica para entenderla inicialmente.


## 🧪 Ejemplo de Entrada
5 12  
2 1 3 4 5

## ➡️Salida esperada
12

## ⚙️ Tecnologías utilizadas

- *Apache NetBeans IDE*: 23  ![NetBeans](https://img.shields.io/badge/Apache_NetBeans-23-orange.svg)
- *Java Development Kit (JDK)*: 21  ![Java](https://img.shields.io/badge/Java-21-blue.svg)
- *Lenguaje*: Java