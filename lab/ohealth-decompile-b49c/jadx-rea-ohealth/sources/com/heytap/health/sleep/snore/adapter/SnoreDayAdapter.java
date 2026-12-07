package com.heytap.health.sleep.snore.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.health.base.base.BaseRecyclerAdapter;
import com.heytap.health.base.base.BaseViewHolder;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.healthbase.view.HealthProgressBarView;
import com.heytap.health.sleep.R$color;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.oplus.aiunit.vision.b1f;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.tij;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001c\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\rR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/heytap/health/sleep/snore/adapter/SnoreDayAdapter;", "Lcom/heytap/health/base/base/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/tij;", "Landroid/content/Context;", "context", "", "list", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "", "isOsaEnable", "", "y", "(Z)V", "Lcom/heytap/health/base/base/BaseViewHolder;", "holder", "", "position", "t", "(Lcom/heytap/health/base/base/BaseViewHolder;I)V", CmcdData.STREAM_TYPE_LIVE, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "isSupportSnore", "()Z", "z", "n", "", "Lcom/oplus/aiunit/vision/b1f;", "o", "Ljava/util/List;", "progressSegmentList", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnoreDayAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnoreDayAdapter.kt\ncom/heytap/health/sleep/snore/adapter/SnoreDayAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n1#2:150\n*E\n"})
/* loaded from: classes11.dex */
public final class SnoreDayAdapter extends BaseRecyclerAdapter<tij> {
    public static final int q = 8;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public Context context;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isSupportSnore;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isOsaEnable;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public List<b1f> progressSegmentList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnoreDayAdapter(@NotNull Context context, @NotNull List<tij> list) {
        super(list, R$layout.health_sleep_frg_snore_day_item);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        this.context = context;
        this.progressSegmentList = CollectionsKt.mutableListOf(new b1f(0.0f, 10.0f, context.getColor(R$color.health_sleep_7366FF), this.context.getString(R$string.health_sleep_snore_level_normal), ""), new b1f(11.0f, 20.0f, this.context.getColor(R$color.health_sleep_FFAF52), this.context.getString(R$string.health_sleep_low_isk), ""), new b1f(21.0f, 30.0f, this.context.getColor(R$color.health_sleep_FF813A), this.context.getString(R$string.health_sleep_medium_misk), ""), new b1f(31.0f, 40.0f, this.context.getColor(R$color.health_sleep_FF542F), this.context.getString(R$string.health_sleep_high_misk), ""));
    }

    @Override // com.heytap.health.base.base.BaseRecyclerAdapter
    public void t(@NotNull BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        tij tijVar = (tij) this.i.get(position);
        TextView textView = (TextView) holder.getView(R$id.tvSnoreRiskLevel);
        HealthProgressBarView healthProgressBarView = (HealthProgressBarView) holder.getView(R$id.progressBarView);
        TextView textView2 = (TextView) holder.getView(R$id.tvSnoreTip);
        textView2.setText(R$string.health_sleep_snore_risk_tips);
        Intrinsics.checkNotNull(healthProgressBarView);
        healthProgressBarView.setDrawCursor(true);
        healthProgressBarView.setIntervalPx((int) UIUtil.dip(this.context, 1.88f));
        healthProgressBarView.setCursorColor(ContextCompat.getColor(this.context, com.heytap.health.base.R$color.lib_base_colorBlack));
        healthProgressBarView.setDescribeType(HealthProgressBarView.DescribeTextType.CENTER);
        healthProgressBarView.setCurSorType(HealthProgressBarView.CurSorType.CENTER);
        Intrinsics.checkNotNull(textView);
        textView.setText(R$string.health_sleep_no_assessment);
        OsaResultBean osaResultBean = tijVar.getOsaResultBean();
        healthProgressBarView.setVisibility(0);
        if (osaResultBean == null) {
            healthProgressBarView.setVisibility(8);
            healthProgressBarView.setData(this.progressSegmentList, -1.0f);
            Intrinsics.checkNotNull(textView2);
            textView2.setVisibility(8);
            return;
        }
        byte osaLevel = osaResultBean.getOsaLevel();
        boolean zB = bwa.b(osaResultBean.getRecordTimeInterval(), 0);
        f2b.o("SnoreDayAdapter", "osaLevel:" + ((int) osaLevel) + " ,fromType:" + osaResultBean.getFromType() + ", date:" + osaResultBean.getDate() + ", isOpenRecord:" + zB);
        if (osaLevel == 0) {
            healthProgressBarView.setData(this.progressSegmentList, 5.0f);
            textView.setText(R$string.health_sleep_snore_level_normal);
            textView2.setVisibility(0);
            return;
        }
        if (osaLevel == 1) {
            healthProgressBarView.setData(this.progressSegmentList, 15.0f);
            textView.setText(R$string.health_sleep_low_isk);
            textView2.setVisibility(0);
            return;
        }
        if (osaLevel == 2) {
            healthProgressBarView.setData(this.progressSegmentList, 25.0f);
            textView.setText(R$string.health_sleep_medium_misk);
            textView2.setVisibility(0);
            return;
        }
        if (osaLevel == 3) {
            healthProgressBarView.setData(this.progressSegmentList, 35.0f);
            textView.setText(R$string.health_sleep_high_misk);
            textView2.setVisibility(0);
            return;
        }
        healthProgressBarView.setData(this.progressSegmentList, -1.0f);
        textView2.setVisibility(8);
        if (osaLevel == -1) {
            healthProgressBarView.setVisibility(8);
            textView2.setVisibility(0);
            if (osaResultBean.getFromType() != 0) {
                if (tijVar.getTotalSleepTime() < 180) {
                    textView2.setText(R$string.health_sleep_no_snore_result_tip1);
                    return;
                } else {
                    if (zB) {
                        textView2.setText(R$string.health_sleep_no_snore_result_tip2);
                        return;
                    }
                    return;
                }
            }
            if (!this.isSupportSnore) {
                textView2.setVisibility(8);
            } else if (this.isOsaEnable) {
                textView2.setText(R$string.health_sleep_no_snore_level_tip1_v2);
            } else {
                textView2.setText(R$string.health_sleep_no_snore_level_tip2_v2);
            }
        }
    }

    public final void y(boolean isOsaEnable) {
        this.isOsaEnable = isOsaEnable;
        Collection mData = this.i;
        Intrinsics.checkNotNullExpressionValue(mData, "mData");
        if (mData.isEmpty()) {
            return;
        }
        notifyDataSetChanged();
    }

    public final void z(boolean z) {
        this.isSupportSnore = z;
    }
}
