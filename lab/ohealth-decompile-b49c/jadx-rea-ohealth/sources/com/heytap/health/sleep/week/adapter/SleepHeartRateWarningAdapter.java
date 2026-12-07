package com.heytap.health.sleep.week.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseRecyclerAdapter;
import com.heytap.health.base.base.BaseViewHolder;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$plurals;
import com.oplus.aiunit.vision.HeartRateWarnLabelBean;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/sleep/week/adapter/SleepHeartRateWarningAdapter;", "Lcom/heytap/health/base/base/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/fa9;", "Lcom/heytap/health/base/base/BaseViewHolder;", "holder", "", "position", "", "t", "(Lcom/heytap/health/base/base/BaseViewHolder;I)V", "Landroid/content/Context;", CmcdData.STREAM_TYPE_LIVE, "Landroid/content/Context;", "context", "", "", CmcdData.OBJECT_TYPE_MANIFEST, "[Ljava/lang/String;", "labelStrArray", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepHeartRateWarningAdapter extends BaseRecyclerAdapter<HeartRateWarnLabelBean> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public String[] labelStrArray;

    @Override // com.heytap.health.base.base.BaseRecyclerAdapter
    public void t(@NotNull BaseViewHolder holder, int position) throws Resources.NotFoundException {
        String[] strArr;
        Intrinsics.checkNotNullParameter(holder, "holder");
        TextView textView = (TextView) holder.getView(R$id.tv_title);
        TextView textView2 = (TextView) holder.getView(R$id.tv_count);
        HeartRateWarnLabelBean heartRateWarnLabelBean = (HeartRateWarnLabelBean) this.i.get(position);
        int labelId = heartRateWarnLabelBean.getLabelId();
        if (1 <= labelId && labelId < 7 && (strArr = this.labelStrArray) != null) {
            textView.setText(strArr[heartRateWarnLabelBean.getLabelId() - 1]);
        }
        String quantityString = this.context.getResources().getQuantityString(R$plurals.health_sleep_heart_rate_warning_count, heartRateWarnLabelBean.getCount());
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(quantityString, Arrays.copyOf(new Object[]{Integer.valueOf(heartRateWarnLabelBean.getCount())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView2.setText(str);
    }
}
