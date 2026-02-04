package cond.ex;

// 문제 3
// 환율 계산하기
// 환율은 1달러당 1300원으로 가정

// 달러가 0 미만이면 "잘못된 금액 입니다."
// 달러가 0일 때, " 환전 할 금액이 없습니다.
// 달러가 0 초과일 때 "환전 금액은 (계산된 원화 금액)입니다"
public class Exam3 {
    public static void main(String[] args) {
        int dollar = -1;

        if (dollar < 0) {
            System.out.println("잘못된 금액 입니다.");
        } else if (dollar == 0 ) {
            System.out.println("환전 할 금액이 없습니다.");
        } else {
            int won = dollar * 1300;
            System.out.println("환전 금액은 " + won + "원 입니다.");
        }
    }
}
