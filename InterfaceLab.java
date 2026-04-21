interface Camera {
    void takePhoto();
}

interface Wifi {
    void connectToNetwork();
}

// A class implementing multiple interfaces
class SmartPhone implements Camera, Wifi {
    public void takePhoto() {
        System.out.println("Capturing 48MP Photo...");
    }
    public void connectToNetwork() {
        System.out.println("Connected to local Wi-Fi.");
    }
}

public class InterfaceLab {
    public static void main(String[] args) {
        SmartPhone myPhone = new SmartPhone();
        myPhone.takePhoto();
        myPhone.connectToNetwork();
    }
}