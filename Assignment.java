
  //  - `+= 5`
  //  - `-= 3`
   // - `*= 2`
   // - `/= 4`
   // - `%= 3`
 public class Assignment {
    public static void main(String[] args) {
        int a = 20;

        a += 5;
        System.out.println("+= 5: " + a);

        a -= 3;
        System.out.println(" -= 3: " + a);

        a *= 2;
        System.out.println(" *= 2: " + a);

        a /= 4;
        System.out.println("/= 4: " + a);

        a%= 3;
        System.out.println(" %= 3: " + a);
    }
}