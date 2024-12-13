package contextB;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionUtil {

    public static void extractData(Class<?> clazz) {

        if (clazz.isAnnotationPresent(Responsible.class)) {
            Responsible responsible = clazz.getAnnotation(Responsible.class);System.out.println("Class: " + clazz.getSimpleName());
            System.out.println("Responsible: " + responsible.author());
        }

        System.out.println("\nMethods in class " + clazz.getSimpleName() + ":");
        for (Method method : clazz.getDeclaredMethods()) {
            System.out.println("Method: " + method.getName());
            if (method.isAnnotationPresent(PreCondition.class)) {
                PreCondition pre = method.getAnnotation(PreCondition.class);
                System.out.println("  PreCondition: " + pre.value());
            }
            if (method.isAnnotationPresent(PostCondition.class)) {
                PostCondition post = method.getAnnotation(PostCondition.class);
                System.out.println("  PostCondition: " + post.value());
            }
            if (method.isAnnotationPresent(Invariant.class)) {
                Invariant inv = method.getAnnotation(Invariant.class);
                System.out.println("  Invariant: " + inv.value());
            }
            if (method.isAnnotationPresent(HistoryConstraint.class)) {
                HistoryConstraint hc = method.getAnnotation(HistoryConstraint.class);
                System.out.println("  HistoryConstraint: " + hc.value());
            }
        }

        System.out.println("\nFields in class " + clazz.getSimpleName() + ":");
        for (Field field : clazz.getDeclaredFields()) {
            System.out.println("Field: " + field.getName() + " (Type: " + field.getType().getSimpleName() + ")");
        }

        System.out.println("\nConstructors in class " + clazz.getSimpleName() + ":");
        for (Constructor<?> constructor : clazz.getDeclaredConstructors()) {
            System.out.println("Constructor: " + constructor.getName());
        }

        Class<?> superClass = clazz.getSuperclass();
        if (superClass != null && superClass != Object.class) {
            System.out.println("\nClass " + clazz.getSimpleName() + " extends " + superClass.getSimpleName());
        }

        System.out.println("\nAnnotations on class " + clazz.getSimpleName() + ":");
        for (Annotation annotation : clazz.getAnnotations()) {
            System.out.println(annotation);
        }
    }
    public static void countGroupMemberData(Class<?>[] classes, String memberName) {
        int classCount = 0;
        int methodCount = 0;
        int annotationCount = 0;

        for (Class<?> clazz : classes) {
            if (clazz.isAnnotationPresent(Responsible.class)) {
                Responsible responsible = clazz.getAnnotation(Responsible.class);
                if (responsible.author().equals(memberName)) {
                    classCount++;
                    methodCount += clazz.getDeclaredMethods().length;
                    annotationCount += clazz.getAnnotations().length;

                    System.out.println("Class: " + clazz.getSimpleName() + " is responsible by " + memberName);
                }
            }
        }

        System.out.println("\nSummary for " + memberName + ":");
        System.out.println("Total classes/interfaces: " + classCount);
        System.out.println("Total methods: " + methodCount);
        System.out.println("Total annotations: " + annotationCount);
    }
}
