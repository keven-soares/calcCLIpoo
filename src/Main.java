public class Main {
    public static int soma(int num1, int num2) {return num1 + num2;}
    public static int subtrair(int num1, int num2) {return num1 - num2;}
    public static int multiplicar(int num1, int num2) {return num1 * num2;}
    public static double divisao(int num1, int num2) {return (double) num1 / num2;}
    public static double exponenciacao(int num1, int num2) {return Math.pow(num1, num2);}

    public static void main(String[] args) {

        int num1 = Integer.parseInt(args[0]);
        String operacao = args[1];
        int num2 = Integer.parseInt(args[2]);

        switch (operacao){
            case "+" -> {
                int resultado = soma(num1, num2);
                System.out.printf("O resultado da soma foi: %d\n", resultado);
            }
            case "-" -> {
                int resultado = subtrair(num1, num2);
                System.out.printf("O resultado da subtração foi: %d\n", resultado);
            }
            case "x" -> {
                int resultado = multiplicar(num1, num2);
                System.out.printf("O resultado da multiplicação foi: %d\n", resultado);
            }
            case ":" -> {
                double resultado = divisao(num1, num2);
                System.out.printf("O resultado da multiplicação foi: %.2f\n", resultado);
            }
            case "^" -> {
                double resultado = exponenciacao(num1, num2);
                System.out.printf("O resultado da exponenciação foi: %.1f\n", resultado);
            }
        }
    }



}
