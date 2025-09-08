import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Date relogio = new Date();
        // ao usar new, você cria um novo objeto (relogio se torna objeto com o new)
        System.out.println("A hora do sistema é: ");
        System.out.println(relogio.toString());

    }
}
