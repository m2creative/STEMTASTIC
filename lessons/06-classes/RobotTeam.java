public class RobotTeam {
    public static void main(String[] args) {
        Robot bolt = new Robot("Bolt", 50);
        Robot gizmo = new Robot("Gizmo", 10);

        bolt.move();
        gizmo.move();
        gizmo.move();
        gizmo.charge();
        gizmo.move();
    }
}

class Robot {
    // What every robot has
    String name;
    int battery;

    // How to build a new robot
    Robot(String name, int battery) {
        this.name = name;
        this.battery = battery;
    }

    // What every robot can do
    void move() {
        if (battery >= 10) {
            battery = battery - 10;
            System.out.println(name + " rolls forward. Battery: " + battery);
        } else {
            System.out.println(name + " is out of power!");
        }
    }

    void charge() {
        battery = 100;
        System.out.println(name + " is fully charged!");
    }
}
