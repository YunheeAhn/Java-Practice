package cond;

// switch 문 1
public class Switch1 {
    public static void main(String[] args) {
        int grade = 2;

        int coupon;
        if(grade == 1) {
            coupon = 1000;
        } else if (grade ==2) {
            coupon = 2000;
        } else if (grade == 3) {
            coupon = 3000;
        } else {
            coupon = 500;
        }

        System.out.println("등급 : " + grade + " / 발급받은 쿠폰 : " + coupon);

        // if문을 조금 더 편리하게 사용할 수 있는 방법으로
        // switch 문을 사용한다.
        // 참고 : if문은 비교 연산자 사용, switch문은 단순히 값이 같은지 비교

        // Switch2에서 자세히 알아보자
    }
}
