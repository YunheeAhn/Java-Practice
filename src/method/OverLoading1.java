package method;

// 메서드 오버로딩
// 매개변수가 다른 메서드를 여러개 정의 하는 것을 메서드 오버로딩

// 같은 이름의 메서드를 여러개 정의 했다
// 반환 타입이 다른건 오버로딩이 안됨


// 메서드 시그니처 : 메서드를 구분할 수 있는 고유 식별자,
// 메서드를 구분할 수 있는 기준

public class OverLoading1 {
    public static void main(String[] args) {
        System.out.println("1: " + add(1,2));
        System.out.println("2: " + add(1,2,3));
        System.out.println("3: " + add(1,2,5));
    }

    public static int add(int a, int b) {
        System.out.println("1번 호출");
        return a + b;
        // 두 정수를 반환
    }
    public static int add(int a, int b, int c) {
        System.out.println("2번 호출");
        return a + b + c;
        // 세 정수를 반환
    }
}
// 실행 결과
// 1번 호출
// 1: 3
// 2번 호출
// 2: 6
// 2번 호출
// 3: 8