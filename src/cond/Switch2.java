package cond;

// switch 문 2
public class Switch2 {
    public static void main(String[] args) {
        int grade = 2;
        int coupon ;

        switch (grade) {
            case 1:
                coupon = 1000;
                break;
            case 2:
                coupon = 2000;
                break;
            case 3:
                coupon = 3000;
                break;
            default:
                coupon = 500;
        }

        System.out.println("등급 : " + grade + " / 발급받은 쿠폰 : " + coupon);
        // 실행 결과 : 등급 : 2 / 발급받은 쿠폰 : 2000


        // 만약 break가 없다면?
        // Switch3에서 자세히 알아보자
    }
}
