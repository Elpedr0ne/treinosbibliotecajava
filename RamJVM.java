public class RamJVM {
    public static void main(String[] args) {
        long totalMemory = Runtime.getRuntime().totalMemory();
        long freeMemory = Runtime.getRuntime().freeMemory();
        System.out.println("A memória ram total disponível na JVM é: " + (totalMemory / (1024 * 1024)) + " MB");
        System.out.println("A memória ram alocada na JVM é: " + (freeMemory / (1024 * 1024)) + " MB");
    }
}
