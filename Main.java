

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Primeira chamada (carrega do disco) ===");
        Configuracao config1 = Configuracao.getInstance();
        System.out.println(config1);

        System.out.println("\n=== Segunda chamada (leitura em memoria) ===");
        Configuracao config2 = Configuracao.getInstance();
        System.out.println("Acesso individual - AppId: " + config2.getAppId());
        System.out.println("Acesso individual - UserName: " + config2.getUserName());
        System.out.println("Acesso individual - DLCName: " + config2.getDlcName());
        System.out.println("Acesso individual - WorkingDirectory: '" + config2.getWorkingDirectory() + "'");

        System.out.println("\n=== Validacao do Singleton ===");
        System.out.println("Mesma instancia em memoria? " + (config1 == config2));
    }
}