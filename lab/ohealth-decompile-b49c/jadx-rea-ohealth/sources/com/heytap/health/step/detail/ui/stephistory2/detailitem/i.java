package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.R$plurals;
import com.heytap.health.step.R$string;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.heytap.health.step.detail.ui.stephistory2.view.CardBottomDialog;
import com.heytap.health.step.detail.ui.stephistory2.view.StepDetailCardItemView;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.gsn;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.qc7;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xt7;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 .2\u00020\u0001:\u0001/B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/i;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "mode", "<init>", "(Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;)V", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()V", "", CmcdData.STREAMING_FORMAT_SS, "()I", "", "d", "()Ljava/lang/String;", "Landroid/view/View;", "rootView", "Landroid/widget/FrameLayout;", "subViewRoot", "g", "(Landroid/view/View;Landroid/widget/FrameLayout;)V", "", "j", "()Z", "Lcom/oplus/aiunit/vision/zdl;", "stat", "z", "(Lcom/oplus/aiunit/vision/zdl;)V", "", "Lcom/heytap/health/step/detail/ui/stephistory2/view/StepDetailCardItemView;", "t", "()Ljava/util/List;", "k", "Lcom/oplus/aiunit/vision/zdl;", "stepStat", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "viewList", "Lcom/oplus/aiunit/vision/gsn;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/gsn;", "trackUtil", "Landroid/widget/LinearLayout;", "n", "Landroid/widget/LinearLayout;", "subView", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepStatView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepStatView.kt\ncom/heytap/health/step/detail/ui/stephistory2/detailitem/StepStatView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,242:1\n1869#2,2:243\n774#2:245\n865#2,2:246\n*S KotlinDebug\n*F\n+ 1 StepStatView.kt\ncom/heytap/health/step/detail/ui/stephistory2/detailitem/StepStatView\n*L\n75#1:243,2\n226#1:245\n226#1:246,2\n*E\n"})
/* loaded from: classes11.dex */
public final class i extends BaseItemView {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public StepStat stepStat;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public List<StepDetailCardItemView> viewList;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final gsn trackUtil;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public LinearLayout subView;

