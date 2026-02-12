package scope;

// 지역 스코프 1
public class Scope1 {
    public static void main(String[] args) {
        // 지역변수
        // 의미 : 변수가 선언 된 코드블록 안에서만 사용하는 변수

        int m = 10;
        // main 안에서 실행-종료

        if(true) {
            int x = 20;
            // if문 안에서 실행-종료

            System.out.println("if m : " + m);
            System.out.println("if x : " + x);

            // if m : 10
            // if x : 20
        }

        // System.out.println("if x : " + x);
        // 정수 x 변수는 if 문 밖에선 실행 할 수 없음
        // 오류 메세지 :
        // java: cannot find symbol
        // symbol:   variable x
        // location: class scope.Scope1
    }
}

//
