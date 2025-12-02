package module4;

class Transport {
    void deliver() {
        System.out.println("Generic delivery");
    }
}

class Truck extends Transport {
    void deliver() {
        System.out.println("Truck delivering by road");
    }
}

class Ship extends Transport {
    void deliver() {
        System.out.println("Ship delivering by sea");
    }
}

class Airplane extends Transport {
    void deliver() {
        System.out.println("Airplane delivering by air");
    }
}

public class LogisticsMain {
    public static void main(String[] args) {
        Transport t;

        t = new Truck(); t.deliver();
        t = new Ship(); t.deliver();
        t = new Airplane(); t.deliver();
    }
}
