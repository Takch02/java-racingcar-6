package racingcar.service;

import racingcar.domain.Car;

import java.util.ArrayList;
import java.util.List;

public class WinnerSearchService {

    public List<String> winnerSearch(List<Car> cars) {
        List<String> winners = new ArrayList<>();
        cars.sort(((o1, o2) -> o2.getProgress() - o1.getProgress()));
        int winnerProgress = cars.get(0).getProgress();

        for (Car car : cars) {
            if (winnerProgress == car.getProgress()) {
                winners.add(car.getCarName());
            }
        }
        return winners;
    }
}
