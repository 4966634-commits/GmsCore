package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.cdmpermissionsync.CdmPermissionSyncConsentStep;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzgte {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[CdmPermissionSyncConsentStep.ConsentStatus.values().length];
        try {
            iArr[CdmPermissionSyncConsentStep.ConsentStatus.APPROVED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CdmPermissionSyncConsentStep.ConsentStatus.DECLINED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        zza = iArr;
    }
}
