public class KeyCodeDoorLock {
    String code = "0000";
    int attempts = 0;
    boolean locked = true;
    boolean hard_locked = false;

//    public KeyCodeDoorLock() {
//        this.attempts = 0;
//        this.locked = true;
//        this.hard_locked = false;
//    }

    public boolean enter_code(String input) {
        if (this.code.equals(input) && !this.hard_locked) {
            this.locked = false;
            this.attempts = 0;
            return true;
        }
        else {
            this.attempts += 1;
        }
        return false;
    }

    public boolean is_locked() {
        return this.locked;
    }

    public boolean is_hard_locked() {
        if (this.attempts >= 3) {
            this.hard_locked = true;
            this.locked = true;
        }
        return this.hard_locked;
    }

    public boolean reset(String input) {
        if (this.locked == false) {
            this.code = input;
            this.attempts = 0;
            this.locked = true;
            return true;
        }
        else {
             return false;
        }
    }

    public boolean lock() {
        this.locked = true;
        return this.locked;
    }

    public static void main(String[] args) {
        KeyCodeDoorLock lock = new KeyCodeDoorLock();
        lock.enter_code("0000");
        System.out.println(lock.is_locked());
        lock.reset("0001");
        System.out.println();
    }
}
