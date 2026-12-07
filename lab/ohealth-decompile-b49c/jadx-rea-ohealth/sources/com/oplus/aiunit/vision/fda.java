package com.oplus.aiunit.vision;

import com.google.common.math.LongMath;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public final class fda implements len {
    public Method b;
    public Method c;
    public Method d;

    public fda(Class<?> cls) {
        try {
            this.b = cls.getMethod("now", null);
            this.c = cls.getMethod("getNano", null);
            this.d = cls.getMethod("getEpochSecond", null);
        } catch (NoSuchMethodException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.oplus.aiunit.vision.len
    public long a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objInvoke = this.b.invoke(null, null);
            return LongMath.e(TimeUnit.SECONDS.toNanos(((Long) this.d.invoke(objInvoke, null)).longValue()), ((Integer) this.c.invoke(objInvoke, null)).intValue());
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
}
