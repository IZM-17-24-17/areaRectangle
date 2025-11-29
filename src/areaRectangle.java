import java.util.Scanner;

public class areaRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("veiller entrer le width du rectangle :");
        float wight = sc.nextFloat();
        System.out.println("veiller entrer le height du rectangle :");
        float height = sc.nextFloat();

        System.out.println("le area de rectangle est : " + wight * height);

    }
}