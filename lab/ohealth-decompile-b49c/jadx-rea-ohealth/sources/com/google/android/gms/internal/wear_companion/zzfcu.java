package com.google.android.gms.internal.wear_companion;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import java.time.Instant;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfcu implements zzfck {
    public static final zzfct zza = new zzfct(null);
    private static final String zzc;
    private final zzfcn zzb;
    private final zzbhg zzd;

    static {
        String strZzb = zzbne.zzb("NotificationTimeTracker");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzfcu(zzfcn notificationTimeTrackerDao, zzbhg clock) {
        Intrinsics.checkNotNullParameter(notificationTimeTrackerDao, "notificationTimeTrackerDao");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.zzb = notificationTimeTrackerDao;
        this.zzd = clock;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfck
    @WorkerThread
    public final void zza(ParsedNotification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            zzfcn zzfcnVar = this.zzb;
            zzfcm zzfcmVarZzc = zzfcnVar.zzc(notification.getPackageName(), notification.isWorkProfile());
            long epochMilli = Instant.now().toEpochMilli();
            Integer[] numArr = new Integer[7];
            for (int i = 0; i < 7; i++) {
                numArr[i] = 0;
            }
            if (zzfcmVarZzc != null) {
                ArraysKt.copyInto$default(zzfcl.zza.zza(zzfcmVarZzc, epochMilli), numArr, 0, 0, 0, 14, (Object) null);
                numArr[0] = Integer.valueOf(numArr[0].intValue() + 1);
            } else {
                numArr[0] = 1;
            }
            zzfcnVar.zza(new zzfcm(notification.getPackageName(), notification.isWorkProfile(), epochMilli, numArr[0].intValue(), numArr[1].intValue(), numArr[2].intValue(), numArr[3].intValue(), numArr[4].intValue(), numArr[5].intValue(), numArr[6].intValue()));
        } catch (SQLiteException e) {
            String str = zzc;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Unable to persist notification bridge event timing", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), e);
                }
            }
        }
    }
}
