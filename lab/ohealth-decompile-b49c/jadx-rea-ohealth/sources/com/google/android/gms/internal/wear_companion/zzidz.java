package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzidz {
    private final int zza;
    private final zzbaq zzb;
    private final List zzc;
    private final Bitmap zzd;
    private final String zze;

    public zzidz(int i, zzbaq style, List complicationInfos, Bitmap screenshot, String reason) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(complicationInfos, "complicationInfos");
        Intrinsics.checkNotNullParameter(screenshot, "screenshot");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.zza = i;
        this.zzb = style;
        this.zzc = complicationInfos;
        this.zzd = screenshot;
        this.zze = reason;
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        String str = this.zze;
        StringBuilder sb = new StringBuilder(length + 15 + str.length() + 1);
        sb.append("CompleteEdit(");
        sb.append(i);
        sb.append(Consistents.SPLIT_DOS);
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final int zza() {
        return this.zza;
    }

    public final zzbaq zzb() {
        return this.zzb;
    }

    public final List zzc() {
        return this.zzc;
    }

    public final Bitmap zzd() {
        return this.zzd;
    }
}
