package com.google.android.gms.internal.wear_companion;

import android.app.PendingIntent;
import com.google.android.libraries.wear.companion.notification.parser.ParsedContentIntent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfbi implements ParsedContentIntent {
    private final String zza;
    private final PendingIntent zzb;

    public zzfbi(String id, PendingIntent intent) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.zza = id;
        this.zzb = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfbi)) {
            return false;
        }
        zzfbi zzfbiVar = (zzfbi) obj;
        return Intrinsics.areEqual(this.zza, zzfbiVar.zza) && Intrinsics.areEqual(this.zzb, zzfbiVar.zzb);
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedContentIntent
    public final String getId() {
        return this.zza;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        PendingIntent pendingIntent = this.zzb;
        StringBuilder sb = new StringBuilder(length + 36 + pendingIntent.toString().length() + 1);
        sb.append("ParsedContentIntentImpl(id=");
        sb.append(str);
        sb.append(", intent=");
        sb.append(pendingIntent);
        sb.append(")");
        return sb.toString();
    }

    public final PendingIntent zza() {
        return this.zzb;
    }
}
