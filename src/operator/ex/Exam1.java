package operator.ex;

// 문제 1
// num1~3 세개의 int 변수를 선언하고 각각 10,20,30으로 초기화
// 세 변수의 합을 계산하고 그 결과를 sum이라는 이름에 int 변수에 저장
// 세 변수의 평균을 계산하고, 그 결과를 average 라는 이름의 int 변수에 저장.
// 평균 계산시 소수점 이하의 결과는 버림
// sum 과 average의 변수 값 구하기

public class Exam1 {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 20;
        int num3 = 30;

        // sum
        int sum = num1 + num2 + num3;
        System.out.println("세 변수의 합 : " + sum);

        // average
        int average = sum / 3;
        System.out.println("세 변수의 평균 : " + average);
    }
}
