package access.poly.pay;

public class Bad implements Pay{
    @Override
    public boolean pay(int amount) {
        System.out.println("bad pay");
        return false;
    }
}
