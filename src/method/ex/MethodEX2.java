package method.ex;

public class MethodEX2 {
//    public static void main(String[] args) {
//        String message = "Hello, world!";
//        for (int i = 0; i < 3; i++) {
//            System.out.println(message);
//            // 세번 반복
//        }
//        for (int i = 0; i < 5; i++) {
//            System.out.println(message);
//            // 5번 반복
//        }
//        for (int i = 0; i < 7; i++) {
//            System.out.println(message);
//            // 7번 반복
//        }
//    }

    // Hello, world! 가 여러번 반복 될 수 있도록 위 코드를 리팩토링 하시오
    public static void main(String[] args) {
        String message = "Hello, world!";
        printMessage(message, 3);
        printMessage(message, 5);
        printMessage(message, 7);
    }

    public static void printMessage(String message, int times) {
        for(int i = 0; i < times; i++) {
            System.out.println(message);
        }
    }
}

