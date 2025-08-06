package racingcar.service;

import camp.nextstep.edu.missionutils.Console;
import racingcar.controller.InputController;
import racingcar.domain.Car;

import java.util.ArrayList;
import java.util.List;

public class CarNameService {

    public String writeCarName() {
        String cars = Console.readLine();
        return cars;
    }

    public List<Car> splitCarName(String cars) {
        List<Car> carNameList = new ArrayList<>();
        String[] splitName = cars.split(",");
        for (String name : splitName) {
            if (isValidName(name) == false) {
                throw new IllegalArgumentException();
            }
            carNameList.add(new Car(name));
        }
        return carNameList;
    }

    private boolean isValidName(String carName) {
        String reducingBlank = carName.trim();  // 앞 뒤 공백 제거
        if (reducingBlank.length() > InputController.CAR_NAME_LENGTH) { // 이름의 크기가 5보다 크다면 에러
            return false;
        }
        return true;
    }
}
