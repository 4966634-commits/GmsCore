package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.room.RoomDatabase;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;

/* loaded from: classes3.dex */
public final class zzcyj {
    private static final String zza;

    static {
        String strZzb = zzbne.zzb("DbBuilderExtensions");
        zzbni.zzb(strZzb);
        zza = strZzb;
    }

    public static final RoomDatabase.Builder zza(RoomDatabase.Builder builder, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        long jZzb = featureFlags.zzb();
        String str = zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("busy timeout: ".concat(String.valueOf(Duration.m6253toStringimpl(jZzb))), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (Duration.m6240isPositiveimpl(jZzb)) {
            builder.addCallback(new zzcyi(jZzb, featureFlags));
        }
        return builder;
    }
}
