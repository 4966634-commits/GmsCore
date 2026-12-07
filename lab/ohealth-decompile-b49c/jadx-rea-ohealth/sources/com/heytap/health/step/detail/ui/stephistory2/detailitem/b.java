package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.core.widget.charts.customChart.WeekHorizonChart;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.R$string;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.WeekPair;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.zcl;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 22\u00020\u0001:\u0001FB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJI\u0010\"\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u001aH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010*J3\u00100\u001a\u00020\u00122\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b0\u00101J/\u00102\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b2\u00103R\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\u001f048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u00109\u001a\b\u0012\u0004\u0012\u00020\u001f048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006G"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/b;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "cardMode", "<init>", "(Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;)V", "", "r", "()I", "Ljava/time/LocalDate;", "beforeStartDate", "beforeEndDate", "startDate", "endDate", "", "u", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "v", "", "d", "()Ljava/lang/String;", "", "j", "()Z", "Landroid/view/View;", "rootView", "Landroid/widget/FrameLayout;", "subViewRoot", "g", "(Landroid/view/View;Landroid/widget/FrameLayout;)V", "", "Lcom/oplus/aiunit/vision/zdl;", "beforeStatList", "afterStatList", "t", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;)V", CmcdData.OBJECT_TYPE_MANIFEST, "()V", "parent", CmcdData.STREAMING_FORMAT_SS, "(Landroid/widget/FrameLayout;)V", "w", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "", "distance", "kmDesc", "miDesc", "arg", "o", "(FIILjava/lang/String;)Ljava/lang/String;", "q", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)Landroid/view/View;", "", "k", "Ljava/util/List;", "beforeStepStatList", CmcdData.STREAM_TYPE_LIVE, "afterStepStatList", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepItemDataHandler;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepItemDataHandler;", "dataHandler", "Landroid/widget/LinearLayout;", "n", "Landroid/widget/LinearLayout;", "chartParent", "Landroid/view/View;", "Lcom/heytap/health/core/widget/charts/customChart/WeekHorizonChart;", TtmlNode.TAG_P, "Lcom/heytap/health/core/widget/charts/customChart/WeekHorizonChart;", "horizonChart", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepDistanceView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepDistanceView.kt\ncom/heytap/health/step/detail/ui/stephistory2/detailitem/StepDistanceView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n1#2:311\n*E\n"})
/* loaded from: classes11.dex */
public final class b extends BaseItemView {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public List<StepStat> beforeStepStatList;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public List<StepStat> afterStepStatList;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final StepItemDataHandler dataHandler;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public LinearLayout chartParent;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public View subViewRoot;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public WeekHorizonChart horizonChart;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull BaseItemView.CARD_MODE cardMode) {
        super(cardMode);
        Intrinsics.checkNotNullParameter(cardMode, "cardMode");
        this.beforeStepStatList = new ArrayList();
        this.afterStepStatList = new ArrayList();
        this.dataHandler = new StepItemDataHandler();
    }

    public static /* synthetic */ String p(b bVar, float f, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            str = null;
        }
        return bVar.o(f, i, i2, str);
    }

    private final int r() {
        return R$layout.step_trent;
    }

    private final void u(LocalDate beforeStartDate, LocalDate beforeEndDate, LocalDate startDate, LocalDate endDate) {
        float fI = this.dataHandler.i(this.beforeStepStatList);
        float fI2 = this.dataHandler.i(this.afterStepStatList);
        if (fI == 0.0f && fI2 == 0.0f) {
            LinearLayout linearLayout = this.chartParent;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.chartParent;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        LinearLayout linearLayout3 = this.chartParent;
        if (linearLayout3 != null) {
            linearLayout3.requestLayout();
        }
        v(beforeStartDate, beforeEndDate, startDate, endDate);
    }

    private final void v(LocalDate beforeStartDate, LocalDate beforeEndDate, LocalDate startDate, LocalDate endDate) {
        WeekHorizonChart weekHorizonChart = this.horizonChart;
        if (weekHorizonChart != null) {
            weekHorizonChart.refreshData(StepItemDataHandler.r(this.dataHandler, getContext(), beforeStartDate, beforeEndDate, startDate, endDate, this.dataHandler.i(this.beforeStepStatList), this.dataHandler.i(this.afterStepStatList), false, false, RendererCapabilities.DECODER_SUPPORT_MASK, null));
        }
    }

    public static final Unit x(b bVar, String str, TextView stepTitle, TextView stepDesc1, TextView stepDesc2, TextView stepDesc3, Drawable drawable, Drawable drawable2, Drawable drawable3) {
        Intrinsics.checkNotNullParameter(stepTitle, "stepTitle");
        Intrinsics.checkNotNullParameter(stepDesc1, "stepDesc1");
        Intrinsics.checkNotNullParameter(stepDesc2, "stepDesc2");
        Intrinsics.checkNotNullParameter(stepDesc3, "stepDesc3");
        float fI = bVar.dataHandler.i(bVar.beforeStepStatList);
        float fI2 = bVar.dataHandler.i(bVar.afterStepStatList);
        Iterator<T> it = bVar.afterStepStatList.iterator();
        int validDistanceDay = 0;
        while (it.hasNext()) {
            validDistanceDay += ((StepStat) it.next()).getValidDistanceDay();
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(validDistanceDay, 1);
        stepDesc2.setVisibility(8);
        stepDesc3.setVisibility(8);
        if (fI == 0.0f && fI2 == 0.0f) {
            StepItemDataHandler stepItemDataHandler = bVar.dataHandler;
            String string = bVar.getContext().getString(R$string.step_step_distance_constant);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            stepTitle.setText(stepItemDataHandler.e(string, drawable3));
            stepDesc1.setText(bVar.dataHandler.h(bVar.getContext(), p(bVar, 0.0f, R$string.step_step_distance_total_same, R$string.step_step_distance_total_same_british, null, 8, null), p(bVar, 0.0f, R$string.step_step_distance_total_1, R$string.step_step_distance_total_1_british, null, 8, null)));
            return Unit.INSTANCE;
        }
        stepDesc1.setVisibility(0);
        if (fI < fI2) {
            stepTitle.setText(bVar.dataHandler.e(p(bVar, fI2 - fI, R$string.step_step_distance_increase, R$string.step_step_distance_increase_british, null, 8, null), drawable));
            stepDesc1.setText(bVar.dataHandler.h(bVar.getContext(), bVar.o(fI2, R$string.step_step_distance_total, R$string.step_step_distance_total_british, str), p(bVar, fI2 / iCoerceAtLeast, R$string.step_step_distance_total_1, R$string.step_step_distance_total_1_british, null, 8, null)));
        } else if (fI == fI2) {
            StepItemDataHandler stepItemDataHandler2 = bVar.dataHandler;
            String string2 = bVar.getContext().getString(R$string.step_step_distance_constant);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            stepTitle.setText(stepItemDataHandler2.e(string2, drawable3));
            stepDesc1.setText(bVar.dataHandler.h(bVar.getContext(), bVar.o(fI2, R$string.step_step_distance_total, R$string.step_step_distance_total_british, str), p(bVar, fI2 / iCoerceAtLeast, R$string.step_step_distance_total_1, R$string.step_step_distance_total_1_british, null, 8, null)));
        } else {
            stepTitle.setText(bVar.dataHandler.e(p(bVar, fI - fI2, R$string.step_step_distance_decrease, R$string.step_step_distance_decrease_british, null, 8, null), drawable2));
            stepDesc1.setText(bVar.dataHandler.h(bVar.getContext(), bVar.o(fI2, R$string.step_step_distance_total, R$string.step_step_distance_total_british, str), p(bVar, fI2 / iCoerceAtLeast, R$string.step_step_distance_total_1, R$string.step_step_distance_total_1_british, null, 8, null)));
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    @NotNull
    /* renamed from: d */
    public String getTitle() {
        String string = getContext().getString(R$string.step_total_distance_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public void g(@NotNull View rootView, @NotNull FrameLayout subViewRoot) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(subViewRoot, "subViewRoot");
        if (this.horizonChart != null && this.subViewRoot != null) {
            f2b.o("StepDetailDistanceView", "inflateSubView skip, chart already ready");
            s(subViewRoot);
            return;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(r(), (ViewGroup) subViewRoot, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        this.subViewRoot = linearLayout;
        WeekPair weekPairG = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE.g(getMode());
        LocalDate beforeStartDate = weekPairG.getBeforeStartDate();
        LocalDate beforeEndDate = weekPairG.getBeforeEndDate();
        LocalDate startDate = weekPairG.getStartDate();
        LocalDate endDate = weekPairG.getEndDate();
        this.chartParent = (LinearLayout) linearLayout.findViewById(R$id.chart_content);
        View viewQ = q(beforeStartDate, beforeEndDate, startDate, endDate);
        Intrinsics.checkNotNull(viewQ, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.customChart.WeekHorizonChart");
        WeekHorizonChart weekHorizonChart = (WeekHorizonChart) viewQ;
        this.horizonChart = weekHorizonChart;
        if (Build.VERSION.SDK_INT > 29 && weekHorizonChart != null) {
            weekHorizonChart.setForceDarkAllowed(false);
        }
        WeekHorizonChart weekHorizonChart2 = this.horizonChart;
        if (weekHorizonChart2 != null) {
            weekHorizonChart2.setPadding(oth.a(getContext(), 16.0f), 0, oth.a(getContext(), 16.0f), 0);
        }
        LinearLayout linearLayout2 = this.chartParent;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
        }
        LinearLayout linearLayout3 = this.chartParent;
        if (linearLayout3 != null) {
            linearLayout3.addView(this.horizonChart, new LinearLayout.LayoutParams(-1, oth.a(getContext(), 86.0f)));
        }
        w(startDate, endDate);
        u(beforeStartDate, beforeEndDate, startDate, endDate);
        subViewRoot.removeAllViews();
        subViewRoot.addView(linearLayout);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public boolean j() {
        return false;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public void m() {
        super.m();
        LinearLayout linearLayout = this.chartParent;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        f2b.o("StepDetailDistanceView", "startAnimator");
        WeekHorizonChart weekHorizonChart = this.horizonChart;
        if (weekHorizonChart != null) {
            weekHorizonChart.animateX();
        }
    }

    public final String o(float distance, int kmDesc, int miDesc, String arg) {
        if (fwk.L()) {
            if (arg == null || arg.length() == 0) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(w0h.j(miDesc), Arrays.copyOf(new Object[]{fwk.c(Double.valueOf(distance))}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(w0h.j(miDesc), Arrays.copyOf(new Object[]{arg, fwk.c(Double.valueOf(distance))}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        if (arg == null || arg.length() == 0) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String str3 = String.format(w0h.j(kmDesc), Arrays.copyOf(new Object[]{Float.valueOf(distance)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }
        StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
        String str4 = String.format(w0h.j(kmDesc), Arrays.copyOf(new Object[]{arg, Float.valueOf(distance)}, 2));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        return str4;
    }

    public final View q(LocalDate beforeStartDate, LocalDate beforeEndDate, LocalDate startDate, LocalDate endDate) {
        return new WeekHorizonChart(getContext(), StepItemDataHandler.r(this.dataHandler, getContext(), beforeStartDate, beforeEndDate, startDate, endDate, this.dataHandler.i(this.beforeStepStatList), this.dataHandler.i(this.afterStepStatList), false, false, RendererCapabilities.DECODER_SUPPORT_MASK, null));
    }

    public final void s(FrameLayout parent) {
        View view = this.subViewRoot;
        if (view == null || view.getParent() == parent) {
            return;
        }
        ViewParent parent2 = view.getParent();
        ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        parent.removeAllViews();
        parent.addView(view);
    }

    public final void t(@NotNull LocalDate beforeStartDate, @NotNull LocalDate beforeEndDate, @NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull List<StepStat> beforeStatList, @NotNull List<StepStat> afterStatList) {
        Intrinsics.checkNotNullParameter(beforeStartDate, "beforeStartDate");
        Intrinsics.checkNotNullParameter(beforeEndDate, "beforeEndDate");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(beforeStatList, "beforeStatList");
        Intrinsics.checkNotNullParameter(afterStatList, "afterStatList");
        this.beforeStepStatList = CollectionsKt.toMutableList((Collection) beforeStatList);
        this.afterStepStatList = CollectionsKt.toMutableList((Collection) afterStatList);
        w(startDate, endDate);
        zcl.c("StepDetailDistanceView", "refresh beforeStartDate:" + beforeStartDate + ",beforeEndDate:" + beforeEndDate + ",startDate:" + startDate + ",endDate:" + endDate);
        u(beforeStartDate, beforeEndDate, startDate, endDate);
    }

    public final void w(LocalDate startDate, LocalDate endDate) {
        final String strP = this.dataHandler.p(getContext(), false, startDate, endDate);
        this.dataHandler.A(this.subViewRoot, new Function7() { // from class: com.oplus.aiunit.vision.jcl
            @Override // kotlin.jvm.functions.Function7
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                return com.heytap.health.step.detail.ui.stephistory2.detailitem.b.x(this.i, strP, (TextView) obj, (TextView) obj2, (TextView) obj3, (TextView) obj4, (Drawable) obj5, (Drawable) obj6, (Drawable) obj7);
            }
        });
    }
}
