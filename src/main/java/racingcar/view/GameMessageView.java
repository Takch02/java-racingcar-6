package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.GameMessage;

import java.util.List;

public class GameMessageView {

    public void startMessage() {
        System.out.println(GameMessage.startMessage.getMessage());
    }
    public void attemptMessage() {
        System.out.println(GameMessage.attemptMessage.getMessage());
    }
    public void executionResult(Car car) {
        System.out.println(car.getCarName() + " : " + car.getProgressBar());
    }
    public void indent() {
        System.out.println("\n");
    }
    public void winnerMessage(List<String> winners) {
        String winnerString = winnerFormat(winners);
        System.out.println(winnerString);
    }
    public void inputError() {
        System.out.println(GameMessage.inputError.getMessage());
    }
    private String winnerFormat(List<String> winners) {
        StringBuilder sb = new StringBuilder();
        sb.append(GameMessage.winnerMessage.getMessage());
        for (int i = 0; i < winners.size(); i++) {
            sb.append(winners.get(i));
            if (i != winners.size() - 1) {  // 마지막 우승자는 쉼표 X
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}
