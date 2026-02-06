package loop;

// while 문 2_2
public class While2_2 {
    public static void main(String[] args) {

        // 만약 1이 아닌 다른 수로 변경 하려면?

        int sum = 0;
        int i = 10;

        sum = sum + i;
        System.out.println("i= " + i + " sum= " + sum);

        sum = sum + i;
        System.out.println("i= " + i + " sum= " + sum);

        sum = sum + i;
        System.out.println("i= " + i + " sum= " + sum);

        // 실행 결과
        // i= 10 sum= 10
        // i= 10 sum= 20
        // i= 10 sum= 30


        // i라는 변수로 값을 지정해서 해준다.

        // 그런데 만약
        // i부터 하나씩 증가하는 수를 endNum(마지막 수)까지 더해라 라고 한다면?
        // while2_3에서 자세히 알아보자

    }
}
