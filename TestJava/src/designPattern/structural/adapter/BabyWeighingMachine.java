package designPattern.structural.adapter;

public class BabyWeighingMachine implements WeightingMachine{
    @Override
    public double getWeightInPound() {
        return 25;
    }
}
