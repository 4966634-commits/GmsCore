package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class uh0 implements e7a {
    public final e7a a;
    public final e7a b;
    public final Context c;
    public final ch0 d;

    public uh0(Context context, ch0 ch0Var) {
        this.c = context;
        this.d = ch0Var;
        this.a = new ln0(context);
        this.b = new com.heytap.health.appInitializer.store.a(context, ch0Var);
    }

    @Nullable
    public static boolean b(y6a y6aVar, ch0 ch0Var) {
        return (!y6aVar.isDebugType() || ch0Var.d()) && (y6aVar.getProcess() & ch0Var.b()) == ch0Var.b();
    }

    @Override // com.oplus.aiunit.vision.e7a
    @NonNull
    public List<y6a> a() {
        return c(this.a.a(), this.b.a());
    }

    public final List<y6a> c(List<y6a> list, List<y6a> list2) {
        ArrayList arrayList = new ArrayList();
        for (y6a y6aVar : list) {
            if (b(y6aVar, this.d)) {
                arrayList.add(y6aVar);
            }
        }
        for (y6a y6aVar2 : list2) {
            if (b(y6aVar2, this.d)) {
                arrayList.add(y6aVar2);
            }
        }
        return arrayList;
    }
}
