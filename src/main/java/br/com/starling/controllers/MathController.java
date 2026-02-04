package br.com.starling.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.starling.exception.UnsupportedMathOperationException;
import br.com.starling.helper.DoubleHelper;

@RestController
@RequestMapping("/math")
public class MathController {

    @GetMapping("/sum/{firstNumber}/{secondNumber}")
    public Double sum(
        @PathVariable(value = "firstNumber") String firstNumber,
        @PathVariable(value = "secondNumber") String secondNumber
    ) throws UnsupportedMathOperationException {
        if (!DoubleHelper.isNumeric(firstNumber) || !DoubleHelper.isNumeric(secondNumber)) {
            throw new UnsupportedMathOperationException("Please use numbers");
        }

        return DoubleHelper.parseToDouble(firstNumber) + DoubleHelper.parseToDouble(secondNumber);
    }

}
