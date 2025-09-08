import java.lang.System;


public class UserWay {
    public static void main(String[] args) {
        String userName = System.getProperty("user.name");
        String userHome = System.getProperty("user.home");
        System.out.println("O usuário é: " + userName);
        System.out.println("O diretório padrão é: " + userHome);
    }
}
