//7. **Swap Without Third Variable:** Swap two integer variables without using a third variable.
class Swapthird{
    public static void main(String[] args) {
        int a=5;
        int b=6;
         a=a+b;
         b=a-b;
         a=a-b;
         System.out.println("a "+a);
         System.out.println("b "+b);

    }
}