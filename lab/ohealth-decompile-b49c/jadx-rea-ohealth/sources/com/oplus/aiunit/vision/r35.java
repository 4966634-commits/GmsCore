package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ay4;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class r35 {
    public final List<nk7> a;
    public final ConcurrentHashMap<nk7, ok7> b;
    public final ay4.b c;

    public r35(@NonNull List<nk7> list, @Nullable ay4.b bVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = new ConcurrentHashMap<>();
        this.c = bVar;
        arrayList.addAll(list);
    }

    public void a() {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.a.size());
        for (nk7 nk7Var : this.a) {
            ok7 ok7Var = this.b.get(nk7Var);
            if (ok7Var == null) {
                ok7Var = new ok7(nk7Var, 3);
            }
            arrayList.add(ok7Var);
        }
        this.c.a(new yam(arrayList));
    }

    public synchronized boolean b() {
        return this.b.size() == this.a.size();
    }

    public synchronized void c(ok7 ok7Var) {
        try {
            if (this.a.contains(ok7Var.a) && this.b.get(ok7Var.a) == null) {
                this.b.put(ok7Var.a, ok7Var);
            }
            if (b() && this.c != null) {
                this.c.a(new yam(new ArrayList(this.b.values())));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
