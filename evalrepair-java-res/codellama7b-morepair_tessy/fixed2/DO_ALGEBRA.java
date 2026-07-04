package hw;

import javax.script.ScriptEngineManager;
import javax.script.ScriptEngine;
import javax.script.ScriptException;

public class DO_ALGEBRA {
    public static int do_algebra(String[] operator, int[] operand) throws NumberFormatException, ScriptException {
        if(operand.length < 2 || operator.length!= operand.length - 1){
            String temp = "Wrong array size!";
    		throw new NumberFormatException(temp);
        }
        ScriptEngineManager mgr = new ScriptEngineManager();
        ScriptEngine engine = mgr.getEngineByName("JavaScript");
        String expression = "";
        for (int i = 0; i < operand.length; i += 1) {
            if(i!= 0)
                expression += operator[i] + operand[i];
            else{
                expression += operand[i];
            }
        }
        return (int)Double.parseDouble(engine.eval(expression).toString());
    }
}
