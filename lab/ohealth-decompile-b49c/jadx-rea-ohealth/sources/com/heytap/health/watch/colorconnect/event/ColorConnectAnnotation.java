package com.heytap.health.watch.colorconnect.event;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes2.dex */
public @interface ColorConnectAnnotation {
    ThreadMode thread() default ThreadMode.MAIN_THREAD;
}
