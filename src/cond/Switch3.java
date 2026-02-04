package cond;

// switch 문 3
public class Switch3 {
    public static void main(String[] args) {
        int grade = 2;
        int coupon ;

        switch (grade) {
            case 1:
                coupon = 1000;
                break;
            case 2:
                coupon = 2000;
            case 3:
                coupon = 3000;
                break;
            default:
                coupon = 500;
        }

        // 만약 case :1 에 break가 빠져있다면?

        System.out.println("등급 : " + grade + " / 발급받은 쿠폰 : " + coupon);
        // 실행 결과 : 등급 : 2 / 발급받은 쿠폰 : 3000
        // break를 통해 switch문을 빠져 나와야 하는데,
        // 다음 case 3의 코드를 실행


        // if문 vs switch 문
        // switch 조건식을 넣는 부분 -> 단순히 값만 넣음, 조건식 X
        // case와 같은지만 체크 할 수 있음.
        // if문은 참 거짓의 결과가 나오는 조건식을 자유롭게 사용

        // switch 문 없이 if문만 사용해도 됨.
        // 단, 특정 값에 따라 코드를 실행 할 경우
        // switch문을 사용하면 if문 보다 간결한 코드 작성이 가능
    }
}
