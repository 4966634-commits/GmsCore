package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.model.EsimModel;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzdhg {
    public static final /* synthetic */ int[] zza;
    public static final /* synthetic */ int[] zzb;

    static {
        int[] iArr = new int[EsimModel.CompanionServiceType.values().length];
        try {
            iArr[EsimModel.CompanionServiceType.SHARED_NUMBER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EsimModel.CompanionServiceType.FAMILY_NUMBER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EsimModel.CompanionServiceType.STANDALONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        zza = iArr;
        int[] iArr2 = new int[EsimModel.EntryPoint.values().length];
        try {
            iArr2[EsimModel.EntryPoint.OOBE.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[EsimModel.EntryPoint.SETTINGS.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        zzb = iArr2;
    }
}
