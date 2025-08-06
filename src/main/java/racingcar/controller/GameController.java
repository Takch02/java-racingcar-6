package racingcar.controller;

import racingcar.domain.Attempt;
import racingcar.domain.Car;
import racingcar.service.PickNumberService;
import racingcar.view.GameMessageView;

import java.util.List;

public class GameController {

    private final InputController inputController;
    private final PickNumberService pickNumberService;

    public GameController(InputController inputController,  PickNumberService pickNumberService) {
        this.pickNumberService = pickNumberService;
        this.inputController = inputController;
    }

    public void play() {
        GameMessageView view = new GameMessageView();
        try {
            view.startMessage();
            List<Car> carList = inputController.carNames();
            view.attemptMessage();
            int attempts = inputController.attempts();

            for (int i = 0; i < attempts; i++) {
                playOneAttempt(carList);
            }

        } catch (IllegalArgumentException e) {
            view.inputError();
        }
    }

    public void playOneAttempt (List<Car> carList) {
        GameMessageView view = new GameMessageView();
        for (Car car : carList) {
            int randomNumber = pickNumberService.pickNumber();
            if (pickNumberService.isValidNumber(randomNumber) == true) {
                car.addProgress();
                car.addProgressBar();
                view.executionResult(car);
            }
        }
        view.indent();
    }
}
