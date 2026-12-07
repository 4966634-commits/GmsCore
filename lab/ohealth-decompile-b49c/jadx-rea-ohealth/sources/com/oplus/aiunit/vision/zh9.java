package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010!R\u0018\u0010*\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010!R\u0018\u0010,\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010%R\u0018\u0010.\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010!R\u0018\u00100\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010!R\u0018\u00102\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010!¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/zh9;", "Lcom/oplus/aiunit/vision/ss8;", "Lcom/heytap/health/healthbase/util/HealthFrgType;", "healthFrgType", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "<init>", "(Lcom/heytap/health/healthbase/util/HealthFrgType;Lcom/heytap/health/hrv/hrv/util/HrvDataType;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "Lcom/oplus/aiunit/vision/gj9;", "curHrvDayBean", "r", "(Lcom/oplus/aiunit/vision/gj9;)V", "Lcom/oplus/aiunit/vision/ai9;", "hrvAnalyzeDataBean", "q", "(Lcom/oplus/aiunit/vision/ai9;)V", TtmlNode.TAG_P, "Lcom/heytap/health/healthbase/util/HealthFrgType;", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "Landroid/view/View;", "rootView", "Landroid/widget/TextView;", CmcdData.STREAMING_FORMAT_SS, "Landroid/widget/TextView;", "tvAnalyzeValue", "Landroid/widget/RelativeLayout;", "t", "Landroid/widget/RelativeLayout;", "rvContrast", "u", "tvContrastTitle", "v", "tvContrastValue", "w", "rvTypical", "x", "tvTypicalTitle", "y", "tvTypicalValue", "z", "tvTypicalTip", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class zh9 extends ss8 {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final HealthFrgType healthFrgType;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final HrvDataType hrvDataType;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public View rootView;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public TextView tvAnalyzeValue;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout rvContrast;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public TextView tvContrastTitle;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public TextView tvContrastValue;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout rvTypical;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public TextView tvTypicalTitle;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public TextView tvTypicalValue;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public TextView tvTypicalTip;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HealthFrgType.values().length];
            try {
                iArr[HealthFrgType.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HealthFrgType.YEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HealthFrgType.WEEK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HealthFrgType.MONTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public zh9(@NotNull HealthFrgType healthFrgType, @NotNull HrvDataType hrvDataType) {
        Intrinsics.checkNotNullParameter(healthFrgType, "healthFrgType");
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        this.healthFrgType = healthFrgType;
        this.hrvDataType = hrvDataType;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.hrv.R$layout.health_hrv_analysis_view;
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        TextView textView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewA = a(cardView, com.heytap.health.hrv.R$id.rootView);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.view.View");
        this.rootView = viewA;
        View viewA2 = a(cardView, com.heytap.health.hrv.R$id.tvAnalyzeValue);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.TextView");
        this.tvAnalyzeValue = (TextView) viewA2;
        View viewA3 = a(cardView, com.heytap.health.hrv.R$id.rvContrast);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.rvContrast = (RelativeLayout) viewA3;
        View viewA4 = a(cardView, com.heytap.health.hrv.R$id.tvContrastTitle);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type android.widget.TextView");
        this.tvContrastTitle = (TextView) viewA4;
        View viewA5 = a(cardView, com.heytap.health.hrv.R$id.tvContrastValue);
        Intrinsics.checkNotNull(viewA5, "null cannot be cast to non-null type android.widget.TextView");
        this.tvContrastValue = (TextView) viewA5;
        View viewA6 = a(cardView, com.heytap.health.hrv.R$id.rvTypical);
        Intrinsics.checkNotNull(viewA6, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.rvTypical = (RelativeLayout) viewA6;
        View viewA7 = a(cardView, com.heytap.health.hrv.R$id.tvTypicalTitle);
        Intrinsics.checkNotNull(viewA7, "null cannot be cast to non-null type android.widget.TextView");
        this.tvTypicalTitle = (TextView) viewA7;
        View viewA8 = a(cardView, com.heytap.health.hrv.R$id.tvTypicalValue);
        Intrinsics.checkNotNull(viewA8, "null cannot be cast to non-null type android.widget.TextView");
        this.tvTypicalValue = (TextView) viewA8;
        View viewA9 = a(cardView, com.heytap.health.hrv.R$id.tvTypicalTip);
        Intrinsics.checkNotNull(viewA9, "null cannot be cast to non-null type android.widget.TextView");
        this.tvTypicalTip = (TextView) viewA9;
        int i = a.$EnumSwitchMapping$0[this.healthFrgType.ordinal()];
        if (i == 1) {
            RelativeLayout relativeLayout = this.rvContrast;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
        } else if (i == 2) {
            RelativeLayout relativeLayout2 = this.rvContrast;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
            }
            RelativeLayout relativeLayout3 = this.rvTypical;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(8);
            }
        } else if (i == 3) {
            TextView textView2 = this.tvContrastTitle;
            if (textView2 != null) {
                textView2.setText(context.getString(com.heytap.health.hrv.R$string.health_hrv_analyze_contrast));
            }
        } else if (i == 4 && (textView = this.tvContrastTitle) != null) {
            textView.setText(context.getString(com.heytap.health.hrv.R$string.health_hrv_analyze_contrast2));
        }
        if (this.hrvDataType == HrvDataType.ALL_DAY) {
            TextView textView3 = this.tvTypicalTip;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            RelativeLayout relativeLayout4 = this.rvTypical;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(8);
            }
        }
    }

    public final void q(@Nullable ai9 hrvAnalyzeDataBean) {
        String str;
        String string;
        String str2;
        String str3 = "--";
        if (hrvAnalyzeDataBean != null) {
            if (hrvAnalyzeDataBean.getCurAvgHrv() > 0) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string2 = n().getString(com.heytap.health.hrv.R$string.health_hrv_charts_value_format);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                str2 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(hrvAnalyzeDataBean.getCurAvgHrv())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                if (hrvAnalyzeDataBean.getBeforeAvgHrv() > 0) {
                    int iAbs = hrvAnalyzeDataBean.getBeforeAvgHrv() > 0 ? (int) ((Math.abs(hrvAnalyzeDataBean.getCurAvgHrv() - hrvAnalyzeDataBean.getBeforeAvgHrv()) / hrvAnalyzeDataBean.getBeforeAvgHrv()) * 100) : 100;
                    if (hrvAnalyzeDataBean.getCurAvgHrv() > hrvAnalyzeDataBean.getBeforeAvgHrv()) {
                        String string3 = n().getString(com.heytap.health.hrv.R$string.health_hrv_contrast_up_v2);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        string = String.format(string3, Arrays.copyOf(new Object[]{String.valueOf(iAbs)}, 1));
                        Intrinsics.checkNotNullExpressionValue(string, "format(...)");
                    } else if (hrvAnalyzeDataBean.getCurAvgHrv() < hrvAnalyzeDataBean.getBeforeAvgHrv()) {
                        String string4 = n().getString(com.heytap.health.hrv.R$string.health_hrv_contrast_down_v2);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        string = String.format(string4, Arrays.copyOf(new Object[]{String.valueOf(iAbs)}, 1));
                        Intrinsics.checkNotNullExpressionValue(string, "format(...)");
                    } else {
                        string = n().getString(com.heytap.health.hrv.R$string.health_hrv_contrast_equal);
                        Intrinsics.checkNotNull(string);
                    }
                } else {
                    string = "--";
                }
            } else {
                str2 = "--";
                string = str2;
            }
            if (hrvAnalyzeDataBean.getIntervalLow() > 0 || hrvAnalyzeDataBean.getIntervalHigh() > 0) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String string5 = n().getString(com.heytap.health.hrv.R$string.health_hrv_charts_marker_content_format);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                str3 = String.format(string5, Arrays.copyOf(new Object[]{String.valueOf(hrvAnalyzeDataBean.getIntervalLow()), String.valueOf(hrvAnalyzeDataBean.getIntervalHigh())}, 2));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            }
            str = str3;
            str3 = str2;
        } else {
            str = "--";
            string = str;
        }
        TextView textView = this.tvAnalyzeValue;
        if (textView != null) {
            textView.setText(str3);
        }
        TextView textView2 = this.tvContrastValue;
        if (textView2 != null) {
            textView2.setText(string);
        }
        TextView textView3 = this.tvTypicalValue;
        if (textView3 != null) {
            textView3.setText(str);
        }
    }

    public final void r(@NotNull SleepHeartRateDayBean curHrvDayBean) {
        String str;
        Intrinsics.checkNotNullParameter(curHrvDayBean, "curHrvDayBean");
        String str2 = "--";
        if (curHrvDayBean.getAvgValue() > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = n().getString(com.heytap.health.hrv.R$string.health_hrv_charts_value_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(curHrvDayBean.getAvgValue())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            str = "--";
        }
        if (curHrvDayBean.getLowThreshold() > 0 || curHrvDayBean.getHighThreshold() > 0) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string2 = n().getString(com.heytap.health.hrv.R$string.health_hrv_charts_marker_content_format);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            str2 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(curHrvDayBean.getLowThreshold()), String.valueOf(curHrvDayBean.getHighThreshold())}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        }
        TextView textView = this.tvAnalyzeValue;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.tvTypicalValue;
        if (textView2 != null) {
            textView2.setText(str2);
        }
    }
}
