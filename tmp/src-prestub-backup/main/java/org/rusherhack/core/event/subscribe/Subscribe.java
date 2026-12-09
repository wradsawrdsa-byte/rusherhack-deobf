/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.subscribe;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.rusherhack.core.event.stage.Stage;

@Target(value={ElementType.METHOD, ElementType.FIELD})
@Retention(value=RetentionPolicy.RUNTIME)
public @interface Subscribe {
    public boolean ignoreCancelled() default false;

    public int priority() default 0;

    public Stage stage() default Stage.DEFAULT;
}

