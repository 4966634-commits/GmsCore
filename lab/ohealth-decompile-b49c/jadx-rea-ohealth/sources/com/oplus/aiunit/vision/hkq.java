package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.concurrent.ExecutionException;

/* loaded from: classes3.dex */
public final class hkq<T> implements riq<T> {
    public final Object a = new Object();
    public final int b;
    public final p3t c;
    public int d;
    public int e;
    public int f;
    public Exception g;
    public boolean h;

    public hkq(int i, p3t p3tVar) {
        this.b = i;
        this.c = p3tVar;
    }

    private final void b() {
        int i = this.d + this.e + this.f;
        int i2 = this.b;
        if (i == i2) {
            if (this.g == null) {
                if (this.h) {
                    this.c.w();
                    return;
                } else {
                    this.c.s(null);
                    return;
                }
            }
            p3t p3tVar = this.c;
            int i3 = this.e;
            StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 8 + String.valueOf(i2).length() + 24);
            sb.append(i3);
            sb.append(" out of ");
            sb.append(i2);
            sb.append(" underlying tasks failed");
            p3tVar.u(new ExecutionException(sb.toString(), this.g));
        }
    }

    @Override // com.oplus.aiunit.vision.kfd
    public final void a() {
        synchronized (this.a) {
            this.f++;
            this.h = true;
            b();
        }
    }

    @Override // com.oplus.aiunit.vision.tfd
    public final void onFailure(@NonNull Exception exc) {
        synchronized (this.a) {
            this.e++;
            this.g = exc;
            b();
        }
    }

    @Override // com.oplus.aiunit.vision.qgd
    public final void onSuccess(T t) {
        synchronized (this.a) {
            this.d++;
            b();
        }
    }
}
