package designPattern.structural.adapter;

public class AdapterMain {
    public static void main(String args[]){
        WeighingMachineAdapter weighingMachineAdapter = new WeightingMachineAdapterImpl(new BabyWeighingMachine());
        System.out.println(weighingMachineAdapter.weightInKG());

    }
}
