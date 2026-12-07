package com.heytap.health.sleep.day.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.SpaceInfo;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\bR\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\bR$\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R/\u0010(\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0#0\u001d8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b'\u0010!¨\u0006)"}, d2 = {"Lcom/heytap/health/sleep/day/viewmodel/SleepDayControlModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "curSelectTime", "", "n", "(J)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "J", "o", "()J", "u", "borderStartTime", "j", "getBorderEndTime", "t", "borderEndTime", "", "value", "k", "Z", "r", "()Z", "isFirstDay", CmcdData.STREAM_TYPE_LIVE, CmcdData.STREAMING_FORMAT_SS, "isLastDay", "Lcom/heytap/health/base/livedata/OLiveData;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/base/livedata/OLiveData;", TtmlNode.TAG_P, "()Lcom/heytap/health/base/livedata/OLiveData;", "refreshViewOLive", "", "", "", "Lcom/heytap/databaseengine/model/SpaceInfo;", "getSpaceDataOLive", "spaceDataOLive", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepDayControlModel extends ViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: j, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean isFirstDay;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isLastDay;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Long> refreshViewOLive = new OLiveData<>();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Map<String, List<SpaceInfo>>> spaceDataOLive = new OLiveData<>();

    public final void n(long curSelectTime) {
        long j = this.borderStartTime;
        boolean z = true;
        this.isFirstDay = curSelectTime <= j || j == 0;
        long j2 = this.borderEndTime;
        if (curSelectTime < j2 && j2 != 0) {
            z = false;
        }
        this.isLastDay = z;
        f2b.c("SleepDayControlModel", "setCurSleepDayBean startTimestamp:" + i55.a(j, "yyyy-MM-dd HH:mm:ss") + "/endTimestamp:" + i55.a(this.borderEndTime, "yyyy-MM-dd HH:mm:ss") + "/curDataTime:" + i55.a(curSelectTime, "yyyy-MM-dd HH:mm:ss") + "/" + this.isFirstDay + "/" + this.isLastDay);
        this.refreshViewOLive.postValue(Long.valueOf(curSelectTime));
    }

    /* renamed from: o, reason: from getter */
    public final long getBorderStartTime() {
        return this.borderStartTime;
    }

    @NotNull
    public final OLiveData<Long> p() {
        return this.refreshViewOLive;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getIsFirstDay() {
        return this.isFirstDay;
    }

    /* renamed from: s, reason: from getter */
    public final boolean getIsLastDay() {
        return this.isLastDay;
    }

    public final void t(long j) {
        this.borderEndTime = j;
    }

    public final void u(long j) {
        this.borderStartTime = j;
    }
}
