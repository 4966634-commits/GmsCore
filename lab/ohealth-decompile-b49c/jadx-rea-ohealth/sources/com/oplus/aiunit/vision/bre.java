package com.oplus.aiunit.vision;

import io.protostuff.runtime.IdStrategy;
import java.lang.reflect.Field;

/* loaded from: classes12.dex */
public abstract class bre extends io.protostuff.runtime.i {
    public static final Field c;
    public final loe<Object> b;

    public class a extends loe<Object> {
        public a(rqh rqhVar) {
            super(rqhVar);
        }
    }

    static {
        Field declaredField;
        try {
            declaredField = Throwable.class.getDeclaredField("cause");
            declaredField.setAccessible(true);
        } catch (Exception unused) {
            declaredField = null;
        }
        c = declaredField;
    }

    public bre(IdStrategy idStrategy) {
        super(idStrategy);
        this.b = new a(this);
    }
}
