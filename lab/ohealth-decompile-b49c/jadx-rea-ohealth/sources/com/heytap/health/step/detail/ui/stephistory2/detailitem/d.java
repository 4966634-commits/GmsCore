package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.core.widget.charts.customChart.WeekHorizonChart;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.R$plurals;
import com.heytap.health.step.R$string;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.WeekPair;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.zcl;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001>B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010$JI\u0010)\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020&0%¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000bH\u0016¢\u0006\u0004\b+\u0010,R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020&0-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020&0-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010<¨\u0006?"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/d;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "cardMode", "<init>", "(Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;)V", "", TtmlNode.TAG_P, "()I", "Landroid/widget/FrameLayout;", "parent", "", "q", "(Landroid/widget/FrameLayout;)V", "Ljava/time/LocalDate;", "beforeStartDate", "beforeEndDate", "startDate", "endDate", CmcdData.STREAMING_FORMAT_SS, "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "t", "u", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "Landroid/view/View;", "o", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)Landroid/view/View;", "", "d", "()Ljava/lang/String;", "", "j", "()Z", "rootView", "subViewRoot", "g", "(Landroid/view/View;Landroid/widget/FrameLayout;)V", "", "Lcom/oplus/aiunit/vision/zdl;", "beforeStatList", "afterStatList", "r", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;)V", CmcdData.OBJECT_TYPE_MANIFEST, "()V", "", "k", "Ljava/util/List;", "beforeStepStatList", CmcdData.STREAM_TYPE_LIVE, "afterStepStatList", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepItemDataHandler;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepItemDataHandler;", "dataHandler", "Landroid/widget/LinearLayout;", "n", "Landroid/widget/LinearLayout;", "chartParent", "Landroid/view/View;", "Lcom/heytap/health/core/widget/charts/customChart/WeekHorizonChart;", "Lcom/heytap/health/core/widget/charts/customChart/WeekHorizonChart;", "horizonChart", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepFloorView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepFloorView.kt\ncom/heytap/health/step/detail/ui/stephistory2/detailitem/StepFloorView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,224:1\n1#2:225\n*E\n"})
/* loaded from: classes11.dex */
public final class d extends BaseItemView {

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
    public d(@NotNull BaseItemView.CARD_MODE cardMode) {
        super(cardMode);
        Intrinsics.checkNotNullParameter(cardMode, "cardMode");
        this.beforeStepStatList = new ArrayList();
        this.afterStepStatList = new ArrayList();
        this.dataHandler = new StepItemDataHandler();
    }

    private final View o(LocalDate beforeStartDate, LocalDate beforeEndDate, LocalDate startDate, LocalDate endDate) {
        return new WeekHorizonChart(getContext(), StepItemDataHandler.r(this.dataHandler, getContext(), beforeStartDate, beforeEndDate, startDate, endDate, this.dataHandler.j(this.beforeStepStatList), this.dataHandler.j(this.afterStepStatList), true, false, 256, null));
    }

    private final int p() {
        return R$layout.step_trent;
    }

