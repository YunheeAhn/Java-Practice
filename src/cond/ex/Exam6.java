package cond.ex;

// 문제 6
// 더 큰 숫자 찾기
// 두개의 정수 변수 a,b
// a의 값은 10이고, b의 값은 20
// 삼항 연산자를 사용하여 두 숫자 중 더 큰 숫자를 찾으시오

public class Exam6 {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        int maxNumber = (a > b) ? a : b;
        System.out.println("더 큰 숫자는 " + maxNumber + "입니다");
    }
}
