package exercise; // 이 파일이 exercise 패키지에 속해 있음을 선언합니다.


public class SeaSituation {
    // 자바 애플리케이션의 시작점인 main 메서드입니다.
    public static void main(String[] args) {
        // 1. 부모 클래스인 Fish 타입의 객체(fish1)를 생성합니다.
        // "부모 물고기가 만들어지고 있습니다."가 출력됩니다.
        Fish fish1 = new Fish();
        // fish1 객체의 속성을 설정합니다.
        fish1.setSex("Male");       // 성별 설정
        fish1.setLeavingSea("동해"); // 서식지 설정
        fish1.setHavingPoison(false); // 독성 여부 설정

        // 2. 자식 클래스인 FishChild 타입의 객체(fish2)를 생성합니다.
        // 상속 관계에 따라 부모 생성자가 먼저 호출되고, 그 다음 자식 생성자가 호출됩니다.
        // "부모 물고기가 만들어지고 있습니다." -> "자식 물고기가 생성되고 있습니다." 순으로 출력됩니다.
        FishChild fish2 = new FishChild();
        // fish2 객체의 속성을 설정합니다. 이 메서드들은 부모인 Fish 클래스로부터 상속받은 것입니다.
        fish2.setSex("Female");
        fish2.setLeavingSea("서해");
        fish2.setHavingPoison(false);

        // 3. 각 객체의 정보를 출력합니다.
        // fish1은 Fish 클래스의 printMyInfo 메서드를 호출합니다.
        fish1.printMyInfo();
        // fish2는 Fish 클래스로부터 상속받은 printMyInfo 메서드를 호출합니다.
        fish2.printMyInfo();

        // 4. 자식 클래스(FishChild)에만 정의된 메서드를 호출합니다.
        fish2.digging(); // "모래를 파고 있습니다." 메시지 출력
        // fish2의 식용 가능 여부를 true로 설정합니다.
        fish2.setEatable(true);
        // fish2의 식용 가능 여부를 가져와 출력합니다. (true 출력)
        System.out.println(fish2.isEatable());

        // 5. 자식 클래스에 정의된 becomeDanger 메서드를 호출합니다.
        // 이 메서드는 부모로부터 상속받은 havingPoison 변수를 true로 변경합니다.
        fish2.becomeDanger();
        // 변경된 독성 여부를 출력합니다. (true 출력)
        System.out.println("독성 여부 : " + fish2.isHavingPoison());

        // 6. eat 메서드 호출을 통해 메서드 오버라이딩(재정의) 동작을 확인합니다.
        // fish1은 부모(Fish) 클래스에 정의된 eat 메서드를 호출합니다.
        fish1.eat("새우");
        // fish2는 자식(FishChild) 클래스에서 재정의(@Override)한 eat 메서드를 호출합니다.
        // 따라서 부모의 메서드와 다른 내용이 출력됩니다.
        fish2.eat("새우");

    }
}
