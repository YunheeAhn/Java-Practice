package method;

// 메서드 오버로딩
// 매개변수 타입이 다른 경우 오버로딩2

public class OverLoading3 {
    public static void main(String[] args) {
        System.out.println("1 : " + add(1,2));
        System.out.println("2 : " + add(1.5,22.4));
    }

    public static int add(int a, int b) {
        System.out.println("1번 호출");
        return a + b;
    }

    public static double add(double a, double b) {
        System.out.println("2번 호출");
        return a + b;

    }

}
// 실행 결과
// 1번 호출
// 1 : 3
// 2번 호출
// 2 : 23.9

// 그런데 만약 public static int add(int a, int b) 가 없는 경우라면?
// 자동 형변환 되어 public static double add(double a, double b) 메서드가 호출 됨
// 실행 결과
// 2번 호출
// 1 : 3.0
// 2번 호출
// 2 : 23.9

