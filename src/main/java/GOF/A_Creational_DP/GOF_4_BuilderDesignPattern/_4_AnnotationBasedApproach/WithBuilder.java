package GOF.A_Creational_DP.GOF_4_BuilderDesignPattern._4_AnnotationBasedApproach;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface WithBuilder {
}


/**

---

How to write Custom Annotation ?
Annotation	Purpose
@Retention(RUNTIME)	Annotation remains available at runtime through Reflection.
@Target(TYPE)	Can be applied to classes, interfaces, enums and records.
public @interface	Declares a custom annotation.


 */