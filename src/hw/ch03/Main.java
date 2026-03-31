package hw.ch03;

public class Main {
    public static void main(String[] args) {


        System.out.println("=== [3-1] Default Count (5) === ");
       
        AbstractDisplay d1 = new CharDisplay('H');
        AbstractDisplay d2 = new StringDisplay("Hello");
        
        d1.display();
        d2.display();
        
        System.out.println("=== [3-2] Custom Count Control === ");
       
        AbstractDisplay d3 = new CharDisplay('X', 3);
        AbstractDisplay d4 = new StringDisplay("Test", 7);
        
        d3.display();
        d4.display();


        System.out.println("\n=== [3-3] New Display Implementation === ");
        AbstractDisplay num = new NumberDisplay(42, 4);
        num.display();

    }
}
