package com.google.android.libraries.wear.companion.odsa.flow.mnoe.api;

import com.google.android.gms.internal.wear_companion.zzjal;
import com.google.android.gms.internal.wear_companion.zzjgu;

/* loaded from: classes4.dex */
public abstract class Response {
    public <T extends Response> T fromJson(String str) {
        return (T) new zzjal().zzi(str, zzjgu.zzd(getClass()));
    }
}
