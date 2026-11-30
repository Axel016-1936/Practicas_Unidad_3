import java.util.Arrays;

public class Tienda {
    static String[] productos = {"Leche", "Pan", "Huevo", "Cereal", "Café"};
    static double[] precios = {25.50, 18.00, 45.00, 52.00, 38.50};
    static int totalProductos = 5;

    public static void main(String[] args) {
        System.out.println("--- LISTA ORIGINAL DE PRODUCTOS ---");
        imprimirLista();
        System.out.println("--- LISTA ORDENADA DE PRODUCTOS ---");
        ordenarPorBurbujaDescendente();
    }

    public static void imprimirLista() {
        for (int i = 0; i < totalProductos ; i++){
            System.out.println((i + 1) + ". " + productos[i] + " - $" + precios[i]);
        }
    }

    public static void ordenarPorBurbujaDescendente()
    {
      int auxC;
      String aucP;
      double n=precios.length;
      for (double i=0;i<n-1;i++)
      {
        for (int j = 0; j<n-1-i; j++)
        {
            if (precios[j]<precios[j+1])
            {
                auxC = (int) precios[j];
                precios[j] = precios[j + 1];
                precios[j + 1] = auxC;

                aucP = productos[j];
                productos[j] = productos[j + 1];
                productos[j + 1] = aucP;
            }
        }
      }

      for (int i = 0; i < totalProductos ; i++)
      {
          System.out.println((i + 1) + ". " + productos[i] + " - $" + precios[i]);
      }
    }
}