    private final void q(FrameLayout parent) {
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

    private final void s(LocalDate beforeStartDate, LocalDate beforeEndDate, LocalDate startDate, LocalDate endDate) {
        float fJ = this.dataHandler.j(this.beforeStepStatList);
        float fJ2 = this.dataHandler.j(this.afterStepStatList);
        if (fJ == 0.0f && fJ2 == 0.0f) {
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
        t(beforeStartDate, beforeEndDate, startDate, endDate);
    }

    private final void t(LocalDate beforeStartDate, LocalDate beforeEndDate, LocalDate startDate, LocalDate endDate) {
        WeekHorizonChart weekHorizonChart = this.horizonChart;
        if (weekHorizonChart != null) {
            weekHorizonChart.refreshData(StepItemDataHandler.r(this.dataHandler, getContext(), beforeStartDate, beforeEndDate, startDate, endDate, this.dataHandler.j(this.beforeStepStatList), this.dataHandler.j(this.afterStepStatList), true, false, 256, null));
        }
    }

    private final void u(LocalDate startDate, LocalDate endDate) {
        final String strP = this.dataHandler.p(getContext(), false, startDate, endDate);
        this.dataHandler.A(this.subViewRoot, new Function7() { // from class: com.oplus.aiunit.vision.mcl
            @Override // kotlin.jvm.functions.Function7
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                return com.heytap.health.step.detail.ui.stephistory2.detailitem.d.v(this.i, strP, (TextView) obj, (TextView) obj2, (TextView) obj3, (TextView) obj4, (Drawable) obj5, (Drawable) obj6, (Drawable) obj7);
            }
        });
    }

    public static final Unit v(d dVar, String str, TextView stepTitle, TextView stepDesc1, TextView stepDesc2, TextView stepDesc3, Drawable drawable, Drawable drawable2, Drawable drawable3) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(stepTitle, "stepTitle");
        Intrinsics.checkNotNullParameter(stepDesc1, "stepDesc1");
        Intrinsics.checkNotNullParameter(stepDesc2, "stepDesc2");
        Intrinsics.checkNotNullParameter(stepDesc3, "stepDesc3");
        float fJ = dVar.dataHandler.j(dVar.beforeStepStatList);
        float fJ2 = dVar.dataHandler.j(dVar.afterStepStatList);
        Iterator<T> it = dVar.afterStepStatList.iterator();
        int validAltitudeDay = 0;
        while (it.hasNext()) {
            validAltitudeDay += ((StepStat) it.next()).getValidAltitudeDay();
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(validAltitudeDay, 1);
        if (fJ == 0.0f && fJ2 == 0.0f) {
            StepItemDataHandler stepItemDataHandler = dVar.dataHandler;
            String string = dVar.getContext().getString(R$string.step_floor_constant);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            stepTitle.setText(stepItemDataHandler.e(string, drawable3));
            stepDesc1.setText(dVar.dataHandler.h(dVar.getContext(), dVar.dataHandler.t(dVar.getContext(), R$plurals.step_walk_floor_total_same, 0), dVar.dataHandler.t(dVar.getContext(), R$plurals.step_walk_floor_total_1, 0)));
            stepDesc2.setVisibility(8);
            stepDesc3.setVisibility(8);
            return Unit.INSTANCE;
        }
        stepDesc3.setVisibility(8);
        stepDesc1.setVisibility(0);
        stepDesc2.setVisibility(8);
        if (fJ < fJ2) {
            stepTitle.setText(dVar.dataHandler.e(dVar.dataHandler.t(dVar.getContext(), R$plurals.step_walk_floor_increase, (int) (fJ2 - fJ)), drawable));
            stepDesc1.setText(dVar.dataHandler.h(dVar.getContext(), dVar.dataHandler.u(dVar.getContext(), R$plurals.step_walk_floor_total, (int) fJ2, str), dVar.dataHandler.t(dVar.getContext(), R$plurals.step_walk_floor_total_1, (int) (fJ2 / iCoerceAtLeast))));
        } else if (fJ == fJ2) {
            StepItemDataHandler stepItemDataHandler2 = dVar.dataHandler;
            String string2 = dVar.getContext().getString(R$string.step_floor_constant);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            stepTitle.setText(stepItemDataHandler2.e(string2, drawable3));
            stepDesc1.setText(dVar.dataHandler.h(dVar.getContext(), dVar.dataHandler.t(dVar.getContext(), R$plurals.step_walk_floor_total_same, (int) fJ2), dVar.dataHandler.t(dVar.getContext(), R$plurals.step_walk_floor_total_1, (int) (fJ2 / iCoerceAtLeast))));
        } else {
            stepTitle.setText(dVar.dataHandler.e(dVar.dataHandler.t(dVar.getContext(), R$plurals.step_walk_floor_decrease, (int) (fJ - fJ2)), drawable2));
            stepDesc1.setText(dVar.dataHandler.h(dVar.getContext(), dVar.dataHandler.u(dVar.getContext(), R$plurals.step_walk_floor_total, (int) fJ2, str), dVar.dataHandler.t(dVar.getContext(), R$plurals.step_walk_floor_total_1, (int) (fJ2 / iCoerceAtLeast))));
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    @NotNull
    /* renamed from: d */
    public String getTitle() {
        String string = getContext().getString(R$string.step_total_floor_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public void g(@NotNull View rootView, @NotNull FrameLayout subViewRoot) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(subViewRoot, "subViewRoot");
        if (this.horizonChart != null && this.subViewRoot != null) {
            f2b.o("StepDetailFloorView", "inflateSubView skip, chart already ready");
            q(subViewRoot);
            return;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(p(), (ViewGroup) subViewRoot, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        this.subViewRoot = linearLayout;
        WeekPair weekPairG = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE.g(getMode());
        LocalDate beforeStartDate = weekPairG.getBeforeStartDate();
        LocalDate beforeEndDate = weekPairG.getBeforeEndDate();
        LocalDate startDate = weekPairG.getStartDate();
        LocalDate endDate = weekPairG.getEndDate();
        this.chartParent = (LinearLayout) linearLayout.findViewById(R$id.chart_content);
        View viewO = o(beforeStartDate, beforeEndDate, startDate, endDate);
        Intrinsics.checkNotNull(viewO, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.customChart.WeekHorizonChart");
        WeekHorizonChart weekHorizonChart = (WeekHorizonChart) viewO;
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
        u(startDate, endDate);
        s(beforeStartDate, beforeEndDate, startDate, endDate);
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
        f2b.o("StepDetailFloorView", "startAnimator");
        WeekHorizonChart weekHorizonChart = this.horizonChart;
        if (weekHorizonChart != null) {
            weekHorizonChart.animateX();
        }
    }

    public final void r(@NotNull LocalDate beforeStartDate, @NotNull LocalDate beforeEndDate, @NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull List<StepStat> beforeStatList, @NotNull List<StepStat> afterStatList) {
        Intrinsics.checkNotNullParameter(beforeStartDate, "beforeStartDate");
        Intrinsics.checkNotNullParameter(beforeEndDate, "beforeEndDate");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(beforeStatList, "beforeStatList");
        Intrinsics.checkNotNullParameter(afterStatList, "afterStatList");
        this.beforeStepStatList = CollectionsKt.toMutableList((Collection) beforeStatList);
        this.afterStepStatList = CollectionsKt.toMutableList((Collection) afterStatList);
        u(startDate, endDate);
        zcl.c("StepDetailFloorView", "refresh beforeStartDate:" + beforeStartDate + ",beforeEndDate:" + beforeEndDate + ",startDate:" + startDate + ",endDate:" + endDate);
        s(beforeStartDate, beforeEndDate, startDate, endDate);
    }
}
