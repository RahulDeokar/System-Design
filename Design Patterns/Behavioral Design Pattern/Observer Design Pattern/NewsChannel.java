//Obeserver
public class NewsChannel implements Channel {

    private String name;
    private String news;

    public NewsChannel(String name) {
        this.name = name;
    }

    @Override
    public void update(Object news) {
        this.news = (String) news;
    }

    public String getNews() {
        return news;
    }

    public String getName() {
        return name;
    }
}
