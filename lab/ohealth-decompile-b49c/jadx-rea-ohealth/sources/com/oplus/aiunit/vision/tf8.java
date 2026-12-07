package com.oplus.aiunit.vision;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public class tf8 {
    public static volatile tf8 b;
    public final Set<hta> a = new HashSet();

    public static tf8 a() {
        tf8 tf8Var;
        tf8 tf8Var2 = b;
        if (tf8Var2 != null) {
            return tf8Var2;
        }
        synchronized (tf8.class) {
            try {
                tf8Var = b;
                if (tf8Var == null) {
                    tf8Var = new tf8();
                    b = tf8Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return tf8Var;
    }

    public Set<hta> b() {
        Set<hta> setUnmodifiableSet;
        synchronized (this.a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.a);
        }
        return setUnmodifiableSet;
    }
}
