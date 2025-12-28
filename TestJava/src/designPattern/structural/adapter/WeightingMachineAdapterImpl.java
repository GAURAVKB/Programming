package designPattern.structural.adapter;

public class WeightingMachineAdapterImpl implements WeighingMachineAdapter{
    WeightingMachine weightingMachine;

    public WeightingMachineAdapterImpl(WeightingMachine weightingMachine) {
        this.weightingMachine = weightingMachine;
    }

    @Override
    public double weightInKG() {
        return weightingMachine.getWeightInPound();
    }
}
