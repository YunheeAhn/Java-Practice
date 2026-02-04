package cond.ex;

// 문제 5
// 학점에 따른 성취도 switch 문으로 작성

// A : 탁월한 성과 입니다.
// B : 좋은 성과 입니다.
// C : 준수한 성과 입니다.
// D : 향상이 필요 합니다.
// F : 불합격입니다.
// 그 외 : 잘못된 학점 입니다.

public class Exam5 {
    public static void main(String[] args) {
        String grade = "A";

        switch(grade) {
            case "A" :
                System.out.println("탁월한 성과 입니다.");
                break;
            case "B" :
                System.out.println("좋은 성과 입니다.");
                break;
            case "C" :
                System.out.println("준수한 성과 입니다.");
                break;
            case "D" :
                System.out.println("향상이 필요 합니다.");
                break;
            case "F" :
                System.out.println("불합격입니다.");
                break;

            default:
                System.out.println("잘못된 학점 입니다.");
        }
    }
}
