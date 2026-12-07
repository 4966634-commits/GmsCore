package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzixa implements zzjka {
    static final zzjka zza = new zzixa();

    private zzixa() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        zzixb zzixbVar;
        zzixb zzixbVar2 = zzixb.UNSPECIFIED_STYLE;
        switch (i) {
            case 0:
                zzixbVar = zzixb.UNSPECIFIED_STYLE;
                break;
            case 1:
                zzixbVar = zzixb.BIG_TEXT_STYLE;
                break;
            case 2:
                zzixbVar = zzixb.INBOX_STYLE;
                break;
            case 3:
                zzixbVar = zzixb.MEDIA_STYLE;
                break;
            case 4:
                zzixbVar = zzixb.MESSAGING_STYLE;
                break;
            case 5:
                zzixbVar = zzixb.BIG_PICTURE_STYLE;
                break;
            case 6:
                zzixbVar = zzixb.CALL_STYLE;
                break;
            case 7:
                zzixbVar = zzixb.PROGRESS_STYLE;
                break;
            case 8:
                zzixbVar = zzixb.NO_STYLE;
                break;
            case 9:
                zzixbVar = zzixb.OTHER_STYLE;
                break;
            default:
                zzixbVar = null;
                break;
        }
        return zzixbVar != null;
    }
}
