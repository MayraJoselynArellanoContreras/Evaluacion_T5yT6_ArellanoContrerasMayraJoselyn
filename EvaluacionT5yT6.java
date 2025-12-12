
import java.util.Arrays;
import java.util.Random;

public class EvaluacionT5yT6 {
    
    static int comparaciones = 0;
    static int intercambios = 0;
    static int recorridos = 0;
    
    static int particion(int arr[], int baja, int alta) {
        int pivote = arr[alta];
        int i = (baja - 1);
        
        for(int j = baja; j < alta; j++) {
            recorridos++;
            comparaciones++;
            if(arr[j] <= pivote) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                intercambios++;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[alta];
        arr[alta] = temp;
        intercambios++;
        
        return i + 1;
    }
    
    static void quicksort(int arr[], int baja, int alta) {
        if(baja < alta) {
            int pi = particion(arr, baja, alta);
            quicksort(arr, baja, pi - 1);
            quicksort(arr, pi + 1, alta);
        }
    }
    
    static class ShellSort {
        private int[] arreglo;
        
        public ShellSort(int[] arreglo) {
            this.arreglo = arreglo;
        }
        
        public void ordenar() {
            int n = arreglo.length;
            
            for(int gap = n/2; gap > 0; gap = gap/2) {
                for(int i = gap; i < n; i++) {
                    recorridos++;
                    int valorActual = arreglo[i];
                    int j = i;
                    
                    while(j >= gap && arreglo[j-gap] > valorActual) {
                        comparaciones++;
                        arreglo[j] = arreglo[j-gap];
                        intercambios++;
                        j -= gap;
                    }
                    if(j >= gap) comparaciones++;
                    
                    arreglo[j] = valorActual;
                }
            }
        }
    }
    
    private static void Counting(int[] arreglo, int exp) {
        int n = arreglo.length;
        int[] temporal = new int[n];
        int[] buck = new int[10];
        
        for(int i = 0; i < n; i++) {
            recorridos++;
            int digito = (arreglo[i]/exp) % 10;
            buck[digito]++;
        }
        
        for(int i = 1; i < 10; i++) {
            buck[i] += buck[i-1];
        }
        
        for(int i = n-1; i >= 0; i--) {
            recorridos++;
            int digito = (arreglo[i]/exp) % 10;
            temporal[buck[digito]-1] = arreglo[i];
            buck[digito]--;
            intercambios++;
        }
        
        System.arraycopy(temporal, 0, arreglo, 0, n);
    }
    
    private static int getMaximo(int[] arreglo) {
        int max = arreglo[0];
        for(int v : arreglo) {
            recorridos++;
            comparaciones++;
            if(v > max) {
                max = v;
            }
        }
        return max;
    }
    
    public static void RADIX(int[] arreglo) {
        if(arreglo == null || arreglo.length <= 1) {
            return;
        }
        int maximo = getMaximo(arreglo);
        
        for(int exp = 1; maximo/exp > 0; exp *= 10) {
            Counting(arreglo, exp);
        }
    }
    
    public static void mergeSort(int[] arreglo, int izquierda, int derecha) {
        if (izquierda < derecha) {
            int medio = (izquierda + derecha) / 2;
            mergeSort(arreglo, izquierda, medio);
            mergeSort(arreglo, medio + 1, derecha);
            merge(arreglo, izquierda, medio, derecha);
        }
    }
    
    public static void merge(int[] arreglo, int izquierda, int medio, int derecha) {
        int n1 = medio - izquierda + 1;
        int n2 = derecha - medio;
        
        int[] izquierdaArr = new int[n1];
        int[] derechaArr = new int[n2];
        
        for (int i = 0; i < n1; i++) {
            recorridos++;
            izquierdaArr[i] = arreglo[izquierda + i];
        }
        
        for (int j = 0; j < n2; j++) {
            recorridos++;
            derechaArr[j] = arreglo[medio + 1 + j];
        }
        
        int i = 0, j = 0;
        int k = izquierda;
        
        while (i < n1 && j < n2) {
            recorridos++;
            comparaciones++;
            if (izquierdaArr[i] <= derechaArr[j]) {
                arreglo[k] = izquierdaArr[i];
                i++;
            } else {
                arreglo[k] = derechaArr[j];
                j++;
            }
            intercambios++;
            k++;
        }
        
        while (i < n1) {
            recorridos++;
            arreglo[k] = izquierdaArr[i];
            intercambios++;
            i++;
            k++;
        }
        
        while (j < n2) {
            recorridos++;
            arreglo[k] = derechaArr[j];
            intercambios++;
            j++;
            k++;
        }
    }
    
    static class MezclaDirecta {
        public void mezclaDirecta(int[] arreglo) {
            int n = arreglo.length;
            
            for (int tamaño = 1; tamaño < n; tamaño = tamaño * 2) {
                for (int inicio = 0; inicio < n; inicio += 2 * tamaño) {
                    int medio = Math.min(inicio + tamaño - 1, n - 1);
                    int fin = Math.min(inicio + 2 * tamaño - 1, n - 1);
                    combinar(arreglo, inicio, medio, fin);
                }
            }
        }
        
        private void combinar(int[] arreglo, int inicio, int medio, int fin) {
            int[] temporal = new int[fin - inicio + 1];
            int i = inicio;
            int j = medio + 1;
            int k = 0;
            
            while (i <= medio && j <= fin) {
                recorridos++;
                comparaciones++;
                if (arreglo[i] <= arreglo[j]) {
                    temporal[k] = arreglo[i];
                    i++;
                } else {
                    temporal[k] = arreglo[j];
                    j++;
                }
                intercambios++;
                k++;
            }
            
            while (i <= medio) {
                recorridos++;
                temporal[k] = arreglo[i];
                intercambios++;
                i++;
                k++;
            }
            
            while (j <= fin) {
                recorridos++;
                temporal[k] = arreglo[j];
                intercambios++;
                j++;
                k++;
            }
            
            for (int x = 0; x < temporal.length; x++) {
                arreglo[inicio + x] = temporal[x];
            }
        }
    }
    
    
    static void resetEstadisticas() {
        comparaciones = 0;
        intercambios = 0;
        recorridos = 0;
    }
    
    static void imprimirEstadisticas(String algoritmo, long tiempo) {
        System.out.println("\n--- Estadísticas de " + algoritmo + " ---");
        System.out.println("Tiempo de ejecución: " + tiempo + " nanosegundos (" + tiempo/1000000.0 + " ms)");
        System.out.println("Recorridos: " + recorridos);
        System.out.println("Comparaciones: " + comparaciones);
        System.out.println("Intercambios: " + intercambios);
    }
    
    public static void main(String[] args) {
        
        int[] original = new int[1000];
        Random rand = new Random();
        for(int i = 0; i < original.length; i++) {
            original[i] = rand.nextInt(10000);
        }
        
        System.out.println("=".repeat(60));
        System.out.println("COMPARACIÓN DE ALGORITMOS DE ORDENAMIENTO");
        System.out.println("=".repeat(60));
        System.out.println("\nArreglo de " + original.length + " elementos generado aleatoriamente\n");
        
        int[] arr1 = Arrays.copyOf(original, original.length);
        resetEstadisticas();
        long inicio = System.nanoTime();
        quicksort(arr1, 0, arr1.length - 1);
        long fin = System.nanoTime();
        System.out.println("1. QUICKSORT");
        imprimirEstadisticas("QuickSort", fin - inicio);
        
        int[] arr2 = Arrays.copyOf(original, original.length);
        resetEstadisticas();
        ShellSort shell = new ShellSort(arr2);
        inicio = System.nanoTime();
        shell.ordenar();
        fin = System.nanoTime();
        System.out.println("\n2. SHELLSORT");
        imprimirEstadisticas("ShellSort", fin - inicio);
        
        int[] arr3 = Arrays.copyOf(original, original.length);
        resetEstadisticas();
        inicio = System.nanoTime();
        RADIX(arr3);
        fin = System.nanoTime();
        System.out.println("\n3. RADIX SORT");
        imprimirEstadisticas("Radix Sort", fin - inicio);
        
        int[] arr4 = Arrays.copyOf(original, original.length);
        resetEstadisticas();
        inicio = System.nanoTime();
        mergeSort(arr4, 0, arr4.length - 1);
        fin = System.nanoTime();
        System.out.println("\n4. INTERCALACIÓN (MERGE SORT)");
        imprimirEstadisticas("Intercalación", fin - inicio);
        
        int[] arr5 = Arrays.copyOf(original, original.length);
        resetEstadisticas();
        MezclaDirecta mezcla = new MezclaDirecta();
        inicio = System.nanoTime();
        mezcla.mezclaDirecta(arr5);
        fin = System.nanoTime();
        System.out.println("\n5. MEZCLA DIRECTA");
        imprimirEstadisticas("Mezcla Directa", fin - inicio);
        
        System.out.println("\n" + "=".repeat(60));
    }
}