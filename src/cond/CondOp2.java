package cond;

// 삼항 연산자2
public class CondOp2 {
    public static void main(String[] args) {
        int age = 19;
        String staus =  (age >= 18) ? "성인" : "미셩년자";

        System.out.println("age = " + age + ", status = " + staus);
        // 실행 결과
        // age = 19, status = 성인


        // 삼항 연산자
        // (조건) ? 참_표현식 : 거짓_표현식
        // 항이 3개라는 뜻- 조건, 참_표현식, 거짓_표현식

    }
}
