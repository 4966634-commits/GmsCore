package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.sport.view.StepCardProgressView;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.R$plurals;
import com.heytap.health.step.R$string;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gsn;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.xt7;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 G2\u00020\u0001:\u0001HB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\nJ+\u0010\u0019\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u001d\u0010#\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010&J\u0017\u0010)\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b)\u0010*R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010-R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010.R$\u00106\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010:\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00101\u001a\u0004\b8\u00103\"\u0004\b9\u00105R\u0018\u0010=\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010C¨\u0006I"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/a;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "mode", "<init>", "(Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;)V", "Landroid/view/View;", "rootView", "", CmcdData.STREAMING_FORMAT_SS, "(Landroid/view/View;)V", "", TtmlNode.TAG_P, "()I", "", "d", "()Ljava/lang/String;", "c", "subRootView", "q", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "Landroid/content/Context;", "context", "b", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroid/content/Context;)V", "", "j", "()Z", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/zdl;", "stepStat", "Ljava/time/LocalDate;", "date", "v", "(Lcom/oplus/aiunit/vision/zdl;Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_MANIFEST, "()V", "x", "w", "t", "(Ljava/time/LocalDate;)Z", "k", "Landroid/view/View;", "Lcom/oplus/aiunit/vision/zdl;", "Ljava/time/LocalDate;", "Landroid/view/View$OnClickListener;", "n", "Landroid/view/View$OnClickListener;", "getOnClickPunchBtnListener", "()Landroid/view/View$OnClickListener;", "setOnClickPunchBtnListener", "(Landroid/view/View$OnClickListener;)V", "onClickPunchBtnListener", "o", "getOnClickListener", "setOnClickListener", "onClickListener", "Lcom/heytap/health/sport/view/StepCardProgressView;", "Lcom/heytap/health/sport/view/StepCardProgressView;", "stepCardProgressView", "Lcom/coui/appcompat/button/COUIButton;", "Lcom/coui/appcompat/button/COUIButton;", "stepCardPunchBtn", "Landroid/widget/TextView;", "r", "Landroid/widget/TextView;", "stepCardGoalEnd", "stepCardGoalStart", "stepCardTips", "u", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class a extends BaseItemView {

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public View rootView;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public StepStat stepStat;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public LocalDate date;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public View.OnClickListener onClickPunchBtnListener;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public View.OnClickListener onClickListener;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public StepCardProgressView stepCardProgressView;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public COUIButton stepCardPunchBtn;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public TextView stepCardGoalEnd;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public TextView stepCardGoalStart;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public TextView stepCardTips;

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static final void r(a aVar, View view) {
        View.OnClickListener onClickListener;
        new gsn().k();
        if (iln.c() || (onClickListener = aVar.onClickPunchBtnListener) == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    private final void s(View rootView) {
        this.stepCardPunchBtn = rootView != null ? (COUIButton) rootView.findViewById(R$id.step_card_punch_btn) : null;
        this.stepCardProgressView = rootView != null ? (StepCardProgressView) rootView.findViewById(R$id.step_card_progress_view) : null;
        this.stepCardGoalEnd = rootView != null ? (TextView) rootView.findViewById(R$id.step_card_goal_end) : null;
        TextView textView = rootView != null ? (TextView) rootView.findViewById(R$id.step_card_goal_start) : null;
        this.stepCardGoalStart = textView;
        if (textView != null) {
            textView.setText(c3d.h(0));
        }
        this.stepCardTips = rootView != null ? (TextView) rootView.findViewById(R$id.step_card_tips) : null;
    }

    public static final void u(a aVar, View view) {
        View.OnClickListener onClickListener = aVar.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView, com.oplus.aiunit.vision.hkc
    public void b(@Nullable RecyclerView.ViewHolder holder, int position, @Nullable Context context) {
        if ((holder != null ? holder.itemView : null) != null) {
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.v7l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.heytap.health.step.detail.ui.stephistory2.detailitem.a.u(this.i, view);
                }
            });
            View view = holder.itemView;
            this.rootView = view;
            ((TextView) view.findViewById(R$id.card_title)).setText(getTitle());
            ((TextView) holder.itemView.findViewById(R$id.card_msg)).setText(c());
            ((ImageView) holder.itemView.findViewById(R$id.right_arrow)).setVisibility(j() ? 0 : 8);
            ((ImageView) holder.itemView.findViewById(R$id.divider_line)).setVisibility(l() ? 0 : 8);
            if (!h()) {
                ((FrameLayout) holder.itemView.findViewById(R$id.sub_view)).setVisibility(8);
                return;
            }
            View viewInflate = LayoutInflater.from(context).inflate(p(), (ViewGroup) null, false);
            Intrinsics.checkNotNull(viewInflate);
            q(viewInflate);
            FrameLayout frameLayout = (FrameLayout) holder.itemView.findViewById(R$id.sub_view);
            frameLayout.removeAllViews();
            frameLayout.addView(viewInflate);
        }
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    @NotNull
    public String c() {
        return "";
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    @NotNull
    /* renamed from: d */
    public String getTitle() {
        String string = jf8.a().getString(R$string.step_step_detail_step_card_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public boolean j() {
        return false;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public boolean l() {
        return h();
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public void m() {
        f2b.o("StepDetailStepCard", "startAnimator");
        StepCardProgressView stepCardProgressView = this.stepCardProgressView;
        if (stepCardProgressView != null) {
            stepCardProgressView.startAnimator();
        }
    }

    public final int p() {
        return R$layout.step_card_item;
    }

    public final void q(@NotNull View subRootView) {
        Intrinsics.checkNotNullParameter(subRootView, "subRootView");
        this.rootView = subRootView;
        s(subRootView);
        COUIButton cOUIButton = this.stepCardPunchBtn;
        if (cOUIButton != null) {
            cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.w7l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.heytap.health.step.detail.ui.stephistory2.detailitem.a.r(this.i, view);
                }
            });
        }
        if (!h()) {
            subRootView.setVisibility(8);
            return;
        }
        subRootView.setVisibility(0);
        if (Intrinsics.areEqual(LocalDate.now(), this.date)) {
            x();
        } else {
            w();
        }
    }

    public final void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public final void setOnClickPunchBtnListener(@Nullable View.OnClickListener onClickListener) {
        this.onClickPunchBtnListener = onClickListener;
    }

    public final boolean t(LocalDate date) {
        return false;
    }

    public final void v(@NotNull StepStat stepStat, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(stepStat, "stepStat");
        Intrinsics.checkNotNullParameter(date, "date");
        f2b.c("StepDetailStepCard", "refresh date:" + date + ", stat:" + stepStat);
        this.stepStat = stepStat;
        this.date = date;
        if (Intrinsics.areEqual(LocalDate.now(), date)) {
            x();
        } else {
            w();
        }
    }

    public final void w() {
        View view = this.rootView;
        if (view != null) {
            StepCardProgressView stepCardProgressView = this.stepCardProgressView;
            if (stepCardProgressView != null) {
                stepCardProgressView.setData(RangesKt.coerceAtLeast(this.stepStat.getStep(), 0), this.stepStat.getStepGoal());
            }
            TextView textView = this.stepCardGoalEnd;
            if (textView != null) {
                textView.setText(c3d.h(this.stepStat.getStepGoal()));
            }
            int iMin = Math.min((int) ((this.stepStat.getStep() / this.stepStat.getStepGoal()) * 100), 100);
            NumberFormat.getPercentInstance();
            TextView textView2 = this.stepCardTips;
            if (textView2 != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = view.getContext().getString(R$string.step_step_detail_step_card_past_reached_percent);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(iMin)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView2.setText(str);
            }
            if (this.stepStat.getStepGoal() == -1) {
                TextView textView3 = this.stepCardGoalEnd;
                if (textView3 != null) {
                    textView3.setText("--");
                }
                TextView textView4 = this.stepCardTips;
                if (textView4 != null) {
                    textView4.setText(xt7.f(R$string.step_step_detail_step_card_past_reached_percent_placeholder));
                }
            }
            COUIButton cOUIButton = this.stepCardPunchBtn;
            if (cOUIButton != null) {
                cOUIButton.setEnabled(false);
            }
            if (t(this.date)) {
                COUIButton cOUIButton2 = this.stepCardPunchBtn;
                if (cOUIButton2 != null) {
                    cOUIButton2.setText(view.getContext().getString(R$string.step_step_card_punch_already));
                    return;
                }
                return;
            }
            COUIButton cOUIButton3 = this.stepCardPunchBtn;
            if (cOUIButton3 != null) {
                cOUIButton3.setText(view.getContext().getString(R$string.step_step_detail_step_card_past_not_punched));
            }
        }
    }

    public final void x() {
        View view = this.rootView;
        if (view != null) {
            f2b.o("StepDetailStepCard", "showTodayPunchStatus");
            StepCardProgressView stepCardProgressView = this.stepCardProgressView;
            if (stepCardProgressView != null) {
                stepCardProgressView.setData(RangesKt.coerceAtLeast(this.stepStat.getStep(), 0), this.stepStat.getStepGoal());
            }
            TextView textView = this.stepCardGoalEnd;
            if (textView != null) {
                textView.setText(this.stepStat.getStepGoal() == -1 ? "--" : c3d.h(this.stepStat.getStepGoal()));
            }
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            if (t(localDateNow)) {
                TextView textView2 = this.stepCardTips;
                if (textView2 != null) {
                    textView2.setText(view.getContext().getString(R$string.step_step_detail_step_card_reached_goals));
                }
                COUIButton cOUIButton = this.stepCardPunchBtn;
                if (cOUIButton != null) {
                    cOUIButton.setText(view.getContext().getString(R$string.step_step_card_punch_already));
                }
                COUIButton cOUIButton2 = this.stepCardPunchBtn;
                if (cOUIButton2 != null) {
                    cOUIButton2.setEnabled(false);
                    return;
                }
                return;
            }
            if (this.stepStat.getStep() < this.stepStat.getStepGoal()) {
                TextView textView3 = this.stepCardTips;
                if (textView3 != null) {
                    textView3.setText(xt7.e(R$plurals.step_step_detail_step_card_fighting, this.stepStat.getStepGoal() - this.stepStat.getStep(), Integer.valueOf(this.stepStat.getStepGoal() - this.stepStat.getStep())));
                }
                COUIButton cOUIButton3 = this.stepCardPunchBtn;
                if (cOUIButton3 != null) {
                    cOUIButton3.setText(view.getContext().getString(R$string.step_step_card_punch_right_now));
                }
                COUIButton cOUIButton4 = this.stepCardPunchBtn;
                if (cOUIButton4 != null) {
                    cOUIButton4.setEnabled(false);
                    return;
                }
                return;
            }
            if (this.stepStat.getStepGoal() == -1) {
                TextView textView4 = this.stepCardTips;
                if (textView4 != null) {
                    textView4.setText(view.getContext().getString(R$string.step_step_detail_step_card_fighting_placeholder));
                }
                COUIButton cOUIButton5 = this.stepCardPunchBtn;
                if (cOUIButton5 != null) {
                    cOUIButton5.setText(view.getContext().getString(R$string.step_step_card_punch_right_now));
                }
                COUIButton cOUIButton6 = this.stepCardPunchBtn;
                if (cOUIButton6 != null) {
                    cOUIButton6.setEnabled(false);
                    return;
                }
                return;
            }
            TextView textView5 = this.stepCardTips;
            if (textView5 != null) {
                textView5.setText(view.getContext().getString(R$string.step_step_detail_step_card_reached_goals));
            }
            COUIButton cOUIButton7 = this.stepCardPunchBtn;
            if (cOUIButton7 != null) {
                cOUIButton7.setEnabled(true);
            }
            COUIButton cOUIButton8 = this.stepCardPunchBtn;
            if (cOUIButton8 != null) {
                cOUIButton8.setText(view.getContext().getString(R$string.step_step_card_punch_right_now));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull BaseItemView.CARD_MODE mode) {
        super(mode);
        Intrinsics.checkNotNullParameter(mode, "mode");
        a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.stepStat = new StepStat(companion.p(localDateNow), 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262142, null);
        LocalDate localDateNow2 = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
        this.date = localDateNow2;
    }

    public /* synthetic */ a(BaseItemView.CARD_MODE card_mode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? BaseItemView.CARD_MODE.DAY : card_mode);
    }
}
