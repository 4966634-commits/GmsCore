package com.google.android.gms.internal.wear_companion;

import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes3.dex */
public final class zzekw {
    private zzekw() {
        throw null;
    }

    public static final /* synthetic */ List zza(zzekw zzekwVar, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaController mediaController = (MediaController) it.next();
            String packageName = mediaController.getPackageName();
            zzeks zzeksVar = packageName != null ? new zzeks(mediaController, packageName) : null;
            if (zzeksVar != null) {
                arrayList.add(zzeksVar);
            }
        }
        return arrayList;
    }

    public /* synthetic */ zzekw(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
