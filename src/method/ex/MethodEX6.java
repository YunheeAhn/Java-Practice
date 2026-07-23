package method.ex;

//
public class MethodEX6 {
    public static void main(String[] args) {

        int hp = 40;

        hp = heal(hp,30);
        hp = heal(hp,20);
        hp = heal(hp,40);

        System.out.println("최종 HP : " + hp);
    }

    public static int heal(int hp, int amount) {
        hp += amount;

        if(hp > 100) {
            hp = 100;
        }

        System.out.println("포션을 사용 했습니다. 현재 HP : " + hp);

        return hp;
    }
}
