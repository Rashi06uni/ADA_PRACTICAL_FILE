import java.util.*;

class Item  {
    int value, weight;

    Item(int value, int weight) {
        this.value = value;
        this.weight = weight;
    }
}

public class FractionalKnapsack {

    public static void main(String[] args) {

        System.out.println("Name: RASHI YADAV");
        System.out.println("Roll No: 2401350003\n");

        Item items[] = {
            new Item(60, 10),
            new Item(100, 20),
            new Item(120, 30)
        };

        int capacity = 50;

        // Sort by value/weight ratio (descending)
        Arrays.sort(items, (a, b) -> 
            Double.compare((double)b.value / b.weight, (double)a.value / a.weight)
        );

        double totalProfit = 0.0;
        double[] fraction = new double[items.length];

        for (int i = 0; i < items.length; i++) {

            if (capacity >= items[i].weight) {
                fraction[i] = 1.0;
                totalProfit += items[i].value;
                capacity -= items[i].weight;
            } else {
                fraction[i] = (double) capacity / items[i].weight;
                totalProfit += items[i].value * fraction[i];
                break;
            }
        }

        // Output
        System.out.println("Selected Fractions:");
        for (int i = 0; i < fraction.length; i++) {
            System.out.println("Item " + (i+1) + ": " + fraction[i]);
        }

        System.out.println("\nMaximum Profit: " + totalProfit);
    }
}