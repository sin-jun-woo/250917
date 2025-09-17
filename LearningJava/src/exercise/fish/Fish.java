package exercise.fish;

public class Fish {

    // --- 속성 (인스턴스 변수) ---
    // 이 변수들은 각 Fish 객체마다 개별적으로 가지는 데이터입니다.

    private String sex;   // 성별을 저장하는 변수입니다. private이므로 클래스 외부에서 직접 접근할 수 없습니다.
    protected boolean havingPoison;   // 독의 유무를 저장하는 변수입니다. protected이므로 같은 패키지 또는 상속받은 자식 클래스에서 접근할 수 있습니다.
    private String startSpawningDate;   // 산란 시작 시간을 저장하는 변수입니다. private입니다.
    private String endSpawningDate;    // 산란 종료 시간을 저장하는 변수입니다. private입니다.
    protected String leavingSea;  // 사는 바다(서식지)를 저장하는 변수입니다. protected입니다.

    // --- 행위 (인스턴스 메서드) ---
    // Fish 객체가 수행할 수 있는 동작들입니다.

    /**
     * 먹는 행위를 정의한 메서드입니다.
     * @param food 먹이의 종류
     */
    void eat(String food) {
        // myInfo() 메서드를 호출하여 현재 물고기 정보를 가져온 뒤, 먹는다는 메시지를 출력합니다.
        System.out.printf(myInfo() + " 는 %s를 먹고 있습니다.\n", food);
    }

    /**
     * 수영하는 행위를 정의한 메서드입니다.
     * @param meter 수영한 거리
     */
    void swim(int meter) {
        System.out.println("나는 헤엄칩니다. 미터 : " + meter);
    }

    /**
     * 다른 Fish 객체와 무리 짓는 행위를 정의한 메서드입니다.
     * @param otherfish 함께 무리 지을 다른 Fish 객체
     */
    void makeCrowd(Fish otherfish) {
        System.out.println("나는 다른 물고기와 무리짓습니다.");
    }

    /**
     * 자는 행위를 정의한 메서드입니다. 내부 구현은 비어있습니다.
     */
    void sleep(){}

    /**
     * 현재 물고기 객체의 주요 정보를 문자열 형식으로 만들어 반환하는 메서드입니다.
     * @return 형식화된 물고기 정보 문자열
     */
    String myInfo() {
        // String.format을 사용하여 형식화된 문자열을 생성합니다.
        return String.format("물고기(sex = %s, havingPoison = %b, leavingSea = %s)",
                this.sex, this.havingPoison, this.leavingSea);
    }

    /**
     * myInfo() 메서드가 반환한 문자열을 콘솔에 출력하는 메서드입니다.
     */
    void printMyInfo() {
        System.out.println(myInfo());
    }

    // --- Getter와 Setter ---
    // private으로 선언된 속성(변수)들의 값을 외부에서 안전하게 설정하거나 가져오기 위한 메서드들입니다.

    // sex 변수의 값을 설정하는 Setter 메서드입니다.
    public void setSex(String sex) {
        this.sex = sex;
    }

    // havingPoison 변수의 값을 설정하는 Setter 메서드입니다.
    public void setHavingPoison(boolean havingPoison) {
        this.havingPoison = havingPoison;
    }

    // startSpawningDate 변수의 값을 설정하는 Setter 메서드입니다.
    public void setStartSpawningDate(String startSpawningDate) {
        this.startSpawningDate = startSpawningDate;
    }

    // endSpawningDate 변수의 값을 설정하는 Setter 메서드입니다.
    public void setEndSpawningDate(String endSpawningDate) {
        this.endSpawningDate = endSpawningDate;
    }
    // leavingSea 변수의 값을 설정하는 Setter 메서드입니다.
    public void setLeavingSea(String leavingSea) {
        this.leavingSea = leavingSea;
    }

    // havingPoison 변수의 값을 외부에서 읽을 수 있도록 하는 Getter 메서드입니다.
    public boolean isHavingPoison() {
        return havingPoison;
    }

    // --- 생성자(Constructor) ---
    // 'new Fish()'를 통해 객체를 생성할 때 호출되는 특별한 메서드입니다.

    /**
     * 매개변수가 없는 기본 생성자입니다.
     * 자식 클래스에서 super()를 명시적으로 호출하지 않으면 이 생성자가 자동으로 호출됩니다.
     */
    Fish() {
        // 이 생성자가 호출되면 콘솔에 메시지를 출력합니다.
        System.out.println("부모 물고기가 만들어지고 있습니다.");
    }

    /**
     * 모든 속성을 매개변수로 받아 객체를 초기화하는 생성자입니다. (생성자 오버로딩)
     * 자식 클래스에서 super(...)를 통해 명시적으로 호출할 수 있습니다.
     */
    public Fish(String sex, boolean havingPoison, String startSpawningDate, String endSpawningDate, String leavingSea) {
        this.sex = sex;
        this.havingPoison = havingPoison;
        this.startSpawningDate = startSpawningDate;
        this.endSpawningDate = endSpawningDate;
        this.leavingSea = leavingSea;
    }
}
