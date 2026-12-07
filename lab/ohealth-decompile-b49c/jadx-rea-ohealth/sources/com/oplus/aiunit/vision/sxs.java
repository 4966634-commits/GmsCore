package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class sxs implements uws {

    @VisibleForTesting
    public final List a;

    public sxs(Context context, qxs qxsVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (qxsVar.c()) {
            arrayList.add(new nys(context, qxsVar));
        }
    }
}
