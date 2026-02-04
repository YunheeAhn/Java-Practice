package cond;

// 삼항 연산자 1
public class CondOp1 {
    public static void main(String[] args) {
        int age = 10;
        String status;

        if (age >= 18) {
            status = "Adult";
        } else {
            status = "Not Adult";
        };

        System.out.println(status);

        // 위와 같이 참과 거짓에 따라 status의 변수값이 달라짐
        // 단순히 참과 거짓에 따라 특정 값을 구하는 경우
        // 삼항연산자 or 조건 연산자라고 불리는 ?: 연산자를 사용함

        // CondOp2에서 자세히 알아보자
    }
}
