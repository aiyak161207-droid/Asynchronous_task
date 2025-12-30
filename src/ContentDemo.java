import java.time.Year;
import java.util.ArrayList;

public class ContentDemo {
    public static void main(String[] args) {
        int currentYear = Year.now().getValue();

        ArrayList<ContentItem> items = new ArrayList<>();

        items.add(new VideoLecture("OOP Basics", currentYear, 40, "HD"));
        items.add(new VideoLecture("Interfaces", currentYear - 3, 60, "4K"));

        items.add(new PodcastEpisode("DevTalk", currentYear, 25, "Aisha"));
        items.add(new PodcastEpisode("Backend Life", currentYear - 5, 50, "Nursultan"));

        for (int i = 0; i < items.size(); i++) {
            ContentItem item = items.get(i);

            System.out.println(item.toString() + " | licenseCost=" + item.getLicenseCost(currentYear));

            if (item instanceof Downloadable) {
                Downloadable d = (Downloadable) item;
                d.download();
                System.out.println("max downloads/day = " + d.getMaxDownloadsPerDay());
            }

            System.out.println("----");
        }
    }
}
