package loop;

// do-while 문 1_1
public class DoWhile1_1 {
    public static void main(String[] args) {
        int i = 10;

        while(i < 3) {
            System.out.println("현재 숫자는 " + i);
            i++;
        }

        // 정수 i는 10이고
        // while 문의 조건식은 정수 i 가 3 미만인 경우에만
        // 코드가 실행 되기 때문에
        // 아무런 실행 결과를 얻지 못한다.

        // 만약 최초 한번은 항상 실행 시키고 싶다면 do-while문을 이용한다.
        // Dowhile1_2에서 자세히 알아보자
    }
}
