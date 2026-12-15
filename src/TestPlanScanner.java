import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TestPlanScanner {

    public static void buildPlan(Class<?> clazz) {
        List<TestStep> steps = new ArrayList<>();
        Method[] methods = clazz.getDeclaredMethods();

        for (Method method: methods) {
            if (method.isAnnotationPresent(TestId.class)) {
                TestId annotation = method.getAnnotation(TestId.class);
                TestStep step = new TestStep(annotation.value(), method.getName(), annotation.order());
                steps.add(step);
            }
        }
        if (steps.isEmpty()) {
            System.out.println("Кейсов нет");
            return;
        }

        steps.sort(Comparator.comparingInt(TestStep::order));
        System.out.println("План прогона для " + clazz.getSimpleName() + ":");
        for (int i = 0; i < steps.size(); i++) {
            System.out.println((i + 1) + ". " + steps.get(i).id() + " → " + steps.get(i).methodName());
        }
    }

    public static void main(String[] args) throws ClassNotFoundException {
        buildPlan(Class.forName("Checklist"));
    }
}
