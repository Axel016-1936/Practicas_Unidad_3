public class Pruebas {
    public static void main(String[] args)
    {
        double[][] calif = {
                {8.0, 10.0, 6.0},
                {9.0, 7.0, 8.0}
        };
        double suma = 0;
        for (int j = 0; j < 3; j++) {
            suma += calif[0][j];
        }
        double promedio = suma / 3;
        System.out.println(promedio);
    }
}
