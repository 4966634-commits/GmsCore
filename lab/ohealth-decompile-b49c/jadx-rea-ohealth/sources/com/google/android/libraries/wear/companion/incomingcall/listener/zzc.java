package com.google.android.libraries.wear.companion.incomingcall.listener;

import com.google.android.gms.internal.wear_companion.zzfi;

/* loaded from: classes4.dex */
public final /* synthetic */ class zzc {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[zzfi.values().length];
        try {
            iArr[zzfi.ACTION_ANSWER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zzfi.ACTION_SILENCE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        zza = iArr;
    }
}
