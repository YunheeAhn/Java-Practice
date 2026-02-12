package scope;

// 지역스코프 3_2

public class Scope3_2 {
    public static void main(String[] args) {
        // 스코프 존재 이유

        int m = 10;

        if(m > 0) {
            int temp = m * 2;
            System.out.println("temp = " + temp);
        }

        // temp는 if문 코드 블록 안으로 스코프가 줄어들었음
        // 이로인해 효율적인 메모리 사용, 유지보수에 용이해짐

        // For_scope1 과 While_scope1 두가지를 비교해보자

        // 좋은 프로그램은 무한한 자유가 있는 것보단 적절한 제약이 있는 프로그램이다
    }
}
