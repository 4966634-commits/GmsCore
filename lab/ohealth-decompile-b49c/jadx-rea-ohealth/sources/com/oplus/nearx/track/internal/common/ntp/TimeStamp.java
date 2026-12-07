package com.oplus.nearx.track.internal.common.ntp;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \"2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001#B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001d\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\bR\u0011\u0010!\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/oplus/nearx/track/internal/common/ntp/TimeStamp;", "Ljava/io/Serializable;", "", "", "ntpTime", "<init>", "(J)V", "ntpValue", "()J", "", "hashCode", "()I", "", "obj", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "toDateString", "anotherTimeStamp", "compareTo", "(Lcom/oplus/nearx/track/internal/common/ntp/TimeStamp;)I", "J", "Ljava/text/DateFormat;", "simpleFormatter", "Ljava/text/DateFormat;", "getTime", "time", "Ljava/util/Date;", "getDate", "()Ljava/util/Date;", "date", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class TimeStamp implements Serializable, Comparable<TimeStamp> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String NTP_DATE_FORMAT = "EEE, MMM dd yyyy HH:mm:ss.SSS";
    protected static final long msb0baseTime = 2085978496000L;
    protected static final long msb1baseTime = -2208988800000L;
    private static final long serialVersionUID = 8139806907588338737L;
    private final long ntpTime;
    private DateFormat simpleFormatter;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\r\u0010\u0007J\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0017\u001a\u00020\u00162\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u00132\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00048\u0004X\u0084T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00048\u0004X\u0084T¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010!\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006\""}, d2 = {"Lcom/oplus/nearx/track/internal/common/ntp/TimeStamp$a;", "", "<init>", "()V", "", "ntpTimeValue", "d", "(J)J", "date", "Lcom/oplus/nearx/track/internal/common/ntp/TimeStamp;", "c", "(J)Lcom/oplus/nearx/track/internal/common/ntp/TimeStamp;", "t", "e", "ntpTime", "", "f", "(J)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "buf", CmcdData.STREAM_TYPE_LIVE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/StringBuilder;J)V", "b", "()Lcom/oplus/nearx/track/internal/common/ntp/TimeStamp;", "currentTime", "NTP_DATE_FORMAT", "Ljava/lang/String;", "msb0baseTime", "J", "msb1baseTime", "serialVersionUID", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.nearx.track.internal.common.ntp.TimeStamp$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        public final void a(StringBuilder buf, long l) {
            String hexString = Long.toHexString(l);
            for (int length = hexString.length(); length <= 7; length++) {
                buf.append('0');
            }
            buf.append(hexString);
        }

        @NotNull
        public final TimeStamp b() {
            return TimeStamp.INSTANCE.c(System.currentTimeMillis());
        }

        @NotNull
        public final TimeStamp c(long date) {
            return new TimeStamp(e(date));
        }

        public final long d(long ntpTimeValue) {
            long j;
            long j2;
            long j3 = ntpTimeValue >>> 32;
            long j4 = j3 & 4294967295L;
            long jRound = Math.round(((ntpTimeValue & 4294967295L) * 1000.0d) / 4294967296L);
            if ((j3 & 2147483648L) == 0) {
                j = j4 * 1000;
                j2 = TimeStamp.msb0baseTime;
            } else {
                j = j4 * 1000;
                j2 = TimeStamp.msb1baseTime;
            }
            return j + j2 + jRound;
        }

        public final long e(long t) {
            long j = TimeStamp.msb0baseTime;
            boolean z = t < TimeStamp.msb0baseTime;
            if (z) {
                j = TimeStamp.msb1baseTime;
            }
            long j2 = t - j;
            long j3 = 1000;
            long j4 = j2 / j3;
            long j5 = ((j2 % j3) * 4294967296L) / j3;
            if (z) {
                j4 |= 2147483648L;
            }
            return (j4 << 32) | j5;
        }

        @NotNull
        public final String f(long ntpTime) {
            StringBuilder sb = new StringBuilder();
            a(sb, (ntpTime >>> 32) & 4294967295L);
            sb.append('.');
            a(sb, ntpTime & 4294967295L);
            String string = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "buf.toString()");
            return string;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public TimeStamp(long j) {
        this.ntpTime = j;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof TimeStamp) && this.ntpTime == ((TimeStamp) obj).getNtpTime();
    }

    @NotNull
    public final Date getDate() {
        return new Date(INSTANCE.d(this.ntpTime));
    }

    public final long getTime() {
        return INSTANCE.d(this.ntpTime);
    }

    public int hashCode() {
        long j = this.ntpTime;
        return (int) (j ^ (j >>> 32));
    }

    /* renamed from: ntpValue, reason: from getter */
    public final long getNtpTime() {
        return this.ntpTime;
    }

    @NotNull
    public final String toDateString() {
        if (this.simpleFormatter == null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(NTP_DATE_FORMAT, Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getDefault());
            this.simpleFormatter = simpleDateFormat;
            Unit unit = Unit.INSTANCE;
        }
        Date date = getDate();
        DateFormat dateFormat = this.simpleFormatter;
        if (dateFormat == null) {
            Intrinsics.throwNpe();
        }
        String str = dateFormat.format(date);
        Intrinsics.checkExpressionValueIsNotNull(str, "simpleFormatter!!.format(ntpDate)");
        return str;
    }

    @NotNull
    public String toString() {
        return INSTANCE.f(this.ntpTime);
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull TimeStamp anotherTimeStamp) {
        Intrinsics.checkParameterIsNotNull(anotherTimeStamp, "anotherTimeStamp");
        long j = this.ntpTime;
        long j2 = anotherTimeStamp.ntpTime;
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }
}
