package loop.ex;

// 문제 5
// 피라미드 출력하기
// * 로 반쪽 짜리 피라미드를 출력하자

public class Exam5 {
    public static void main(String[] args) {
        System.out.print("1");
        System.out.print("2");
        System.out.println();
        System.out.println();
        // 실행 결과
        // 12
        // print -> 엔터 사용 안 된 채로 붙어서 출력 됨


        // 피라미드 출력
        int rows = 5;

        for(int i = 1; i <= rows; i++) {
            for(int j=1; j <=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // 실행 결과
        // *
        // **
        // ***
        // ****
        // *****
    }
}
