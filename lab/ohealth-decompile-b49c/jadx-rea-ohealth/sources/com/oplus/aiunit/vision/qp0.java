package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes9.dex */
public class qp0<T> {
    public final Future<T> a;

    public qp0(Future<T> future) {
        this.a = future;
    }

    public T a() {
        try {
            return this.a.get();
        } catch (InterruptedException unused) {
            return null;
        } catch (ExecutionException e) {
            throw new GdxRuntimeException(e.getCause());
        }
    }

    public boolean b() {
        return this.a.isDone();
    }
}
