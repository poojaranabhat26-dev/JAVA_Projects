class MultiTask extends Thread {
    String taskName;
    
    MultiTask(String name) { this.taskName = name; }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(taskName + " executing step " + i);
            try {
                Thread.sleep(500); // Pause for 0.5 seconds
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class MultiThreadLab {
    public static void main(String[] args) {
        MultiTask t1 = new MultiTask("Thread-A");
        MultiTask t2 = new MultiTask("Thread-B");

        t1.start();
        t2.start();
    }
}