package com.google.android.gms.internal.wear_companion;

import java.util.Collection;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzfcl {
    public static final zzfcl zza = new zzfcl();
    private static final long zzb;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzb = Duration.m6224getInWholeMillisecondsimpl(DurationKt.toDuration(1, DurationUnit.DAYS));
    }

    private zzfcl() {
    }

    public final Integer[] zza(zzfcm zzfcmVar, long j) {
        Intrinsics.checkNotNullParameter(zzfcmVar, "<this>");
        Integer[] numArr = new Integer[7];
        for (int i = 0; i < 7; i++) {
            numArr[i] = 0;
        }
        numArr[0] = Integer.valueOf(zzfcmVar.zzd);
        numArr[1] = Integer.valueOf(zzfcmVar.zze);
        numArr[2] = Integer.valueOf(zzfcmVar.zzf);
        numArr[3] = Integer.valueOf(zzfcmVar.zzg);
        numArr[4] = Integer.valueOf(zzfcmVar.zzh);
        numArr[5] = Integer.valueOf(zzfcmVar.zzi);
        numArr[6] = Integer.valueOf(zzfcmVar.zzj);
        long j2 = zzb;
        long j3 = (j / j2) - (zzfcmVar.zzc / j2);
        if (j3 >= 7) {
            ArraysKt.fill$default((Object[]) numArr, (Object) 0, 0, 0, 6, (Object) null);
            return numArr;
        }
        if (j3 <= 0) {
            return numArr;
        }
        int i2 = (int) j3;
        Integer[] numArr2 = new Integer[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            numArr2[i3] = 0;
        }
        ArraysKt.copyInto$default(ArraysKt.plus((Object[]) numArr2, (Collection) ArraysKt.dropLast(numArr, i2)), numArr, 0, 0, 0, 14, (Object) null);
        return numArr;
    }
}
