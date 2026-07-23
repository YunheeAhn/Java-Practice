package method;

// Method1
public class Method1 {
    public static void main(String[] args) {
        //계산1
        int a = 1;
        int b = 2;

        System.out.println(a + "+" + b + "연산수행");
        int sum1 = a + b;
        System.out.println("결과1 출력 : " + sum1);


        //계산2
        int x = 10;
        int y = 20;

        System.out.println(x + "+" + y + "연산수행");
        int sum2 = a + b;
        System.out.println("결과2 출력 : " + sum2);
    }
}

// 위 코드는 같은 코드를 여러번 반복해서 사용 하는중임
// 나중에 문제 생기면 비슷한건 다 찾아서 수정해야 함
// 그러면 이런 문제를 해결하려면?
