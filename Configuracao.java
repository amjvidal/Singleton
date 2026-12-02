import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Configuracao {

    private static volatile Configuracao instancia;
    private static final String CAMINHO_ARQUIVO = "config.txt";

    private String appId;
    private String userName;
    private String language;
    private String offline;
    private String autoDLC;
    private String buildId;
    private String dlcName;
    private String updateDB;
    private String signature;
    private String windowInfo;
    private String lvWindowInfo;
    private String applicationPath;
    private String workingDirectory;
    private String waitForExit;
    private String noOperation;

    private Configuracao() {
        System.out.println("[LOG] Lendo arquivo de configuracao do disco...");
        carregarArquivo(CAMINHO_ARQUIVO);
    }

    public static Configuracao getInstance() {
        if (instancia == null) {
            synchronized (Configuracao.class) {
                if (instancia == null) {
                    instancia = new Configuracao();
                }
            }
        }
        return instancia;
    }

    private void carregarArquivo(String caminho) {
        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linha.split("=", 2);
                if (partes.length == 2) {
                    atribuirCampo(partes[0].trim(), partes[1].trim());
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler o arquivo de configuracao: " + caminho, e);
        }
    }

    private void atribuirCampo(String chave, String valor) {
        switch (chave) {
            case "AppId": this.appId = valor; break;
            case "UserName": this.userName = valor; break;
            case "Language": this.language = valor; break;
            case "Offline": this.offline = valor; break;
            case "AutoDLC": this.autoDLC = valor; break;
            case "BuildId": this.buildId = valor; break;
            case "DLCName": this.dlcName = valor; break;
            case "UpdateDB": this.updateDB = valor; break;
            case "Signature": this.signature = valor; break;
            case "WindowInfo": this.windowInfo = valor; break;
            case "LVWindowInfo": this.lvWindowInfo = valor; break;
            case "ApplicationPath": this.applicationPath = valor; break;
            case "WorkingDirectory": this.workingDirectory = valor; break;
            case "WaitForExit": this.waitForExit = valor; break;
            case "NoOperation": this.noOperation = valor; break;
        }
    }

    public String getAppId() { return appId; }
    public String getUserName() { return userName; }
    public String getLanguage() { return language; }
    public String getOffline() { return offline; }
    public String getAutoDLC() { return autoDLC; }
    public String getBuildId() { return buildId; }
    public String getDlcName() { return dlcName; }
    public String getUpdateDB() { return updateDB; }
    public String getSignature() { return signature; }
    public String getWindowInfo() { return windowInfo; }
    public String getLvWindowInfo() { return lvWindowInfo; }
    public String getApplicationPath() { return applicationPath; }
    public String getWorkingDirectory() { return workingDirectory; }
    public String getWaitForExit() { return waitForExit; }
    public String getNoOperation() { return noOperation; }

    @Override
    public String toString() {
        return "AppId=" + appId + "\n"
                + "UserName=" + userName + "\n"
                + "Language=" + language + "\n"
                + "Offline=" + offline + "\n"
                + "AutoDLC=" + autoDLC + "\n"
                + "BuildId=" + buildId + "\n"
                + "DLCName=" + dlcName + "\n"
                + "UpdateDB=" + updateDB + "\n"
                + "Signature=" + signature + "\n"
                + "WindowInfo=" + windowInfo + "\n"
                + "LVWindowInfo=" + lvWindowInfo + "\n"
                + "ApplicationPath=" + applicationPath + "\n"
                + "WorkingDirectory=" + workingDirectory + "\n"
                + "WaitForExit=" + waitForExit + "\n"
                + "NoOperation=" + noOperation;
    }
}