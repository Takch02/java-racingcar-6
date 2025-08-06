package racingcar.domain;

public enum RandomNumber {

    min(0), max(9), move(4);

    private int number;

    RandomNumber(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }
}
