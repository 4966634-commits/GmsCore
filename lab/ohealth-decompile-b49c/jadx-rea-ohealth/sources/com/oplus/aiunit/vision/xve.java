package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes9.dex */
public final class xve<Z> extends qf4<Z> {
    public static final Handler m = new Handler(Looper.getMainLooper(), new a());
    public final tyg l;

    public class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((xve) message.obj).b();
            return true;
        }
    }

    public xve(tyg tygVar, int i, int i2) {
        super(i, i2);
        this.l = tygVar;
    }

    public static <Z> xve<Z> e(tyg tygVar, int i, int i2) {
        return new xve<>(tygVar, i, i2);
    }

    public void b() {
        this.l.m(this);
    }

    @Override // com.oplus.aiunit.vision.ikm
    public void c(@Nullable Drawable drawable) {
    }

    @Override // com.oplus.aiunit.vision.ikm
    public void f(@NonNull Z z, @Nullable utn<? super Z> utnVar) {
        gxg request = getRequest();
        if (request == null || !request.f()) {
            return;
        }
        m.obtainMessage(1, this).sendToTarget();
    }
}
