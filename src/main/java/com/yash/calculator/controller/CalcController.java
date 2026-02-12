package com.yash.calculator.controller;

import com.yash.calculator.model.Calculation;
import com.yash.calculator.repository.CalcRepository;
import org.mariuszgromada.math.mxparser.Expression;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CalcController {

    @Autowired
    private CalcRepository repository;

    @PostMapping("/calculate")
    public Map<String, String> calculate(@RequestBody Map<String, String> request) {
        String exprStr = request.get("expression");
        
        // Solve the math
        Expression e = new Expression(exprStr);
        String result = String.valueOf(e.calculate());

        // Save to MySQL History
        Calculation calc = new Calculation();
        calc.setExpression(exprStr);
        calc.setResult(result);
        repository.save(calc);

        return Map.of("result", result);
    }

    @GetMapping("/history")
    public List<Calculation> getHistory() {
        return repository.findAll();
    }
}