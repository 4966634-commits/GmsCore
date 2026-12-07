package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzape implements zzjkd {
    @Override // com.google.android.gms.internal.wear_companion.zzjkd
    public final /* bridge */ /* synthetic */ Object zza(int i) {
        zzapr zzaprVar;
        zzapr zzaprVar2 = zzapr.TYPE_UNKNOWN;
        switch (i) {
            case 0:
                zzaprVar = zzapr.TYPE_UNKNOWN;
                break;
            case 1:
                zzaprVar = zzapr.TYPE_ON_OFF_BODY;
                break;
            case 2:
                zzaprVar = zzapr.TYPE_SCREEN_ON_OFF;
                break;
            case 3:
                zzaprVar = zzapr.TYPE_DISK;
                break;
            case 4:
                zzaprVar = zzapr.TYPE_BATTERY;
                break;
            case 5:
                zzaprVar = zzapr.TYPE_APP;
                break;
            case 6:
                zzaprVar = zzapr.TYPE_NETWORK;
                break;
            case 7:
                zzaprVar = zzapr.TYPE_NOTIFICATION;
                break;
            default:
                zzaprVar = null;
                break;
        }
        return zzaprVar == null ? zzapr.UNRECOGNIZED : zzaprVar;
    }
}
