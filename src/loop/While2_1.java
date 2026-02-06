package loop;

// while 문 2_1
public class While2_1 {
    public static void main(String[] args) {

        // 1부터 하나씩 증가하는 수 3번 더하기

        int sum = 0;

        sum = sum + 1;
        System.out.println("i= " + 1 + " sum= " + sum);

        sum = sum + 2;
        System.out.println("i= " + 2 + " sum= " + sum);

        sum = sum + 3;
        System.out.println("i= " + 3 + " sum= " + sum);


        // 실행 결과
        // i= 1 sum= 1
        // i= 1 sum= 2
        // i= 1 sum= 3

        // 만약 1이 아닌 다른 수로 변경 하려면?
        // while2_2에서 자세히 알아보자

    }
}
