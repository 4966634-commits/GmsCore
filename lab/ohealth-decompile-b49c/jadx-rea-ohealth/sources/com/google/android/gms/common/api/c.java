package com.google.android.gms.common.api;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.oplus.aiunit.vision.ceq;
import com.oplus.aiunit.vision.dgi;
import com.oplus.aiunit.vision.kx3;
import com.oplus.aiunit.vision.mfd;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.twa;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

@Deprecated
/* loaded from: classes3.dex */
public abstract class c {
    public static final Set a = Collections.newSetFromMap(new WeakHashMap());

    @Deprecated
    public interface a extends kx3 {
    }

    @Deprecated
    public interface b extends mfd {
    }

    @NonNull
    public static Set<c> c() {
        Set<c> set = a;
        synchronized (set) {
        }
        return set;
    }

    @NonNull
    public <A extends a.b, R extends p2h, T extends com.google.android.gms.common.api.internal.a<R, A>> T a(@NonNull T t) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    public <A extends a.b, T extends com.google.android.gms.common.api.internal.a<? extends p2h, A>> T b(@NonNull T t) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    public Looper d() {
        throw new UnsupportedOperationException();
    }

    public boolean e(@NonNull dgi dgiVar) {
        throw new UnsupportedOperationException();
    }

    public void f() {
        throw new UnsupportedOperationException();
    }

    @NonNull
    public <L> twa<L> g(@NonNull L l) {
        throw new UnsupportedOperationException();
    }

    public void h(ceq ceqVar) {
        throw new UnsupportedOperationException();
    }

    public void i(ceq ceqVar) {
        throw new UnsupportedOperationException();
    }

    public abstract void registerConnectionFailedListener(@NonNull b bVar);

    public abstract void unregisterConnectionFailedListener(@NonNull b bVar);
}
