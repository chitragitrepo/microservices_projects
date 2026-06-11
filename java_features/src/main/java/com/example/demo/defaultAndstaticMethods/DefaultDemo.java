package com.example.demo.defaultAndstaticMethods;

interface Vehicle {

    // all the below 3 methods are abstract methods they have to be overriden in the implementation class
    String getBrand();

    String speedUp();

    String slowDown();

    // default methods no need to implement
    default String turnAlarmOn() {
        return "Turning the vehicle alarm On!!";
    }

    default String turnAlarmOff() {
        return "Turning off the Vehicle alarm!!";
    }
}

    class Car implements Vehicle {

        @Override
        public String getBrand() {
            return "Jeep";
        }

        @Override
        public String speedUp() {
            return "the car is speeding up!!";
        }

        @Override
        public String slowDown() {
            return "the car is slowing down!!";
        }
    }

    public class DefaultDemo {

        public static void main(String[] args) {
            Vehicle vehicle = new Car();
            // calling the abstract methods
            System.out.println(vehicle.getBrand());
            System.out.println(vehicle.speedUp());
            System.out.println(vehicle.slowDown());

            //calling the default methods directly with there implementation in implementation class
            System.out.println(vehicle.turnAlarmOn());
            System.out.println(vehicle.turnAlarmOff());



        }
    }

