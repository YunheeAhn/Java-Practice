package method;

// MethodValue3
// 자바의 대원칙 : "자바는 항상 변수의 값을 복사해서 대입한다"

public class MethodValue3 {
    public static void main(String[] args) {
        int num1 = 5;
        System.out.println("changeNumber 호출 전, num1 : " + num1);
        num1 = changeNumber(num1); // 메서드 호출
        System.out.println("changeNumber 호출 후 num1 : " + num1);

    }

    public static int changeNumber(int num2) {
        num2 = num2 + 2;
        return num2;
    }
}
// num1 = changeNumber(num1); 메서드를 호출 한다.
// num1은 5인데(int num1 = 5) changeNumber(num1)에 복사해서 대입한다.
// 그래서 changeNumber(num1) = 5 가 된다 changeNumber(5)
// changeNumber()를 실행 한다.
// changeNumber(5) 이므로 changeNumber(int num2)의 값은 5이다.
// 따라서 num2 = 5 이다. 하지만 num1과 num2는 완전 다른 변수이다.
// num2 = num2 + 2 를 실행 하면 num2 = 5 +2 이므로 num2는 7이다.
// 그래서 num1은 5이고, num2는 7이다.
// 7을 메서드를 호출 했던 곳으로 돌아간다.
// 왜? return은 메서드를 호출한 곳으로 갑을 돌려주기 때문에
// 그러면 호출한 곳은 num1 = changeNumber(num1); 인데 num1에 7을 복사해서 넣어준다
// 그래서 최종적으로 num1 이 7이 된다