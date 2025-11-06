package stad_day5;



public class swappingwithdynamiccalling {

    int a = 10;
    int b = 20;
    int temp = 0;

    public static void main(String[] args) {
        swappingwithdynamiccalling obj = new swappingwithdynamiccalling();
        obj.swap();
    }

    void swap() {
        System.out.println("Before swapping: a = " + a + ", b = " + b);

        temp = a;
        a = b;
        b = temp;

        System.out.println("After swapping: a = " + a + ", b = " + b);
    }
}
	
