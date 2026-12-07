package com.google.android.gms.internal.wear_companion;

import android.os.SystemClock;
import android.util.Log;
import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.MediaRateLimitConfiguration;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzeai implements zzeag {
    private static final zzeah zza = new zzeah(null);
    private static final String zze;
    private final MediaRateLimitConfiguration zzb;
    private long zzc;
    private long zzd;
    private final zzbhg zzf;

    static {
        String strZzb = zzbne.zzb("MediaControlProxy");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzeai(zzbhg clock, ISdkConfiguration sdkConfiguration) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(sdkConfiguration, "sdkConfiguration");
        this.zzf = clock;
        MediaRateLimitConfiguration rateLimitConfiguration = sdkConfiguration.getMediaBridgingConfiguration().getRateLimitConfiguration();
        MediaRateLimitConfiguration mediaRateLimitConfiguration = sdkConfiguration.getMediaRateLimitConfiguration();
        boolean z = rateLimitConfiguration.isRateLimitingEnabled() || mediaRateLimitConfiguration.isRateLimitingEnabled();
        Long lValueOf = true != rateLimitConfiguration.isRateLimitingEnabled() ? null : Long.valueOf(rateLimitConfiguration.getTokenBucketCapacity());
        long jLongValue = lValueOf != null ? lValueOf.longValue() : mediaRateLimitConfiguration.getTokenBucketCapacity();
        Long lValueOf2 = true == rateLimitConfiguration.isRateLimitingEnabled() ? Long.valueOf(rateLimitConfiguration.getRefillRateMillis()) : null;
        MediaRateLimitConfiguration mediaRateLimitConfiguration2 = new MediaRateLimitConfiguration(z, jLongValue, lValueOf2 != null ? lValueOf2.longValue() : mediaRateLimitConfiguration.getRefillRateMillis());
        this.zzb = mediaRateLimitConfiguration2;
        this.zzc = mediaRateLimitConfiguration2.getTokenBucketCapacity();
        this.zzd = SystemClock.elapsedRealtime();
    }

    private final synchronized void zzd() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.zzd;
        MediaRateLimitConfiguration mediaRateLimitConfiguration = this.zzb;
        if (jElapsedRealtime >= mediaRateLimitConfiguration.getRefillRateMillis() + j) {
            long jMax = Math.max(0L, (jElapsedRealtime - j) / mediaRateLimitConfiguration.getRefillRateMillis());
            if (jMax > 0) {
                this.zzd += mediaRateLimitConfiguration.getRefillRateMillis() * jMax;
                this.zzc = Math.min(this.zzc + jMax, mediaRateLimitConfiguration.getTokenBucketCapacity());
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeag
    public final synchronized long zza() {
        long jM6304getZEROUwyO8pc;
        try {
            zzd();
            if (this.zzc == 0) {
                Duration.Companion companion = Duration.INSTANCE;
                jM6304getZEROUwyO8pc = DurationKt.toDuration((this.zzd + this.zzb.getRefillRateMillis()) - SystemClock.elapsedRealtime(), DurationUnit.MILLISECONDS);
            } else {
                jM6304getZEROUwyO8pc = Duration.INSTANCE.m6304getZEROUwyO8pc();
            }
        } catch (Throwable th) {
            throw th;
        }
        return jM6304getZEROUwyO8pc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeag
    public final synchronized boolean zzb() {
        zzd();
        long j = this.zzc;
        if (j <= 0) {
            return false;
        }
        this.zzc = j - 1;
        return true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeag
    public final synchronized void zzc() {
        try {
            if (this.zzc <= 0) {
                String str = zze;
                if (Log.isLoggable(str, 4)) {
                    Iterator<String> it = StringsKt.chunked("Token bucket was empty, now replenished", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str, it.next());
                    }
                }
            }
            this.zzc = this.zzb.getTokenBucketCapacity();
            this.zzd = SystemClock.elapsedRealtime();
        } catch (Throwable th) {
            throw th;
        }
    }
}
