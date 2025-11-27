public class ObserverApplication {

    public static void main(String[] args) {
        System.out.println("Inside main method");

        // Create agency
        NewsAgency agency = new NewsAgency();

        // Create channels
        NewsChannel abp = new NewsChannel("ABP Maza");
        NewsChannel zee = new NewsChannel("ZEE News");
        NewsChannel tv9 = new NewsChannel("TV9");

        // Register channels
        agency.addObserver(abp);
        agency.addObserver(zee);
        agency.addObserver(tv9);

        // Broadcast news
        agency.setNews("Breaking News: Observer Pattern in Action!");

        // Display updated news from each channel
        System.out.println(abp.getName() + " reports: " + abp.getNews());
        System.out.println(zee.getName() + " reports: " + zee.getNews());
        System.out.println(tv9.getName() + " reports: " + tv9.getNews());
    }
}
