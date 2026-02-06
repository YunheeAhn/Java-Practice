package loop;

// do-while 문 1_2
public class DoWhile1_2 {
    public static void main(String[] args) {
        int i = 10;

        do {
            System.out.println("현재 숫자는 " + i);
            i++;
        } while (i < 3);

        // 실행 결과
        // 현재 숫자는 10

        // do {최초 실행 시킬 코드} while (조건식)
        // 실행 시 최초 실행 시킬 코드를 do를 통해 실행 시킨 후
        // while (조건식)의 조건식이 거짓이 될 때까지 반복 시킨다
    }
}
