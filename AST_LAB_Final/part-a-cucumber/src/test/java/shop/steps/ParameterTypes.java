package shop.steps;

import io.cucumber.java.ParameterType;

/**
 * Custom Cucumber Parameter Types.
 */
public class ParameterTypes {

    /**
     * Parses a dollar amount such as "$12.50" or "$50" into a Double.
     */
    @ParameterType("\\$(\\d+(?:\\.\\d{1,2})?)")
    public Double money(String amount) {
        return Double.parseDouble(amount);
    }
}
