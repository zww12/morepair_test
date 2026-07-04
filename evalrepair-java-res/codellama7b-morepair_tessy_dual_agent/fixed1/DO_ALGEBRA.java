package humaneval.buggy;

import javax.script.ScriptEngineManager;
import javax.script.ScriptEngine;
import javax.script.ScriptException;

// Given two lists operator, and operand. The first list has basic algebra operations, and 
// the second list is a list of integers. Use the two given lists to build the algebric 
// expression and return the evaluation of this expression.

// The basic algebra operations:
// Addition ( + ) 
// Subtraction ( - ) 
// Multiplication ( * ) 
// Floor division ( / ) 
// Exponentiation ( ** )

// Example:
// operator['+', '*', '-']
// array = [2, 3, 4, 5]
// result = 2 + 3 * 4 - 5
// => result = 9

// Note:
//     The length of operator list is equal to the length of operand list minus one.
//     Operand is a list of non-negative integers.
//     Operator list has at least one operator, and operand list has at least two operands.

public class DO_ALGEBRA {
    public static double do_algebra(String[] operator, int[] operand) throws ScriptException {
        if ((operator.length + 1)!= operand.length) {
            throw new ScriptException("Incorrect input: operator length must be one less than operand length.");
        }
        ScriptEngineManager mgr = new ScriptEngineManager();
        ScriptEngine engine = mgr.getEngineByName("JavaScript");
        engine.eval("const Pow = Function('n', `return n**2`);");
        String expression = "";
        for (int i = 0; i < operand.length - 1; i += 1) {
            expression += operand[i] + " " + operator[i] + " ";
        }
        expression += operand[operand.length - 1];
        return Double.parseDouble(engine.eval("(" + expression + ")").toString());
    }
}
