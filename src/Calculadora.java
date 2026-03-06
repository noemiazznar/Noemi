public class Calculadora {
    /**
     * @author: Noemi
     * @method 1.0
     */
    private int numero1;
    private int numero2;

    public Calculadora() {
        this.numero2 = numero2;
        this.numero1 = numero1;
    }

    public static void main(String[] args) {

        Calculadora calc = new Calculadora();

        calc.setNumero1(10);
        calc.setNumero2(20);

        int a = new Calculadora().getNumero1();
        int b =  new Calculadora().getNumero2();

        int resultado = getResultado(a, b);

        System.out.println("Resultado de la suma: " + resultado);

        int multiplicacion = a * b;
        System.out.println("Multiplicación: " + multiplicacion);
    }

    /**
     *Aqui nos muestra como se realiza la suma
     * @param a se suma al parametro b
     * @param b se suma la parametro a
     * @return nos vuelve la suma de ambos números
     */
    public static int getResultado(int a, int b) {
        int resultado = a + b;
        return resultado;
    }

    private int getNumero1() {
        return numero1;
    }

    private void setNumero1(int numero1) {
        this.numero1 = numero1;
    }

    private int getNumero2() {
        return numero2;
    }

    private void setNumero2(int numero2) {
        this.numero2 = numero2;
    }
}