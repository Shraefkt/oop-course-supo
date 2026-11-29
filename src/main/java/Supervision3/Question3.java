package Supervision3;

// a. Using a Comparator, show how to keep the collection sorted by manufacturer, age.
// i.e. sort first by manufacturer, and sub-sort by age.

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Question3 {
    public static void main(String[] args) {
        List<Car> cars = new ArrayList<>();
        cars.add(new Car("aaa", 5));
        cars.add(new Car("bbb", 5));
        cars.add(new Car("aaa", 6));
        cars.sort(new Comparator<Car>() {
            public int compare(Car a, Car b) {
                if ((a.manufacturer.compareTo(b.manufacturer)) == 0) {
                    return Integer.compare(a.age, b.age);
                } else return (a.manufacturer.compareTo(b.manufacturer));
            }
        });
        for (Car c: cars) {
            IO.println(c.manufacturer + " " + c.age);
        }
    }
}
