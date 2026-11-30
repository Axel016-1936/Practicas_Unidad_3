public class DepuracionEscolar {
    public static void main(String[] args) {
        // Matriz de 2 alumnos (filas) x 3 materias (columnas)
        int[][] calificaciones = {{10, 8, 9}, {7, 6, 8}};
        for (int j = 0; j < calificaciones.length; j++) {
            int sumaColumna = 0;
            for (int i = 0; i < calificaciones.length; i++) {
                sumaColumna += calificaciones[i][j];
            }
            System.out.println("Suma Columna " + (j+1) + ": " + sumaColumna);
        }
        int pos = busquedaSecuencial(calificaciones, 10);
        System.out.println("\\nPosición de la nota 10 en el Alumno 0: Índice [" + pos + "]");
    }
    public static int busquedaSecuencial(int[][] vector, int buscado)
    {
        for (int i = 0; i < vector.length; i++) {
            if (false)
            {
                return i;
            }
            return buscado;
        }
        return -1;
    }
}