package racingcar.service;

import camp.nextstep.edu.missionutils.Console;

public class AttemptsNumberService {

    public String writeAttemptsNumber() {
        String number = Console.readLine();
        return number;
    }

    private boolean isValidNumber(String stringNumber) {
        if (stringNumber.matches("\\d+")) {  // 음수를 입력하면 false, 0 ~ 9 숫자만 true
            return true;
        }
        return false;
    }

    private int formatNumber(String stringNumber) {
        int number;
        if (isValidNumber(stringNumber) == true) {
            number = Integer.parseInt(stringNumber);
            return number;
        }
        throw new IllegalArgumentException();
    }

    public int notNegativeNumber(String stringNumber) {
        int number = formatNumber(stringNumber);
        if (number > 0) {
            return number;
        }
        throw new IllegalArgumentException();
    }
}
