package src.mauvaiseversion.isp;

public class RobotWorker implements Worker {
    public void work() {
        System.out.println("Robot is working...");
    }

    public void eat() {
        throw new UnsupportedOperationException("Robot doesn't eat!");
    }
}

