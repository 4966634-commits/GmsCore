package com.heytap.health.sleep.week.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseRecyclerAdapter;
import com.heytap.health.base.base.BaseViewHolder;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.sleep.R$array;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$plurals;
import com.heytap.health.sleep.R$string;
import com.oplus.aiunit.vision.HeartRateWarnDayBean;
import com.oplus.aiunit.vision.HeartRateWarnLabelBean;
import com.oplus.aiunit.vision.wv8;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/sleep/week/adapter/SleepHeartRateWarnListAdapter;", "Lcom/heytap/health/base/base/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/da9;", "Landroid/content/Context;", "context", "", "data", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Lcom/heytap/health/healthbase/util/HealthFrgType;", "type", "", "y", "(Lcom/heytap/health/healthbase/util/HealthFrgType;)V", "Lcom/heytap/health/base/base/BaseViewHolder;", "holder", "", "position", "t", "(Lcom/heytap/health/base/base/BaseViewHolder;I)V", CmcdData.STREAM_TYPE_LIVE, "Landroid/content/Context;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/healthbase/util/HealthFrgType;", "", "", "n", "[Ljava/lang/String;", "labelStrArray", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepHeartRateWarnListAdapter extends BaseRecyclerAdapter<HeartRateWarnDayBean> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public HealthFrgType type;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public String[] labelStrArray;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepHeartRateWarnListAdapter(@NotNull Context context, @NotNull List<HeartRateWarnDayBean> data) {
        super(data, R$layout.health_sleep_heart_rate_warn_item);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.context = context;
        this.type = HealthFrgType.YEAR;
    }

    @Override // com.heytap.health.base.base.BaseRecyclerAdapter
    public void t(@NotNull BaseViewHolder holder, int position) throws Resources.NotFoundException {
        String[] strArr;
        Intrinsics.checkNotNullParameter(holder, "holder");
        TextView textView = (TextView) holder.getView(R$id.tvTime);
        TextView textView2 = (TextView) holder.getView(R$id.tvLabel);
        HeartRateWarnDayBean heartRateWarnDayBean = (HeartRateWarnDayBean) this.i.get(position);
        if (heartRateWarnDayBean.a().isEmpty()) {
            textView2.setText(this.context.getString(R$string.health_sleep_heart_rate_warning_not_label));
        } else {
            StringBuilder sb = new StringBuilder();
            int size = heartRateWarnDayBean.a().size();
            for (int i = 0; i < size; i++) {
                HeartRateWarnLabelBean heartRateWarnLabelBean = heartRateWarnDayBean.a().get(i);
                int labelId = heartRateWarnLabelBean.getLabelId();
                if (1 <= labelId && labelId < 7 && (strArr = this.labelStrArray) != null) {
                    sb.append(strArr[heartRateWarnLabelBean.getLabelId() - 1]);
                }
                if (this.type == HealthFrgType.YEAR) {
                    int count = heartRateWarnLabelBean.getCount();
                    String quantityString = this.context.getResources().getQuantityString(R$plurals.health_sleep_heart_rate_warning_count, count);
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format(quantityString, Arrays.copyOf(new Object[]{Integer.valueOf(count)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    sb.append(str);
                }
                if (i != heartRateWarnDayBean.a().size() - 1) {
                    sb.append("、");
                }
            }
            textView2.setText(sb);
        }
        if (this.type == HealthFrgType.YEAR) {
            textView.setText(wv8.a.x(heartRateWarnDayBean.getTimestamp(), "yyy-MMM"));
        } else {
            textView.setText(wv8.a.x(heartRateWarnDayBean.getTimestamp(), "yyy-MMM-dd"));
        }
    }

    public final void y(@NotNull HealthFrgType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.labelStrArray = this.context.getResources().getStringArray(R$array.health_sleep_heart_rate_warning_label_array);
        this.type = type;
    }
}
