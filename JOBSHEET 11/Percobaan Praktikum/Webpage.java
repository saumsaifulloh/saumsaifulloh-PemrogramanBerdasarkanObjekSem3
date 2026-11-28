public class Webpage implements Printable {
    public String url;
    public String title;
    public String content;

    @Override
    public String getPrintableContent() {
        String temp = "URL: " + url + "\nTitle: " + title + "\n";
        temp += content.replaceAll("<[^>]*>", "");
        return temp;
    }
}
