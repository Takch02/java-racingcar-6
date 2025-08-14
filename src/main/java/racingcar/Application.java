package racingcar;

import racingcar.controller.GameController;
import racingcar.controller.InputController;
import racingcar.service.AttemptsNumberService;
import racingcar.service.CarNameService;
import racingcar.service.PickNumberService;
import racingcar.view.GameMessageView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        CarNameService carNameService = new CarNameService();
        AttemptsNumberService attemptsNumberService = new AttemptsNumberService();
        PickNumberService pickNumberService = new PickNumberService();
        GameMessageView view = new GameMessageView();

        InputController inputController = new InputController(carNameService, attemptsNumberService);
        GameController gameController = new GameController(inputController, pickNumberService, view);

        gameController.play();


    }
}
