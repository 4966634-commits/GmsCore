package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.HeartRate;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u0006\u0010\t\"\u0004\b\u000f\u0010\u000bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\"\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/y29;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/HeartRate;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "c", "()Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;)V", "heartRateList", "Lcom/heytap/health/core/widget/charts/data/HealthCandleEntry;", "b", "g", "candleEntryList", "Lcom/oplus/aiunit/vision/q49;", "Lcom/oplus/aiunit/vision/q49;", "()Lcom/oplus/aiunit/vision/q49;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/q49;)V", "heartRateDataStatusBean", "", "f", "()Z", "isEmpty", "", "e", "()J", "lastDataTime", "", "d", "()I", "lastData", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class y29 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public List<HeartRate> heartRateList = new ArrayList();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public List<HealthCandleEntry> candleEntryList = new ArrayList();

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public q49 heartRateDataStatusBean;

    @NotNull
    public final List<HealthCandleEntry> a() {
        return this.candleEntryList;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final q49 getHeartRateDataStatusBean() {
        return this.heartRateDataStatusBean;
    }

    @NotNull
    public final List<HeartRate> c() {
        return this.heartRateList;
    }

    public final int d() {
        if (f()) {
            return 0;
        }
        return this.heartRateList.get(r1.size() - 1).getHeartRateValue();
    }

    public final long e() {
        if (f()) {
            return 0L;
        }
        return this.heartRateList.get(r2.size() - 1).getDataCreatedTimestamp();
    }

    public final boolean f() {
        return this.heartRateList.isEmpty();
    }

    public final void g(@NotNull List<HealthCandleEntry> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.candleEntryList = list;
    }

    public final void h(@Nullable q49 q49Var) {
        this.heartRateDataStatusBean = q49Var;
    }

    public final void i(@NotNull List<HeartRate> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.heartRateList = list;
    }
}
