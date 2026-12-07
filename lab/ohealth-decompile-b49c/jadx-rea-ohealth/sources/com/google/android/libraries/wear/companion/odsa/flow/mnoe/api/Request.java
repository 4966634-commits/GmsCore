package com.google.android.libraries.wear.companion.odsa.flow.mnoe.api;

import com.google.android.gms.internal.wear_companion.zzjal;
import com.google.android.gms.internal.wear_companion.zzjam;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes4.dex */
public abstract class Request {
    public static final String APP = "CompanionDevice";

    public String toJson() {
        zzjal zzjalVarZzc = new zzjam().zzc();
        OdsaLog.d(toString());
        return zzjalVarZzc.zzd(this);
    }
}
