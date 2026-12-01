//3. **Rectangle Calculation:** Declare two variables for length and breadth. Calculate and display the area and perimeter of a rectangle.

class Rectangle{
    public static void main(String[] args) {
        int length=30;
        int breadth=20;
        int area=length*breadth;
        int perimeter=2*(length+breadth);
        System.out.println("area "+area);
        System.out.println("perimeter " +perimeter);
    }
}