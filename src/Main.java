import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) {
        Class<ArrayUtils> clazz = ArrayUtils.class;
        Method[] methods = clazz.getDeclaredMethods();

        for (Method method : methods) {
            if (method.isAnnotationPresent(MethodInfo.class) && method.isAnnotationPresent(Author.class)) {
                MethodInfo mInfo = method.getAnnotation(MethodInfo.class);
                Author author = method.getAnnotation(Author.class);

                System.out.println("Метод: " + mInfo.name());
                System.out.println("Тип: " + mInfo.returnType());
                System.out.println("Опис: " + mInfo.description());
                System.out.println("Автор: " + author.firstName() + " " + author.lastName());
                System.out.println("---------------------------");
            }
        }
    }
}