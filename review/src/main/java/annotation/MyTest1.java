package annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// 元注解
// 自定义的注解实际上是一个接口，注解中的括号属性实际上是接口中的抽象方法
// 使用注解的时候则是接口的实现类实例


@Target({ElementType.TYPE,ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface MyTest1 {
    String name() default "wudd"; // public 可以省略掉，内部底层是抽象类
    int counts();
    // public abstract int counts();
}
