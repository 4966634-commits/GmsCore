package com.google.android.libraries.wear.companion.setup.watchsetupstatus;

import com.google.android.gms.internal.wear_companion.zzakd;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zza {
    private final WatchSetupStatus zza;
    private final zzakd zzb;
    private final zzakd zzc;

    public zza(WatchSetupStatus watchSetupStatus, zzakd lastSentStatus, zzakd lastReceivedStatus) {
        Intrinsics.checkNotNullParameter(watchSetupStatus, "watchSetupStatus");
        Intrinsics.checkNotNullParameter(lastSentStatus, "lastSentStatus");
        Intrinsics.checkNotNullParameter(lastReceivedStatus, "lastReceivedStatus");
        this.zza = watchSetupStatus;
        this.zzb = lastSentStatus;
        this.zzc = lastReceivedStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zza)) {
            return false;
        }
        zza zzaVar = (zza) obj;
        return this.zza == zzaVar.zza && this.zzb == zzaVar.zzb && this.zzc == zzaVar.zzc;
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        WatchSetupStatus watchSetupStatus = this.zza;
        int length = String.valueOf(watchSetupStatus).length();
        zzakd zzakdVar = this.zzb;
        int length2 = String.valueOf(zzakdVar).length();
        zzakd zzakdVar2 = this.zzc;
        StringBuilder sb = new StringBuilder(length + 51 + length2 + 21 + String.valueOf(zzakdVar2).length() + 1);
        sb.append("WatchSetupStates(watchSetupStatus=");
        sb.append(watchSetupStatus);
        sb.append(", lastSentStatus=");
        sb.append(zzakdVar);
        sb.append(", lastReceivedStatus=");
        sb.append(zzakdVar2);
        sb.append(")");
        return sb.toString();
    }

    public final WatchSetupStatus zza() {
        return this.zza;
    }

    public final zzakd zzb() {
        return this.zzb;
    }

    public final zzakd zzc() {
        return this.zzc;
    }
}
