package cond.ex;

// 문제 7
// 홀수 짝수 찾기
// 정수 X가 주어질 때, X가 짝수이면 짝수를
// X 가 홀수면 홀수를 출력하시오


public class Exam7 {
    public static void main(String[] args) {
        int x = 21;

        String result = (x % 2 == 0) ? "짝수" : "홀수";
        System.out.println("정수 x = " + x + "," + result + "입니다");
    }
}
