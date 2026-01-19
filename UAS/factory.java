interface Handphone {
    void spesifikasi();
}

class Android implements Handphone {
    public void spesifikasi() {
        System.out.println("Ini adalah Android: Open Source & Fleksibel.");
    }
}

class iPhone implements Handphone {
    public void spesifikasi() {
        System.out.println("Ini adalah iPhone: Premium & Eksklusif.");
    }
}

class HandphoneFactory {
    public Handphone getHandphone(String type) {
        if (type.equalsIgnoreCase("ANDROID")) return new Android();
        if (type.equalsIgnoreCase("IPHONE")) return new iPhone();
        return null;
    }
}

public class factory {
    public static void main(String[] args) {
        HandphoneFactory factory = new HandphoneFactory();
        
        Handphone hp1 = factory.getHandphone("ANDROID");
        hp1.spesifikasi();
        
        Handphone hp2 = factory.getHandphone("IPHONE");
        hp2.spesifikasi();
    }
}
