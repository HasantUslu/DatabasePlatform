public class MySQLDatabaseConnector implements DatabaseConnector{
    
    protected DatabasePlatform platform;

    public MySQLDatabaseConnector(DatabasePlatform platform){
        this.platform=platform;
    }

    public void connect(){
        System.out.println("MySQL veri tabanına bağlanılıyor...");
        platform.configureConnection();
    }

    public void executeQuery(String query){
        System.out.println("Sorgu çalıştırıldı... Sonuçlar bekleniyor..." + query);

    }
}
