package variable;

// 변수 초기화를 안 했을 경우
public class Var6 {
    public static void main(String[] args) {
        int a;
        // System.out.println(a);

        // 실행을 돌려보면
        // java: variable a might not have been initialized
        // 위와 같은 에러 메세지가 나온다 => 컴파일 에러
        // 이유 :
            // 컴퓨터에서는 어떠한 값들이 계속 저장됨,
            // 변수를 선언하면 메모리 상의 어떤 공간을 차지하고 사용함.
            // 그런데 그 공간에 기존에 어떤 값이 있었는지는 아무도 모름.
            // 따라서 초기화를 하지 않으면 이상한 값이 출력 될 수 있다.
        // 이러한 문제 때문에 자바는 초기화를 강제하고 있다.
        // 컴파일 에러는 자바 문법에 맞지 않는 경우 발생

        // 주석처리 한 이유 : 다른 파일들을 실행 할 때 컴파일 에러 발생 함
    }
}
