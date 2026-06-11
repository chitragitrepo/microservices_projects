package com.example.demo.lambda;


interface Shape{
    public void draw();// created a functional interface with one abstract method
}

//class Rectangle implements Shape{// created a class that implements the Shape interface
//    @Override // here we r overriding which is runtime polymorphism
//    public void draw() {
//        System.out.println("Rectangle implements draw method!!");
//    }
//}
//
//class Circle implements Shape{
//
//    @Override
//    public void draw() {
//        System.out.println("Circle implements draw method!!");
//    }
//}

//class Square implements Shape{
//
//    @Override
//    public void draw() {
//        System.out.println("Square implements draw method!!");
//    }
//}
//
// the above code is like traditional code where we create different class and override
// the method
// below we are just create the reference object of Shape interface and creating lambdaexpression



public class LambdaExpressions {
    public static void main(String[] args) {
//        Shape rectangle = () -> System.out.println("Rectangle class : draw() method!!");
//        //rectangle.draw();
//        printDrawMethod(rectangle);// I'm callling the draw method here
//
//        Shape square = () -> System.out.println("Square class : draw() method!!");
////        square.draw();
//        printDrawMethod(square);
//
//        Shape circle = () -> System.out.println("Circle class : draw() method!!");
//        //circle.draw();
//        printDrawMethod(circle);

// instead of writing all this again we can directlly use lambda expression in method refrence only

        printDrawMethod(() -> System.out.println("Rectangle class : draw() method!!"));
        printDrawMethod(() -> System.out.println("Circle class : draw() method!!"));
        printDrawMethod(() -> System.out.println("Square class : draw() method!!"));
    }

    // creating this method to call the draw method and the method has to be static

     private static void printDrawMethod(Shape shape){
        shape.draw();
    }

}
