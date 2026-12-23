
// File purpose 
// To enforce a contract for any class that implements the CalculatorService interface.
// It guarantees that any class claiming to be a calculator must implement all four methods.

public interface CalculatorService {
    public double add(double firstValue, double secondValue);
    public double sub(double firstValue, double secondValue);
    public double div(double firstValue, double secondValue);
    public double mul(double firstValue, double secondValue);
}
