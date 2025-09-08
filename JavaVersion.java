import java.lang.System;



public class JavaVersion {
    public static void main(String[] args) {
        String javaVersion = System.getProperty("java.version");
        System.out.println("A sua versão java é: " + javaVersion);
    }
}
