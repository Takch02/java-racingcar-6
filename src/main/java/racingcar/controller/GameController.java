package racingcar.controller;

import racingcar.domain.Attempt;
import racingcar.domain.Car;
import racingcar.service.PickNumberService;
import racingcar.service.WinnerSearchService;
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
        WinnerSearchService winnerSearchService = new WinnerSearchService();
        try {
            view.startMessage();
            List<Car> carList = inputController.carNames();
            view.attemptMessage();
            int attempts = inputController.attempts();

            for (int i = 0; i < attempts; i++) {
                System.out.println((i + 1) + "번째");
                playOneAttempt(carList);
            }
            List<String> winners = winnerSearchService.winnerSearch(carList);
            view.winnerMessage(winners);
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
            }
            view.executionResult(car);
        }
    }
}
