import java.util.*;
public class Price_With_GST {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        float pencil = sc.nextFloat();
        float eraser = sc.nextFloat();
        float pen = sc.nextFloat();

        float total = pencil + eraser +pen;

        System.out.println(total);

        // add with gst

        float newTotal = total + (total*0.18f );

        System.out.println(newTotal);

        sc.close();

    }
}
