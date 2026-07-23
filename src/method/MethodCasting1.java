package method;

// 메서드 형변환1
public class MethodCasting1 {
    public static void main(String[] args) {
        double number = 1.5;

        //printNumber(number); // double 을 int에 대입으로 컴파일오류
        printNumber((int) number); // 명시적으로 형변환 해줘야 함

    }

    public static void printNumber(int n) {
        System.out.println("숫자 : " + n);
    }
}
// 실행결과
//숫자 : 1

// number 1.5는 실수