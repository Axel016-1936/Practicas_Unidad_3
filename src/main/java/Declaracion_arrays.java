import java.util.Scanner;
public class Declaracion_arrays
{
    static Scanner sc=new Scanner(System.in);
    static int filas;
    static int columnas;
    public static void main(String[] args)
    {
        System.out.println("Escirba el número de estudiantes");
        filas= sc.nextInt();
        System.out.println("Escirba el número de materias");
        columnas=sc.nextInt();

        int[][] matriz=new int [filas][columnas];

        for(int i=0;i<filas;i++)
        {
            for(int j=0;j<columnas;j++) {
                System.out.println("Ingrese el calificació de la materia" + "[" + (j + 1) + "]" + "del estudiante" + "[" + (i + 1) + "]");
                matriz[i][j] = sc.nextInt();
            }
        }
        System.out.println("Impresion de datos");
        for (int i=0;i<filas;i++)
        {
            System.out.println("Calificaciones del estudiante " + "[" + (i+1) + "]");
            for (int j=0;j<columnas;j++)
            {
                System.out.print(matriz[i][j]);
            }
            System.out.println();
        }
    }
}
