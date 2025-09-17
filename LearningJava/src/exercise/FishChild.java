package exercise; // 이 파일이 exercise 패키지에 속해 있음을 선언합니다.

// 'extends Fish' 키워드를 통해 Fish 클래스를 상속받습니다.
// 이로써 FishChild는 Fish의 모든 public, protected 멤버(변수와 메서드)를 물려받습니다.
public class FishChild extends Fish {

    // --- 자식 클래스에만 있는 고유한 속성 ---
    // 식용 가능 여부를 저장하는 boolean 타입의 인스턴스 변수입니다.
    private boolean eatable;

    // --- 자식 클래스에만 있는 새로운 메서드 ---

    /**
     * '모래 파기'라는 FishChild만의 고유한 행동을 정의한 메서드입니다.
     * myInfo()는 부모인 Fish 클래스로부터 상속받은 메서드입니다.
     */
    public void digging() {
        // myInfo()를 호출하여 자신의 정보를 포함한 메시지를 출력합니다.
        System.out.println(myInfo() + "가 모래를 파고있습니다.");
    }

    /**
     * private 변수인 eatable의 값을 외부에서 읽을 수 있도록 하는 Getter 메서드입니다.
     * @return 식용 가능 여부 (true 또는 false)
     */
    public boolean isEatable() {
        return eatable;
    }

    /**
     * private 변수인 eatable의 값을 외부에서 변경할 수 있도록 하는 Setter 메서드입니다.
     * @param eatable 새로 설정할 식용 가능 여부 값
     */
    public void setEatable(boolean eatable) {
        this.eatable = eatable;
    }

    /**
     * 물고기가 위험해지는 상황을 표현하는 메서드입니다.
     * 이 메서드는 부모(Fish)로부터 상속받은 protected 변수 'havingPoison'의 값을 true로 변경합니다.
     */
    public void becomeDanger() {
        // 'this.havingPoison'은 Fish 클래스에 정의된 변수이지만,
        // protected 접근 제어자 덕분에 자식 클래스에서 직접 접근하여 수정할 수 있습니다.
        this.havingPoison = true;
    }

    // --- 메서드 오버라이딩(Method Overriding) ---

    /**
     * 부모 클래스(Fish)의 eat 메서드를 재정의합니다.
     * @Override 애너테이션은 이 메서드가 부모의 메서드를 재정의한 것임을 컴파일러에게 알려주는 역할을 합니다.
     * (만약 부모 클래스에 해당 메서드가 없으면 컴파일 오류가 발생하여 실수를 방지할 수 있습니다.)
     * @param food 먹이의 종류
     */
    @Override
    void eat(String food) {
        // 부모의 eat 메서드와는 다른, 자식 클래스만의 새로운 동작을 구현합니다.
        System.out.printf(myInfo() + " 는 %s를 아주 열심히 먹고 있습니다.\n", food);
    }

    // --- 생성자(Constructor) ---

    /**
     * FishChild 객체가 생성될 때 호출되는 생성자입니다.
     */
    FishChild() {
        // 자식 클래스의 생성자가 호출되면, 명시적으로 호출하지 않아도
        // 컴파일러가 자동으로 부모 클래스의 기본 생성자(super())를 가장 먼저 호출합니다.
        // 따라서 "부모 물고기가 만들어지고 있습니다."가 먼저 출력된 후, 아래의 코드가 실행됩니다.
        System.out.println("자식 물고기가 생성되고 있습니다.");
    }
}
