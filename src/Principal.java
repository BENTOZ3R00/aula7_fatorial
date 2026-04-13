

    import java.util.Scanner;

public class Principal {

    public static long calcularFatorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Número negativo não tem fatorial.");
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();
        sc.close();

        try {
            long fatorial = calcularFatorial(numero);
            System.out.println(numero + "! = " + fatorial);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
    
    

