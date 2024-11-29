import main.*;

public class Test {
    public static void main(String[] args) {

        Counter counter = new Counter();
        ApSet<Counter<String>, Counter<String>, String> test1= new ApSet<>();
        ApSet<Counter<Integer>, Counter<Integer>, Integer> test2= new ApSet<>();
        ApSet<Counter<Path<String>>, Counter<Path<String>>, Path<String>> test3= new ApSet<>();
        ApSet<RCounter, RCounter, Path<RCounter>> test4= new ApSet<>();
        ApSet<Space<String>, String, Path<Space<String>>> test5= new ApSet<>();
        ApSet<Interior<String>, String, Path<Space<String>>> test6= new ApSet<>();
        ApSet<Exterior<String>, String, Path<Space<String>>> test7= new ApSet<>();
        AdminSet<RCounter, RCounter, Path<RCounter>> test8 = new AdminSet<>();
        AdminSet<Space<String>, String, Path<Space<String>>> test9 = new AdminSet<>();
        AdminSet<Interior<String>, String, Path<Space<String>>> test10 =new AdminSet<>();
        AdminSet<Exterior<String>, String, Path<Space<String>>> test11 = new AdminSet<>();
    }
}
