package com.google.android.libraries.wear.companion.timesync.impl;

import android.annotation.TargetApi;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import java.time.Instant;
import java.time.ZoneId;
import java.time.zone.ZoneOffsetTransition;
import java.time.zone.ZoneRules;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzaj {
    public static final zzaj zza = new zzaj();
    private static final long zzb = TimeUnit.SECONDS.toMillis(1);

    private zzaj() {
    }

    @TargetApi(26)
    public final long zza(TimeZone tz, long j, long j2) {
        Intrinsics.checkNotNullParameter(tz, "tz");
        ZoneRules rules = ZoneId.of(tz.getID(), ZoneId.SHORT_IDS).getRules();
        if (rules != null) {
            ZoneOffsetTransition zoneOffsetTransitionNextTransition = rules.nextTransition(Instant.ofEpochMilli(j));
            if (zoneOffsetTransitionNextTransition == null) {
                String str = zzak.zza;
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    String displayName = tz.getDisplayName();
                    StringBuilder sb = new StringBuilder(String.valueOf(displayName).length() + 36 + String.valueOf(j).length());
                    sb.append("No next TimeZone transition for ");
                    sb.append(displayName);
                    sb.append(" at ");
                    sb.append(j);
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str, it.next());
                    }
                }
                return Long.MAX_VALUE;
            }
            long millis = TimeUnit.SECONDS.toMillis(zoneOffsetTransitionNextTransition.toEpochSecond());
            String str2 = zzak.zza;
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                String displayName2 = tz.getDisplayName();
                StringBuilder sb2 = new StringBuilder(String.valueOf(displayName2).length() + 39 + String.valueOf(millis).length());
                sb2.append("Next TimeZone transition for ");
                sb2.append(displayName2);
                sb2.append(" found at ");
                sb2.append(millis);
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str2, it2.next());
                }
            }
            return millis;
        }
        Intrinsics.checkNotNullParameter(tz, "tz");
        if (j2 < j) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(j2).length() + 21 + String.valueOf(j).length());
            sb3.append("endDate ");
            sb3.append(j2);
            sb3.append(" < startDate ");
            sb3.append(j);
            throw new IllegalArgumentException(sb3.toString());
        }
        long offset = tz.getOffset(j);
        if (offset == tz.getOffset(j2)) {
            return Long.MAX_VALUE;
        }
        while (true) {
            long j3 = j2 - j;
            long j4 = zzb;
            if (j3 <= j4) {
                return j4 * (j / j4);
            }
            long j5 = (j + j2) / 2;
            if (tz.getOffset(j5) == offset) {
                j = j5;
            } else {
                j2 = j5;
            }
        }
    }
}
