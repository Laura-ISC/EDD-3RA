/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_1_ordenamientos;

/**
 *
 * @author laura
 */
public class EVA3_1_ORDENAMIENTOS {

   /**
    * @param args the command line arguments
    */
   public static void main(String[] args) {
      // TODO code application logic here
      int[] original, selection, bubble;
      long ini, fin, tiempo;
      original = new int[10];
      //llenamos el arreglo
      llenar(original);
      System.out.println("++++++++++++++++++++ ARREGLO ORIGINAL ++++++++++++++++++++");
      imprimir(original);
      //SELECTION SORT
      System.out.println("++++++++++++++++++++ SELECTION SORT ++++++++++++++++++++");
      selection = copiar(original);
      ini = System.nanoTime();
      selectionSort(selection);
      fin = System.nanoTime();
      tiempo = fin - ini;
      imprimir(selection);
      System.out.println("Selection Sort = " + tiempo);
      //BUBBLE SORT
         System.out.println("++++++++++++++++++++ BUBBLE SORT ++++++++++++++++++++");
      bubble = copiar(original);
      ini = System.nanoTime();
      selectionSort(bubble);
      fin = System.nanoTime();
      tiempo = fin - ini;
      imprimir(bubble);
      System.out.println("Bubble Sort = " + tiempo);
      
   }
   
   
   public static void llenar(int[] arreglo){
      for (int i = 0; i < arreglo.length; i++) {
         arreglo[i] = (int)(Math.random() * 100);
      }
   }   
      
      public static void imprimir(int[] arreglo){
      for (int i = 0; i < arreglo.length; i++) {
         System.out.print("[" + arreglo[i] + "]");
      }
         System.out.println("");
   }
   
   public static int[] copiar(int[] arreglo){
      int resu[] = new int[arreglo.length];
      for (int i = 0; i < arreglo.length; i++) {
         resu[i] = arreglo[i];
         
      }
      return resu;
   }
   
   //METODOS DE ORDENAMIENTO
   //SELECTION SOORT
   //O(N2)
   //O(N2) COMPARA MÁS
   //O(N) INTERCAMBIA MENOS
   public static void selectionSort(int[] arreglo){
      for (int i = 0; i < arreglo.length; i++) {//controla las pasadas
         int min  = i; //cuando empiezo, el más pequeño es el primer elemento 
         for (int j = i + 1; j < arreglo.length; j++) {//busca el dato más pequeño
            if(arreglo[min] > arreglo[j]) //NUEVO MÍNIMO
               min = j;
      }
         //INTERCAMBIO SWAP
            int temp = arreglo [min];
            arreglo[min] = arreglo[i];
            arreglo[i] = temp;
      }
   }
   public static void insertionSort(int[] arreglo){
      for (int i = 1; i < arreglo.length; i++) {
        int temp = arreglo[i];
        int j = i - 1;

        while (j >= 0 && arreglo[j] > temp) {
            arreglo[j + 1] = arreglo[j];
            j--;
        }

        arreglo[j + 1] = temp;
    }   
   }
   
   //EL PEOR DE TODOS
   //O(N2)
   /* TIENE LOS PEORES ATRIBUTOS DE LOS ALGORTIMOS ANTERIORES;
   COMPARA MUCHO, INTERCAMBIA MUCHO 
   TENTADOR: ES EL MÁS SENCILLO
   */
   public static void bubbleSort(int[] arreglo){
      for (int i = 0; i < arreglo.length; i++) {
         for (int j = 0; j < arreglo.length - 1; j++) {
            if(arreglo [j] > arreglo [j + i]){//O(N2) COMPARACIONES
               int temp = arreglo[j];         //O(N2) INTERCAMBIO 
               arreglo[j] = arreglo[j + i];
               arreglo[j + i] = temp;
            }
         }
      }
   }
   
   public static void quickSort(int[] arreglo){
     quickSortRecu(arreglo, 0, arreglo.length - 1);
     
   }
   
