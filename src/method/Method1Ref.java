package method;

// Method2
// 자바에서는 함수를 메서드라고함
// 정확히는 함수의 한 종류임
public class Method1Ref {
    public static void main(String[] args) {
        //계산1
        int sum1 = add(5, 10);
        System.out.println("결과1 출력 : " + sum1);

        System.out.println("----------------");

        //계산2
        int sum2 = add(10,20);
        System.out.println("결과2 출력 : " + sum2);

        System.out.println("----------------");

        // 만약 나 반환 값 필요없어! 인 경우?
        // = 답(sum)은 몰라도 돼 호출만 하고 싶어
        add(100, 200);
        // -> 그러면 메서드가 void이면 안됨
    }

    // add 메서드
    public static int add(int a, int b) { // -> 메서드 선언(메서드이름, 반환타입, 파라미터(매개변수 a, b))
        // 메서드 본문
        // 메서드가 수행해야 하는 코드 블록, 순서대로 실행됨
        System.out.println(a + "+" + b + " -> 연산수행");
        int sum = a + b;
        return sum; // 매서드 본문을 실행 한 결과 반환
    }
    // -> 메서드를 정의 한다고 표현.
}

// 중복 제거, 코드 깔끔해짐

// 메서드 호출과 용어정리
// 호출 할 때는 메서드에 넘기는 값과 매개변수 타입이 맞아야 함
// ex) 호출 : call("hello",20) / 매개변수 : int call(String str, int age)
// ** 호출시 넘기는 값 : 인수(인자), Argument -> "hello", 20
// ** 메서드 정의 할 때 선언하는 변수 : 매개변수 -> String str, int age