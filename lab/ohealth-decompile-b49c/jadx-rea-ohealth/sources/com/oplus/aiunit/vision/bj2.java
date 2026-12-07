package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.view.dialog.BaseNearBottomSheetDialog;
import com.heytap.health.cervical_vertebra.bean.CSStatData;
import com.heytap.health.core.widget.charts.utils.UIExtensionKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\t2\b\b\u0001\u0010\u0016\u001a\u00020\f2\b\b\u0001\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00182\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010&R\u0016\u0010,\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010+R\u0016\u0010/\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00101¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/bj2;", "Lcom/oplus/aiunit/vision/ss8;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "v", "onClick", "(Landroid/view/View;)V", "Lcom/heytap/health/cervical_vertebra/bean/CSStatData;", "csStatData", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/cervical_vertebra/bean/CSStatData;)V", DBHealthReviewPlan.TITLE, DBHealthReviewPlan.DESC, "Landroid/text/SpannableString;", "showText", "t", "(IILandroid/text/SpannableString;)V", "", "timeSeconds", "r", "(J)Landroid/text/SpannableString;", "", "percent", "q", "(Ljava/lang/String;)Landroid/text/SpannableString;", "Landroid/widget/TextView;", TtmlNode.TAG_P, "Landroid/widget/TextView;", "tvSummary", "tvDesc", "tvTime", "tvPercent", "J", "mWearTime", "u", "Ljava/lang/String;", "mPercentStr", "Lcom/heytap/health/base/view/dialog/BaseNearBottomSheetDialog;", "Lcom/heytap/health/base/view/dialog/BaseNearBottomSheetDialog;", "stressValueDialog", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class bj2 extends ss8 implements View.OnClickListener {

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public TextView tvSummary;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public TextView tvDesc;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public TextView tvTime;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public TextView tvPercent;

    /* renamed from: t, reason: from kotlin metadata */
    public long mWearTime;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public String mPercentStr = "";

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public BaseNearBottomSheetDialog stressValueDialog;

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.cervical_vertebra.R$layout.health_cs_layout_evaluate_card;
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        this.tvSummary = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_summary);
        this.tvDesc = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_desc);
        this.tvTime = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_time);
        this.tvPercent = (TextView) cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_percent);
        cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.layout_wear_time).setOnClickListener(this);
        cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.layout_percent).setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == com.heytap.health.cervical_vertebra.R$id.layout_wear_time) {
            t(com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_wear_time, com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_wear_time_desc, r(this.mWearTime));
        } else if (id == com.heytap.health.cervical_vertebra.R$id.layout_percent) {
            t(com.heytap.health.cervical_vertebra.R$string.health_cs_head_down_time_ratio, com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_ratio_head_down_desc, q(this.mPercentStr));
        }
    }

    public final SpannableString q(String percent) {
        int length = percent.length() - 1;
        SpannableString spannableString = new SpannableString(percent);
        spannableString.setSpan(new AbsoluteSizeSpan((int) UIExtensionKt.getPx(34.0f), false), 0, length, 33);
        spannableString.setSpan(new ForegroundColorSpan(ViewCompat.MEASURED_STATE_MASK), 0, length, 33);
        spannableString.setSpan(new TextAppearanceSpan(jf8.a(), 0), 0, percent.length(), 33);
        spannableString.setSpan(new StyleSpan(0), 0, percent.length(), 33);
        return spannableString;
    }

    public final SpannableString r(long timeSeconds) {
        float f = timeSeconds / 60.0f;
        if (timeSeconds <= 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String strF = xt7.f(com.heytap.health.health_base.R$string.health_base_hour_minute);
            Intrinsics.checkNotNullExpressionValue(strF, "findString(...)");
            String str = String.format(strF, Arrays.copyOf(new Object[]{"--", "--"}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "--", 0, false, 6, (Object) null);
            int i = iIndexOf$default + 2;
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, "--", 0, false, 6, (Object) null);
            int i2 = 2 + iLastIndexOf$default;
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new AbsoluteSizeSpan((int) UIExtensionKt.getPx(34.0f), false), iIndexOf$default, i, 33);
            spannableString.setSpan(new ForegroundColorSpan(ViewCompat.MEASURED_STATE_MASK), iIndexOf$default, i, 33);
            spannableString.setSpan(new TextAppearanceSpan(jf8.a(), 0), iIndexOf$default, i, 33);
            spannableString.setSpan(new StyleSpan(0), iIndexOf$default, i, 33);
            spannableString.setSpan(new AbsoluteSizeSpan((int) UIExtensionKt.getPx(34.0f), false), iLastIndexOf$default, i2, 33);
            spannableString.setSpan(new ForegroundColorSpan(ViewCompat.MEASURED_STATE_MASK), iLastIndexOf$default, i2, 33);
            spannableString.setSpan(new TextAppearanceSpan(jf8.a(), 0), iLastIndexOf$default, i2, 33);
            spannableString.setSpan(new StyleSpan(0), iLastIndexOf$default, i2, 33);
            return spannableString;
        }
        if (f < 60.0f) {
            String str2 = ej2.h().format(Float.valueOf(f));
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String strF2 = xt7.f(com.heytap.health.health_base.R$string.health_base_minute);
            Intrinsics.checkNotNullExpressionValue(strF2, "findString(...)");
            String str3 = String.format(strF2, Arrays.copyOf(new Object[]{str2}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            Intrinsics.checkNotNull(str2);
            int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str3, str2, 0, false, 6, (Object) null);
            int length = str2.length() + iIndexOf$default2;
            SpannableString spannableString2 = new SpannableString(str3);
            spannableString2.setSpan(new AbsoluteSizeSpan((int) UIExtensionKt.getPx(34.0f), false), iIndexOf$default2, length, 33);
            spannableString2.setSpan(new ForegroundColorSpan(ViewCompat.MEASURED_STATE_MASK), iIndexOf$default2, length, 33);
            spannableString2.setSpan(new StyleSpan(0), iIndexOf$default2, length, 33);
            spannableString2.setSpan(new TextAppearanceSpan(jf8.a(), 0), 0, str2.length(), 33);
            spannableString2.setSpan(new StyleSpan(0), 0, str2.length(), 33);
            return spannableString2;
        }
        float f2 = 60;
        String strValueOf = String.valueOf((int) (f / f2));
        float f3 = f % f2;
        String str4 = ej2.h().format(Float.valueOf(f3));
        if (f3 <= 0.0f) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String strF3 = xt7.f(com.heytap.health.health_base.R$string.health_base_time_hour);
            Intrinsics.checkNotNullExpressionValue(strF3, "findString(...)");
            String str5 = String.format(strF3, Arrays.copyOf(new Object[]{strValueOf}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            int iIndexOf$default3 = StringsKt.indexOf$default((CharSequence) str5, strValueOf, 0, false, 6, (Object) null);
            int length2 = strValueOf.length() + iIndexOf$default3;
            SpannableString spannableString3 = new SpannableString(str5);
            spannableString3.setSpan(new AbsoluteSizeSpan((int) UIExtensionKt.getPx(34.0f), false), iIndexOf$default3, length2, 33);
            spannableString3.setSpan(new ForegroundColorSpan(ViewCompat.MEASURED_STATE_MASK), iIndexOf$default3, length2, 33);
            spannableString3.setSpan(new TextAppearanceSpan(jf8.a(), 0), iIndexOf$default3, length2, 33);
            spannableString3.setSpan(new StyleSpan(0), iIndexOf$default3, length2, 33);
            return spannableString3;
        }
        StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
        String strF4 = xt7.f(com.heytap.health.health_base.R$string.health_base_hour_minute);
        Intrinsics.checkNotNullExpressionValue(strF4, "findString(...)");
        String str6 = String.format(strF4, Arrays.copyOf(new Object[]{strValueOf, str4}, 2));
        Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
        int iIndexOf$default4 = StringsKt.indexOf$default((CharSequence) str6, strValueOf, 0, false, 6, (Object) null);
        int length3 = strValueOf.length() + iIndexOf$default4;
        Intrinsics.checkNotNull(str4);
        int iLastIndexOf$default2 = StringsKt.lastIndexOf$default((CharSequence) str6, str4, 0, false, 6, (Object) null);
        int length4 = str4.length() + iLastIndexOf$default2;
        SpannableString spannableString4 = new SpannableString(str6);
        spannableString4.setSpan(new AbsoluteSizeSpan((int) UIExtensionKt.getPx(34.0f), false), iIndexOf$default4, length3, 33);
        spannableString4.setSpan(new ForegroundColorSpan(ViewCompat.MEASURED_STATE_MASK), iIndexOf$default4, length3, 33);
        spannableString4.setSpan(new TextAppearanceSpan(jf8.a(), 0), iIndexOf$default4, length3, 33);
        spannableString4.setSpan(new StyleSpan(0), iIndexOf$default4, length3, 33);
        spannableString4.setSpan(new AbsoluteSizeSpan((int) UIExtensionKt.getPx(34.0f), false), iLastIndexOf$default2, length4, 33);
        spannableString4.setSpan(new ForegroundColorSpan(ViewCompat.MEASURED_STATE_MASK), iLastIndexOf$default2, length4, 33);
        spannableString4.setSpan(new TextAppearanceSpan(jf8.a(), 0), iLastIndexOf$default2, length4, 33);
        spannableString4.setSpan(new StyleSpan(0), iLastIndexOf$default2, length4, 33);
        return spannableString4;
    }

    public final void s(@NotNull CSStatData csStatData) {
        Pair pair;
        Intrinsics.checkNotNullParameter(csStatData, "csStatData");
        int iRoundToInt = MathKt.roundToInt(Math.random());
        int state = csStatData.getState();
        if (state == 1) {
            pair = TuplesKt.to(Integer.valueOf(com.heytap.health.cervical_vertebra.R$string.health_cs_weight_good), Integer.valueOf(iRoundToInt == 0 ? com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_good_desc1 : com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_good_desc2));
        } else if (state != 2) {
            pair = state != 4 ? TuplesKt.to(Integer.valueOf(com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_card_no_data), Integer.valueOf(com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_card_no_data_desc)) : TuplesKt.to(Integer.valueOf(com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_heavy_weight_bearing), Integer.valueOf(com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_heavy_desc));
        } else {
            pair = TuplesKt.to(Integer.valueOf(com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_light_weight_bearing), Integer.valueOf(iRoundToInt == 0 ? com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_light_desc1 : com.heytap.health.cervical_vertebra.R$string.health_cs_evaluate_light_desc2));
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        TextView textView = this.tvSummary;
        if (textView != null) {
            textView.setText(xt7.f(iIntValue));
        }
        TextView textView2 = this.tvDesc;
        if (textView2 != null) {
            textView2.setText(xt7.f(iIntValue2));
        }
        this.mWearTime = csStatData.getWearingSeconds();
        TextView textView3 = this.tvTime;
        if (textView3 != null) {
            textView3.setText(ej2.e(csStatData.getWearingSeconds()));
        }
        float lowerHeadSeconds = (csStatData.getLowerHeadSeconds() / RangesKt.coerceAtLeast(csStatData.getWearingSeconds(), 1L)) * 100;
        String str = (lowerHeadSeconds == 0.0f ? "--" : ej2.h().format(Float.valueOf(lowerHeadSeconds))) + "%";
        this.mPercentStr = str;
        TextView textView4 = this.tvPercent;
        if (textView4 != null) {
            textView4.setText(str);
        }
    }

    public final void t(@StringRes int title, @StringRes int desc, SpannableString showText) {
        if (this.stressValueDialog == null) {
            BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(n(), com.support.panel.R$style.DefaultBottomSheetDialog);
            this.stressValueDialog = baseNearBottomSheetDialog;
            baseNearBottomSheetDialog.setContentView(com.heytap.health.cervical_vertebra.R$layout.health_cs_card_common_dialog);
        }
        BaseNearBottomSheetDialog baseNearBottomSheetDialog2 = this.stressValueDialog;
        Intrinsics.checkNotNull(baseNearBottomSheetDialog2);
        View contentView = baseNearBottomSheetDialog2.getContentView();
        ((TextView) contentView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_title)).setText(title);
        ((TextView) contentView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_value)).setText(showText);
        ((TextView) contentView.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_desc)).setText(desc);
        BaseNearBottomSheetDialog baseNearBottomSheetDialog3 = this.stressValueDialog;
        Intrinsics.checkNotNull(baseNearBottomSheetDialog3);
        baseNearBottomSheetDialog3.show();
    }
}
