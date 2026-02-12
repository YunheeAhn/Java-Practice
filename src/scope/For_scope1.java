package scope;

// for문 2
public class For_scope1 {
    public static void main(String[] args) {
        int sum = 0;
        int endNum = 3;

        for (int i = 1; i < endNum; i++) {
            sum = sum + i;
            System.out.println("i= " + i + " sum= " + sum);
        }
        // 실행 결과
        // i= 1 sum= 1
        // i= 2 sum= 3

        // for문의 경우 i의 스코프가 for문 안으로 한정
        // for문을 사용하여 스코프의 범위를 제한 하는 것이
        // 메모리 사용과 유지보수 관점에서 더 좋은 방향

        // While_scope1 과 비교해보자
    }
}
