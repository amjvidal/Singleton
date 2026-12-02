public class Configuracao {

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