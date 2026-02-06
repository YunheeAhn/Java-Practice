package loop.ex;

// 문제 1
// 처음 10개의 자연수를 출력하는 프로그램 작성하기.
// count 라는 변수를 사용
// while문, for문 2가지 버전으로 작성

public class Exam1 {
    public static void main(String[] args) {
        // 1. while 문
        int count = 1;
        while(count <= 10) {
            System.out.println("while문 count : " + count);
            count++;
        }

        // 실행 결과
        // while문 count : 1
        // while문 count : 2
        // while문 count : 3
        // while문 count : 4
        // while문 count : 5
        // while문 count : 6
        // while문 count : 7
        // while문 count : 8
        // while문 count : 9
        // while문 count : 10


        // 2. for 문
        for (int counts = 1; counts <= 10; counts++) {
            System.out.println("for문 count : " + counts);
        }

        // 실행 결과
        // for문 count : 1
        // for문 count : 2
        // for문 count : 3
        // for문 count : 4
        // for문 count : 5
        // for문 count : 6
        // for문 count : 7
        // for문 count : 8
        // for문 count : 9
        // for문 count : 10


    }
}
