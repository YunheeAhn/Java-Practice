package cond;

// 자바 14이상에서 사용되는 switch문
public class Switch4 {
    public static void main(String[] args) {
        int grade = 2;

        int coupon = switch (grade) {
            case 1 -> 1000;
            case 2 -> 1000;
            case 3 -> 1000;
            default -> 500;
        };
        System.out.println("발급받은 쿠폰 : " + coupon);

        // 기존 switch문과의 차이
        // -> 를 사용
        // 선택된 데이터를 반환
    }
}
