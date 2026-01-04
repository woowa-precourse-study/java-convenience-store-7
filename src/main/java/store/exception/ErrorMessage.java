package store.exception;

public enum ErrorMessage {
    INVALID_INPUT_FORMAT("올바르지 않은 형식으로 입력했습니다. 다시 입력해주세요."),
    INVALID_PRODUCT("존재하지 않는 상품입니다. 다시 입력해주세요."),
    AMOUNT_LIMIT_EXCEEDED("재고 수량을 초과하여 구매할 수 없습니다. 다시 입력해주세요."),
    INVALID_INPUT_ETC("잘못된 입력입니다. 다시 입력해주세요."),

    NOT_EMPTY_VALUE("입력이 비어있습니다.(공백도 빈값으로 봄)"),
    NOT_INTEGER_FORMAT("숫자 형식이 아닙니다."),
    INPUT_LIMIT_EXCEEDED("입력 횟수를 초과했습니다."),
    INVALID_ENUM("해당 enum 값이 존재하지 않습니다.");

    private final String message;
    private static final String prefix_message = "[ERROR] ";

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return prefix_message + message;
    }

}

