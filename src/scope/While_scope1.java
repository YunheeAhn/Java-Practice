package scope;

// while 문 2_3
public class While_scope1 {
    public static void main(String[] args) {

        // i부터 하나씩 증가하는 수를 endNum(마지막 수)까지 더해라 라고 한다면?
        int sum = 0;
        int i = 1;
        int endNum = 3;

        while(i <= endNum) {
            sum = sum + i;
            System.out.println("i= " + i + " sum= " + sum);
            i++;
        }

        // 실행 결과
        // i=1 sum= 1
        // i=2 sum= 3
        // i=3 sum= 6

        // 변수 i의 스코프가 main() 메서드 전체가 됨
        // for문에 비해서 메모리를 비효율적으로 사용하고, 유지보수적 관점에서 좋지 않음
        // For_scope1 과 비교해보자
    }
}
