package casting;

// 형변환
// 계산과 형변환

public class Casting4 {
    public static void main(String[] args) {
        int div1 = 3 / 2;
        System.out.println("div1 " + div1);
        // div1 1
        // 3 : int / 2 : int => 둘다 int 타입, div1 int타입 => int타입 결과 발생

        double div2 = 3 / 2;
        System.out.println("div2 " + div2);
        // div2 1.0
        // 3 : int / 2 : int => 둘다 int 타입, div2 double타입 => double타입으로 결과 발생
        // 3 / 2 => 1 => (double) 1 => 1.0

        double div3 = 3.0 / 2;
        System.out.println("div3 " + div3);
        // div3 1.5
        // 3.0 : double / 2 : int => double, int타입 => 더 큰 타입인 double로 결과
        // 3.0 / 2 => 3.0 / 2.0 => 1.5

        double div4 = (double) 3 / 2;
        System.out.println("div4 " + div4);
        // div4 1.5
        // (double) 3 / (double) 2 => 둘다 double타입 => double 타입으로 결과
        // 3 / 2 => 3.0 / 2.0 => 1.5


        int a = 3;
        int b = 2;
        double result = (double) a / b;
        System.out.println("result " + result);
        // result 1.5
        // (double) a / (double) b => 3.0 / 2.0 => 1.5


        // 원칙
        // 1. 같은 타입끼리의 계산은 같은 타입의 결과를 낸다.
        // 2. 서로 다른 타입의 계산은 큰 범위로 자동 형변환이 일어난다.
    }
}
