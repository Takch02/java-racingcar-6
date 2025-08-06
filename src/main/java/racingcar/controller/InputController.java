package racingcar.controller;

import racingcar.domain.Attempt;
import racingcar.domain.Car;
import racingcar.service.AttemptsNumberService;
import racingcar.service.CarNameService;

import java.util.List;

public class InputController {
    public static int CAR_NAME_LENGTH = 5;
    private final CarNameService carNameService;
    private final AttemptsNumberService attemptsNumberService;

    public InputController(CarNameService carNameService, AttemptsNumberService attemptsNumberService) {
        this.carNameService = carNameService;
        this.attemptsNumberService = attemptsNumberService;
    }

    public List<Car> carNames() {
        String writeCarName = carNameService.writeCarName();
        List<Car> carsList = carNameService.splitCarName(writeCarName);
        return carsList;

    }

    public int attempts() {
        String writeAttempts = attemptsNumberService.writeAttemptsNumber();
        int attempts = attemptsNumberService.notNegativeNumber(writeAttempts);
        return attempts;
    }
}
