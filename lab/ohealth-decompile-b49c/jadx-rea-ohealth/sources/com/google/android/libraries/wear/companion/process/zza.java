package com.google.android.libraries.wear.companion.process;

/* loaded from: classes4.dex */
public final /* synthetic */ class zza {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[SdkProcess.values().length];
        try {
            iArr[SdkProcess.APPLICATION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SdkProcess.PERSISTENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        zza = iArr;
    }
}
