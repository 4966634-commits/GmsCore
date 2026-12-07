package com.google.android.libraries.wear.companion.watch.impl;

import com.google.android.libraries.wear.companion.watch.ConnectionState;

/* loaded from: classes4.dex */
public final /* synthetic */ class zzci {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[ConnectionState.values().length];
        try {
            iArr[ConnectionState.DISCONNECTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ConnectionState.BLUETOOTH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ConnectionState.CLOUD.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        zza = iArr;
    }
}
