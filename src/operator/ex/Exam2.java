package operator.ex;

// 문제2
// 다음 double 변수들을 선언하고, 그 합과 평균을 출력하는 프로그램 작성하기
// double val1 = 1.5;
// double val2 = 2.5;
// double val3 = 3.5;

public class Exam2 {
    public static void main(String[] args) {
         double val1 = 1.5;
         double val2 = 2.5;
         double val3 = 3.5;

         // 합
        double sum = val1 + val2 + val3;
        System.out.println(sum);

        // 평균
        double average = sum / 3;
        System.out.println(average);


    }
}
