package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.RandomNumber;

public class PickNumberService {

    public int pickNumber() {
        int number = Randoms.pickNumberInRange(RandomNumber.min.getNumber(), RandomNumber.max.getNumber());
        return number;
    }

    public boolean isValidNumber(int number) {
        if (number >= RandomNumber.move.getNumber()) {
            return true;
        }
        return false;
    }
}
