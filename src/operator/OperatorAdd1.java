package operator;

// 증감 연산자
public class OperatorAdd1 {
    public static void main(String[] args) {
        int a = 0; // a 값 0으로 초기화

        a = a + 1; // a=0 에 1더하기 -> 1 -> 대입연산자로 인해 a=1
        System.out.println("a = " + a);// 1

        a = a + 1; // a=1 에 1더하기 -> 1 -> 대입연산자로 인해 a=2
        System.out.println("a = " + a); //2

        // 증감 연산자 사용법
        ++a; // a=2에 ++로 값을 1 증가 시킴
        System.out.println("a = " + a); // 3


        // 증감 연산자
        // ++(증가), --(감소)
        // 피연산자 앞, 뒤 어디든 위치 할 수 있다.
        // 위치에 따라 수행 시점이 달라진다.
        // ++a -> 전위 증감 연산자
        // a++ -> 후위 증감 연산자
        // OperatorAdd2에서 자세하게 알아보기



    }
}
