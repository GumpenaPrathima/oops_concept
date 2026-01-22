import java.util.Scanner;
public class Car{
    String color;
    int speed;
    void showDetails(String color){
        System.out.println("Car Color is"+color);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        car obj=new car();
        obj.color="red";
        obj.speed=100;
        obj.showDetails(obj.color);
        System.out.println("Car speed is"+obj.speed);

    }
}
