package com.heytap.health.sleep.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseRecyclerAdapter;
import com.heytap.health.base.base.BaseViewHolder;
import com.heytap.health.sleep.R$color;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.qui;
import com.oplus.aiunit.vision.r3j;
import com.oplus.aiunit.vision.vxi;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J?\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J?\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J?\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/sleep/adapter/SleepFrgAdapter;", "Lcom/heytap/health/base/base/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/qui;", "Landroid/content/Context;", "context", "", "data", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Lcom/heytap/health/base/base/BaseViewHolder;", "holder", "", "position", "", "t", "(Lcom/heytap/health/base/base/BaseViewHolder;I)V", "Landroid/widget/TextView;", "tvSleepType", "tvSleepTime", "tvSleepStatus", "tvSleepDesc", "tvSleepDesc2", "Lcom/oplus/aiunit/vision/r3j;", "sleepFrgBean", "y", "(Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Lcom/oplus/aiunit/vision/r3j;)V", "z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", CmcdData.STREAM_TYPE_LIVE, "Landroid/content/Context;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepFrgAdapter extends BaseRecyclerAdapter<qui> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepFrgAdapter(@NotNull Context context, @Nullable List<qui> list) {
        super(list, R$layout.health_sleep_frg_dialog_item);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final void A(TextView tvSleepType, TextView tvSleepTime, TextView tvSleepStatus, TextView tvSleepDesc, TextView tvSleepDesc2, r3j sleepFrgBean) {
        tvSleepType.setText(R$string.health_sleep_rem_full_name);
        tvSleepType.setTextColor(ContextCompat.getColor(this.context, R$color.health_sleep_72c6fb));
        tvSleepTime.setText(j55.d(sleepFrgBean.m(), 23.0f, 0, true, 0));
        tvSleepDesc.setText(R$string.health_sleep_rem_desc);
        tvSleepDesc2.setText(R$string.health_sleep_rem_desc2);
        int iC = vxi.c(sleepFrgBean.f());
        String string = this.context.getString(R$string.health_sleep_normal);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (iC == -1) {
            string = this.context.getString(R$string.health_sleep_rahter_less);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (iC == 1) {
            string = this.context.getString(R$string.health_sleep_rather_more);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = this.context.getString(R$string.health_sleep_analyze_scale);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{c3d.h(sleepFrgBean.f()), string}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        tvSleepStatus.setText(str);
    }

    public final void B(TextView tvSleepType, TextView tvSleepTime, TextView tvSleepStatus, TextView tvSleepDesc, TextView tvSleepDesc2, r3j sleepFrgBean) {
        tvSleepType.setText(R$string.health_sleep_awake);
        tvSleepType.setTextColor(ContextCompat.getColor(this.context, R$color.health_sleep_ffbb0e));
        tvSleepTime.setText(j55.d(sleepFrgBean.o(), 23.0f, 0, true, 0));
        tvSleepDesc.setText(R$string.health_sleep_week_desc);
        tvSleepDesc2.setText(R$string.health_sleep_week_desc2);
        int iD = vxi.d(sleepFrgBean.o());
        String string = this.context.getString(R$string.health_sleep_normal);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (iD == 1) {
            string = this.context.getString(R$string.health_sleep_rather_long);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (iD == 2) {
            string = this.context.getString(R$string.health_sleep_over_long);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = this.context.getString(R$string.health_sleep_analyze_scale2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        tvSleepStatus.setText(str);
    }

    @Override // com.heytap.health.base.base.BaseRecyclerAdapter
    public void t(@NotNull BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        TextView textView = (TextView) holder.getView(R$id.tv_sleep_type);
        TextView textView2 = (TextView) holder.getView(R$id.tv_sleep_time);
        TextView textView3 = (TextView) holder.getView(R$id.tv_sleep_status);
        TextView textView4 = (TextView) holder.getView(R$id.tv_sleep_desc);
        TextView textView5 = (TextView) holder.getView(R$id.tv_sleep_desc2);
        Object obj = this.i.get(position);
        Intrinsics.checkNotNull(obj);
        qui quiVar = (qui) obj;
        r3j sleepFrgBean = quiVar.getSleepFrgBean();
        int type = quiVar.getType();
        if (type == 1) {
            Intrinsics.checkNotNull(textView);
            Intrinsics.checkNotNull(textView2);
            Intrinsics.checkNotNull(textView3);
            Intrinsics.checkNotNull(textView4);
            Intrinsics.checkNotNull(textView5);
            y(textView, textView2, textView3, textView4, textView5, sleepFrgBean);
            return;
        }
        if (type == 2) {
            Intrinsics.checkNotNull(textView);
            Intrinsics.checkNotNull(textView2);
            Intrinsics.checkNotNull(textView3);
            Intrinsics.checkNotNull(textView4);
            Intrinsics.checkNotNull(textView5);
            z(textView, textView2, textView3, textView4, textView5, sleepFrgBean);
            return;
        }
        if (type == 3) {
            Intrinsics.checkNotNull(textView);
            Intrinsics.checkNotNull(textView2);
            Intrinsics.checkNotNull(textView3);
            Intrinsics.checkNotNull(textView4);
            Intrinsics.checkNotNull(textView5);
            A(textView, textView2, textView3, textView4, textView5, sleepFrgBean);
            return;
        }
        if (type != 4) {
            return;
        }
        Intrinsics.checkNotNull(textView);
        Intrinsics.checkNotNull(textView2);
        Intrinsics.checkNotNull(textView3);
        Intrinsics.checkNotNull(textView4);
        Intrinsics.checkNotNull(textView5);
        B(textView, textView2, textView3, textView4, textView5, sleepFrgBean);
    }

    public final void y(TextView tvSleepType, TextView tvSleepTime, TextView tvSleepStatus, TextView tvSleepDesc, TextView tvSleepDesc2, r3j sleepFrgBean) {
        tvSleepType.setText(R$string.health_sleep_deep);
        tvSleepType.setTextColor(ContextCompat.getColor(this.context, R$color.health_sleep_3c41b0));
        tvSleepTime.setText(j55.d(sleepFrgBean.k(), 23.0f, 0, true, 0));
        tvSleepDesc.setText(R$string.health_sleep_deep_desc_1);
        tvSleepDesc2.setText(R$string.health_sleep_deep_desc2);
        int iA = vxi.a(sleepFrgBean.b());
        String string = this.context.getString(R$string.health_sleep_normal);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (iA == -2) {
            string = this.context.getString(R$string.health_sleep_over_less);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (iA == -1) {
            string = this.context.getString(R$string.health_sleep_rahter_less);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = this.context.getString(R$string.health_sleep_analyze_scale);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{c3d.h(sleepFrgBean.b()), string}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        tvSleepStatus.setText(str);
    }

    public final void z(TextView tvSleepType, TextView tvSleepTime, TextView tvSleepStatus, TextView tvSleepDesc, TextView tvSleepDesc2, r3j sleepFrgBean) {
        tvSleepType.setText(R$string.health_sleep_light);
        tvSleepType.setTextColor(ContextCompat.getColor(this.context, R$color.health_sleep_5d64e9));
        tvSleepTime.setText(j55.d(sleepFrgBean.l(), 23.0f, 0, true, 0));
        if (sleepFrgBean.m() > 0) {
            tvSleepDesc.setText(R$string.health_sleep_light_desc_has_rem);
        } else {
            tvSleepDesc.setText(R$string.health_sleep_light_desc_no_rem);
        }
        tvSleepDesc2.setText(R$string.health_sleep_light_desc2);
        int iB = vxi.b(sleepFrgBean.m(), sleepFrgBean.e());
        String string = this.context.getString(R$string.health_sleep_normal);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (iB == 1) {
            string = this.context.getString(R$string.health_sleep_rather_more);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (iB == 2) {
            string = this.context.getString(R$string.health_sleep_over_more);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = this.context.getString(R$string.health_sleep_analyze_scale);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{c3d.h(sleepFrgBean.e()), string}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        tvSleepStatus.setText(str);
    }
}
