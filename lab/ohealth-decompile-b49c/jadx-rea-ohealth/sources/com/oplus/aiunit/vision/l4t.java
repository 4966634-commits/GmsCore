package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class l4t implements i4t {

    @VisibleForTesting
    public final List a;

    public l4t(Context context, k4t k4tVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (k4tVar.c()) {
            arrayList.add(new a5t(context, k4tVar));
        }
    }

    @Override // com.oplus.aiunit.vision.i4t
    public final void a(h4t h4tVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((i4t) it.next()).a(h4tVar);
        }
    }
}
