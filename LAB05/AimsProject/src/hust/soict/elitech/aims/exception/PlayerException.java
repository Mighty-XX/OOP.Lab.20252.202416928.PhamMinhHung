package hust.soict.elitech.aims.exception;

// Inherits from java.lang.Exception
public class PlayerException extends Exception {

    // Tự động tạo các Constructor từ lớp cha (Superclass)
    public PlayerException() {
        super();
    }

    public PlayerException(String message) {
        super(message);
    }

    public PlayerException(String message, Throwable cause) {
        super(message, cause);
    }

    public PlayerException(Throwable cause) {
        super(cause);
    }
}