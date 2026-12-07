package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b7\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\"\u0010#\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\"\u0010&\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0018\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u001cR\"\u0010)\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0018\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR\"\u0010,\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0011\u001a\u0004\b*\u0010\u0013\"\u0004\b+\u0010\u0015R\"\u00100\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0011\u001a\u0004\b.\u0010\u0013\"\u0004\b/\u0010\u0015R\"\u00103\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0011\u001a\u0004\b1\u0010\u0013\"\u0004\b2\u0010\u0015R\"\u00106\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0011\u001a\u0004\b4\u0010\u0013\"\u0004\b5\u0010\u0015R\"\u00109\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0011\u001a\u0004\b7\u0010\u0013\"\u0004\b8\u0010\u0015R\"\u0010<\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0011\u001a\u0004\b:\u0010\u0013\"\u0004\b;\u0010\u0015R\"\u0010?\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0011\u001a\u0004\b=\u0010\u0013\"\u0004\b>\u0010\u0015R\"\u0010A\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b@\u0010\u0015R\"\u0010D\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013\"\u0004\bC\u0010\u0015R\"\u0010G\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010\u0011\u001a\u0004\b \u0010\u0013\"\u0004\bF\u0010\u0015R(\u0010O\u001a\b\u0012\u0004\u0012\u00020I0H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\b-\u0010L\"\u0004\bM\u0010N¨\u0006P"}, d2 = {"Lcom/oplus/aiunit/vision/y6j;", "", "", "curDayStartTime", "curDayEndTime", "", "Lcom/oplus/aiunit/vision/r3j;", "sleepFrgBeanList", "<init>", "(JJLjava/util/List;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "", "toString", "()Ljava/lang/String;", "", "I", "getDate", "()I", "setDate", "(I)V", "date", "b", "J", "getCurDayStartTime", "()J", "setCurDayStartTime", "(J)V", "c", "getCurDayEndTime", "setCurDayEndTime", "d", "e", "setSleep3HoursBeforeTime", "sleep3HoursBeforeTime", "f", "setSleepInTime", "sleepInTime", "g", "setSleepOutTime", "sleepOutTime", CmcdData.STREAM_TYPE_LIVE, "setTotalSleepTime", "totalSleepTime", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "setTotalDeepSleepTime", "totalDeepSleepTime", "j", "setTotalLightlySleepTime", "totalLightlySleepTime", "k", "setTotalREMSleepTime", "totalREMSleepTime", CmcdData.OBJECT_TYPE_MANIFEST, "setTotalWakeTime", "totalWakeTime", "n", "setWakeCount", "wakeCount", "getSource", "setSource", "source", "setDeepSleepScale", "deepSleepScale", "o", "setLightlySleepScale", "lightlySleepScale", TtmlNode.TAG_P, "setRemSleepScale", "remSleepScale", "", "Lcom/heytap/health/core/widget/charts/data/SleepUnitData;", "q", "Ljava/util/List;", "()Ljava/util/List;", "setSleepUnitDataList", "(Ljava/util/List;)V", "sleepUnitDataList", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepMainBean.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepMainBean.kt\ncom/heytap/health/sleep/bean/SleepMainBean\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,105:1\n1869#2,2:106\n*S KotlinDebug\n*F\n+ 1 SleepMainBean.kt\ncom/heytap/health/sleep/bean/SleepMainBean\n*L\n60#1:106,2\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.y6j, reason: from toString */
/* loaded from: classes11.dex */
public final class SleepMainBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int date;

    /* renamed from: b, reason: from kotlin metadata */
    public long curDayStartTime;

    /* renamed from: c, reason: from kotlin metadata */
    public long curDayEndTime;

    /* renamed from: d, reason: from kotlin metadata */
    public long sleep3HoursBeforeTime;

    /* renamed from: e, reason: from kotlin metadata */
    public long sleepInTime;

    /* renamed from: f, reason: from kotlin metadata */
    public long sleepOutTime;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public int totalSleepTime;

    /* renamed from: h, reason: from kotlin metadata */
    public int totalDeepSleepTime;

    /* renamed from: i, reason: from kotlin metadata */
    public int totalLightlySleepTime;

    /* renamed from: j, reason: from kotlin metadata */
    public int totalREMSleepTime;

    /* renamed from: k, reason: from kotlin metadata */
    public int totalWakeTime;

    /* renamed from: l, reason: from kotlin metadata */
    public int wakeCount;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public int source;

    /* renamed from: n, reason: from kotlin metadata */
    public int deepSleepScale;

    /* renamed from: o, reason: from kotlin metadata */
    public int lightlySleepScale;

    /* renamed from: p, reason: from kotlin metadata */
    public int remSleepScale;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public List<SleepUnitData> sleepUnitDataList;

    public SleepMainBean(long j, long j2, @NotNull List<? extends r3j> sleepFrgBeanList) {
        Intrinsics.checkNotNullParameter(sleepFrgBeanList, "sleepFrgBeanList");
        this.sleepUnitDataList = new ArrayList();
        this.date = h55.i(j2);
        this.curDayStartTime = j;
        this.curDayEndTime = j2;
        for (r3j r3jVar : sleepFrgBeanList) {
            long j3 = this.sleepInTime;
            if (j3 == 0 || j3 > r3jVar.j()) {
                this.sleepInTime = r3jVar.j();
            }
            if (r3jVar.d() > this.sleepOutTime) {
                this.sleepOutTime = r3jVar.d();
            }
            this.totalSleepTime += r3jVar.n();
            this.totalDeepSleepTime += r3jVar.k();
            this.totalLightlySleepTime += r3jVar.l();
            this.totalREMSleepTime += r3jVar.m();
            this.totalWakeTime += r3jVar.o();
            this.wakeCount += r3jVar.p();
            List<SleepUnitData> list = this.sleepUnitDataList;
            List<SleepUnitData> listI = r3jVar.i();
            Intrinsics.checkNotNullExpressionValue(listI, "getSleepUnitDataList(...)");
            list.addAll(listI);
        }
        this.sleep3HoursBeforeTime = Math.max(this.sleepInTime - 10800000, j);
        this.source = 1;
        a();
    }

    public final void a() {
        if (this.totalSleepTime > 0) {
            if (this.totalDeepSleepTime > 0) {
                this.deepSleepScale = (int) Math.ceil((r1 * 100.0f) / r0);
            }
            if (this.totalREMSleepTime > 0) {
                this.remSleepScale = (int) Math.ceil((r0 * 100.0f) / this.totalSleepTime);
            }
        }
        this.lightlySleepScale = (100 - this.deepSleepScale) - this.remSleepScale;
    }

    /* renamed from: b, reason: from getter */
    public final int getDeepSleepScale() {
        return this.deepSleepScale;
    }

    /* renamed from: c, reason: from getter */
    public final int getLightlySleepScale() {
        return this.lightlySleepScale;
    }

    /* renamed from: d, reason: from getter */
    public final int getRemSleepScale() {
        return this.remSleepScale;
    }

    /* renamed from: e, reason: from getter */
    public final long getSleep3HoursBeforeTime() {
        return this.sleep3HoursBeforeTime;
    }

    /* renamed from: f, reason: from getter */
    public final long getSleepInTime() {
        return this.sleepInTime;
    }

    /* renamed from: g, reason: from getter */
    public final long getSleepOutTime() {
        return this.sleepOutTime;
    }

    @NotNull
    public final List<SleepUnitData> h() {
        return this.sleepUnitDataList;
    }

    /* renamed from: i, reason: from getter */
    public final int getTotalDeepSleepTime() {
        return this.totalDeepSleepTime;
    }

    /* renamed from: j, reason: from getter */
    public final int getTotalLightlySleepTime() {
        return this.totalLightlySleepTime;
    }

    /* renamed from: k, reason: from getter */
    public final int getTotalREMSleepTime() {
        return this.totalREMSleepTime;
    }

    /* renamed from: l, reason: from getter */
    public final int getTotalSleepTime() {
        return this.totalSleepTime;
    }

    /* renamed from: m, reason: from getter */
    public final int getTotalWakeTime() {
        return this.totalWakeTime;
    }

    /* renamed from: n, reason: from getter */
    public final int getWakeCount() {
        return this.wakeCount;
    }

    @NotNull
    public String toString() {
        return "SleepMainBean(date=" + this.date + ", sleep3HoursBeforeTime=" + h55.t(this.sleep3HoursBeforeTime, "yyy-MMM-dd HH:mm") + ", sleepInTime=" + h55.t(this.sleepInTime, "yyy-MMM-dd HH:mm") + ", sleepOutTime=" + h55.t(this.sleepOutTime, "yyy-MMM-dd HH:mm") + ", totalSleepTime=" + this.totalSleepTime + ", source=" + this.source + ")";
    }
}
