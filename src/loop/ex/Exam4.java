package loop.ex;

// 문제 4
// 중첩 for 문을 사용하여 구구단 완성하기

public class Exam4 {
    public static void main(String[] args) {

        for (int i = 1; i <=9; i++) {
            for(int j = 1; j <= 9; j++) {
                System.out.println(i + "*" + j + " = " + (i * j) );
            }
        }

        // 실행 결과
        // 1*1 = 1
        // 1*2 = 2
        // 1*3 = 3
        // 1*4 = 4
        //  ... 중략
        // 9*5 = 45
        // 9*6 = 54
        // 9*7 = 63
        // 9*8 = 72
        // 9*9 = 81
    }
}
