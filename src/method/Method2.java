package method;

// Method2
// 반환 타입이 없는경우 메서드를 void로 정의 해야 함
public class Method2 {
    public static void main(String[] args) {
        printHeader();
        System.out.println("프로그램이 동작합니다.");
        printFooter();
    }

    public static void printHeader() {
        System.out.println("프로그림을 시작합니다");
        return;
    }
    public static void printFooter() {
        System.out.println("프로그램을 종료 합니다");
        // 반환 타입이 void인 경우 return 을 생략 해도 됨
    }
}

// 실행 결과
// 프로그램이 시작합니다 / 프로그램이 동작합니다 / 프로그램을 종료 합니다


