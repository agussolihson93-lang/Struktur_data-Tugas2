
import java.util.Arrays;   
import java.util.Scanner;  

public class SortingProgram {
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int[] dataOriginal = inputDataManual();
        int[] dataUntukMerge = Arrays.copyOf(dataOriginal, dataOriginal.length);
        int[] dataUntukCounting = Arrays.copyOf(dataOriginal, dataOriginal.length);
        
        System.out.println("\n==============================================");
        System.out.println("=== HASIL PROSES SORTING (DESCENDING) ===");
        System.out.println("==============================================");
        System.out.printf("%-20s: %s%n", "Data Asli Anda", Arrays.toString(dataOriginal));
        System.out.println("\n--- 1. Menjalankan Merge Sort ---");
        
        mergeSortDescending(dataUntukMerge);
        System.out.printf("%-20s: %s%n", "Data Terurut", Arrays.toString(dataUntukMerge));
        System.out.println("\n--- 2. Menjalankan Counting Sort ---");
        countingSortDescending(dataUntukCounting);
        System.out.printf("%-20s: %s%n", "Data Terurut", Arrays.toString(dataUntukCounting));
        System.out.println("==============================================");
        System.out.println("=== Proses Selesai ===");
        scanner.close();
    }


    private static int[] inputDataManual() {
        int jumlah = 0;
        while (jumlah < 8) {
            System.out.print("Mau input berapa angka? (Minimal 8): ");
            try {
                
                jumlah = Integer.parseInt(scanner.nextLine());
                
                if (jumlah < 8) {
                    System.out.println("Input minimal 8 elemen.");
                }
            } catch (NumberFormatException e) {
                
                System.out.println("Input tidak valid. Masukkan angka.");
            }
        }

        
        int[] arr = new int[jumlah];
        System.out.println("Silakan masukkan " + jumlah + " angka:");
        System.out.println("(Catatan: Angka harus positif/nol untuk Counting Sort)");

        int i = 0; 
        
        while (i < jumlah) {
            System.out.print("Angka ke-" + (i + 1) + ": ");
            try {
                int angka = Integer.parseInt(scanner.nextLine());
                if (angka < 0) {
                    System.out.println("Error: Counting Sort tidak bisa memproses angka negatif. Masukkan angka positif atau nol.");
                    
                } else {
                    arr[i] = angka; 
                    i++; 
                }
            } catch (NumberFormatException e) {
                
                System.out.println("Input tidak valid. Masukkan angka.");
            }
        }
        return arr; 
    }

    public static void mergeSortDescending(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return; 
        }
        sortRecursive(arr, 0, arr.length - 1);
    }


    private static void sortRecursive(int[] arr, int left, int right) {
        
        if (left < right) {
            
            int mid = (left + right) / 2;
            sortRecursive(arr, left, mid);
            sortRecursive(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }


    private static void merge(int[] arr, int left, int mid, int right) {
        
        int n1 = mid - left + 1; 
        int n2 = right - mid;    
        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i) {
            L[i] = arr[left + i];
        }
        for (int j = 0; j < n2; ++j) {
            R[j] = arr[mid + 1 + j];
        }

        int i = 0; 
        int j = 0; 
        int k = left; 

        while (i < n1 && j < n2) {
            
            if (L[i] >= R[j]) {
                arr[k] = L[i];
                i++; 
            } else {
                arr[k] = R[j];
                j++; 
            }
            k++; 
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    public static void countingSortDescending(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return; 
        }

        int max = findMax(arr);
        int[] count = new int[max + 1];
        for (int num : arr) {
            count[num]++;
        }

        int outputIndex = 0; 

        for (int i = max; i >= 0; i--) {
            while (count[i] > 0) {
                arr[outputIndex] = i;
                outputIndex++; 
                count[i]--;    
            }
        }
    }

    private static int findMax(int[] arr) {
        int max = arr[0]; 
        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; 
            }
        }
        return max; 
    }
}