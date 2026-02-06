package loop.ex;

// 문제 2

// 반복문으로 짝수 출력 하기
// num 이라는 변수 사용하기
// for문, while 문 두가지로 작성하기
public class Exam2 {
    public static void main(String[] args) {
        // 1. while 문
        int num = 2;
        int count = 1;
        while(count <=10) {
            System.out.println("while " + num);
            num += 2;
            count++;
        }
        // 실행 결과
        // while 2
        // while 4
        // while 6
        // while 8
        // while 10
        // while 12
        // while 14
        // while 16
        // while 18
        // while 20

        // 2. for 문
        for(int nums = 2, counts = 1; counts <= 10; counts++) {
            System.out.println("for " + nums);
            num += 2;
        }

        // 실행 결과
        // for 2
        // for 2
        // for 2
        // for 2
        // for 2
        // for 2
        // for 2
        // for 2
        // for 2
        // for 2
    }
}
