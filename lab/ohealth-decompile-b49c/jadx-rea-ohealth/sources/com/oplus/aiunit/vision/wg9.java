package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.heytap.sports.home.frag.badminton.BadmintonHomeVM;
import com.oplus.aiunit.vision.cwk;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u0018\u0010!\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u0018R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0018\u0010#\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u0018\u0010%\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0018R\u0018\u0010'\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0018R\u0018\u0010)\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0018R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R$\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R$\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/wg9;", "Lcom/heytap/health/base/view/recyclercard/a;", "Lcom/heytap/sports/home/frag/badminton/BadmintonHomeVM;", "vm", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "<init>", "(Lcom/heytap/sports/home/frag/badminton/BadmintonHomeVM;Landroidx/lifecycle/LifecycleOwner;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "minute", "u", "(I)V", "t", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "tvTotalTime", TtmlNode.TAG_P, "tvTotalTime2", "q", "tvTotalTimeUnit", "r", "tvTotalTimeUnit2", CmcdData.STREAMING_FORMAT_SS, "tvTotalCalorie", "tvTotalCalorieUnit", "tvMonthTime", "v", "tvMonthTimeUnit", "w", "tvMonthTime2", "x", "tvMonthTimeUnit2", "Lcom/coui/appcompat/imageview/COUIRoundImageView;", "y", "Lcom/coui/appcompat/imageview/COUIRoundImageView;", "ivBg", "Lkotlin/Pair;", "z", "Lkotlin/Pair;", "totalStatPair", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "totalMonthStatPair", "B", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class wg9 extends com.heytap.health.base.view.recyclercard.a {
    public static final int C = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public Pair<Integer, Integer> totalMonthStatPair;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public TextView tvTotalTime;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public TextView tvTotalTime2;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public TextView tvTotalTimeUnit;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public TextView tvTotalTimeUnit2;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public TextView tvTotalCalorie;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public TextView tvTotalCalorieUnit;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public TextView tvMonthTime;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public TextView tvMonthTimeUnit;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public TextView tvMonthTime2;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public TextView tvMonthTimeUnit2;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public COUIRoundImageView ivBg;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public Pair<Integer, Integer> totalStatPair;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public wg9(@NotNull BadmintonHomeVM vm, @NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        vm.y().observe(lifecycleOwner, new b(new Function1() { // from class: com.oplus.aiunit.vision.ug9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return wg9.q(this.i, (Pair) obj);
            }
        }));
        vm.x().observe(lifecycleOwner, new b(new Function1() { // from class: com.oplus.aiunit.vision.vg9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return wg9.r(this.i, (Pair) obj);
            }
        }));
    }

    public static final Unit q(wg9 wg9Var, Pair pair) {
        if (pair != null) {
            wg9Var.u(((Number) pair.getFirst()).intValue() / 60000);
            TextView textView = wg9Var.tvTotalCalorie;
            if (textView != null) {
                textView.setText(c3d.h(fwk.e(((Number) pair.getSecond()).intValue()) / 1000));
            }
            TextView textView2 = wg9Var.tvTotalCalorieUnit;
            if (textView2 != null) {
                textView2.setText(cwk.INSTANCE.b(((Number) pair.getSecond()).intValue() / 1000));
            }
            if (wg9Var.tvTotalTime == null) {
                wg9Var.totalStatPair = pair;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit r(wg9 wg9Var, Pair pair) {
        if (pair != null) {
            wg9Var.t(((Number) pair.getFirst()).intValue() / 60000);
            if (wg9Var.tvMonthTime == null) {
                wg9Var.totalMonthStatPair = pair;
            }
        }
        return Unit.INSTANCE;
    }

    public static final void s(Context context, View view) {
        if (iln.b()) {
            u1.c().a("/sports/RecordStatisticsListPage").withInt("KEY_INTENT_SPORT_TYPE", 31).withInt("KEY_INTENT_DEFAULT_TAB", 3).navigation(context);
            pqc.a().a("moduleid", 2).a("position1", 3).a("position2", 1).a("sport_card_name", context.getString(com.heytap.sports.R$string.sports_index_tab_badminton)).b();
        }
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.sports.R$layout.sports_home_badminton_summary;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@NotNull final Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        super.k(context, cardView);
        View viewA = a(cardView, com.heytap.sports.R$id.tv_total_time);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.widget.TextView");
        this.tvTotalTime = (TextView) viewA;
        View viewA2 = a(cardView, com.heytap.sports.R$id.tv_total_time2);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.TextView");
        this.tvTotalTime2 = (TextView) viewA2;
        View viewA3 = a(cardView, com.heytap.sports.R$id.tv_total_time_unit);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.TextView");
        this.tvTotalTimeUnit = (TextView) viewA3;
        View viewA4 = a(cardView, com.heytap.sports.R$id.tv_total_time_unit2);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type android.widget.TextView");
        this.tvTotalTimeUnit2 = (TextView) viewA4;
        View viewA5 = a(cardView, com.heytap.sports.R$id.tv_total_calorie);
        Intrinsics.checkNotNull(viewA5, "null cannot be cast to non-null type android.widget.TextView");
        this.tvTotalCalorie = (TextView) viewA5;
        View viewA6 = a(cardView, com.heytap.sports.R$id.tv_total_calorie_unit);
        Intrinsics.checkNotNull(viewA6, "null cannot be cast to non-null type android.widget.TextView");
        this.tvTotalCalorieUnit = (TextView) viewA6;
        View viewA7 = a(cardView, com.heytap.sports.R$id.tv_month_time);
        Intrinsics.checkNotNull(viewA7, "null cannot be cast to non-null type android.widget.TextView");
        this.tvMonthTime = (TextView) viewA7;
        View viewA8 = a(cardView, com.heytap.sports.R$id.tv_month_time_unit);
        Intrinsics.checkNotNull(viewA8, "null cannot be cast to non-null type android.widget.TextView");
        this.tvMonthTimeUnit = (TextView) viewA8;
        View viewA9 = a(cardView, com.heytap.sports.R$id.tv_month_time2);
        Intrinsics.checkNotNull(viewA9, "null cannot be cast to non-null type android.widget.TextView");
        this.tvMonthTime2 = (TextView) viewA9;
        View viewA10 = a(cardView, com.heytap.sports.R$id.tv_month_time_unit2);
        Intrinsics.checkNotNull(viewA10, "null cannot be cast to non-null type android.widget.TextView");
        this.tvMonthTimeUnit2 = (TextView) viewA10;
        View viewA11 = a(cardView, com.heytap.sports.R$id.iv_bg);
        Intrinsics.checkNotNull(viewA11, "null cannot be cast to non-null type com.coui.appcompat.imageview.COUIRoundImageView");
        COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) viewA11;
        this.ivBg = cOUIRoundImageView;
        if (cOUIRoundImageView != null) {
            cOUIRoundImageView.setImageResource(com.heytap.sports.R$drawable.sports_badminton_card_bg);
        }
        Pair<Integer, Integer> pair = this.totalStatPair;
        if (pair != null) {
            u(pair.getFirst().intValue() / 60000);
            TextView textView = this.tvTotalCalorie;
            if (textView != null) {
                textView.setText(c3d.h(fwk.e(pair.getSecond().intValue()) / 1000));
            }
            this.totalStatPair = null;
        }
        TextView textView2 = this.tvTotalCalorieUnit;
        if (textView2 != null) {
            cwk.Companion companion = cwk.INSTANCE;
            Pair<Integer, Integer> pair2 = this.totalStatPair;
            textView2.setText(companion.b(pair2 != null ? pair2.getSecond().intValue() / 1000 : 0));
        }
        Pair<Integer, Integer> pair3 = this.totalMonthStatPair;
        if (pair3 != null) {
            t(pair3.getFirst().intValue() / 60000);
            this.totalMonthStatPair = null;
        }
        a(cardView, com.heytap.sports.R$id.tv_total_time_more).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tg9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                wg9.s(context, view);
            }
        });
    }

    public final void t(int minute) {
        if (minute < 60) {
            TextView textView = this.tvMonthTime;
            if (textView != null) {
                textView.setText(c3d.h(minute));
            }
            TextView textView2 = this.tvMonthTimeUnit;
            if (textView2 != null) {
                textView2.setText(com.heytap.sports.R$string.sports_badminton_duration_unit);
            }
            TextView textView3 = this.tvMonthTime2;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = this.tvMonthTimeUnit2;
            if (textView4 != null) {
                textView4.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView5 = this.tvMonthTime;
        if (textView5 != null) {
            textView5.setText(c3d.h(minute / 60));
        }
        TextView textView6 = this.tvMonthTimeUnit;
        if (textView6 != null) {
            textView6.setText(com.heytap.sports.R$string.sports_stat_time_unit_hour);
        }
        int i = minute % 60;
        if (i != 0) {
            TextView textView7 = this.tvMonthTime2;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
            TextView textView8 = this.tvMonthTimeUnit2;
            if (textView8 != null) {
                textView8.setVisibility(0);
            }
            TextView textView9 = this.tvMonthTime2;
            if (textView9 != null) {
                textView9.setText(c3d.h(i));
            }
            TextView textView10 = this.tvMonthTimeUnit2;
            if (textView10 != null) {
                textView10.setText(com.heytap.sports.R$string.sports_badminton_duration_unit);
            }
        }
    }

    public final void u(int minute) {
        if (minute < 60) {
            TextView textView = this.tvTotalTime;
            if (textView != null) {
                textView.setText(c3d.h(minute));
            }
            TextView textView2 = this.tvTotalTimeUnit;
            if (textView2 != null) {
                textView2.setText(com.heytap.sports.R$string.sports_badminton_duration_unit);
            }
            TextView textView3 = this.tvTotalTime2;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = this.tvTotalTimeUnit2;
            if (textView4 != null) {
                textView4.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView5 = this.tvTotalTime;
        if (textView5 != null) {
            textView5.setText(c3d.h(minute / 60));
        }
        TextView textView6 = this.tvTotalTimeUnit;
        if (textView6 != null) {
            textView6.setText(com.heytap.sports.R$string.sports_stat_time_unit_hour);
        }
        int i = minute % 60;
        if (i != 0) {
            TextView textView7 = this.tvTotalTime2;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
            TextView textView8 = this.tvTotalTimeUnit2;
            if (textView8 != null) {
                textView8.setVisibility(0);
            }
            TextView textView9 = this.tvTotalTime2;
            if (textView9 != null) {
                textView9.setText(c3d.h(i));
            }
            TextView textView10 = this.tvTotalTimeUnit2;
            if (textView10 != null) {
                textView10.setText(com.heytap.sports.R$string.sports_badminton_duration_unit);
            }
        }
    }
}
