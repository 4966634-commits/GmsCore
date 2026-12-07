package com.google.android.gms.internal.wear_companion;

import android.app.PendingIntent;
import android.util.ArraySet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeso extends zzesq {
    private final PendingIntent zza;
    private final List zzb;
    private final ArraySet zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeso(PendingIntent intent, List remoteInputs, ArraySet notificationKeys) {
        super(null);
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(remoteInputs, "remoteInputs");
        Intrinsics.checkNotNullParameter(notificationKeys, "notificationKeys");
        this.zza = intent;
        this.zzb = remoteInputs;
        this.zzc = notificationKeys;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzeso)) {
            return false;
        }
        zzeso zzesoVar = (zzeso) obj;
        return Intrinsics.areEqual(this.zza, zzesoVar.zza) && Intrinsics.areEqual(this.zzb, zzesoVar.zzb) && Intrinsics.areEqual(this.zzc, zzesoVar.zzc);
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        PendingIntent pendingIntent = this.zza;
        int length = pendingIntent.toString().length();
        List list = this.zzb;
        int length2 = String.valueOf(list).length();
        ArraySet arraySet = this.zzc;
        StringBuilder sb = new StringBuilder(length + 35 + length2 + 19 + arraySet.toString().length() + 1);
        sb.append("CachedAction(intent=");
        sb.append(pendingIntent);
        sb.append(", remoteInputs=");
        sb.append(list);
        sb.append(", notificationKeys=");
        sb.append(arraySet);
        sb.append(")");
        return sb.toString();
    }

    public final PendingIntent zza() {
        return this.zza;
    }

    public final List zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzesq
    public final ArraySet zzc() {
        return this.zzc;
    }
}
