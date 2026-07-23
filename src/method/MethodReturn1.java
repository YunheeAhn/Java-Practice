package method;

public class MethodReturn1 {
    public static void main(String[] args) {

    boolean result = add(2); // 반환 값
        System.out.println(result);
    }

    public static boolean add(int i) {
        if(i % 2 == 1) {
            return true;
        } else {
            return false;
        }
    }

    // int를 2로 나눴을 때 나머지가 1 인 경우 true로 반환하는 경우밖에 없음
    // 만약 else {} 가 없다면 반환 하는게 없음 -> 이렇게 되면 add(2) 일 때 나머지가 0이 되기 때문에 거짓이라 반환하는게 없음
    // 만에 하나라도 반환하지 않는 경우가 생기면 안됨, 항상 리턴을 하는게 보장이 되어야 함
    // -> 컴파일 오류가 생김
}