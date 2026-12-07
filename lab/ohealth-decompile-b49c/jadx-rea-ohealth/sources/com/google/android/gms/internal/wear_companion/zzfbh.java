package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.notification.parser.ParsedChannel;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfbh implements ParsedChannel {
    private final String zza;
    private final int zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final long[] zze;

    public zzfbh(String id, int i, boolean z, boolean z2, long[] jArr) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.zza = id;
        this.zzb = i;
        this.zzc = z;
        this.zzd = z2;
        this.zze = jArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfbh)) {
            return false;
        }
        zzfbh zzfbhVar = (zzfbh) obj;
        return Intrinsics.areEqual(this.zza, zzfbhVar.zza) && this.zzb == zzfbhVar.zzb && this.zzc == zzfbhVar.zzc && this.zzd == zzfbhVar.zzd && Intrinsics.areEqual(this.zze, zzfbhVar.zze);
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedChannel
    public final boolean getHasSound() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedChannel
    public final String getId() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedChannel
    public final int getImportance() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedChannel
    public final boolean getShouldVibrate() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedChannel
    public final long[] getVibrationPattern() {
        return this.zze;
    }

    public final int hashCode() {
        int iHashCode = (((((this.zza.hashCode() * 31) + Integer.hashCode(this.zzb)) * 31) + Boolean.hashCode(this.zzc)) * 31) + Boolean.hashCode(this.zzd);
        long[] jArr = this.zze;
        return (iHashCode * 31) + (jArr == null ? 0 : Arrays.hashCode(jArr));
    }

    public final String toString() {
        String string = Arrays.toString(this.zze);
        String str = this.zza;
        int length = String.valueOf(str).length();
        int i = this.zzb;
        int length2 = String.valueOf(i).length();
        boolean z = this.zzc;
        int length3 = String.valueOf(z).length();
        boolean z2 = this.zzd;
        StringBuilder sb = new StringBuilder(length + 34 + length2 + 11 + length3 + 16 + String.valueOf(z2).length() + 19 + String.valueOf(string).length() + 1);
        sb.append("ParsedChannelImpl(id=");
        sb.append(str);
        sb.append(", importance=");
        sb.append(i);
        sb.append(", hasSound=");
        sb.append(z);
        sb.append(", shouldVibrate=");
        sb.append(z2);
        sb.append(", vibrationPattern=");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }
}
