import java.util.ArrayList;
import java.util.List;

// 1. Interface untuk Observer
interface Observer {
    void update(String videoTitle);
}

// 2. Class konkret yang mengimplementasikan Observer
class Subscriber implements Observer {
    private String name;

    public Subscriber(String name) { 
        this.name = name; 
    }

    @Override
    public void update(String videoTitle) {
        System.out.println("Halo " + name + ", ada video baru: " + videoTitle);
    }
}

// 3. Class Subject (YouTubeChannel)
class YouTubeChannel {
    private List<Observer> subscribers = new ArrayList<>();

    public void subscribe(Observer s) { 
        subscribers.add(s); 
    }
    
    public void upload(String title) {
        System.out.println("Channel upload: " + title);
        for (Observer s : subscribers) {
            s.update(title);
        }
    }
}

// 4. Class Main (Pastikan nama file adalah Main.java)
public class Aray {
    public static void main(String[] args) {
        YouTubeChannel channel = new YouTubeChannel();
        
        Subscriber user1 = new Subscriber("Budi");
        Subscriber user2 = new Subscriber("Santi");

        channel.subscribe(user1);
        channel.subscribe(user2);

        channel.upload("Belajar Java Design Pattern");
    }
}