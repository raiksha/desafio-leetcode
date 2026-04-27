import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 4}; // Caso borde: {-1, 1, 0, 3, -3}
        int n = nums.length;

        int[] izq = new int[n];
        int[] der = new int[n];
        int[] resultado = new int[n];

        izq[0] = 1;
        for(int i = 1; i < n; i++){
            izq[i] = izq[i - 1] * nums[i - 1];
        }

        der[n - 1] = 1;
        for(int i = n - 2; i >= 0; i--){
            der[i] = der[i + 1] * nums[i + 1];
        }

        for(int i = 0; i < n; i++){
            resultado[i] = izq[i] * der[i];
        }

        System.out.println("\nEntrada: " + Arrays.toString(nums));
        System.out.println("Resultado: " + Arrays.toString(resultado) + "\n");
    }
}
