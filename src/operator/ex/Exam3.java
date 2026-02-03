package operator.ex;

// 문제 3
// int 변수 score 선언
// score 가 80점 이상이고, 100점 이하면 true 출력 하고 아니면 false출력
public class Exam3 {
    public static void main(String[] args) {
        int score = 101;

        boolean result = score >= 80 && score <= 100;
        System.out.println(result);
    }
}
