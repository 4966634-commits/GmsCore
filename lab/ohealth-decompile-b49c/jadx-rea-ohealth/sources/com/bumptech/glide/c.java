package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.a;
import com.bumptech.glide.load.engine.f;
import com.oplus.aiunit.vision.ef8;
import com.oplus.aiunit.vision.en0;
import com.oplus.aiunit.vision.q4a;
import com.oplus.aiunit.vision.syg;
import com.oplus.aiunit.vision.ulo;
import com.oplus.aiunit.vision.wtn;
import com.oplus.aiunit.vision.xyg;
import com.oplus.aiunit.vision.zc8;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class c extends ContextWrapper {

    @VisibleForTesting
    public static final wtn<?, ?> k = new zc8();
    public final en0 a;
    public final ef8.b<Registry> b;
    public final q4a c;
    public final a.InterfaceC0152a d;
    public final List<syg<Object>> e;
    public final Map<Class<?>, wtn<?, ?>> f;
    public final f g;
    public final d h;
    public final int i;

    @Nullable
    @GuardedBy("this")
    public xyg j;

    public c(@NonNull Context context, @NonNull en0 en0Var, @NonNull ef8.b<Registry> bVar, @NonNull q4a q4aVar, @NonNull a.InterfaceC0152a interfaceC0152a, @NonNull Map<Class<?>, wtn<?, ?>> map, @NonNull List<syg<Object>> list, @NonNull f fVar, @NonNull d dVar, int i) {
        super(context.getApplicationContext());
        this.a = en0Var;
        this.c = q4aVar;
        this.d = interfaceC0152a;
        this.e = list;
        this.f = map;
        this.g = fVar;
        this.h = dVar;
        this.i = i;
        this.b = ef8.a(bVar);
    }

    @NonNull
    public <X> ulo<ImageView, X> a(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.c.a(imageView, cls);
    }

    @NonNull
    public en0 b() {
        return this.a;
    }

    public List<syg<Object>> c() {
        return this.e;
    }

    public synchronized xyg d() {
        try {
            if (this.j == null) {
                this.j = this.d.build().R();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.j;
    }

    @NonNull
    public <T> wtn<?, T> e(@NonNull Class<T> cls) {
        wtn<?, T> wtnVar = (wtn) this.f.get(cls);
        if (wtnVar == null) {
            for (Map.Entry<Class<?>, wtn<?, ?>> entry : this.f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    wtnVar = (wtn) entry.getValue();
                }
            }
        }
        return wtnVar == null ? (wtn<?, T>) k : wtnVar;
    }

    @NonNull
    public f f() {
        return this.g;
    }

    public d g() {
        return this.h;
    }

    public int h() {
        return this.i;
    }

    @NonNull
    public Registry i() {
        return this.b.get();
    }
}
