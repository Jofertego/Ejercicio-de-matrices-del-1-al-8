import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner usuario = new Scanner(System.in);
        int[][] matriz = new int[3][3];//Creacion de la matriz y declaracion de su tamaño.
        int sumam = 0, mayor = matriz[0][0], menor = matriz[0][0];//Declaracion de variables
        System.out.println("A continuacion ingresara los valores de una matriz 3x3");
        for (int f = 0; f < matriz.length; f++) {//Primer for, que mueve las filas.
            for (int c = 0; c < matriz[f].length; c++) {//Segundo for, que se mueve por las columnas
                System.out.print("Ingrese valor para las coordenadas [" + f + "][" + c + "]: ");//Se muestran las coordenadas de la matriz
                matriz[f][c] = usuario.nextInt();//Se almacena el valor dado por el usuario en la coordenada
            }
        }
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("La matriz 3x3 ingresada es:");
        for (int f = 0; f < matriz.length; f++) {//Primer for, que mueve las filas.
            for (int c = 0; c < matriz[f].length; c++) {//Segundo for, que se mueve por las columnas
                System.out.print(matriz[f][c] + " ");//Se imprime la fila actual
            }
            System.out.println(" ");//Salta de renglon para mostrar la siguiente columna
        }
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------");
        //Se hara la suma de la matriz en total
        for (int f = 0; f < matriz.length; f++) {//Primer for, que mueve las filas.
            for (int c = 0; c < matriz[f].length; c++) {//Segundo for, que se mueve por las columnas
                sumam = sumam + matriz[f][c];
            }
        }
        System.out.println("La suma de todos los valores de la matriz es: " + sumam);
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------");
        //Se hallara el mayor y el menor numero de la matriz
        for (int f = 0; f < matriz.length; f++) {//Primer for, que mueve las filas.
            for (int c = 0; c < matriz[f].length; c++) {//Segundo for, que se mueve por las columnas
                if (matriz[f][c] > mayor)
                    mayor = matriz[f][c];
                if (matriz[f][c] < menor)
                    menor = matriz[f][c];
            }
        }
        System.out.println("El numero mayor de la matriz es " + mayor + " y el menor es " + menor);
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------");
        //Se hara la suma de las filas
        for (int f = 0; f < matriz.length; f++) {//Primer for, que mueve las filas.
            int fila = 0;//Se le da el valor de 0 a la suma de la fila para que no siga acumulando
            for (int c = 0; c < matriz[f].length; c++) {//Segundo for, que se mueve por las columnas
                fila = fila + matriz[f][c];//Se suma la fila
            }
            System.out.println("La suma de todos los valores de la fila " + f + " son : " + fila);
        }
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------");
        //Se hara la suma de las columnas
        for (int c = 0; c < matriz.length; c++) {//Primer for, que mueve las filas.
            int columna = 0;//Se le da el valor de 0 a la suma de la columna para que no siga acumulando
            for (int f = 0; f < matriz[c].length; f++) {//Segundo for, que se mueve por las columnas
                columna = columna + matriz[f][c];//Se suma la columna
            }
            System.out.println("La suma de todos los valores de la columna " + c + " son : " + columna);
        }
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------");
        //Se hallara un numero de los dijistados
        System.out.print("Escriba el número que desea buscar: ");
        int num = usuario.nextInt();
        for (int f = 0; f < matriz.length; f++) {//Primer for, que mueve las filas.
            for (int c = 0; c < matriz[f].length; c++) {//Segundo for, que se mueve por las columnas
                if (matriz[f][c] == num)
                    System.out.println("el numero se encuentra en la fila " + f + " y en la columna " + c);
            }
        }
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------");
        //Se hallara la diagonal principal
        System.out.println("Diagonal principal");
        for (int i = 0; i < 3; i++) {//Se usa un solo for para poder hallar las coordenadas 0,0/1,1/2,2 que serian la diagonal principal
            System.out.println(matriz[i][i] + " ");
        }
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------");
        //Se hallara la diagonal secundaria
        System.out.println("Diagonal secundaria");
        for (int i = 0; i < 3; i++) {//Se usa un solo for para poder hallar las coordenadas 0,2/1,1/2,0 que serian la diagonal principal
            System.out.println(matriz[i][2 - i] + " ");//Como el maximo de coordenadas es 2, haremos que las columnas se resten por dos cuando se suma i, para que reste desde la ultima columna hasta la primera pero cambiandosen las filas.
        }
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("La matriz 3x3 transpuesta es:");
        for (int f = 0; f < matriz.length; f++) {//Primer for, que mueve las filas.
            for (int c = 0; c < matriz[f].length; c++) {//Segundo for, que se mueve por las columnas
                System.out.print(matriz[c][f] + " ");//Se imprime la fila actual invertida, filas que es f pasan a ser columnas y columnas que es c pasan a ser filas a la hora de imprimir
            }
            System.out.println(" ");//Salta de renglon para mostrar la siguiente columna
        }
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------");
    }
}