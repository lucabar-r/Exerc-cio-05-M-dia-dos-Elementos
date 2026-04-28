// Nome: Luca Barbosa Rodrigues
// Matrícula: 1252211620889

public class App {

    public static double calcularMedia(int[] numeros) {
        int soma = 0;
        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }
      
        return (double) soma / numeros.length;
    }

    public static void main(String[] args) {
        int[] entrada = {10, 7, 3}; 
        double media = calcularMedia(entrada);

       
        System.out.printf("Média: %.2f\n", media); 
    }
}