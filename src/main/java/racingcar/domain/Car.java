package racingcar.domain;

public class Car {

    private String carName;
    private int progress;

    public Car(String carName) {
        this.carName = carName;
        progress = 0;
    }
    public String getCarName() {
        return carName;
    }
    public int getProgress() {
        return progress;
    }
}
