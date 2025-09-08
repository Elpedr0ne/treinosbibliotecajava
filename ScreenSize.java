import java.awt.Dimension;
import java.awt.Toolkit;

public class ScreenSize {
    public static void main(String[] args) {
        Dimension resolucaoTela = Toolkit.getDefaultToolkit().getScreenSize();
        System.out.println("A resolução da tela é: " + resolucaoTela.width + "x" + resolucaoTela.height);

    }



}
