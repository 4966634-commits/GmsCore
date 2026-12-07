package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public class l83 {
    public final ReferenceQueue a = new ReferenceQueue();
    public final Set b = Collections.synchronizedSet(new HashSet());

    public interface a {
        void a();
    }

    @NonNull
    public static l83 a() {
        l83 l83Var = new l83();
        l83Var.b(l83Var, new Runnable() { // from class: com.oplus.aiunit.vision.nhq
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
        final ReferenceQueue referenceQueue = l83Var.a;
        final Set set = l83Var.b;
        Thread thread = new Thread(new Runnable() { // from class: com.oplus.aiunit.vision.zrq
            @Override // java.lang.Runnable
            public final void run() {
                ReferenceQueue referenceQueue2 = referenceQueue;
                while (!set.isEmpty()) {
                    try {
                        ((z4r) referenceQueue2.remove()).a();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }, "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return l83Var;
    }

    @NonNull
    public a b(@NonNull Object obj, @NonNull Runnable runnable) {
        z4r z4rVar = new z4r(obj, this.a, this.b, runnable, null);
        this.b.add(z4rVar);
        return z4rVar;
    }
}
