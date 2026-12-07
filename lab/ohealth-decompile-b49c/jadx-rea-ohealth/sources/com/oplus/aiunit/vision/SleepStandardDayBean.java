package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.newsleep.SleepAdvice;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0012\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\"\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0013\u0010\rR\"\u0010\u0018\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\rR\"\u0010\u001c\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\t\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\rR\"\u0010#\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0015\u0010 \"\u0004\b!\u0010\"R\"\u0010&\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\t\u001a\u0004\b%\u0010\u000b\"\u0004\b\u001e\u0010\rR\"\u0010)\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\t\u001a\u0004\b(\u0010\u000b\"\u0004\b$\u0010\rR\"\u0010*\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001f\u001a\u0004\b\b\u0010 \"\u0004\b'\u0010\"R\"\u00100\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010,\u001a\u0004\b\u0019\u0010-\"\u0004\b.\u0010/R$\u00107\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010>\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/oplus/aiunit/vision/fej;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "c", "()J", "k", "(J)V", "curMinTime", "b", "getCurDayStartTime", "j", "curDayStartTime", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "beforeMinTime", "d", "getSleepInTime", CmcdData.OBJECT_TYPE_MANIFEST, "sleepInTime", "e", "getSleepOutTime", "o", "sleepOutTime", "", "f", "I", "()I", "q", "(I)V", "totalSleepTime", "g", "getAdviceInTime", "adviceInTime", CmcdData.STREAMING_FORMAT_HLS, "getAdviceOutTime", "adviceOutTime", "adviceSleepTime", "", "Z", "()Z", TtmlNode.TAG_P, "(Z)V", "isStandard", "Lcom/heytap/databaseengine/model/newsleep/SleepAdvice;", "Lcom/heytap/databaseengine/model/newsleep/SleepAdvice;", "getSleepAdvice", "()Lcom/heytap/databaseengine/model/newsleep/SleepAdvice;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/databaseengine/model/newsleep/SleepAdvice;)V", "sleepAdvice", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", "getSleepMainData", "()Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", "n", "(Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;)V", "sleepMainData", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.fej, reason: from toString */
/* loaded from: classes11.dex */
public final class SleepStandardDayBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public long curMinTime;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public long curDayStartTime;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public long beforeMinTime;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public long sleepInTime;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public long sleepOutTime;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public int totalSleepTime;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public long adviceInTime;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public long adviceOutTime;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public int adviceSleepTime;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public boolean isStandard;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public SleepAdvice sleepAdvice;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public SleepMainData sleepMainData;

    /* renamed from: a, reason: from getter */
    public final int getAdviceSleepTime() {
        return this.adviceSleepTime;
    }

    /* renamed from: b, reason: from getter */
    public final long getBeforeMinTime() {
        return this.beforeMinTime;
    }

    /* renamed from: c, reason: from getter */
    public final long getCurMinTime() {
        return this.curMinTime;
    }

    /* renamed from: d, reason: from getter */
    public final int getTotalSleepTime() {
        return this.totalSleepTime;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsStandard() {
        return this.isStandard;
    }

    public final void f(long j) {
        this.adviceInTime = j;
    }

    public final void g(long j) {
        this.adviceOutTime = j;
    }

    public final void h(int i) {
        this.adviceSleepTime = i;
    }

    public final void i(long j) {
        this.beforeMinTime = j;
    }

    public final void j(long j) {
        this.curDayStartTime = j;
    }

    public final void k(long j) {
        this.curMinTime = j;
    }

    public final void l(@Nullable SleepAdvice sleepAdvice) {
        this.sleepAdvice = sleepAdvice;
    }

    public final void m(long j) {
        this.sleepInTime = j;
    }

    public final void n(@Nullable SleepMainData sleepMainData) {
        this.sleepMainData = sleepMainData;
    }

    public final void o(long j) {
        this.sleepOutTime = j;
    }

    public final void p(boolean z) {
        this.isStandard = z;
    }

    public final void q(int i) {
        this.totalSleepTime = i;
    }

    @NotNull
    public String toString() {
        return "SleepStandardDayBean(curMinTime=" + this.curMinTime + ", curDayStartTime=" + this.curDayStartTime + ", beforeMinTime=" + this.beforeMinTime + ", sleepInTime=" + this.sleepInTime + ", sleepOutTime=" + this.sleepOutTime + ", totalSleepTime=" + this.totalSleepTime + ", adviceInTime=" + this.adviceInTime + ", adviceOutTime=" + this.adviceOutTime + ", adviceSleepTime=" + this.adviceSleepTime + ", isStandard=" + this.isStandard + ", sleepAdvice=" + this.sleepAdvice + ", sleepMainData=" + this.sleepMainData + ")";
    }
}
