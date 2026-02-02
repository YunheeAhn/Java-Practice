package variable.ex;

// 문제 1
// 다음 코드에 반복해서 나오는 숫자 4,3 을 다른 숫자로 한번에 변경할 수 있도록
// 다음을 변수 num1, num2 를 사용하도록 변경해보세요

public class Exam1 {
    public static void main(String[] args) {
        // 문제
        System.out.println(4 + 3);
        System.out.println(4 - 3);
        System.out.println(4 * 3);

        // 답
        int num1 = 4;
        int num2 = 3;
        System.out.println(num1 + num2);
        System.out.println(num1 - num2);
        System.out.println(num1 * num2);

        // 실행 결과
        // 7
        // 1
        // 12
    }
}
