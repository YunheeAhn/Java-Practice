package casting;

// 형 변환
// 명시적 형변환
public class Casting2 {
    public static void main(String[] args) {
        // 큰 범위 -> 작은 범위
        // double -> long -> int

        double doubleValue = 1.5;
        int intValue = 0;

        // intValue = doubleValue; // double -> int
        // System.out.println("intValue = " + intValue);
        // double -> int 대입
        // 이 경우엔 컴파일 오류가 발생 한다.

        // 그래서
        intValue = (int) doubleValue;
        System.out.println(intValue);

        // (int) 를 입력해서 명시적으로 형 변환을 해줘야 함
        // 정수엔 실수를 넣을 수 없음
        // 만약 이게 된다면? 엄청난 버그가 발생 됨

        // 이를 명시적 형변환 이라고 함

        // 형변환은 값이 바뀌는건 아님
        // 값이 바뀌는건 대입 연산자를 통해서만 바뀜
    }
}
