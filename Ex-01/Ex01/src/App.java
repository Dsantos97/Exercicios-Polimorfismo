public class App {
    public static void main(String[] args) throws Exception {
        Calculadora c = new Calculadora ();

        System.out.println(c.somar(5,5));
        System.out.println(c.somar(5.5,7.7));
        System.out.println(c.somar(22,13,17));
    }
}
