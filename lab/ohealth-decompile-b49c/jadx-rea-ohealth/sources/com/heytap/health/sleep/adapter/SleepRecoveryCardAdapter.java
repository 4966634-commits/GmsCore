package com.heytap.health.sleep.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseRecyclerAdapter;
import com.heytap.health.base.base.BaseViewHolder;
import com.heytap.health.sleep.R$drawable;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.adapter.SleepRecoveryCardAdapter;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wv8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eJ\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/sleep/adapter/SleepRecoveryCardAdapter;", "Lcom/heytap/health/base/base/BaseRecyclerAdapter;", "Lcom/heytap/health/sleep/adapter/SleepRecoveryCardAdapter$a;", "Lcom/heytap/health/base/base/BaseViewHolder;", "holder", "", "position", "", "t", "(Lcom/heytap/health/base/base/BaseViewHolder;I)V", "Landroid/content/Context;", CmcdData.STREAM_TYPE_LIVE, "Landroid/content/Context;", "context", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepRecoveryCardAdapter extends BaseRecyclerAdapter<SleepRecoveryCardBean> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0004R\u0017\u0010\u0019\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0007R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0004R\u0017\u0010\u001d\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u001a\u0010\u0007R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0004R\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010%\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b\f\u0010\"¨\u0006&"}, d2 = {"Lcom/heytap/health/sleep/adapter/SleepRecoveryCardAdapter$a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "b", "()Z", "hasData", "I", "c", "iconRes", "Ljava/lang/String;", "g", "titleStr", "d", "f", "titleColorRes", "e", CmcdData.STREAMING_FORMAT_HLS, "valueStr", "state", "rangeStr", "", "J", "getCurDayStartTime", "()J", "curDayStartTime", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "curDayEndTime", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.sleep.adapter.SleepRecoveryCardAdapter$a, reason: from toString */
    public static final /* data */ class SleepRecoveryCardBean {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean hasData;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int iconRes;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String titleStr;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int titleColorRes;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String valueStr;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int state;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String rangeStr;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final long curDayStartTime;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final long curDayEndTime;

        /* renamed from: a, reason: from getter */
        public final long getCurDayEndTime() {
            return this.curDayEndTime;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getHasData() {
            return this.hasData;
        }

        /* renamed from: c, reason: from getter */
        public final int getIconRes() {
            return this.iconRes;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getRangeStr() {
            return this.rangeStr;
        }

        /* renamed from: e, reason: from getter */
        public final int getState() {
            return this.state;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SleepRecoveryCardBean)) {
                return false;
            }
            SleepRecoveryCardBean sleepRecoveryCardBean = (SleepRecoveryCardBean) other;
            return this.hasData == sleepRecoveryCardBean.hasData && this.iconRes == sleepRecoveryCardBean.iconRes && Intrinsics.areEqual(this.titleStr, sleepRecoveryCardBean.titleStr) && this.titleColorRes == sleepRecoveryCardBean.titleColorRes && Intrinsics.areEqual(this.valueStr, sleepRecoveryCardBean.valueStr) && this.state == sleepRecoveryCardBean.state && Intrinsics.areEqual(this.rangeStr, sleepRecoveryCardBean.rangeStr) && this.curDayStartTime == sleepRecoveryCardBean.curDayStartTime && this.curDayEndTime == sleepRecoveryCardBean.curDayEndTime;
        }

        /* renamed from: f, reason: from getter */
        public final int getTitleColorRes() {
            return this.titleColorRes;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getTitleStr() {
            return this.titleStr;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String getValueStr() {
            return this.valueStr;
        }

        public int hashCode() {
            return (((((((((((((((Boolean.hashCode(this.hasData) * 31) + Integer.hashCode(this.iconRes)) * 31) + this.titleStr.hashCode()) * 31) + Integer.hashCode(this.titleColorRes)) * 31) + this.valueStr.hashCode()) * 31) + Integer.hashCode(this.state)) * 31) + this.rangeStr.hashCode()) * 31) + Long.hashCode(this.curDayStartTime)) * 31) + Long.hashCode(this.curDayEndTime);
        }

        @NotNull
        public String toString() {
            return "SleepRecoveryCardBean(hasData=" + this.hasData + ", iconRes=" + this.iconRes + ", titleStr=" + this.titleStr + ", titleColorRes=" + this.titleColorRes + ", valueStr=" + this.valueStr + ", state=" + this.state + ", rangeStr=" + this.rangeStr + ", curDayStartTime=" + this.curDayStartTime + ", curDayEndTime=" + this.curDayEndTime + ")";
        }
    }

    public static final void z(int i, SleepRecoveryCardBean sleepRecoveryCardBean, View view) {
        if (i == 0) {
            u1.c().a("/hrv/HrvHistoryActivity").withLong("currentDayTime", wv8.a.b(sleepRecoveryCardBean.getCurDayEndTime())).withBoolean("allDay", false).navigation();
        } else {
            if (i != 3) {
                return;
            }
            u1.c().a("/wrist_temperature/WristTemperatureHistoryActivity").withSerializable("jump_date", Long.valueOf(sleepRecoveryCardBean.getCurDayEndTime())).navigation();
        }
    }

    @Override // com.heytap.health.base.base.BaseRecyclerAdapter
    public void t(@NotNull BaseViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.i.get(position);
        Intrinsics.checkNotNull(obj);
        final SleepRecoveryCardBean sleepRecoveryCardBean = (SleepRecoveryCardBean) obj;
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R$id.itemView);
        ImageView imageView = (ImageView) holder.getView(R$id.icon);
        TextView textView = (TextView) holder.getView(R$id.tv_title);
        TextView textView2 = (TextView) holder.getView(R$id.tv_value);
        ImageView imageView2 = (ImageView) holder.getView(R$id.icon_state);
        TextView textView3 = (TextView) holder.getView(R$id.tv_range);
        imageView.setImageResource(sleepRecoveryCardBean.getIconRes());
        textView.setText(sleepRecoveryCardBean.getTitleStr());
        textView.setTextColor(ContextCompat.getColor(this.context, sleepRecoveryCardBean.getTitleColorRes()));
        textView3.setText(sleepRecoveryCardBean.getRangeStr());
        if (sleepRecoveryCardBean.getHasData()) {
            textView2.setText(sleepRecoveryCardBean.getValueStr());
            if (sleepRecoveryCardBean.getState() == 0) {
                imageView2.setVisibility(8);
            } else if (sleepRecoveryCardBean.getState() > 0) {
                imageView2.setVisibility(0);
                imageView2.setImageResource(R$drawable.health_sleep_triangle_up);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(R$drawable.health_sleep_triangle_down);
            }
        } else {
            textView2.setText("--");
            imageView2.setVisibility(8);
        }
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j9j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepRecoveryCardAdapter.z(position, sleepRecoveryCardBean, view);
            }
        });
    }
}
