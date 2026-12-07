package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes3.dex */
public final class svs {
    public final Object a = new Object();
    public Queue b;
    public boolean c;

    public final void a(@NonNull pts ptsVar) {
        synchronized (this.a) {
            try {
                if (this.b == null) {
                    this.b = new ArrayDeque();
                }
                this.b.add(ptsVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(@NonNull nkm nkmVar) {
        pts ptsVar;
        synchronized (this.a) {
            if (this.b != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.a) {
                        try {
                            ptsVar = (pts) this.b.poll();
                            if (ptsVar == null) {
                                this.c = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    ptsVar.b(nkmVar);
                }
            }
        }
    }
}
