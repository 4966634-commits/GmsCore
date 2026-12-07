package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class zzbnr {
    public static final /* synthetic */ Object zza(Object[] objArr, int i, Function1 function1) {
        Object obj = objArr[i];
        if (obj != null) {
            return obj;
        }
        Object objInvoke = function1.invoke(Integer.valueOf(i));
        objArr[i] = (zzbnm) objInvoke;
        return objInvoke;
    }
}
