package July16;

public class Overriding {

    //Parent class
    class Device {

        void start() {
            System.out.println("Device is starting...");
        }

        void shutDown() {
            System.out.println("Device is shutting down...");
        }
    }

    //Child class extending Device
    public class Smartphone extends Device {

        @Override
        void start() { //same as parent hence overriden
            System.out.println("Smartphone is booting with Android... 📱");
        }

        void playMusic() {
            System.out.println("Playing music on smartphone 🎵");
        }


        public void main(String[] args) {

            // Parent reference pointing to Child object
            Device myDevice = new Smartphone(); //Constructor

            // This will call the overridden method from Child class
            myDevice.start();        // Output: Smartphone is booting with Android...

            // Method defined in parent class
            myDevice.shutDown();     // Output: Device is shutting down...

            // myDevice.playMusic(); // This will not work.
            // Because 'myDevice' is of type Device (parent),
            // and playMusic() is not defined in Device

            // To access child-only method:

            System.out.println("\nAccessing child-specific method with type casting:");
            Smartphone myPhone = (Smartphone) myDevice; // Type casting
            myPhone.playMusic();   // Now it works
        }
    }
}


