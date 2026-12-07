package com.google.android.gms.internal.wear_companion;

import android.app.PendingIntent;
import android.util.ArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzesp extends zzesq {
    private final PendingIntent zza;
    private final ArraySet zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzesp(PendingIntent intent, ArraySet notificationKeys) {
        super(null);
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(notificationKeys, "notificationKeys");
        this.zza = intent;
        this.zzb = notificationKeys;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzesp)) {
            return false;
        }
        zzesp zzespVar = (zzesp) obj;
        return Intrinsics.areEqual(this.zza, zzespVar.zza) && Intrinsics.areEqual(this.zzb, zzespVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        PendingIntent pendingIntent = this.zza;
        int length = pendingIntent.toString().length();
        ArraySet arraySet = this.zzb;
        StringBuilder sb = new StringBuilder(length + 46 + arraySet.toString().length() + 1);
        sb.append("CachedContentIntent(intent=");
        sb.append(pendingIntent);
        sb.append(", notificationKeys=");
        sb.append(arraySet);
        sb.append(")");
        return sb.toString();
    }

    public final PendingIntent zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzesq
    public final ArraySet zzc() {
        return this.zzb;
    }
}
