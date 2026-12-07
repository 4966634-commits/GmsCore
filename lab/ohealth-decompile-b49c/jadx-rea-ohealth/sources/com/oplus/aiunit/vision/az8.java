package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.livedata.OLiveData;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\u0011\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014\"\u0004\b\u0017\u0010\u0016R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010$\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001a\u0010!\"\u0004\b\"\u0010#R\"\u0010'\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\"\u0010)\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b(\u0010\u0016¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/az8;", "", "<init>", "()V", "", "borderStartTime", "borderEndTime", "(JJ)V", "curTime", "", "rangeDay", "divideHour", "", "isSlide", "", "f", "(JIIZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "g", "(J)V", "setBorderEndTime", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/oplus/aiunit/vision/az8$b;", "c", "Lcom/heytap/health/base/livedata/OLiveData;", "e", "()Lcom/heytap/health/base/livedata/OLiveData;", "pageLiveData", "d", "I", "()I", "setCurrentItemIndex", "(I)V", "currentItemIndex", "getLastDaySleepStartTime", "setLastDaySleepStartTime", "lastDaySleepStartTime", "setLastRequestTime", "lastRequestTime", "health_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class az8 {
    public static final int h = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: b, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<b> pageLiveData;

    /* renamed from: d, reason: from kotlin metadata */
    public int currentItemIndex;

    /* renamed from: e, reason: from kotlin metadata */
    public long lastDaySleepStartTime;

    /* renamed from: f, reason: from kotlin metadata */
    public long lastRequestTime;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/az8$b;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "sendStartTimestamp", "b", "sendEndTimestamp", "health_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @JvmField
        public long sendStartTimestamp;

        /* renamed from: b, reason: from kotlin metadata */
        @JvmField
        public long sendEndTimestamp;
    }

    public az8() {
        this.pageLiveData = new OLiveData<>();
    }

    /* renamed from: a, reason: from getter */
    public final long getBorderEndTime() {
        return this.borderEndTime;
    }

    /* renamed from: b, reason: from getter */
    public final long getBorderStartTime() {
        return this.borderStartTime;
    }

    /* renamed from: c, reason: from getter */
    public final int getCurrentItemIndex() {
        return this.currentItemIndex;
    }

    /* renamed from: d, reason: from getter */
    public final long getLastRequestTime() {
        return this.lastRequestTime;
    }

    @NotNull
    public final OLiveData<b> e() {
        return this.pageLiveData;
    }

    public final void f(long curTime, int rangeDay, int divideHour, boolean isSlide) {
        wv8 wv8Var = wv8.a;
        f2b.o("HealthPageDateUtils", "getRequestTimeRange:" + wv8Var.q(curTime, "yyy-MM-dd HH:mm") + "/borderStartTime:" + wv8Var.q(this.borderStartTime, "yyy-MM-dd HH:mm") + "/borderEndTime:" + wv8Var.q(this.borderEndTime, "yyy-MM-dd HH:mm"));
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        this.lastRequestTime = curTime;
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(curTime), zoneIdSystemDefault);
        LocalDateTime localDateTimeWithNano = localDateTimeOfInstant.getHour() >= divideHour ? LocalDateTime.of(localDateTimeOfInstant.toLocalDate(), LocalTime.MIN).withHour(divideHour).withMinute(0).withSecond(0).withNano(0) : LocalDateTime.of(localDateTimeOfInstant.toLocalDate().minusDays(1L), LocalTime.MIN).withHour(divideHour).withMinute(0).withSecond(0).withNano(0);
        if (isSlide) {
            if (curTime >= this.lastDaySleepStartTime || curTime <= this.borderStartTime) {
                f2b.o("HealthPageDateUtils", "time range error");
                return;
            }
        } else if (curTime > this.lastDaySleepStartTime || curTime < this.borderStartTime) {
            f2b.o("HealthPageDateUtils", "time range error");
            return;
        }
        long j = rangeDay / 2;
        LocalDate localDateMinusDays = localDateTimeWithNano.toLocalDate().minusDays(j);
        LocalTime localTime = LocalTime.MIN;
        long epochMilli = LocalDateTime.of(localDateMinusDays, localTime).withHour(divideHour).withMinute(0).withSecond(0).withNano(0).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        long epochMilli2 = LocalDateTime.of(localDateTimeWithNano.toLocalDate().plusDays(j + 1), localTime).withHour(divideHour).withMinute(0).withSecond(0).withNano(0).atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - 1;
        long j2 = this.borderStartTime;
        if (epochMilli >= j2) {
            j2 = epochMilli;
        }
        long j3 = this.borderEndTime;
        if (epochMilli2 > j3) {
            epochMilli2 = j3;
        }
        this.currentItemIndex = RangesKt.coerceAtLeast((int) (localDateTimeWithNano.toLocalDate().toEpochDay() - LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), zoneIdSystemDefault).toLocalDate().toEpochDay()), 0);
        f2b.c("HealthPageDateUtils", "result:" + wv8Var.q(j2, "yyy-MM-dd HH:mm") + "/sendEndTimestamp:" + wv8Var.q(epochMilli2, "yyy-MM-dd HH:mm") + "/currentItemIndex:" + this.currentItemIndex);
        OLiveData<b> oLiveData = this.pageLiveData;
        b bVar = new b();
        bVar.sendStartTimestamp = j2;
        bVar.sendEndTimestamp = epochMilli2;
        oLiveData.postValue(bVar);
    }

    public final void g(long j) {
        this.borderStartTime = j;
    }

    public az8(long j, long j2) {
        this();
        this.borderStartTime = j;
        this.borderEndTime = j2;
        this.lastDaySleepStartTime = wv8.a.o(j2);
    }
}
