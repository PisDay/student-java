package edu.course.lab03;

public class PriceCalculator {
    private final DiscountPolicy policy;   // интерфейсный тип

    public PriceCalculator(DiscountPolicy policy) {
        if (policy == null) {
            throw new IllegalArgumentException("policy == null");
        }
        this.policy = policy;              // пришла извне
    }

    public double calculate(double price) {
        return policy.apply(price);
    }
}