package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class czq {
    public final Map a = Collections.synchronizedMap(new ArrayMap());
    public int b = 0;

    @Nullable
    public Bundle c;

    @Nullable
    public final sta a(String str, Class cls) {
        return (sta) cls.cast(this.a.get(str));
    }

    public final void b(String str, sta staVar) {
        Map map = this.a;
        if (map.containsKey(str)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 59);
            sb.append("LifecycleCallback with tag ");
            sb.append(str);
            sb.append(" already added to this fragment.");
            throw new IllegalArgumentException(sb.toString());
        }
        map.put(str, staVar);
        if (this.b > 0) {
            new flr(Looper.getMainLooper()).post(new isq(this, staVar, str));
        }
    }

    public final void c(@Nullable Bundle bundle) {
        this.b = 1;
        this.c = bundle;
        for (Map.Entry entry : this.a.entrySet()) {
            ((sta) entry.getValue()).f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void d() {
        this.b = 2;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((sta) it.next()).j();
        }
    }

    public final void e() {
        this.b = 3;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((sta) it.next()).h();
        }
    }

    public final void f(int i, int i2, @Nullable Intent intent) {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((sta) it.next()).e(i, i2, intent);
        }
    }

    public final void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((sta) entry.getValue()).i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    public final void h() {
        this.b = 4;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((sta) it.next()).k();
        }
    }

    public final void i() {
        this.b = 5;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((sta) it.next()).g();
        }
    }

    public final void j(String str, @Nullable FileDescriptor fileDescriptor, PrintWriter printWriter, @Nullable String[] strArr) {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((sta) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }

    public final /* synthetic */ int k() {
        return this.b;
    }

    public final /* synthetic */ Bundle l() {
        return this.c;
    }
}
