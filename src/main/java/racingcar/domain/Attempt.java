package racingcar.domain;

public enum Attempt {
    error(-1),;

    private int number;

    Attempt(int number) {
        this.number = number;
    }
    public int getNumber() {
        return number;
    }
}
