package casting;

// 형변환
// 오버플로우
public class Casting3 {
    public static void main(String[] args) {
        long maxIntValue = 2147483647; // int 최고값
        long maxIntOver = 2147483648L; // int 최고값 + 1(초과)

        int intValue =0;
        intValue = (int) maxIntValue;
        System.out.println("maxIntValue casting = " + intValue);
        // 실행 결과
        // maxIntValue casting = 2147483647
        // 이 경우엔 문제 없음


        // 문제가 되는 경우는?
        intValue = (int) maxIntOver;
        System.out.println("maxIntOver casting = " + intValue);
        // 실행 결과
        // maxIntOver casting = -2147483648
        // int로 표현 할 수 있는 가장 큰 숫자 보다 +1 더 많음
        // -2147483648 -> int의 제일 작은 범위
        // 마치 한바퀴 돌아서 작은 범위가 출력된 듯 함 -> 오류
        // 이를 오버플로우 라고 한다.

        // 오버플로우 발생 한 것 자체가 문제!!
        // 타입을 더 큰 범위의 타입으로 변경 해야 함 int -> long
    }
}
