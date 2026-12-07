package com.oplus.aiunit.vision;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.health.insight.HRV;
import com.heytap.health.health.insight.HeartRate;
import com.heytap.health.health.insight.Sleep;
import com.heytap.health.health.insight.Snore;
import com.heytap.health.insight.singledimen.ErrorViewHolder;
import com.heytap.health.insight.singledimen.base.EmptyViewHolder;
import com.heytap.health.insight.singledimen.base.TrendViewHolder;
import com.heytap.health.insight.singledimen.heartrate.HeartRateViewHolder;
import com.heytap.health.insight.singledimen.hrv.HrvViewHolder;
import com.heytap.health.insight.singledimen.util.TrackUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001dB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0007J\u001f\u0010\u001f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010!R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/ovn;", "Lcom/oplus/aiunit/vision/hs9;", "Lcom/heytap/health/insight/singledimen/base/TrendViewHolder;", "", "", "stillNeedCardNum", "<init>", "(I)V", "Landroid/view/ViewGroup;", "parent", "viewType", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/view/ViewGroup;I)Lcom/heytap/health/insight/singledimen/base/TrendViewHolder;", "holder", "position", "", "g", "(Lcom/heytap/health/insight/singledimen/base/TrendViewHolder;I)V", "Landroidx/lifecycle/MutableLiveData;", "c", "()Landroidx/lifecycle/MutableLiveData;", "getItemViewType", "(I)I", "getItemCount", "()I", CityBean.POS, "", "b", "(I)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "viewParent", "f", "(ILandroid/view/ViewGroup;)Lcom/heytap/health/insight/singledimen/base/TrendViewHolder;", "I", "Lcom/heytap/health/insight/singledimen/d;", "Lcom/heytap/health/insight/singledimen/d;", "trendCardControl", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ovn implements hs9<TrendViewHolder> {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final int stillNeedCardNum;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.health.insight.singledimen.d trendCardControl = com.heytap.health.insight.singledimen.d.a;

    public ovn(int i) {
        this.stillNeedCardNum = i;
    }

    @Override // com.oplus.aiunit.vision.gs9
    public void a(int pos) {
        TrackUtil.a.e(pos);
    }

    @Override // com.oplus.aiunit.vision.gs9
    @NotNull
    public String b(int pos) {
        TrackUtil trackUtil = TrackUtil.a;
        r51 r51VarG = this.trendCardControl.g(pos);
        return trackUtil.a(r51VarG != null ? r51VarG.getFinalVisibleType() : null);
    }

    @Override // com.oplus.aiunit.vision.gs9
    @Nullable
    public MutableLiveData<TrendViewHolder> c() {
        return null;
    }

    public final TrendViewHolder f(int viewType, ViewGroup viewParent) {
        int i = viewType - 40;
        if (i == Sleep.SLEEP_DURATION_WEEK.getId() || i == Sleep.SLEEP_PATTERN_WEEK.getId() || i == Sleep.SLEEP_SCORE_WEEK.getId() || i == Snore.SNORE_DURATION_WEEK.getId() || i == Snore.SNORE_DECIBEL_WEEK.getId() || i == Snore.SNORE_RISK_WEEK.getId() || i == Snore.SNORE_TIMES_WEEK.getId()) {
            View viewInflate = LayoutInflater.from(viewParent.getContext()).inflate(com.heytap.health.health.impl.R$layout.health_insight_empty_layout, viewParent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new EmptyViewHolder(viewInflate);
        }
        if (i == HeartRate.HR_REST_MONTH.getId() || i == HeartRate.HR_REST_WEEK.getId() || i == HeartRate.HR_SLEEP_BASE_MONTH.getId() || i == HeartRate.HR_SLEEP_BASE_WEEK.getId() || i == HeartRate.HR_WALK_MONTH.getId() || i == HeartRate.HR_WALK_WEEK.getId()) {
            View viewInflate2 = LayoutInflater.from(viewParent.getContext()).inflate(com.heytap.health.health.impl.R$layout.health_insight_heart_rate_layout, viewParent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new HeartRateViewHolder(viewInflate2);
        }
        if (i == HRV.HRV_WEEK.getId() || i == HRV.HRV_MONTH.getId()) {
            View viewInflate3 = LayoutInflater.from(viewParent.getContext()).inflate(com.heytap.health.health.impl.R$layout.health_insight_hrv_viewholder, viewParent, false);
            Intrinsics.checkNotNull(viewInflate3);
            return new HrvViewHolder(viewInflate3);
        }
        f2b.g("InsightTrendAnalysisAdapter", "getViewHolderForType errorType:" + viewType + ", allCard:" + this.trendCardControl.l());
        return new ErrorViewHolder(new TextView(viewParent.getContext()));
    }

    @Override // com.oplus.aiunit.vision.gs9
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void e(@NotNull TrendViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        f2b.o("InsightTrendAnalysisAdapter", "onBindViewHolder pos:" + position + ", totalCount:" + getItemCount());
        r51 r51VarG = this.trendCardControl.g(position);
        if (r51VarG != null) {
            holder.G(r51VarG);
            return;
        }
        f2b.g("InsightTrendAnalysisAdapter", "onBindViewHolder contentLogics is null:" + this.trendCardControl.l());
    }

    @Override // com.oplus.aiunit.vision.gs9
    public int getItemCount() {
        return this.trendCardControl.e();
    }

    @Override // com.oplus.aiunit.vision.gs9
    public int getItemViewType(int position) {
        return this.trendCardControl.f(position);
    }

    @Override // com.oplus.aiunit.vision.gs9
    @NotNull
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public TrendViewHolder d(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        f2b.o("InsightTrendAnalysisAdapter", "onCreateViewHolder viewType:" + viewType);
        return f(viewType, parent);
    }
}
