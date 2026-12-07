package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzetr implements zzets {
    private final boolean zza;
    private final boolean zzb;
    private final List zzc;
    private final boolean zzd;

    public zzetr(boolean z, boolean z2, List ringers, boolean z3) {
        Intrinsics.checkNotNullParameter(ringers, "ringers");
        this.zza = z;
        this.zzb = z2;
        this.zzc = ringers;
        this.zzd = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzetr)) {
            return false;
        }
        zzetr zzetrVar = (zzetr) obj;
        return this.zza == zzetrVar.zza && this.zzb == zzetrVar.zzb && Intrinsics.areEqual(this.zzc, zzetrVar.zzc) && this.zzd == zzetrVar.zzd;
    }

    public final int hashCode() {
        return (((((Boolean.hashCode(this.zza) * 31) + Boolean.hashCode(this.zzb)) * 31) + this.zzc.hashCode()) * 31) + Boolean.hashCode(this.zzd);
    }

    public final String toString() {
        boolean z = this.zza;
        int length = String.valueOf(z).length();
        boolean z2 = this.zzb;
        int length2 = String.valueOf(z2).length();
        List list = this.zzc;
        int length3 = String.valueOf(list).length();
        boolean z3 = this.zzd;
        StringBuilder sb = new StringBuilder(length + 69 + length2 + 10 + length3 + 29 + String.valueOf(z3).length() + 1);
        sb.append("DynamicRingerEnabled(shouldSilenceNotifications=");
        sb.append(z);
        sb.append(", shouldSilenceCalls=");
        sb.append(z2);
        sb.append(", ringers=");
        sb.append(list);
        sb.append(", watchNotificationsSilenced=");
        sb.append(z3);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzets
    public final int zza() {
        boolean z;
        List<zzeub> list = this.zzc;
        if ((list instanceof Collection) && list.isEmpty()) {
            z = true;
        } else {
            for (zzeub zzeubVar : list) {
                if (zzeubVar.zza() && !zzeubVar.zzb()) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        boolean z2 = this.zza;
        if (z2 || this.zzb) {
            if (z) {
                return 0;
            }
            return this.zzb ? (!z2 || this.zzd) ? 4 : 1 : (!z2 || this.zzd) ? 0 : 2;
        }
        String str = zzetz.zzn;
        if (Log.isLoggable(str, 6)) {
            Iterator<String> it = StringsKt.chunked("DynamicRingerEnabled even though settings are disabled", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next());
            }
        }
        return 0;
    }
}
