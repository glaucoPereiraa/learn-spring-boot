package br.com.starling.helper;

import br.com.starling.exception.UnsupportedMathOperationException;

final public class DoubleHelper {

    public static boolean isNumeric(String number) throws UnsupportedMathOperationException {
        if (number == null || number.isEmpty()) throw new UnsupportedMathOperationException("Please use numbers");
        number = number.replace(",", ".");

        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }

    public static Double parseToDouble(String number) throws UnsupportedMathOperationException {
        if (number == null || number.isEmpty()) throw new UnsupportedMathOperationException("Please use numbers");
        number = number.replace(",", ".");

        return Double.parseDouble(number);
    }
}