  private static void quickSortRecu(int[] arreglo,  int ini, int fin){
     //CONDICION PARA EVITAR RECURSIVIDAD
     //SELECCIONAR EL PIVOTE --> CUALQUIERA, NOSOTROS EL 1ER ELEMENTO
     /*UN CICLO QYE SE REPITE MIENTRAS LOS INDICES NO SE CRUCEN
     UN CICLO QUE BUSQUE LOS MAS GRANDES QUE EL PIVOTE
     UN CICLO QUE BUSQUE LOS MAS  PEQUEÑOS
     /SI NO SE HAN CRUZADO, PERO SE DETUVIERON --> INTERCAMBIAR
     SU SE CRUZAN: INTERCAMBIAR SMALL CON PIVOTE --> SMALL ES NUEVO PIVOTE
     TERMINAR CICLO PRINCIPAL
     LLAMADAS (2 IZQ Y DER DE PIVOTE) RECURSIVAS
     */
      if (ini >= fin){
         return;
      }
      //seleccionar pivote, nosotros el primer elemento
    int pivote = arreglo[ini];
    int izq = ini + 1;
    int der = fin;
    //un ciclo que se repite mientras los indices no se crucen
    while (izq <= der) {
        //un ciclo que busque los mas grandes que el pivote
        while (izq <= der && arreglo[izq] <= pivote) {
            izq++;
        }
        //busca los mas pequenos
        while (izq <= der && arreglo[der] > pivote) {
            der--;
        }
        //si no se han cruzado, pero se detuvieron
        if (izq < der) {
            //INTERCAMBIAR
            int temp = arreglo[izq];
            arreglo[izq] = arreglo[der];
            arreglo[der] = temp;
        }
    }

    //SI SE CRUZAN
    //intercambiar
    int temp = arreglo[ini];
    arreglo[ini] = arreglo[der];
    arreglo[der] = temp;
    //llamadas recursivas a cada lado del pivote
    quickSortRecu(arreglo, ini, der - 1);
    quickSortRecu(arreglo, der + 1, fin);
}
  //mergesort
  public static void mergeSort(int[] arreglo){
    mergeSortRec(arreglo, 0, arreglo.length - 1);
}
private static void mergeSortRec(int[] arreglo, int ini, int fin){
    //condicion para evitar recursividad
    if (ini >= fin) {
        return;
    }
    //dividir el arreglo en dos partes
    int mitad = (ini + fin) / 2;
    //llamadas recursivas para dividir
    mergeSortRec(arreglo, ini, mitad);
    mergeSortRec(arreglo, mitad + 1, fin);
    //unir las dos partes ordenadas
    merge(arreglo, ini, mitad, fin);
}

private static void merge(int[] arreglo, int ini, int mitad, int fin){
    int n1 = mitad - ini + 1;
    int n2 = fin - mitad;

    int[] izquierda = new int[n1];
    int[] derecha = new int[n2];

    //copiar elementos en los arreglos temporales
    for (int i = 0; i < n1; i++) {
        izquierda[i] = arreglo[ini + i];
    }
    for (int j = 0; j < n2; j++) {
        derecha[j] = arreglo[mitad + 1 + j];
    }
    //recorrer los arreglos
    int i = 0;
    int j = 0;
    int k = ini;
    //comparar y unir los elementos
    while (i < n1 && j < n2) {
        if (izquierda[i] <= derecha[j]) {
            arreglo[k] = izquierda[i];
            i++;
        } else {
            arreglo[k] = derecha[j];
            j++;
        }
        k++;
    }
    //copiar elementos restantes de izquierda
    while (i < n1) {
        arreglo[k] = izquierda[i];
        i++;
        k++;
    }
    //copiar elementos restantes de derecha
    while (j < n2) {
        arreglo[k] = derecha[j];
        j++;
        k++;
    }
}
  }

