package exercise.fish; // 이 파일이 exercise.fish 패키지에 속해 있음을 선언합니다.

public class SeaSituation {
    // 자바 애플리케이션의 시작점인 main 메서드입니다.
    public static void main(String[] args) {

        // --- 1. 자식 클래스 객체 생성 및 메서드 호출 ---
        // FishChild 타입의 객체(fishChild)를 기본 생성자로 생성합니다.
        // 이 때, 부모(Fish) 생성자 -> 자식(FishChild) 생성자 순으로 호출됩니다.
        FishChild fishChild = new FishChild();
        // 부모로부터 상속받은 setSex 메서드를 호출하여 성별을 설정합니다.
        fishChild.setSex("Male");
        // 자식 클래스에만 있는 setEatable 메서드를 호출하여 식용 가능 여부를 설정합니다.
        fishChild.setEatable(true);
        // 부모로부터 상속받은 setLeavingSea 메서드를 호출하여 서식지를 설정합니다.
        fishChild.setLeavingSea("동해");

        // 자식 클래스에서 오버라이딩(재정의)된 myInfo 메서드가 포함된 printMyInfo를 호출하여 정보를 출력합니다.
        fishChild.printMyInfo();

        // --- 2. 생성자 오버로딩을 이용한 객체 생성 (1) ---
        // 3개의 인자를 받는 오버로딩된 생성자를 사용하여 FishChild 객체(fishChild2)를 생성합니다.
        // 이 생성자는 내부적으로 부모(Fish)의 생성자를 호출(super(...))하여 부모의 속성도 함께 초기화합니다.
        FishChild fishChild2 = new FishChild("Female", true, "서해");
        // fishChild2의 정보를 출력합니다.
        fishChild2.printMyInfo();

        // --- 3. 생성자 오버로딩을 이용한 객체 생성 (2) ---
        // 2개의 인자를 받는 오버로딩된 생성자를 사용하여 FishChild 객체(fishChild3)를 생성합니다.
        // 이 생성자는 내부적으로 super.leavingSea를 직접 설정합니다.
        FishChild fishChild3 = new FishChild(true, "서해");
        // fishChild3의 정보를 출력합니다.
        fishChild3.printMyInfo();

        // --- 4. 부모와 자식의 필드(변수)를 함께 사용하는 예시 ---
        // FishChild 객체(fishChild4)를 기본 생성자로 생성합니다.
        FishChild fishChild4 = new FishChild();
        // 부모로부터 상속받은 leavingSea 필드를 설정합니다.
        fishChild4.setLeavingSea("동해");
        // 자식 클래스에만 있는 leavingSeaChild 필드를 설정합니다.
        fishChild4.setLeavingSeaChild("서해");

        // 자식 클래스에 정의된 printSea 메서드를 호출합니다.
        // 이 메서드는 부모의 leavingSea(super.leavingSea)와 자식의 leavingSeaChild를 모두 출력하여
        // 부모와 자식의 필드를 구분해서 사용하는 방법을 보여줍니다.
        fishChild4.printSea();

        // --- 5. 다형성(Polymorphism)과 메서드 오버라이딩(Overriding) 확인 ---
        // '핵심 타입' 주석 부분은 객체 지향의 중요한 개념인 다형성을 보여줍니다.

        // 타입선언: 부모(Fish), 인스턴스화: 부모(Fish)
        // 가장 일반적인 형태의 객체 생성입니다.
        Fish fish1 = new Fish();
        // fish1은 Fish 클래스에 정의된 eat 메서드를 호출합니다.
        fish1.eat("새우");

        // 타입선언: 부모(Fish), 인스턴스화: 자식(FishChild)
        // 이것이 다형성의 핵심입니다. 부모 타입의 참조 변수로 자식 타입의 객체를 가리킬 수 있습니다.
        Fish fish2 = new FishChild();
        // fish2는 Fish 타입으로 선언되었지만, 실제 인스턴스는 FishChild입니다.
        // 따라서 호출되는 eat 메서드는 FishChild에서 오버라이딩(재정의)한 메서드입니다.
        fish2.eat("새우");

        // 타입선언: 자식(FishChild), 인스턴스화 : 자식(FishChild)
        // 자식 타입의 참조 변수로 자식 객체를 가리키는 일반적인 형태입니다.
        FishChild fish3 = new FishChild();
        // fish3는 당연히 FishChild 클래스의 eat 메서드를 호출합니다.
        fish3.eat("새우");

        // 타입선언: 자식(FishChild), 인스턴스화: 부모(Fish) => 컴파일 오류 발생
        // 자식 타입의 참조 변수로 부모 객체를 가리킬 수는 없습니다.
        // (자식은 부모의 모든 것을 알지만, 부모는 자식의 새로운 기능을 모르기 때문입니다.)
//        FishChild fish4 = new Fish();

    }
}
