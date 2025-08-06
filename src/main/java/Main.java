import java.util.Scanner;
class Car {
    final String name;
    final int speed;
    final static int MIN_SPEED = 0;
    final static int MAX_SPEED = 250;
    Car(String carName, int carSpeed) {
        this.name = carName;
        this.speed = carSpeed;
    }
}
class Race {
    String leader;
    int distance = 0;

    public void calculate(Car car) {
        int dis = 24 * car.speed;
        if (distance < dis) {
            distance = dis;
            leader = car.name;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Race granPriMonaco = new Race();
        Scanner scanner = new Scanner(System.in);
        int i;
        for (i = 1; i <= 3; i++) {
            System.out.println("- Введите название машины №" + i + ":");
            String name = scanner.next();
            int speed;
            while (true) {
                try {
                    System.out.println("Введите скорость машины №" + i + ":");
                    speed = scanner.nextInt();
                    if ((Car.MIN_SPEED > speed) || (speed > Car.MAX_SPEED)) {
                        System.out.println("Неправильная скорость");
                    } else {
                        break;
                    }
                } catch (Exception e) {
                    System.out.println("Неправильная скорость");
                    scanner.nextLine();
                }
            }
            Car result = new Car(name, speed);
            granPriMonaco.calculate(result);
        }
        System.out.println("Самая быстрая машина: " + granPriMonaco.leader);
    }
}