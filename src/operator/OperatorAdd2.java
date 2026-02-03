package operator;

// 전위 증감 연산자, 후위 증감 연산자
public class OperatorAdd2 {
    public static void main(String[] args) {
        int a = 1;
        int b = 0;


        // 전위
        b = ++a; // a의 값을 먼저 증가 시키고, 그 결과를 b에 대입
        System.out.println("a = " + a + " , b = " + b);
        // 실행 결과 : a = 2 , b = 2

        // a = a + 1;
        // b = a;
        // 와 같다


        // 후위
        a = 1; // a의 값을 다시 1로 지정
        b = 0; // b의 값을 다시 0으로 지정

        b = a++; // a의 현재 값을 b에 먼저 대입 하고, 그 후에 a 값을 증가 시킴
        System.out.println("a = " + a + " , b = " + b);
        // 실행 결과 : a = 2 , b = 1

        // b = a;
        // a = a + 1;
        // 와 같다




        // 증감 연산자의 위치에 따라 결과값이 달라짐


        // 단,
        ++a;
        a++;
        // 위 두가지는 다른 연산이 없기 때문에, 결과가 똑같다


    }
}
