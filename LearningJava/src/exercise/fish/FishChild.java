package exercise.fish; // 이 파일이 exercise.fish 패키지에 속해 있음을 선언합니다.

// 'extends Fish' 키워드를 통해 Fish 클래스를 상속받습니다.
// 이로써 FishChild는 Fish의 모든 public, protected 멤버(변수와 메서드)를 물려받습니다.
public class FishChild extends Fish{

    // --- 자식 클래스에만 있는 고유한 속성(필드) ---
    private boolean eatable; // 식용 가능 여부를 저장하는 변수입니다.
    protected String leavingSeaChild; // 자식 물고기의 출신 바다를 저장하는 변수입니다.

    // --- 자식 클래스에만 있는 새로운 메서드 ---
    /**
     * '모래 파기'라는 FishChild만의 고유한 행동을 정의한 메서드입니다.
     */
    public void digging() {
        // myInfo()를 호출하여 자신의 정보를 포함한 메시지를 출력합니다.
        // 이 때 호출되는 myInfo()는 아래에서 재정의(오버라이딩)된 자식 클래스의 메서드입니다.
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
     * 부모(Fish)로부터 상속받은 protected 변수 'havingPoison'의 값을 true로 변경합니다.
     */
    public void becomeDanger() {
        this.havingPoison = true;
    }

    /**
     * 부모와 자식의 출신 바다 정보를 함께 출력하는 메서드입니다.
     */
    void printSea() {
        // this.leavingSeaChild는 자식 클래스 자신의 필드를 가리킵니다.
        // super.leavingSea는 부모 클래스(Fish)의 leavingSea 필드를 명시적으로 가리킵니다.
        System.out.println(myInfo() + " 는 " + this.leavingSeaChild + "바다 출신이고, " + "부모 물고기는 " + super.leavingSea + " 바다 출신이야.");
    }

    /**
     * 자식 클래스의 leavingSeaChild 필드 값을 설정하는 Setter 메서드입니다.
     * @param leavingSeaChild 새로 설정할 자식 물고기의 출신 바다 값
     */
    public void setLeavingSeaChild(String leavingSeaChild) {
        this.leavingSeaChild = leavingSeaChild;
    }


    // --- 메서드 오버라이딩(Method Overriding) ---

    /**
     * 부모 클래스(Fish)의 eat 메서드를 재정의합니다.
     * @Override 애너테이션은 이 메서드가 부모의 메서드를 재정의한 것임을 명시합니다.
     * @param food 먹이의 종류
     */
    @Override
    void eat(String food) {
        // 부모의 eat 메서드와는 다른, 자식 클래스만의 새로운 동작을 구현합니다.
        System.out.printf(myInfo() + " 는 %s를 아주 열심히 먹고 있습니다.\n", food);
    }

    /**
     * 부모 클래스(Fish)의 myInfo 메서드를 재정의합니다.
     * @return 부모 정보에 자식 정보를 추가한 새로운 정보 문자열
     */
    @Override
    String myInfo() {
        // super.myInfo()를 통해 부모 클래스의 원본 myInfo() 메서드를 호출하여 그 결과를 가져옵니다.
        // 그리고 그 뒤에 자식 클래스만의 정보(eatable, leavingSeaChild)를 추가하여 반환합니다.
        return super.myInfo() + " 는 부모 물고기, " + String.format("자식 물고기(eatable = %b, leavingSea = %s)\n", this.eatable, this.leavingSeaChild);
    }


    // --- 생성자(Constructor) ---

    /**
     * 매개변수가 없는 기본 생성자입니다.
     */
    FishChild() {
        // 주석 설명: 자식 클래스 생성자에서는 가장 먼저 부모 클래스의 생성자를 호출해야 합니다.
        // 명시적으로 super(...)를 호출하지 않으면, 컴파일러가 자동으로 부모의 기본 생성자인 super()를 삽입합니다.
        // 따라서 "부모 물고기가 만들어지고 있습니다."가 먼저 출력됩니다.
        System.out.println("자식 물고기가 생성되고 있습니다.");
    }

    /**
     * 생성자 오버로딩: 식용 여부와 출신 바다를 받아 초기화하는 생성자입니다.
     * @param eatable 식용 가능 여부
     * @param leavingSea 출신 바다
     */
    public FishChild(boolean eatable, String leavingSea) {
        this.eatable = eatable;
        // 주석 설명: '쉐도잉(shadowing) 현상'이란, 자식 클래스에 부모와 같은 이름의 변수가 있을 때
        // 자식 클래스 내에서는 자식의 변수가 부모의 변수를 가리는 현상을 말합니다.
        // 여기서는 this.leavingSea가 부모로부터 상속받은 leavingSea를 가리키므로 쉐도잉은 아니지만,
        // super 키워드를 사용해 부모의 필드임을 명확히 할 수 있습니다.
        super.leavingSea = leavingSea;
    }

    /**
     * 생성자 오버로딩: 성별, 식용 여부, 출신 바다를 받아 초기화하는 생성자입니다.
     * @param sex 성별
     * @param eatable 식용 가능 여부
     * @param leavingSea 출신 바다
     */
    FishChild(String sex, boolean eatable, String leavingSea) {
        // super(...)를 사용하여 부모 클래스(Fish)의 매개변수가 있는 생성자를 명시적으로 호출합니다.
        // 이를 통해 부모 클래스의 필드들을 초기화합니다.
        super(sex, false, "2022", "2022", leavingSea);
        // 자식 클래스 자신의 필드를 초기화합니다.
        this.eatable = eatable;
    }
}