    /* JADX WARN: Multi-variable type inference failed */
    public i() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void A() {
        String str;
        String strF;
        f2b.c("StepDetailStatView", "refreshView:" + this.stepStat);
        for (StepDetailCardItemView stepDetailCardItemView : this.viewList) {
            int cardId = stepDetailCardItemView.getCardId();
            str = "--";
            if (cardId != 0) {
                switch (cardId) {
                    case 3:
                        stepDetailCardItemView.f(this.stepStat.getAltitude() >= 0 ? xt7.e(R$plurals.step_floor1, this.stepStat.getAltitude(), Integer.valueOf(this.stepStat.getAltitude())) : "--");
                        break;
                    case 4:
                        stepDetailCardItemView.f(this.stepStat.getCalorie() >= 0 ? fwk.K() ? w0h.h(R$plurals.step_calorie1_british, (int) fwk.d(this.stepStat.getCalorie())) : xt7.e(R$plurals.step_calorie1, this.stepStat.getCalorie(), Integer.valueOf(this.stepStat.getCalorie())) : "--");
                        break;
                    case 5:
                        stepDetailCardItemView.f(this.stepStat.getStepAverageHeartRate() > 0 ? xt7.e(R$plurals.step_rate1, this.stepStat.getStepAverageHeartRate(), Integer.valueOf(this.stepStat.getStepAverageHeartRate())) : xt7.f(R$string.step_rate_holder));
                        break;
                    case 6:
                        if (this.stepStat.getMinStepFreq() == 0 || this.stepStat.getMaxStepFreq() == 0) {
                            strF = xt7.f(R$string.step_step_rate_holder);
                        } else {
                            int iO = hnh.m("steps_calories_threshold").o("max_steps_in_one_minute");
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            String strF2 = xt7.f(R$string.step_rate1_range);
                            Intrinsics.checkNotNullExpressionValue(strF2, "findString(...)");
                            Integer numValueOf = Integer.valueOf(this.stepStat.getMinStepFreq());
                            int maxStepFreq = this.stepStat.getMaxStepFreq();
                            if (iO <= 0) {
                                iO = this.stepStat.getMaxStepFreq();
                            }
                            strF = String.format(strF2, Arrays.copyOf(new Object[]{numValueOf, Integer.valueOf(RangesKt.coerceAtMost(maxStepFreq, iO))}, 2));
                            Intrinsics.checkNotNullExpressionValue(strF, "format(...)");
                        }
                        stepDetailCardItemView.f(strF);
                        break;
                    case 7:
                        stepDetailCardItemView.f(this.stepStat.getReachGoalDays() >= 0 ? xt7.e(R$plurals.step_days1, this.stepStat.getReachGoalDays(), Integer.valueOf(this.stepStat.getReachGoalDays())) : "--");
                        break;
                    case 8:
                        if (this.stepStat.getDistance() >= 0.0f) {
                            if (fwk.L()) {
                                Double dC = fwk.c(Double.valueOf(this.stepStat.getDistance()));
                                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                                String string = getContext().getString(R$string.step_kilometers_british);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                str = String.format(string, Arrays.copyOf(new Object[]{Float.valueOf(new BigDecimal(dC.toString()).setScale(2, RoundingMode.FLOOR).floatValue())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            } else {
                                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                                String string2 = getContext().getString(R$string.step_kilometers);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                str = String.format(string2, Arrays.copyOf(new Object[]{Float.valueOf(new BigDecimal(String.valueOf(this.stepStat.getDistance())).setScale(2, RoundingMode.FLOOR).floatValue())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            }
                        }
                        stepDetailCardItemView.f(str);
                        break;
                }
            } else {
                stepDetailCardItemView.f(this.stepStat.getStep() >= 0 ? xt7.e(R$plurals.step_steps1, this.stepStat.getStep(), Integer.valueOf(this.stepStat.getStep())) : "--");
            }
        }
    }

    public static final void u(i iVar, CardBottomDialog cardBottomDialog, View view) {
        iVar.trackUtil.l(8);
        Context context = iVar.getContext();
        String string = iVar.getContext().getString(R$string.step_stat_day_dis_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.step.detail.ui.stephistory2.view.StepDetailCardItemView");
        String subMsg = ((StepDetailCardItemView) view).getSubMsg();
        Intrinsics.checkNotNullExpressionValue(subMsg, "getSubMsg(...)");
        String string2 = iVar.getContext().getString(R$string.step_step_stat_instruction_distance);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CardBottomDialog.d(cardBottomDialog, context, string, subMsg, string2, 1, null, 32, null);
    }

    public static final void v(i iVar, CardBottomDialog cardBottomDialog, View view) {
        iVar.trackUtil.l(4);
        Context context = iVar.getContext();
        String string = iVar.getContext().getString(R$string.step_activity_calorie);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.step.detail.ui.stephistory2.view.StepDetailCardItemView");
        String subMsg = ((StepDetailCardItemView) view).getSubMsg();
        Intrinsics.checkNotNullExpressionValue(subMsg, "getSubMsg(...)");
        String string2 = iVar.getContext().getString(R$string.step_step_stat_instruction_calorie);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CardBottomDialog.d(cardBottomDialog, context, string, subMsg, string2, 0, null, 48, null);
    }

    public static final void w(i iVar, CardBottomDialog cardBottomDialog, View view) {
        iVar.trackUtil.l(3);
        Context context = iVar.getContext();
        String string = iVar.getContext().getString(R$string.step_step_detail_floor);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.step.detail.ui.stephistory2.view.StepDetailCardItemView");
        String subMsg = ((StepDetailCardItemView) view).getSubMsg();
        Intrinsics.checkNotNullExpressionValue(subMsg, "getSubMsg(...)");
        String string2 = iVar.getContext().getString(R$string.step_step_stat_instruction_floor);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CardBottomDialog.d(cardBottomDialog, context, string, subMsg, string2, 0, null, 48, null);
    }

    public static final void x(i iVar, CardBottomDialog cardBottomDialog, View view) {
        iVar.trackUtil.l(5);
        Context context = iVar.getContext();
        String string = iVar.getContext().getString(R$string.step_step_detail_step_average_heart_rate);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.step.detail.ui.stephistory2.view.StepDetailCardItemView");
        String subMsg = ((StepDetailCardItemView) view).getSubMsg();
        Intrinsics.checkNotNullExpressionValue(subMsg, "getSubMsg(...)");
        String string2 = iVar.getContext().getString(R$string.step_step_stat_instruction_step_hr);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CardBottomDialog.d(cardBottomDialog, context, string, subMsg, string2, 0, null, 48, null);
    }

    public static final void y(i iVar, CardBottomDialog cardBottomDialog, View view) {
        iVar.trackUtil.l(6);
        Context context = iVar.getContext();
        String string = iVar.getContext().getString(R$string.step_record_step_rate_card_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.step.detail.ui.stephistory2.view.StepDetailCardItemView");
        String subMsg = ((StepDetailCardItemView) view).getSubMsg();
        Intrinsics.checkNotNullExpressionValue(subMsg, "getSubMsg(...)");
        String string2 = iVar.getContext().getString(R$string.step_step_stat_instruction_step_rate);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CardBottomDialog.d(cardBottomDialog, context, string, subMsg, string2, 3, null, 32, null);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    @NotNull
    /* renamed from: d */
    public String getTitle() {
        String string = getContext().getString(R$string.step_step_detail_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public void g(@NotNull View rootView, @NotNull FrameLayout subViewRoot) {
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(subViewRoot, "subViewRoot");
        View viewInflate = LayoutInflater.from(getContext()).inflate(s(), (ViewGroup) subViewRoot, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.subView = (LinearLayout) viewInflate;
        for (StepDetailCardItemView stepDetailCardItemView : t()) {
            if (stepDetailCardItemView.getParent() == null && (linearLayout = this.subView) != null) {
                linearLayout.addView(stepDetailCardItemView, -1, -2);
            }
        }
        subViewRoot.removeAllViews();
        subViewRoot.addView(this.subView);
        A();
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public boolean j() {
        return false;
    }

    public final int s() {
        return R$layout.step_stat_item;
    }

    public final List<StepDetailCardItemView> t() {
        this.viewList.clear();
        List<StepDetailCardItemView> list = this.viewList;
        final CardBottomDialog cardBottomDialog = new CardBottomDialog();
        StepDetailCardItemView stepDetailCardItemViewE = new StepDetailCardItemView(getContext()).d(getContext().getString(R$string.step_stat_day_dis_title)).c(8).e(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.del
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.step.detail.ui.stephistory2.detailitem.i.u(this.i, cardBottomDialog, view);
            }
        });
        Intrinsics.checkNotNullExpressionValue(stepDetailCardItemViewE, "setOnClickViewListener(...)");
        list.add(stepDetailCardItemViewE);
        StepDetailCardItemView stepDetailCardItemViewE2 = new StepDetailCardItemView(getContext()).d(getContext().getString(R$string.step_activity_calorie)).c(4).e(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eel
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.step.detail.ui.stephistory2.detailitem.i.v(this.i, cardBottomDialog, view);
            }
        });
        Intrinsics.checkNotNullExpressionValue(stepDetailCardItemViewE2, "setOnClickViewListener(...)");
        list.add(stepDetailCardItemViewE2);
        StepDetailCardItemView stepDetailCardItemViewE3 = new StepDetailCardItemView(getContext()).d(getContext().getString(R$string.step_step_detail_floor)).c(3).e(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fel
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.step.detail.ui.stephistory2.detailitem.i.w(this.i, cardBottomDialog, view);
            }
        });
        Intrinsics.checkNotNullExpressionValue(stepDetailCardItemViewE3, "setOnClickViewListener(...)");
        list.add(stepDetailCardItemViewE3);
        StepDetailCardItemView stepDetailCardItemViewE4 = new StepDetailCardItemView(getContext()).d(getContext().getString(R$string.step_step_detail_step_average_heart_rate)).c(5).e(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gel
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.step.detail.ui.stephistory2.detailitem.i.x(this.i, cardBottomDialog, view);
            }
        });
        Intrinsics.checkNotNullExpressionValue(stepDetailCardItemViewE4, "setOnClickViewListener(...)");
        list.add(stepDetailCardItemViewE4);
        if (qc7.a()) {
            StepDetailCardItemView stepDetailCardItemViewE5 = new StepDetailCardItemView(getContext()).d(getContext().getString(R$string.step_record_step_rate_card_title)).c(6).e(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hel
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.heytap.health.step.detail.ui.stephistory2.detailitem.i.y(this.i, cardBottomDialog, view);
                }
            });
            Intrinsics.checkNotNullExpressionValue(stepDetailCardItemViewE5, "setOnClickViewListener(...)");
            list.add(stepDetailCardItemViewE5);
        }
        return this.viewList;
    }

    public final void z(@NotNull StepStat stat) {
        Intrinsics.checkNotNullParameter(stat, "stat");
        this.stepStat = stat;
        A();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull BaseItemView.CARD_MODE mode) {
        super(mode);
        Intrinsics.checkNotNullParameter(mode, "mode");
        a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.stepStat = new StepStat(companion.p(localDateNow), 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262142, null);
        this.viewList = new ArrayList();
        this.trackUtil = new gsn();
    }

    public /* synthetic */ i(BaseItemView.CARD_MODE card_mode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? BaseItemView.CARD_MODE.DAY : card_mode);
    }
}
