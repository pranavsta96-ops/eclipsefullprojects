package stad_day12;

public class ThisKeyword {
    int a;

    ThisKeyword(int a) {
        this.a = a;
    }

    void Display() {
        System.out.println(a);
    }

    public static void main(String[] args) {
        ThisKeyword obj = new ThisKeyword(10);
        obj.Display();
    }
}