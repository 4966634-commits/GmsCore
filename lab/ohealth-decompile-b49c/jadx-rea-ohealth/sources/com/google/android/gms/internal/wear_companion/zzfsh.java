package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothSocket;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfsh {
    private final BluetoothSocket zza;
    private final String zzb;

    public zzfsh(BluetoothSocket btSocket, String loggingId) {
        Intrinsics.checkNotNullParameter(btSocket, "btSocket");
        Intrinsics.checkNotNullParameter(loggingId, "loggingId");
        this.zza = btSocket;
        this.zzb = loggingId;
    }

    public static /* synthetic */ String zzc(int i, boolean z, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(i + (z ? 1 : 0) + String.valueOf(str).length());
        sb.append(str3);
        sb.append(str2);
        sb.append(str);
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfsh)) {
            return false;
        }
        zzfsh zzfshVar = (zzfsh) obj;
        return Intrinsics.areEqual(this.zza, zzfshVar.zza) && Intrinsics.areEqual(this.zzb, zzfshVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        BluetoothSocket bluetoothSocket = this.zza;
        int length = String.valueOf(bluetoothSocket).length();
        String str = this.zzb;
        StringBuilder sb = new StringBuilder(length + 45 + String.valueOf(str).length() + 1);
        sb.append("BluetoothAcceptedSocket(btSocket=");
        sb.append(bluetoothSocket);
        sb.append(", loggingId=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final BluetoothSocket zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
