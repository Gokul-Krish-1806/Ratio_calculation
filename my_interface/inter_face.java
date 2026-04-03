package my_interface;

interface InterFace {

    void upi();

    default void method_id() {
        System.out.println("Default method");
    }
}

class Test implements InterFace {

    public void upi() {
        System.out.println("UPI Payment");
    }

    public static void main(String[] args) {
        Test t = new Test();
        t.upi();
        t.method_id();
    }
}


