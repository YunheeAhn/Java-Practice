package method;

// 메서드 형변환2
// 자동 형 변환

public class MethodCasting2 {
    public static void main(String[] args) {
        int number = 100;
        printNumber(number); // 자동 형변환, int를 double에 대입
    }
    public static void printNumber(double n) {
        System.out.println("숫자 : " + n);
    }
}
// 실행결과
//숫자 : 100.0

// double 매개변수에 int형 인수를 전달하는건 문제 없이 잘 동작
