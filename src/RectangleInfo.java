import java.util.Scanner;
import java.lang.Math;

public class RectangleInfo {

    public static void main(String[] args) {
        Scanner inputReader = new Scanner(System.in);
        double width = 0.0;
        double height = 0.0;

        while (true) {
            System.out.print("Please enter the width of the rectangle: ");
            if (inputReader.hasNextDouble()) {
                width = inputReader.nextDouble();
                inputReader.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a numerical value for the width.");
                inputReader.nextLine();
            }
        }

        while (true) {
            System.out.print("Please enter the height of the rectangle: ");
            if (inputReader.hasNextDouble()) {
                height = inputReader.nextDouble();
                inputReader.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a numerical value for the height.");
                inputReader.nextLine();
            }
        }

        double area = width * height;
        double perimeter = 2 * (width + height);
        double diagonal = Math.sqrt((width * width) + (height * height));

        System.out.println("\n- Rectangle Dimensions -");
        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
        System.out.println("Length of the diagonal: " + diagonal);

        inputReader.close();
    }
}

