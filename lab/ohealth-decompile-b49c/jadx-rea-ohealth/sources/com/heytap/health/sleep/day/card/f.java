package com.heytap.health.sleep.day.card;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.day.SleepHistoryDayFragment;
import com.heytap.health.sleep.day.view.SleepScoreProgressView;
import com.oplus.aiunit.vision.jbj;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k4j;
import com.oplus.aiunit.vision.rlo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0013\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010-R\u0018\u00104\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010-R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b,\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/heytap/health/sleep/day/card/f;", "Lcom/heytap/health/sleep/day/card/b;", "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "fragment", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyConfigBean", "<init>", "(Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "curSleepDayBean", "w", "(Lcom/heytap/health/sleep/bean/SleepDayBean;)V", "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "getFragment", "()Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "setFragment", "(Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;)V", "x", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "getFamilyConfigBean", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "setFamilyConfigBean", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "y", "Landroid/view/View;", "rootView", "Lcom/heytap/health/sleep/day/view/SleepScoreProgressView;", "z", "Lcom/heytap/health/sleep/day/view/SleepScoreProgressView;", "sleepScoreProgressView", "Landroid/widget/TextView;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/widget/TextView;", "tvSleepRanking", "B", "tvSleepAssess2", "C", "tvNoOverview", "D", "tvNoOverviewTip", "Lcom/oplus/aiunit/vision/k4j;", ExifInterface.LONGITUDE_EAST, "Lkotlin/Lazy;", "()Lcom/oplus/aiunit/vision/k4j;", "sleepHelpUtil", "Lcom/oplus/aiunit/vision/jbj;", UserInfo.SEX_FEMALE, "getSleepScoreRanking", "()Lcom/oplus/aiunit/vision/jbj;", "sleepScoreRanking", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class f extends b {

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public TextView tvSleepRanking;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public TextView tvSleepAssess2;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public TextView tvNoOverview;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public TextView tvNoOverviewTip;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Lazy sleepHelpUtil;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final Lazy sleepScoreRanking;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public SleepHistoryDayFragment fragment;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyConfigBean;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public View rootView;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public SleepScoreProgressView sleepScoreProgressView;

    public f(@NotNull SleepHistoryDayFragment fragment, @Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.familyConfigBean = familyMoreDataDetailConfigBean;
        this.sleepHelpUtil = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.b8j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.sleep.day.card.f.B();
            }
        });
        this.sleepScoreRanking = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.c8j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.sleep.day.card.f.C();
            }
        });
    }

    public static final k4j B() {
        return new k4j();
    }

    public static final jbj C() {
        return new jbj();
    }

    public final k4j A() {
        return (k4j) this.sleepHelpUtil.getValue();
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.health_sleep_overview_card;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void f(@Nullable Context context, @Nullable View itemView, @Nullable View cardView) {
        super.f(context, itemView, cardView);
        if (cardView != null) {
            rlo.d(this.fragment, cardView);
        }
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewA = a(cardView, R$id.rootView);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.view.View");
        this.rootView = viewA;
        View viewA2 = a(cardView, R$id.sleepScoreProgressView);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type com.heytap.health.sleep.day.view.SleepScoreProgressView");
        this.sleepScoreProgressView = (SleepScoreProgressView) viewA2;
        View viewA3 = a(cardView, R$id.tv_sleep_ranking);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSleepRanking = (TextView) viewA3;
        View viewA4 = a(cardView, R$id.tv_sleep_assess2);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSleepAssess2 = (TextView) viewA4;
        View viewA5 = a(cardView, R$id.tv_no_overview);
        Intrinsics.checkNotNull(viewA5, "null cannot be cast to non-null type android.widget.TextView");
        this.tvNoOverview = (TextView) viewA5;
        View viewA6 = a(cardView, R$id.tv_no_overview_tip);
        Intrinsics.checkNotNull(viewA6, "null cannot be cast to non-null type android.widget.TextView");
        this.tvNoOverviewTip = (TextView) viewA6;
    }

    @Override // com.heytap.health.sleep.day.card.b
    public void w(@NotNull SleepDayBean curSleepDayBean) {
        Intrinsics.checkNotNullParameter(curSleepDayBean, "curSleepDayBean");
        super.w(curSleepDayBean);
        if (curSleepDayBean.getTotalSleepTime() < 180) {
            SleepScoreProgressView sleepScoreProgressView = this.sleepScoreProgressView;
            if (sleepScoreProgressView != null) {
                sleepScoreProgressView.setVisibility(8);
            }
            TextView textView = this.tvSleepAssess2;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.tvSleepRanking;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = this.tvNoOverview;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.tvNoOverviewTip;
            if (textView4 != null) {
                textView4.setVisibility(0);
                return;
            }
            return;
        }
        SleepScoreProgressView sleepScoreProgressView2 = this.sleepScoreProgressView;
        if (sleepScoreProgressView2 != null) {
            sleepScoreProgressView2.setVisibility(0);
        }
        TextView textView5 = this.tvNoOverview;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        TextView textView6 = this.tvNoOverviewTip;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        SleepScoreProgressView sleepScoreProgressView3 = this.sleepScoreProgressView;
        if (sleepScoreProgressView3 != null) {
            int score = curSleepDayBean.getScore();
            String string = this.fragment.getString(R$string.health_sleep_score_unit);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            sleepScoreProgressView3.setData(100, score, string, "", "--");
        }
        k4j k4jVarA = A();
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        String strB = k4jVarA.b(contextA, curSleepDayBean);
        TextView textView7 = this.tvSleepAssess2;
        if (textView7 != null) {
            textView7.setText(strB);
        }
        TextView textView8 = this.tvSleepAssess2;
        if (textView8 != null) {
            textView8.setVisibility(0);
        }
        TextView textView9 = this.tvSleepRanking;
        if (textView9 != null) {
            textView9.setVisibility(8);
        }
    }
}
