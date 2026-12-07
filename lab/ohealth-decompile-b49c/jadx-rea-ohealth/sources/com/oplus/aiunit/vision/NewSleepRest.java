package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b'\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u0012J\r\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010$\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010'R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010$\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010'R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010$\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010'R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010$\u001a\u0004\b,\u0010\u0018\"\u0004\b-\u0010'R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010.\u001a\u0004\b/\u0010\u001b\"\u0004\b0\u00101R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010$\u001a\u0004\b2\u0010\u0018\"\u0004\b3\u0010'R\"\u00108\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u00104\u001a\u0004\b5\u0010#\"\u0004\b6\u00107R\"\u0010;\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00104\u001a\u0004\b9\u0010#\"\u0004\b:\u00107R\"\u0010>\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010$\u001a\u0004\b<\u0010\u0018\"\u0004\b=\u0010'R\u0011\u0010@\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b?\u0010\u0018R\u0011\u0010B\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bA\u0010\u0018¨\u0006C"}, d2 = {"Lcom/oplus/aiunit/vision/nsc;", "", "", "bedTime", "wakeUpTime", "bedTimeDayOfWeek", "wakeUpTimeDayOfWeek", "", "createTime", "excludeHoliday", "<init>", "(IIIIJI)V", "startDay", "endDay", "b", "(II)I", "Ljava/util/Calendar;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/util/Calendar;", "time", "", "d", "(I)Ljava/lang/String;", "c", "()I", "e", "r", "()J", "", "q", "()Z", "findNextWeek", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IZ)I", "toString", "()Ljava/lang/String;", "I", "f", "setBedTime", "(I)V", "n", "setWakeUpTime", "g", CmcdData.STREAMING_FORMAT_SS, "o", "setWakeUpTimeDayOfWeek", "J", "j", "setCreateTime", "(J)V", "getExcludeHoliday", "setExcludeHoliday", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "setBedTimeStr", "(Ljava/lang/String;)V", "bedTimeStr", TtmlNode.TAG_P, "setWakeUpTimeStr", "wakeUpTimeStr", CmcdData.STREAM_TYPE_LIVE, "setRestType", "restType", CmcdData.OBJECT_TYPE_MANIFEST, "startTime", "k", "endTime", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.nsc, reason: from toString */
/* loaded from: classes7.dex */
public final class NewSleepRest {

    /* renamed from: a, reason: from kotlin metadata */
    public int bedTime;

    /* renamed from: b, reason: from kotlin metadata */
    public int wakeUpTime;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int bedTimeDayOfWeek;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public int wakeUpTimeDayOfWeek;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public long createTime;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public int excludeHoliday;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public String bedTimeStr;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public String wakeUpTimeStr;

    /* renamed from: i, reason: from kotlin metadata */
    public int restType;

    public NewSleepRest(int i, int i2, int i3, int i4, long j, int i5) {
        this.bedTime = i;
        this.wakeUpTime = i2;
        this.bedTimeDayOfWeek = i3;
        this.wakeUpTimeDayOfWeek = i4;
        this.createTime = j;
        this.excludeHoliday = i5;
        this.bedTimeStr = "";
        this.wakeUpTimeStr = "";
        this.restType = 2;
        this.bedTimeStr = d(i);
        this.wakeUpTimeStr = d(this.wakeUpTime);
    }

    public final int a(int time, boolean findNextWeek) {
        int iM;
        if (findNextWeek) {
            iM = this.bedTime | ((this.bedTimeDayOfWeek + 7) << 16);
        } else {
            iM = m();
        }
        return iM - time;
    }

    public final int b(int startDay, int endDay) {
        int i = endDay - startDay;
        return i < 0 ? i + 7 : i;
    }

    public final int c() {
        int i = this.wakeUpTimeDayOfWeek;
        if (i < this.bedTimeDayOfWeek) {
            i += 7;
        }
        return ((i << 16) | this.wakeUpTime) - m();
    }

    public final String d(int time) {
        return ((time >> 8) & 255) + ":" + (time & 255);
    }

    @NotNull
    public final Calendar e() {
        Calendar calendarI = i();
        calendarI.set(11, pcj.e(this.bedTime));
        calendarI.set(12, pcj.g(this.bedTime));
        int i = calendarI.get(7) - 1;
        calendarI.add(6, b(i != 0 ? i : 7, this.bedTimeDayOfWeek));
        return calendarI;
    }

    /* renamed from: f, reason: from getter */
    public final int getBedTime() {
        return this.bedTime;
    }

    /* renamed from: g, reason: from getter */
    public final int getBedTimeDayOfWeek() {
        return this.bedTimeDayOfWeek;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getBedTimeStr() {
        return this.bedTimeStr;
    }

    public final Calendar i() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(13, 0);
        calendar.set(14, 0);
        Intrinsics.checkNotNull(calendar);
        return calendar;
    }

    /* renamed from: j, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    public final int k() {
        return this.wakeUpTime | (this.wakeUpTimeDayOfWeek << 16);
    }

    /* renamed from: l, reason: from getter */
    public final int getRestType() {
        return this.restType;
    }

    public final int m() {
        return this.bedTime | (this.bedTimeDayOfWeek << 16);
    }

    /* renamed from: n, reason: from getter */
    public final int getWakeUpTime() {
        return this.wakeUpTime;
    }

    /* renamed from: o, reason: from getter */
    public final int getWakeUpTimeDayOfWeek() {
        return this.wakeUpTimeDayOfWeek;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final String getWakeUpTimeStr() {
        return this.wakeUpTimeStr;
    }

    public final boolean q() {
        return this.excludeHoliday == 1;
    }

    public final long r() {
        int iB = b(this.bedTimeDayOfWeek, this.wakeUpTimeDayOfWeek);
        Calendar calendarI = i();
        calendarI.set(11, pcj.e(this.bedTime));
        calendarI.set(12, pcj.g(this.bedTime));
        Calendar calendarI2 = i();
        calendarI2.add(6, iB);
        calendarI2.set(11, pcj.e(this.wakeUpTime));
        calendarI2.set(12, pcj.g(this.wakeUpTime));
        return calendarI2.getTimeInMillis() - calendarI.getTimeInMillis();
    }

    public final void s(int i) {
        this.bedTimeDayOfWeek = i;
    }

    @NotNull
    public String toString() {
        return "NewSleepRest(bedTime=" + d(this.bedTime) + ", wakeUpTime=" + d(this.wakeUpTime) + ", bedTimeDayOfWeek=" + this.bedTimeDayOfWeek + ", wakeUpTimeDayOfWeek=" + this.wakeUpTimeDayOfWeek + ", createTime=" + this.createTime + ", excludeHoliday=" + this.excludeHoliday + ")";
    }

    public /* synthetic */ NewSleepRest(int i, int i2, int i3, int i4, long j, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, (i6 & 16) != 0 ? 0L : j, (i6 & 32) != 0 ? 0 : i5);
    }
}
