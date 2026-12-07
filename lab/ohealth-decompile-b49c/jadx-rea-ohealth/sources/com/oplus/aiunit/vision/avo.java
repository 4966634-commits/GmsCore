package com.oplus.aiunit.vision;

import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.gson.annotations.SerializedName;
import com.heytap.theme.watch.domain.dto.request.AppImpInfo;
import java.util.List;

/* loaded from: classes2.dex */
public class avo {

    @SerializedName(zzfjs.zzad)
    String a;

    @SerializedName("type")
    int b;

    @SerializedName("infos")
    List<AppImpInfo> c;

    public void a(List<AppImpInfo> list) {
        this.c = list;
    }

    public void b(int i) {
        this.b = i;
    }
}
