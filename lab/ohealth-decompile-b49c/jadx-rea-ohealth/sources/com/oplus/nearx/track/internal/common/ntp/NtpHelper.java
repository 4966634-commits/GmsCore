package com.oplus.nearx.track.internal.common.ntp;

import android.os.SystemClock;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.jpc;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.internal.common.ntp.NtpHelper;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.NetworkUtil;
import java.net.InetAddress;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\r\u001a\u00020\u000b26\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/oplus/nearx/track/internal/common/ntp/NtpHelper;", "", "<init>", "()V", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "time", "", "timeType", "", "callback", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlin/jvm/functions/Function2;)V", "", "ntpHost", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)V", "Lcom/oplus/nearx/track/internal/common/ntp/NtpHelper$a;", "cacheTimeResult", "f", "(Lcom/oplus/nearx/track/internal/common/ntp/NtpHelper$a;)J", "host", "g", "(Ljava/lang/String;)Ljava/lang/Long;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/nearx/track/internal/common/ntp/NtpHelper$a;", "ntpTime", "b", "J", "lastRequestNtpTime", "", "c", "Z", "hasNtpTimeTaskRunning", "d", "Ljava/lang/String;", "ntpServerAddress", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class NtpHelper {

    /* renamed from: a, reason: from kotlin metadata */
    public static volatile NtpTimeResult ntpTime;

    /* renamed from: b, reason: from kotlin metadata */
    public static volatile long lastRequestNtpTime;

    /* renamed from: c, reason: from kotlin metadata */
    public static volatile boolean hasNtpTimeTaskRunning;
    public static final NtpHelper e = new NtpHelper();

    /* renamed from: d, reason: from kotlin metadata */
    public static volatile String ntpServerAddress = "pool.ntp.org";

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/nearx/track/internal/common/ntp/NtpHelper$a;", "", "", "requestNtpTime", "elapsedRealtimeWhenNtpGet", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.nearx.track.internal.common.ntp.NtpHelper$a, reason: from toString */
    public static final /* data */ class NtpTimeResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long requestNtpTime;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long elapsedRealtimeWhenNtpGet;

        public NtpTimeResult(long j, long j2) {
            this.requestNtpTime = j;
            this.elapsedRealtimeWhenNtpGet = j2;
        }

        /* renamed from: a, reason: from getter */
        public final long getElapsedRealtimeWhenNtpGet() {
            return this.elapsedRealtimeWhenNtpGet;
        }

        /* renamed from: b, reason: from getter */
        public final long getRequestNtpTime() {
            return this.requestNtpTime;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NtpTimeResult)) {
                return false;
            }
            NtpTimeResult ntpTimeResult = (NtpTimeResult) other;
            return this.requestNtpTime == ntpTimeResult.requestNtpTime && this.elapsedRealtimeWhenNtpGet == ntpTimeResult.elapsedRealtimeWhenNtpGet;
        }

        public int hashCode() {
            return (Long.hashCode(this.requestNtpTime) * 31) + Long.hashCode(this.elapsedRealtimeWhenNtpGet);
        }

        @NotNull
        public String toString() {
            return "NtpTimeResult(requestNtpTime=" + this.requestNtpTime + ", elapsedRealtimeWhenNtpGet=" + this.elapsedRealtimeWhenNtpGet + ")";
        }
    }

    public final long f(NtpTimeResult cacheTimeResult) {
        return cacheTimeResult.getRequestNtpTime() + (SystemClock.elapsedRealtime() - cacheTimeResult.getElapsedRealtimeWhenNtpGet());
    }

    public final Long g(String host) {
        jpc jpcVar = new jpc();
        try {
            try {
                jpcVar.d((int) 5000);
                TimeStamp timeStampF = jpcVar.e(InetAddress.getByName(host)).getMessage().f();
                Long lValueOf = timeStampF != null ? Long.valueOf(timeStampF.getTime()) : null;
                Logger.b(upn.b(), "NtpHelper", "getNtpNetTime success! time=[" + lValueOf + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                jpcVar.a();
                return lValueOf;
            } catch (Exception e2) {
                Logger.r(upn.b(), "NtpHelper", "getNtpNetTime error=[" + upn.c(e2) + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                jpcVar.a();
                return null;
            }
        } catch (Throwable th) {
            jpcVar.a();
            throw th;
        }
    }

    public final synchronized void h(@NotNull Function2<? super Long, ? super Integer, Unit> callback) {
        try {
            Intrinsics.checkParameterIsNotNull(callback, "callback");
            NtpTimeResult ntpTimeResult = ntpTime;
            if (ntpTimeResult != null) {
                callback.invoke(Long.valueOf(f(ntpTimeResult)), 1);
            } else {
                callback.invoke(Long.valueOf(System.currentTimeMillis()), 2);
                i(ntpServerAddress);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void i(@Nullable String ntpHost) {
        if (ntpHost != null && !StringsKt.isBlank(ntpHost)) {
            ntpServerAddress = ntpHost;
        }
        NetworkUtil networkUtil = NetworkUtil.c;
        pf8 pf8Var = pf8.m;
        if (!networkUtil.d(pf8Var.c()) || !pf8Var.k()) {
            Logger.b(upn.b(), "NtpHelper", "error=[No network connected!] ,cta is [" + pf8Var.k() + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            return;
        }
        if (SystemClock.elapsedRealtime() - lastRequestNtpTime >= 120000 && !hasNtpTimeTaskRunning) {
            upn.a(new Function0<Unit>() { // from class: com.oplus.nearx.track.internal.common.ntp.NtpHelper$initNetTimeAsync$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    NtpHelper ntpHelper = NtpHelper.e;
                    NtpHelper.lastRequestNtpTime = SystemClock.elapsedRealtime();
                    NtpHelper.hasNtpTimeTaskRunning = true;
                    Long lG = ntpHelper.g(NtpHelper.ntpServerAddress);
                    if (lG == null || lG.longValue() <= 0) {
                        lG = ntpHelper.g("pool.ntp.org");
                    }
                    NtpHelper.hasNtpTimeTaskRunning = false;
                    if (lG != null) {
                        NtpHelper.ntpTime = new NtpHelper.NtpTimeResult(lG.longValue(), SystemClock.elapsedRealtime());
                    }
                }
            });
            return;
        }
        Logger.b(upn.b(), "NtpHelper", "not allow request, 2 minutes interval or already has a ntpTask running[" + hasNtpTimeTaskRunning + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
    }
}
