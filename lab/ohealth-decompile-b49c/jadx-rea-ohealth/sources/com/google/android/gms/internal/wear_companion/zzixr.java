package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzixr implements zzjka {
    static final zzjka zza = new zzixr();

    private zzixr() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        zzixs zzixsVar;
        zzixs zzixsVar2 = zzixs.NETWORK_TYPE_UNKNOWN;
        switch (i) {
            case 0:
                zzixsVar = zzixs.NETWORK_TYPE_UNKNOWN;
                break;
            case 1:
                zzixsVar = zzixs.NETWORK_TYPE_OTHER;
                break;
            case 2:
                zzixsVar = zzixs.DISCONNECTED;
                break;
            case 3:
                zzixsVar = zzixs.CELLULAR;
                break;
            case 4:
                zzixsVar = zzixs.WIFI;
                break;
            case 5:
                zzixsVar = zzixs.BLUETOOTH;
                break;
            case 6:
                zzixsVar = zzixs.ETHERNET;
                break;
            case 7:
                zzixsVar = zzixs.VPN;
                break;
            case 8:
                zzixsVar = zzixs.WIFI_AWARE;
                break;
            case 9:
                zzixsVar = zzixs.LOWPAN;
                break;
            default:
                zzixsVar = null;
                break;
        }
        return zzixsVar != null;
    }
}
