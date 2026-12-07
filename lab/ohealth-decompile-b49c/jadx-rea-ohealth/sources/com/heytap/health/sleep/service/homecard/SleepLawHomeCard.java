package com.heytap.health.sleep.service.homecard;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.sleep.R$drawable;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.service.homecard.SleepLawHomeCard;
import com.heytap.health.sleep.view.SleepRegularityChart;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f09;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.p6j;
import com.oplus.aiunit.vision.v5j;
import com.oplus.aiunit.vision.vgp;
import com.oplus.aiunit.vision.wv8;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 32\u00020\u0001:\u00014B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R*\u00102\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/heytap/health/sleep/service/homecard/SleepLawHomeCard;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/oplus/aiunit/vision/p6j;", "sleepLawBean", "", "setChartData", "(Lcom/oplus/aiunit/vision/p6j;)V", "time", "", "e", "(I)Ljava/lang/String;", "f", CmcdData.STREAMING_FORMAT_HLS, "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "tvDetailStatus", "Lcom/heytap/health/sleep/view/SleepRegularityChart;", "j", "Lcom/heytap/health/sleep/view/SleepRegularityChart;", "sleepRegularityChart", "Landroid/widget/FrameLayout;", "k", "Landroid/widget/FrameLayout;", "cardHeelLayout", "", CmcdData.STREAM_TYPE_LIVE, UserInfo.SEX_FEMALE, "imageViewHeight", "", CmcdData.OBJECT_TYPE_MANIFEST, "J", "startTime", "Lkotlin/Function0;", "n", "Lkotlin/jvm/functions/Function0;", "getOnCardClick", "()Lkotlin/jvm/functions/Function0;", "setOnCardClick", "(Lkotlin/jvm/functions/Function0;)V", "onCardClick", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepLawHomeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepLawHomeCard.kt\ncom/heytap/health/sleep/service/homecard/SleepLawHomeCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1869#2,2:241\n1#3:243\n*S KotlinDebug\n*F\n+ 1 SleepLawHomeCard.kt\ncom/heytap/health/sleep/service/homecard/SleepLawHomeCard\n*L\n185#1:241,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepLawHomeCard extends ConstraintLayout {
    public static final int p = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public TextView tvDetailStatus;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public SleepRegularityChart sleepRegularityChart;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public FrameLayout cardHeelLayout;

    /* renamed from: l, reason: from kotlin metadata */
    public float imageViewHeight;

    /* renamed from: m, reason: from kotlin metadata */
    public long startTime;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onCardClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepLawHomeCard(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String e(int time) {
        int i = time / 60;
        if (i >= 24) {
            i -= 24;
        }
        String strC = d3d.c(i, time % 60);
        Intrinsics.checkNotNullExpressionValue(strC, "formatHourMinute(...)");
        return strC;
    }

    public static final void g(SleepLawHomeCard sleepLawHomeCard, View view) {
        long j = sleepLawHomeCard.startTime;
        Function0<Unit> function0 = sleepLawHomeCard.onCardClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final String i(p6j p6jVar, int i, int i2) {
        return (i < 0 || i >= p6jVar.d().size()) ? "" : vgp.e(wv8.a.f(p6jVar.d().get(i).getDate()));
    }

    public static final String j(int i) {
        int i2 = i / 60;
        if (i2 >= 24) {
            i2 -= 24;
        }
        return d3d.c(i2, i % 60);
    }

    private final void setChartData(final p6j sleepLawBean) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (SleepMainData sleepMainData : sleepLawBean.d()) {
            v5j v5jVar = v5j.a;
            int iA = v5jVar.a((int) sleepMainData.getSleepInTimeMinutesOffset());
            int iB = v5jVar.b((int) sleepMainData.getSleepOutTimeMinutesOffset());
            if (iA < 1200 || iB < 1200) {
                arrayList.add(null);
            } else {
                arrayList.add(new SleepRegularityChart.b(iA, iB));
                if (i == 0 || iA < i) {
                    i = iA;
                }
                if (iB > i2) {
                    i2 = iB;
                }
            }
        }
        f2b.c("SleepLawCard", "curSleepInTime:" + sleepLawBean.getCurSleepInTime() + "/curSleepOutTime:" + sleepLawBean.getCurSleepOutTime());
        SleepRegularityChart sleepRegularityChart = this.sleepRegularityChart;
        if (sleepRegularityChart != null) {
            sleepRegularityChart.d(sleepLawBean.getCurSleepInTime(), sleepLawBean.getCurSleepOutTime(), i, i2);
        }
        SleepRegularityChart sleepRegularityChart2 = this.sleepRegularityChart;
        if (sleepRegularityChart2 != null) {
            sleepRegularityChart2.setXLabelFormat(new Function2() { // from class: com.oplus.aiunit.vision.t6j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepLawHomeCard.i(sleepLawBean, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            });
        }
        SleepRegularityChart sleepRegularityChart3 = this.sleepRegularityChart;
        if (sleepRegularityChart3 != null) {
            sleepRegularityChart3.setYLabelFormat(new Function1() { // from class: com.oplus.aiunit.vision.u6j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SleepLawHomeCard.j(((Integer) obj).intValue());
                }
            });
        }
        SleepRegularityChart sleepRegularityChart4 = this.sleepRegularityChart;
        if (sleepRegularityChart4 != null) {
            sleepRegularityChart4.setData(arrayList);
        }
    }

    public final void f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.health_sleep_law_home_card, (ViewGroup) this, true);
        this.tvDetailStatus = (TextView) findViewById(R$id.tv_detail_status);
        this.sleepRegularityChart = (SleepRegularityChart) findViewById(R$id.sleepRegularityChart);
        this.imageViewHeight = UIUtil.dip(context, 16.0f);
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.card_hell_layout);
        this.cardHeelLayout = frameLayout;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.v6j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SleepLawHomeCard.g(this.i, view);
                }
            });
        }
    }

    @Nullable
    public final Function0<Unit> getOnCardClick() {
        return this.onCardClick;
    }

    public final void h(@NotNull p6j sleepLawBean) {
        String str;
        Drawable drawable;
        String str2;
        Intrinsics.checkNotNullParameter(sleepLawBean, "sleepLawBean");
        if (!sleepLawBean.d().isEmpty()) {
            this.startTime = wv8.a.f(sleepLawBean.d().get(0).getDate());
        }
        if (sleepLawBean.d().isEmpty()) {
            TextView textView = this.tvDetailStatus;
            if (textView != null) {
                textView.setVisibility(8);
            }
            SleepRegularityChart sleepRegularityChart = this.sleepRegularityChart;
            if (sleepRegularityChart != null) {
                sleepRegularityChart.setVisibility(8);
            }
        } else {
            TextView textView2 = this.tvDetailStatus;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            SleepRegularityChart sleepRegularityChart2 = this.sleepRegularityChart;
            if (sleepRegularityChart2 != null) {
                sleepRegularityChart2.setVisibility(0);
            }
            int beforeSleepInTime = sleepLawBean.getBeforeSleepInTime();
            int curSleepInTime = sleepLawBean.getCurSleepInTime();
            sleepLawBean.getBeforeSleepOutTime();
            int curSleepOutTime = sleepLawBean.getCurSleepOutTime();
            if (sleepLawBean.getScore() >= 90) {
                str = getContext().getString(R$string.health_sleep_regular_tip1) + getContext().getString(R$string.health_sleep_lab_comma);
            } else if (sleepLawBean.getScore() >= 80) {
                str = getContext().getString(R$string.health_sleep_regular_tip2) + getContext().getString(R$string.health_sleep_lab_comma);
            } else if (sleepLawBean.getScore() >= 60) {
                str = getContext().getString(R$string.health_sleep_regular_tip3) + getContext().getString(R$string.health_sleep_lab_comma);
            } else if (sleepLawBean.getScore() == -10000) {
                str = "";
            } else {
                str = getContext().getString(R$string.health_sleep_regular_tip4) + getContext().getString(R$string.health_sleep_lab_comma);
            }
            if (curSleepInTime > 0 && beforeSleepInTime > 0) {
                int i = curSleepInTime - beforeSleepInTime;
                if (i > 0) {
                    drawable = getContext().getDrawable(R$drawable.health_sleep_ic_flag_down);
                    Intrinsics.checkNotNull(drawable);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String string = getContext().getString(R$string.health_sleep_time_range_tip9);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    str2 = String.format(string, Arrays.copyOf(new Object[]{j55.c(i, false)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                } else if (i < 0) {
                    drawable = getContext().getDrawable(R$drawable.health_sleep_ic_flag_up);
                    Intrinsics.checkNotNull(drawable);
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String string2 = getContext().getString(R$string.health_sleep_time_range_tip10);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    str2 = String.format(string2, Arrays.copyOf(new Object[]{j55.c(Math.abs(i), false)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                } else {
                    Drawable drawable2 = getContext().getDrawable(R$drawable.health_sleep_ic_flag_even);
                    Intrinsics.checkNotNull(drawable2);
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                    String string3 = getContext().getString(R$string.health_sleep_time_range_tip11);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String str3 = String.format(string3, Arrays.copyOf(new Object[]{e(curSleepInTime)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    drawable = drawable2;
                    str2 = str3;
                }
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append(str2);
                String string4 = stringBuffer.toString();
                Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                TextView textView3 = this.tvDetailStatus;
                if (textView3 != null) {
                    float f = this.imageViewHeight;
                    textView3.setText(f09.b(string4, (int) f, (int) f, drawable));
                }
            } else if (curSleepInTime > 0) {
                TextView textView4 = this.tvDetailStatus;
                if (textView4 != null) {
                    StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                    String string5 = getContext().getString(R$string.health_sleep_time_range_tip15);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    String str4 = String.format(string5, Arrays.copyOf(new Object[]{e(curSleepInTime), e(curSleepOutTime)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    textView4.setText(str4);
                }
            } else {
                TextView textView5 = this.tvDetailStatus;
                if (textView5 != null) {
                    textView5.setVisibility(8);
                }
            }
        }
        SleepRegularityChart sleepRegularityChart3 = this.sleepRegularityChart;
        if (sleepRegularityChart3 == null || sleepRegularityChart3.getVisibility() != 0 || sleepLawBean.d().isEmpty()) {
            return;
        }
        setChartData(sleepLawBean);
    }

    public final void setOnCardClick(@Nullable Function0<Unit> function0) {
        this.onCardClick = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepLawHomeCard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        f(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepLawHomeCard(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        f(context);
    }
}
