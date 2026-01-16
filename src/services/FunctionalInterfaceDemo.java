package services;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

//Consumer : Takes something - returns nothing
//Supplier : Takes nothing - returns something
//Function : Takes something - returns something
//Predicate : Takes something - returns boolean
public class FunctionalInterfaceDemo {

    public void testConsumerFI(){
        List<Integer> numbers = List.of(1,2,3,4);
        numbers.forEach(i -> System.out.println(i));
    }

    public void testConsumerCombinationFI(){
        List<String> names = List.of("a", "b", "c");

        Consumer<String> lowerCaseConsumer = (item) -> System.out.println(item.toLowerCase());
        Consumer<String> upperCaseConsumer = (item) -> System.out.println(item.toUpperCase());

        names.forEach(lowerCaseConsumer.andThen(upperCaseConsumer));
    }

    public void testSupplierFI(){
        Supplier<Double> supplier = () -> Math.random();
        var result = supplier.get();
        System.out.println(result);
    }

    public void testFunctionFI(){
        Function<String, Integer> function =  item -> item.length();
        var result = function.apply("Hello");
        System.out.println(result);
    }

    public void testFunctionCombinationFI(){
        //key:value -- actual string
        //key=value -- function1
        //{key=value} -- function2

        Function<String, String> function1 = item -> item.replace(":" , "=");
        Function<String, String> function2 = item -> "{" + item + "}";
        var result = function1.andThen(function2).apply("key:value");
        System.out.println(result);
    }

    public void testPredicateFunctionalInterface(){
        Predicate<String> predicate = (String item) -> item.length() > 5;
        Predicate<String> predicate1 = (String item) -> item.contains("{");

        var result = predicate.and(predicate1).test("Hello world");
        System.out.println(result);
    }

}
