package racingcar.domain;

public class Car {

    private final String carName;
    private final StringBuilder progressBar;
    private int progress;

    public Car(String carName) {
        this.carName = carName;
        this.progressBar = new StringBuilder();
        progress = 0;
    }
    public String getCarName() {
        return carName;
    }
    public int getProgress() {
        return progress;
    }
    public String getProgressBar() {
        return progressBar.toString();
    }
    public void addProgress() {
        this.progress++;
    }
    public void addProgressBar() {
        this.progressBar.append("-");
    }
}
