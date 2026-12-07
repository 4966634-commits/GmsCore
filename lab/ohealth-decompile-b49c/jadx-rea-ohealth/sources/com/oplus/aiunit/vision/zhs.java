package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class zhs implements phs {

    @VisibleForTesting
    public final List a;

    public zhs(Context context, vhs vhsVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (vhsVar.c()) {
            arrayList.add(new hjs(context, vhsVar));
        }
    }

    @Override // com.oplus.aiunit.vision.phs
    public final void a(lhs lhsVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((phs) it.next()).a(lhsVar);
        }
    }
}
