package racingcar.domain;

public enum GameMessage {
    startMessage("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)"),
    attemptMessage("시도할 회수는 몇회인가요?"),
    winnerMessage("최종 우승자 : "),
    inputError("입력값이 잘못된 형식이에요.");

    private String message;

    GameMessage(String message) {
        this.message = message;
    }
    public String getMessage() {
        return message;
    }
}
