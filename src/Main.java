public class Main {
    public static void main(String[] args) {

        VideoLecture video = new VideoLecture(
                "OOP Basics",
                2024,
                40,
                "HD"
        );

        PodcastEpisode podcast = new PodcastEpisode(
                "DevTalk",
                2025,
                25,
                "Aisha"
        );

        System.out.println(video);
        System.out.println("License cost: " + video.getLicenseCost(2025));
        video.download();

        System.out.println();

        System.out.println(podcast);
        System.out.println("License cost: " + podcast.getLicenseCost(2025));
        podcast.download();
    }
}

