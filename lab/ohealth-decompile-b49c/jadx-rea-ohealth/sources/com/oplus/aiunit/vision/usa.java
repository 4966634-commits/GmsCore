package com.oplus.aiunit.vision;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class usa<K, V> {

    @GuardedBy("instances")
    public final Map a = new HashMap();

    @NonNull
    public abstract V a(@NonNull K k);

    @NonNull
    public V b(@NonNull K k) {
        synchronized (this.a) {
            try {
                if (this.a.containsKey(k)) {
                    return (V) this.a.get(k);
                }
                V vA = a(k);
                this.a.put(k, vA);
                return vA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
