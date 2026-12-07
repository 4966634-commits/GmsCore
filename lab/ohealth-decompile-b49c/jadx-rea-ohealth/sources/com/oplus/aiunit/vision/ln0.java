package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class ln0 implements e7a {
    public final Context a;

    public ln0(Context context) {
        this.a = context;
    }

    @Override // com.oplus.aiunit.vision.e7a
    @NonNull
    public List<y6a> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ji3());
        arrayList.add(new ai3());
        arrayList.add(new m75());
        arrayList.add(new x7b());
        arrayList.add(new h8b());
        arrayList.add(new mun());
        arrayList.add(new ym4());
        arrayList.add(new ygd());
        return arrayList;
    }
}
