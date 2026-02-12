package scope;

// 지역스코프 3_1

public class Scope3_1 {
    public static void main(String[] args) {
        // 스코프 존재 이유

        int m = 10;
        int temp = 0;
        if(m > 0) {
            temp = m * 2;
            System.out.println("temp = " + temp);
        }

        // 위 코드를 보면
        // 정수형 변수 temp는 if문 안에서만 사용이 됨
        // 선언 위치는 if문 밖
        // 이 경우 비효율적인 메모리 사용
        // 코드의 복잡성을 증가 시킴

        // 따라서 효율적인 메모리 사용과 코드의 간결성을 위해
        // 스코프가 필요함

        // Scope3_2에서 자세히 알아보자
    }
}
