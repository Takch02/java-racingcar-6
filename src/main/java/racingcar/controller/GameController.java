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
    private final GameMessageView view;

    public GameController(InputController inputController, PickNumberService pickNumberService, GameMessageView view) {
        this.pickNumberService = pickNumberService;
        this.inputController = inputController;
        this.view = view;
    }

    public void play() {
        WinnerSearchService winnerSearchService = new WinnerSearchService();
        view.startMessage();
        List<Car> carList = inputController.carNames();  // 일급 컬렉션 이용할 생각을...
        view.attemptMessage();
        int attempts = inputController.attempts();

        for (int i = 0; i < attempts; i++) {
            playOneAttempt(carList);
        }
        List<String> winners = winnerSearchService.winnerSearch(carList);
        view.winnerMessage(winners);
    }

    public void playOneAttempt (List<Car> carList) {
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
