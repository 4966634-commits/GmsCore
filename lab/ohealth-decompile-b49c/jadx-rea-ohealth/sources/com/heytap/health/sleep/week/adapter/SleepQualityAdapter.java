package com.heytap.health.sleep.week.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseRecyclerAdapter;
import com.heytap.health.base.base.BaseViewHolder;
import com.heytap.health.sleep.R$drawable;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.ofj;
import com.oplus.aiunit.vision.vxi;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/sleep/week/adapter/SleepQualityAdapter;", "Lcom/heytap/health/base/base/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/ofj;", "Landroid/content/Context;", "context", "", "data", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Lcom/heytap/health/base/base/BaseViewHolder;", "holder", "", "position", "", "t", "(Lcom/heytap/health/base/base/BaseViewHolder;I)V", CmcdData.STREAM_TYPE_LIVE, "Landroid/content/Context;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepQualityAdapter extends BaseRecyclerAdapter<ofj> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepQualityAdapter(@NotNull Context context, @NotNull List<ofj> data) {
        super(data, R$layout.health_sleep_card_quality_item);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.context = context;
    }

    @Override // com.heytap.health.base.base.BaseRecyclerAdapter
    public void t(@NotNull BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ofj ofjVar = (ofj) this.i.get(position);
        TextView textView = (TextView) holder.getView(R$id.tv_title);
        TextView textView2 = (TextView) holder.getView(R$id.tv_desc);
        TextView textView3 = (TextView) holder.getView(R$id.tv_sleep_status);
        if (position == 2 && ofjVar.getTotalRemSleepAverageTime() <= 0) {
            position = 3;
        }
        if (position == 0) {
            textView.setText(this.context.getString(R$string.health_sleep_daily_deep));
            String strC = j55.c(ofjVar.getTotalDeepSleepAverageTime(), false);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = this.context.getString(R$string.health_sleep_analyze_time_scale2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{strC, c3d.f(ofjVar.getDeepSleepScale())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView2.setText(str);
            int iA = vxi.a(ofjVar.getDeepSleepScale());
            if (iA == -2) {
                textView3.setText(this.context.getString(R$string.health_sleep_over_less));
                textView3.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
                return;
            } else if (iA == -1) {
                textView3.setText(this.context.getString(R$string.health_sleep_rahter_less));
                textView3.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
                return;
            } else {
                if (iA != 0) {
                    return;
                }
                textView3.setText(this.context.getString(R$string.health_sleep_normal));
                textView3.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_normal);
                return;
            }
        }
        if (position == 1) {
            textView.setText(this.context.getString(R$string.health_sleep_daily_light));
            String strC2 = j55.c(ofjVar.getTotalLightSleepAverageTime(), false);
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string2 = this.context.getString(R$string.health_sleep_analyze_time_scale2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{strC2, c3d.f(ofjVar.getLightSleepScale())}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
            int iB = vxi.b(ofjVar.getTotalLightSleepAverageTime(), ofjVar.getLightSleepScale());
            if (iB == 0) {
                textView3.setText(this.context.getString(R$string.health_sleep_normal));
                textView3.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_normal);
                return;
            } else if (iB == 1) {
                textView3.setText(this.context.getString(R$string.health_sleep_rather_more));
                textView3.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
                return;
            } else {
                if (iB != 2) {
                    return;
                }
                textView3.setText(this.context.getString(R$string.health_sleep_over_more));
                textView3.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
                return;
            }
        }
        if (position != 2) {
            if (position != 3) {
                return;
            }
            textView.setText(this.context.getString(R$string.health_sleep_daily_awake));
            textView2.setText(j55.c(ofjVar.getTotalWakeSleepAverageTime(), false));
            int iD = vxi.d(ofjVar.getTotalWakeSleepAverageTime());
            if (iD == 0) {
                textView3.setText(this.context.getString(R$string.health_sleep_normal));
                textView3.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_normal);
                return;
            } else if (iD == 1) {
                textView3.setText(this.context.getString(R$string.health_sleep_rather_long));
                textView3.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
                return;
            } else {
                if (iD != 2) {
                    return;
                }
                textView3.setText(this.context.getString(R$string.health_sleep_over_long));
                textView3.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
                return;
            }
        }
        textView.setText(this.context.getString(R$string.health_sleep_daily_wake));
        String strC3 = j55.c(ofjVar.getTotalRemSleepAverageTime(), false);
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String string3 = this.context.getString(R$string.health_sleep_analyze_time_scale2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{strC3, c3d.f(ofjVar.getRemSleepScale())}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        textView2.setText(str3);
        int iC = vxi.c(ofjVar.getRemSleepScale());
        if (iC == -1) {
            textView3.setText(this.context.getString(R$string.health_sleep_rahter_less));
            textView3.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
        } else if (iC == 0) {
            textView3.setText(this.context.getString(R$string.health_sleep_normal));
            textView3.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_normal);
        } else {
            if (iC != 1) {
                return;
            }
            textView3.setText(this.context.getString(R$string.health_sleep_rather_more));
            textView3.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
        }
    }
}
