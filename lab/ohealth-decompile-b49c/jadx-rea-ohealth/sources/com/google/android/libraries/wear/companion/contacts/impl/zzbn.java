package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzjom;

/* loaded from: classes4.dex */
public final /* synthetic */ class zzbn {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[zzjom.values().length];
        try {
            iArr[zzjom.SYNC_INCREMENTAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zzjom.SYNC_FULL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[zzjom.SYNC_UPGRADE_FULL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        zza = iArr;
    }
}
