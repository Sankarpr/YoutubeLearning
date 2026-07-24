package basic_algorithem;

class Flowers1
{
    String name="lotus";
    String color="Pink";
    void display()
    {
        System.out.println("Display the details of the flower");
        System.out.println("Name: "+name);
        System.out.println("color: "+color);
    }
}

public class Flowers {
    public static void main(String[] args) {
        Flowers1 ob = new Flowers1();
        ob.display();

    }
}
