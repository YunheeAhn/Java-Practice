package scope;

// 지역스코프 2
public class Scope2 {
    public static void main(String[] args) {
        int m = 10;

        for(int i = 0; i < 2; i++) {
            System.out.println("for m : " + m);
            System.out.println("for i : " + i);
        }
        // 실행 결과
        // for m : 10
        // for i : 0
        // for m : 10
        // for i : 1

        // for문으로 바뀌었을 뿐 if문 예제와 비슷함
        // 정수 i 변수는 for 문 안에서만 사용 가능
        // 정수 m 변수는 main 코드 블록 안에서 사용 가능

    }
}

