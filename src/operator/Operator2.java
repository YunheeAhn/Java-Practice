package operator;

// 문자열 더하기
public class Operator2 {
    public static void main(String[] args) {
        // 문자열에 + 연산자 사용

        // 1. 문자열 + 문자열 (1)
        String result1 = "hello" + "word";
        System.out.println(result1);

        // 2. 문자열 + 문자열 (2)
        String s1 = "string1";
        String s2 = "string2";
        String result2 = s1 + s2;
        System.out.println(result2);

        // 3. 문자열 + 숫자 (1)
        String result3 = "a + b = " + 10;
        System.out.println(result3);
        // 자바가 자동으로 숫자를 문자열로 바꿔버림

        // 4. 문자열 + 숫자 (2)
        int num = 20;
        String str = "a + b = ";
        String result4 = str + num;
        System.out.println(result4);
        // 역시 자바가 자동으로 숫자를 문자열로 바꿔버림

    }
}
