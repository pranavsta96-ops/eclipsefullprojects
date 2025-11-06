package stad_day10;

public class SwitchCaseJava {
    public static void main(String[] args) {
        String a = "Apple";
        String b = "Boy";
        String c = "Cat";

        switch (c) {
            case "Apple":
                System.out.println("A is for Apple");
                break;
            case "Boy":
                System.out.println("B is for Boy");
                break;
            case "Cat":
                System.out.println("C is for Cat");
                break;
            default:
                System.out.println("No match found.");
        }
    }
}