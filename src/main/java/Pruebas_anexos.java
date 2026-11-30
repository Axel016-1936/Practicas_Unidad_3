package org.Angelo;
import java.util.Scanner;
public class Main {
    static Scanner texto=new Scanner(System.in);
    static int cantidadnumeros;
    static int opcion;
    static int[] arr=new int[cantidadnumeros];
    static boolean comprobar;
    public static void main(String[] args)
    {
        do
        {
            System.out.println("===========Ordenamiento de datos===========");
            System.out.println("Ingrese la opción a realizar: ");
            System.out.println("1.-Registrar números");
            System.out.println("2.-Consultar orden");
            System.out.println("3.-Finalizar sistema");
            opcion= texto.nextInt();
            switch (opcion) {
                case 1:
                {
                    System.out.println("=====Modulo de registro de número=====");
                    System.out.println("¿Cúantos números deseas ingresar?");
                    String entrada= texto.next();
                    comprobar=false;
                    do
                    {
                        if (entrada.matches("\\d+"))
                        {
                            cantidadnumeros=Integer.parseInt(entrada);
                            if (cantidadnumeros > 0) {
                                comprobar = true;
                            } else {
                                System.out.println("Erro.Ingrese un número mayor a 0");
                                entrada = texto.next();
                            }
                        }
                        else
                        {
                            System.out.println("Error. No se permiten decimales ni letras. Ingrese un entero mayor a 0:");
                            entrada = texto.next();
                        }
                    }while (!comprobar);
                    comprobar=false;
                    arr=new int[cantidadnumeros];
                    for (int i=0; i< arr.length;i++)
                    {
                        System.out.println("Ingrese el número " + (i+1) + " : ");
                        arr[i]= texto.nextInt();
                    }
                    System.out.println("Números registrados: ");
                    imprimirArreglo();
                }
                break;
                case 2:
                {
                    System.out.println("=====Ordenamiento de datos=====");

                    System.out.println("Número resgistrados: ");

                    imprimirArreglo();

                    System.out.println("Números ordenados de mayor a menor: ");

                    ordenarburbuja();
                    imprimirarreglo2();
                }
                break;
                case 3:
                {
                    System.out.println("Fin del sistema, que tenga buen día");
                }
                break;
                default:
                {
                    System.out.println("Opción no valida, ingrese un número del 1 al 3");
                }
                break;

            }
        }
        while (opcion!=3);

    }

    private static void imprimirArreglo()
    {
       for(int x=0;x<arr.length;x++)
       {
           System.out.print(arr[x] + " ");
       }
        System.out.println();

    }

    private static void ordenarburbuja()
    {
        int aux=0;
        for (int x=0;x< arr.length;x++)
        {
            for (int y=x+1;y< arr.length;y++)
            {
                if(arr[x]>arr[y])
                {
                    aux = arr[x];
                    arr[x] = arr[y];
                    arr[y] = aux;
                }
            }

        }
    }
    private static void imprimirarreglo2()
    {
        for (int x=0;x< arr.length;x++)
        {
            System.out.print(arr[x] + " ");
        }
        System.out.println();
    }

}
