package method;

// MethodValue1
// 자바의 대원칙 : "자바는 항상 변수의 값을 복사해서 대입한다"

public class MethodValue1 {
    public static void main(String[] args) {
        int num1 = 5;
        System.out.println("1. changeNumber 호출 전, num1 : " + num1);
        changeNumber(num1);
        System.out.println("4. changeNumber 호출 후 num1 : " + num1);

    }

    public static void changeNumber(int num2) {
        System.out.println("2. changeNumber 변경전 num2 : " + num2);
        num2 = num2 + 2;
        System.out.println("3. changeNumber 변경후 num2 : " + num2);

    }
}
// 1. num1 값 5 호출
// 2. num1 값 5를 복사해서 num2에 전달
// 3. num2 값 5에 2를 더해서 num2에 복사해서 전달
// 4. num1의 값은 바뀌지 않고 그대로 5