package org.example.functionalInterface;

public class Main {
    public static void main(String[] args) {
        Controller ctrl = (v, m) -> {
            v.start();
            m.operate();
        };

        Vehicle car = new Vehicle() {
            void start() {
                System.out.println("Car starting...");
            }
        };

        Machine robot = new Machine() {
            void operate() {
                System.out.println("Robot operating...");
            }
        };

        ctrl.control(car, robot);
    }
}
