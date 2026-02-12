package casting;

// 형 변환
// 자동 형변환, 묵시적 형변환
public class Casting1 {
    public static void main(String[] args) {
        // 크기
        // ing < long < double

        int intValue = 10;
        long longValue;
        double doubleValue;

        longValue = intValue; // int -> long
        System.out.println("longValue = " + longValue);

        doubleValue = intValue; // int -> double
        System.out.println("doubleValue = " + doubleValue);

        doubleValue = 20L; // long -> double
        System.out.println("doubleValue2 = " + doubleValue);

        // 작은 범위에서 큰 범위엔 대입 가능

        // 단, 이럴 때
        // 자동 형변환 -> 이루어짐
        // longValue = (int) intValue;
        // 예를 들면 int 형이 long 형으로 형이 변환 됨
        // 개발자가 직접 형변환을 하지 않음

        // 이를 자동 형변환, 묵시적 형변환이라고 함
    }
}
