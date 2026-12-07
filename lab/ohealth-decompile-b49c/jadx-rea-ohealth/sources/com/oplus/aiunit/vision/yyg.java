package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes9.dex */
public class yyg {
    public final Set<gxg> a = Collections.newSetFromMap(new WeakHashMap());
    public final Set<gxg> b = new HashSet();
    public boolean c;

    public boolean a(@Nullable gxg gxgVar) {
        boolean z = true;
        if (gxgVar == null) {
            return true;
        }
        boolean zRemove = this.a.remove(gxgVar);
        if (!this.b.remove(gxgVar) && !zRemove) {
            z = false;
        }
        if (z) {
            gxgVar.clear();
        }
        return z;
    }

    public void b() {
        Iterator it = e9o.k(this.a).iterator();
        while (it.hasNext()) {
            a((gxg) it.next());
        }
        this.b.clear();
    }

    public void c() {
        this.c = true;
        for (gxg gxgVar : e9o.k(this.a)) {
            if (gxgVar.isRunning() || gxgVar.f()) {
                gxgVar.clear();
                this.b.add(gxgVar);
            }
        }
    }

    public void d() {
        this.c = true;
        for (gxg gxgVar : e9o.k(this.a)) {
            if (gxgVar.isRunning()) {
                gxgVar.pause();
                this.b.add(gxgVar);
            }
        }
    }

    public void e() {
        for (gxg gxgVar : e9o.k(this.a)) {
            if (!gxgVar.f() && !gxgVar.e()) {
                gxgVar.clear();
                if (this.c) {
                    this.b.add(gxgVar);
                } else {
                    gxgVar.j();
                }
            }
        }
    }

    public void f() {
        this.c = false;
        for (gxg gxgVar : e9o.k(this.a)) {
            if (!gxgVar.f() && !gxgVar.isRunning()) {
                gxgVar.j();
            }
        }
        this.b.clear();
    }

    public void g(@NonNull gxg gxgVar) {
        this.a.add(gxgVar);
        if (!this.c) {
            gxgVar.j();
            return;
        }
        gxgVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.b.add(gxgVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.a.size() + ", isPaused=" + this.c + "}";
    }
}
