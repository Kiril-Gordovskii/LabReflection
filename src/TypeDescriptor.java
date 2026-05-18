import java.lang.reflect.*;

public class TypeDescriptor {

    public static String describeType(String className) {
        try {
            Class<?> clazz;

            switch (className) {
                case "byte": clazz = byte.class; break;
                case "short": clazz = short.class; break;
                case "int": clazz = int.class; break;
                case "long": clazz = long.class; break;
                case "float": clazz = float.class; break;
                case "double": clazz = double.class; break;
                case "char": clazz = char.class; break;
                case "boolean": clazz = boolean.class; break;
                case "void": clazz = void.class; break;
                default: clazz = Class.forName(className);
            }

            return describeType(clazz);

        } catch (ClassNotFoundException e) {
            return "Тип не знайдено: " + className;
        }
    }

    public static String describeType(Class<?> clazz) {
        StringBuilder sb = new StringBuilder();

        sb.append("=== ПОВНИЙ ОПИС ТИПУ ===\n");

        Package pkg = clazz.getPackage();
        sb.append("Пакет: ")
                .append(pkg != null ? pkg.getName() : "(без пакета)")
                .append("\n");

        sb.append("Модифікатори: ")
                .append(Modifier.toString(clazz.getModifiers()))
                .append("\n");

        if (clazz.isPrimitive()) {
            sb.append("Тип: Примітивний\n");
        } else if (clazz.isArray()) {
            sb.append("Тип: Масив\n");
            sb.append("Тип елементів: ")
                    .append(clazz.getComponentType().getTypeName())
                    .append("\n");
        } else if (clazz.isInterface()) {
            sb.append("Тип: Інтерфейс\n");
        } else {
            sb.append("Тип: Клас\n");
        }

        sb.append("Ім'я: ").append(clazz.getName()).append("\n");

        Class<?> superclass = clazz.getSuperclass();
        sb.append("Базовий клас: ")
                .append(superclass != null ? superclass.getName() : "Відсутній")
                .append("\n");

        sb.append("\nІнтерфейси:\n");
        Class<?>[] interfaces = clazz.getInterfaces();
        if (interfaces.length == 0) {
            sb.append("  Немає\n");
        } else {
            for (Class<?> i : interfaces) {
                sb.append("  ").append(i.getName()).append("\n");
            }
        }

        sb.append("\nПоля:\n");
        Field[] fields = clazz.getDeclaredFields();
        if (fields.length == 0) {
            sb.append("  Немає\n");
        } else {
            for (Field field : fields) {
                sb.append("  ")
                        .append(Modifier.toString(field.getModifiers()))
                        .append(" ")
                        .append(field.getType().getTypeName())
                        .append(" ")
                        .append(field.getName())
                        .append("\n");
            }
        }

        sb.append("\nКонструктори:\n");
        Constructor<?>[] constructors = clazz.getDeclaredConstructors();
        if (constructors.length == 0) {
            sb.append("  Немає\n");
        } else {
            for (Constructor<?> constructor : constructors) {
                sb.append("  ")
                        .append(Modifier.toString(constructor.getModifiers()))
                        .append(" ")
                        .append(constructor.getName())
                        .append("(");

                Class<?>[] params = constructor.getParameterTypes();
                for (int i = 0; i < params.length; i++) {
                    sb.append(params[i].getTypeName());
                    if (i < params.length - 1) sb.append(", ");
                }

                sb.append(")\n");
            }
        }

        sb.append("\nМетоди:\n");
        Method[] methods = clazz.getDeclaredMethods();
        if (methods.length == 0) {
            sb.append("  Немає\n");
        } else {
            for (Method method : methods) {
                sb.append("  ")
                        .append(Modifier.toString(method.getModifiers()))
                        .append(" ")
                        .append(method.getReturnType().getTypeName())
                        .append(" ")
                        .append(method.getName())
                        .append("(");

                Class<?>[] params = method.getParameterTypes();
                for (int i = 0; i < params.length; i++) {
                    sb.append(params[i].getTypeName());
                    if (i < params.length - 1) sb.append(", ");
                }

                sb.append(")\n");
            }
        }

        return sb.toString();
    }
}