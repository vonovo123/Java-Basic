package access.poly;

public class CastingName1 {
    public static void main(String[] args) {
        Parent poly = new Child();
        //부모 타입의 변수가 자식 타입의 인스턴스를 참조할 수 있다.
        // 하지만 자식 인스턴스의 기능은 이용할 수 없다.
        //poly.childMethod();
        //다운캐스팅
        Child child = (Child) poly;
        child.childMethod();

        System.out.println(child);
    }
}
