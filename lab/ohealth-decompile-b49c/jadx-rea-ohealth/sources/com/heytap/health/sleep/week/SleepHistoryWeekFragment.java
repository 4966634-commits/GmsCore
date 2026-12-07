package com.heytap.health.sleep.week;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.base.view.recyclercard.RecyclerCardLayout;
import com.heytap.health.health_base.R$id;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.ai.CardTypeDecoration;
import com.heytap.health.sleep.disturb.bean.DisturbBarData;
import com.heytap.health.sleep.disturb.viewmodel.DisturbWeekViewModel;
import com.heytap.health.sleep.model.SleepSameViewModel;
import com.heytap.health.sleep.snore.week.viewmodel.SnoreWeekViewModel;
import com.heytap.health.sleep.week.SleepHistoryWeekFragment;
import com.heytap.health.sleep.week.card.SleepQualityCard;
import com.heytap.health.sleep.week.card.a;
import com.heytap.health.sleep.week.viewmodel.SleepWeekViewModel;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.DisturbWeekBean;
import com.oplus.aiunit.vision.abj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h3j;
import com.oplus.aiunit.vision.idj;
import com.oplus.aiunit.vision.lxi;
import com.oplus.aiunit.vision.pfj;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.qfj;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.s6j;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.yfj;
import com.oplus.aiunit.vision.zaj;
import com.oplus.aiunit.vision.zqj;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 t2\u00020\u0001:\u0001uB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0003R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010#\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010'\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010[\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00050`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020h0g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020l0g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010jR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020n0g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010jR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020q0g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010j¨\u0006v"}, d2 = {"Lcom/heytap/health/sleep/week/SleepHistoryWeekFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/ss8;", "y0", "()Ljava/util/List;", "", "h0", "()I", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "initData", "x0", "Landroid/widget/TextView;", "n", "Landroid/widget/TextView;", "D0", "()Landroid/widget/TextView;", "setTvSleepDate", "(Landroid/widget/TextView;)V", "tvSleepDate", "Landroid/widget/ImageView;", "o", "Landroid/widget/ImageView;", "ivDown", TtmlNode.TAG_P, "A0", "()Landroid/widget/ImageView;", "setIvLast", "(Landroid/widget/ImageView;)V", "ivLast", "q", "B0", "setIvNext", "ivNext", "Lcom/heytap/health/base/view/CommonScrollTopLineView;", "r", "Lcom/heytap/health/base/view/CommonScrollTopLineView;", "lineView", "Lcom/heytap/health/sleep/week/card/a;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/sleep/week/card/a;", "sleepWeekChartCard", "Lcom/heytap/health/sleep/week/card/SleepQualityCard;", "t", "Lcom/heytap/health/sleep/week/card/SleepQualityCard;", "sleepQualityCard", "Lcom/oplus/aiunit/vision/zaj;", "u", "Lcom/oplus/aiunit/vision/zaj;", "sleepScoreCard", "Lcom/oplus/aiunit/vision/pfj;", "v", "Lcom/oplus/aiunit/vision/pfj;", "sleepTimeCard", "Lcom/oplus/aiunit/vision/s6j;", "w", "Lcom/oplus/aiunit/vision/s6j;", "sleepLawCard", "Lcom/oplus/aiunit/vision/idj;", "x", "Lcom/oplus/aiunit/vision/idj;", "sleepSnoreRiskCard", "Lcom/oplus/aiunit/vision/h3j;", "y", "Lcom/oplus/aiunit/vision/h3j;", "sleepDisturbWeekCard", "Lcom/heytap/health/sleep/day/card/a;", "z", "Lcom/heytap/health/sleep/day/card/a;", "bottomCard", "Lcom/heytap/health/sleep/week/viewmodel/SleepWeekViewModel;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/sleep/week/viewmodel/SleepWeekViewModel;", "viewModel", "Lcom/heytap/health/sleep/snore/week/viewmodel/SnoreWeekViewModel;", "B", "Lcom/heytap/health/sleep/snore/week/viewmodel/SnoreWeekViewModel;", "snoreWeekViewModel", "Lcom/heytap/health/sleep/disturb/viewmodel/DisturbWeekViewModel;", "C", "Lcom/heytap/health/sleep/disturb/viewmodel/DisturbWeekViewModel;", "disturbWeekViewModel", "Lcom/heytap/health/sleep/model/SleepSameViewModel;", "D", "Lcom/heytap/health/sleep/model/SleepSameViewModel;", "sameViewModel", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", ExifInterface.LONGITUDE_EAST, "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "controller", "", UserInfo.SEX_FEMALE, "Ljava/util/List;", "mCardList", "G", "I", "firstPosition", "Landroidx/lifecycle/Observer;", "Lcom/oplus/aiunit/vision/lxi;", "H", "Landroidx/lifecycle/Observer;", "sleepDataComparedBeanObserver", "Lcom/oplus/aiunit/vision/yfj;", "sleepCardDataObserver", "Lcom/oplus/aiunit/vision/zqj;", "L", "snoreWeekBeanObserver", "Lcom/oplus/aiunit/vision/lf6;", "M", "weekBeanObserver", "Q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepHistoryWeekFragment extends BaseFragment {
    public static final int R = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public SleepWeekViewModel viewModel;

    /* renamed from: B, reason: from kotlin metadata */
    public SnoreWeekViewModel snoreWeekViewModel;

    /* renamed from: C, reason: from kotlin metadata */
    public DisturbWeekViewModel disturbWeekViewModel;

    /* renamed from: D, reason: from kotlin metadata */
    public SleepSameViewModel sameViewModel;

    /* renamed from: E, reason: from kotlin metadata */
    public RecyclerCardController controller;

    /* renamed from: G, reason: from kotlin metadata */
    public int firstPosition;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public TextView tvSleepDate;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public ImageView ivDown;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public ImageView ivLast;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public ImageView ivNext;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public CommonScrollTopLineView lineView;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public a sleepWeekChartCard;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public SleepQualityCard sleepQualityCard;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public zaj sleepScoreCard;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public pfj sleepTimeCard;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public s6j sleepLawCard;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public idj sleepSnoreRiskCard;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public h3j sleepDisturbWeekCard;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public com.heytap.health.sleep.day.card.a bottomCard;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final List<ss8> mCardList = new ArrayList();

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final Observer<lxi> sleepDataComparedBeanObserver = new Observer() { // from class: com.oplus.aiunit.vision.j5j
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            SleepHistoryWeekFragment.P0(this.i, (lxi) obj);
        }
    };

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final Observer<yfj> sleepCardDataObserver = new Observer() { // from class: com.oplus.aiunit.vision.k5j
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            SleepHistoryWeekFragment.M0(this.i, (yfj) obj);
        }
    };

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final Observer<zqj> snoreWeekBeanObserver = new Observer() { // from class: com.oplus.aiunit.vision.l5j
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            SleepHistoryWeekFragment.Q0(this.i, (zqj) obj);
        }
    };

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final Observer<DisturbWeekBean> weekBeanObserver = new Observer() { // from class: com.oplus.aiunit.vision.m5j
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            SleepHistoryWeekFragment.R0(this.i, (DisturbWeekBean) obj);
        }
    };

    public static final Unit F0(SleepHistoryWeekFragment sleepHistoryWeekFragment, int i, int i2) {
        a aVar;
        f2b.o("SleepHistoryWeekFragment", "current visible view position: " + i + Consistents.SPLIT_DOS + i2);
        sleepHistoryWeekFragment.firstPosition = i;
        if (i < 0) {
            return Unit.INSTANCE;
        }
        if (i == 0 && (aVar = sleepHistoryWeekFragment.sleepWeekChartCard) != null) {
            aVar.t0();
        }
        return Unit.INSTANCE;
    }

    public static final void G0(SleepHistoryWeekFragment sleepHistoryWeekFragment, View view) {
        a aVar = sleepHistoryWeekFragment.sleepWeekChartCard;
        if (aVar != null) {
            aVar.n0(false, sleepHistoryWeekFragment.firstPosition);
        }
        pqc.a aVarA = pqc.a().a("moduleid", 3).a("position1", 1);
        TextView textView = sleepHistoryWeekFragment.tvSleepDate;
        aVarA.a("element", String.valueOf(textView != null ? textView.getText() : null)).b();
    }

    public static final void H0(SleepHistoryWeekFragment sleepHistoryWeekFragment, View view) {
        a aVar = sleepHistoryWeekFragment.sleepWeekChartCard;
        if (aVar != null) {
            aVar.n0(true, sleepHistoryWeekFragment.firstPosition);
        }
        pqc.a aVarA = pqc.a().a("moduleid", 3).a("position1", 2);
        TextView textView = sleepHistoryWeekFragment.tvSleepDate;
        aVarA.a("element", String.valueOf(textView != null ? textView.getText() : null)).b();
    }

    public static final void I0(SleepHistoryWeekFragment sleepHistoryWeekFragment, View view) {
        a aVar = sleepHistoryWeekFragment.sleepWeekChartCard;
        if (aVar != null) {
            aVar.m0();
        }
    }

    public static final void L0(SleepHistoryWeekFragment sleepHistoryWeekFragment, View view) {
        a aVar = sleepHistoryWeekFragment.sleepWeekChartCard;
        if (aVar != null) {
            aVar.m0();
        }
    }

    public static final void M0(SleepHistoryWeekFragment sleepHistoryWeekFragment, yfj sleepWeekCardBean) {
        Intrinsics.checkNotNullParameter(sleepWeekCardBean, "sleepWeekCardBean");
        s6j s6jVar = sleepHistoryWeekFragment.sleepLawCard;
        if (s6jVar != null) {
            s6jVar.u(sleepWeekCardBean.getSleepLawBean());
        }
    }

    public static final void P0(SleepHistoryWeekFragment sleepHistoryWeekFragment, lxi sleepDataComparedBean) {
        Intrinsics.checkNotNullParameter(sleepDataComparedBean, "sleepDataComparedBean");
        SleepQualityCard sleepQualityCard = sleepHistoryWeekFragment.sleepQualityCard;
        if (sleepQualityCard != null) {
            qfj sleepTimeComparedBean = sleepDataComparedBean.getSleepTimeComparedBean();
            sleepQualityCard.u(sleepTimeComparedBean != null ? sleepTimeComparedBean.getAfterSleepTimeData() : null);
        }
        zaj zajVar = sleepHistoryWeekFragment.sleepScoreCard;
        if (zajVar != null) {
            abj sleepScoreComparedBean = sleepDataComparedBean.getSleepScoreComparedBean();
            Intrinsics.checkNotNull(sleepScoreComparedBean);
            zajVar.q(sleepScoreComparedBean);
        }
        pfj pfjVar = sleepHistoryWeekFragment.sleepTimeCard;
        if (pfjVar != null) {
            qfj sleepTimeComparedBean2 = sleepDataComparedBean.getSleepTimeComparedBean();
            Intrinsics.checkNotNull(sleepTimeComparedBean2);
            pfjVar.r(sleepTimeComparedBean2);
        }
    }

    public static final void Q0(SleepHistoryWeekFragment sleepHistoryWeekFragment, zqj snoreWeekBean) {
        Intrinsics.checkNotNullParameter(snoreWeekBean, "snoreWeekBean");
        SnoreWeekViewModel snoreWeekViewModel = sleepHistoryWeekFragment.snoreWeekViewModel;
        if (snoreWeekViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snoreWeekViewModel");
            snoreWeekViewModel = null;
        }
        int iR = snoreWeekViewModel.r(0, snoreWeekBean.a().size() - 1, snoreWeekBean.a());
        idj idjVar = sleepHistoryWeekFragment.sleepSnoreRiskCard;
        if (idjVar != null) {
            a aVar = sleepHistoryWeekFragment.sleepWeekChartCard;
            Intrinsics.checkNotNull(aVar);
            long jY = aVar.getBorderStartTime();
            a aVar2 = sleepHistoryWeekFragment.sleepWeekChartCard;
            Intrinsics.checkNotNull(aVar2);
            long jX = aVar2.getBorderEndTime();
            a aVar3 = sleepHistoryWeekFragment.sleepWeekChartCard;
            Intrinsics.checkNotNull(aVar3);
            long jF = aVar3.getCurDayStartTime();
            a aVar4 = sleepHistoryWeekFragment.sleepWeekChartCard;
            Intrinsics.checkNotNull(aVar4);
            idjVar.A(snoreWeekBean, iR, jY, jX, jF, aVar4.getCurDayEndTime(), true);
        }
    }

    public static final void R0(SleepHistoryWeekFragment sleepHistoryWeekFragment, DisturbWeekBean it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<DisturbBarData> listA = it.a();
        wv8 wv8Var = wv8.a;
        a aVar = sleepHistoryWeekFragment.sleepWeekChartCard;
        Intrinsics.checkNotNull(aVar);
        long jB = wv8Var.b(aVar.getCurDayEndTime());
        h3j h3jVar = sleepHistoryWeekFragment.sleepDisturbWeekCard;
        if (h3jVar != null) {
            a aVar2 = sleepHistoryWeekFragment.sleepWeekChartCard;
            Intrinsics.checkNotNull(aVar2);
            long jY = aVar2.getBorderStartTime();
            a aVar3 = sleepHistoryWeekFragment.sleepWeekChartCard;
            Intrinsics.checkNotNull(aVar3);
            h3jVar.x(listA, jB, jY, aVar3.getBorderEndTime(), true);
        }
    }

    private final List<ss8> y0() {
        this.sleepWeekChartCard = new a(this, 0);
        this.sleepQualityCard = new SleepQualityCard(this, HealthFrgType.WEEK);
        this.sleepScoreCard = new zaj(this);
        this.sleepTimeCard = new pfj(this);
        this.sleepLawCard = new s6j(this);
        this.sleepSnoreRiskCard = new idj(this);
        this.sleepDisturbWeekCard = new h3j(this);
        this.bottomCard = new com.heytap.health.sleep.day.card.a();
        ArrayList arrayList = new ArrayList();
        a aVar = this.sleepWeekChartCard;
        Intrinsics.checkNotNull(aVar);
        arrayList.add(aVar);
        SleepQualityCard sleepQualityCard = this.sleepQualityCard;
        Intrinsics.checkNotNull(sleepQualityCard);
        sleepQualityCard.x(8);
        SleepQualityCard sleepQualityCard2 = this.sleepQualityCard;
        Intrinsics.checkNotNull(sleepQualityCard2);
        arrayList.add(sleepQualityCard2);
        zaj zajVar = this.sleepScoreCard;
        Intrinsics.checkNotNull(zajVar);
        arrayList.add(zajVar);
        pfj pfjVar = this.sleepTimeCard;
        Intrinsics.checkNotNull(pfjVar);
        arrayList.add(pfjVar);
        s6j s6jVar = this.sleepLawCard;
        Intrinsics.checkNotNull(s6jVar);
        arrayList.add(s6jVar);
        idj idjVar = this.sleepSnoreRiskCard;
        Intrinsics.checkNotNull(idjVar);
        arrayList.add(idjVar);
        h3j h3jVar = this.sleepDisturbWeekCard;
        Intrinsics.checkNotNull(h3jVar);
        arrayList.add(h3jVar);
        com.heytap.health.sleep.day.card.a aVar2 = this.bottomCard;
        Intrinsics.checkNotNull(aVar2);
        arrayList.add(aVar2);
        this.mCardList.clear();
        this.mCardList.addAll(arrayList);
        return this.mCardList;
    }

    @Nullable
    /* renamed from: A0, reason: from getter */
    public final ImageView getIvLast() {
        return this.ivLast;
    }

    @Nullable
    /* renamed from: B0, reason: from getter */
    public final ImageView getIvNext() {
        return this.ivNext;
    }

    @Nullable
    /* renamed from: D0, reason: from getter */
    public final TextView getTvSleepDate() {
        return this.tvSleepDate;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_sleep_week_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.viewModel = (SleepWeekViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SleepWeekViewModel.class);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.snoreWeekViewModel = (SnoreWeekViewModel) new ViewModelProvider(fragmentActivityRequireActivity2).get(SnoreWeekViewModel.class);
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
        this.disturbWeekViewModel = (DisturbWeekViewModel) new ViewModelProvider(fragmentActivityRequireActivity3).get(DisturbWeekViewModel.class);
        FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
        this.sameViewModel = (SleepSameViewModel) new ViewModelProvider(fragmentActivityRequireActivity4).get(SleepSameViewModel.class);
        SleepWeekViewModel sleepWeekViewModel = this.viewModel;
        DisturbWeekViewModel disturbWeekViewModel = null;
        if (sleepWeekViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sleepWeekViewModel = null;
        }
        sleepWeekViewModel.x().observe(requireActivity(), this.sleepDataComparedBeanObserver);
        SleepWeekViewModel sleepWeekViewModel2 = this.viewModel;
        if (sleepWeekViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sleepWeekViewModel2 = null;
        }
        sleepWeekViewModel2.z().observe(requireActivity(), this.sleepCardDataObserver);
        SnoreWeekViewModel snoreWeekViewModel = this.snoreWeekViewModel;
        if (snoreWeekViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snoreWeekViewModel");
            snoreWeekViewModel = null;
        }
        snoreWeekViewModel.s().observe(requireActivity(), this.snoreWeekBeanObserver);
        DisturbWeekViewModel disturbWeekViewModel2 = this.disturbWeekViewModel;
        if (disturbWeekViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disturbWeekViewModel");
        } else {
            disturbWeekViewModel = disturbWeekViewModel2;
        }
        disturbWeekViewModel.U().observe(requireActivity(), this.weekBeanObserver);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        RecyclerCardController recyclerCardController = null;
        this.tvSleepDate = view != null ? (TextView) view.findViewById(R$id.tv_date) : null;
        this.ivDown = view != null ? (ImageView) view.findViewById(R$id.iv_down) : null;
        this.ivLast = view != null ? (ImageView) view.findViewById(R$id.iv_last) : null;
        this.ivNext = view != null ? (ImageView) view.findViewById(R$id.iv_next) : null;
        this.lineView = view != null ? (CommonScrollTopLineView) view.findViewById(com.heytap.health.sleep.R$id.top_line_consumption_history) : null;
        rlo.d(this, view != null ? view.findViewById(com.heytap.health.sleep.R$id.cl_change_date) : null);
        rlo.d(this, this.lineView);
        final RecyclerCardLayout recyclerCardLayout = view != null ? (RecyclerCardLayout) view.findViewById(com.heytap.health.sleep.R$id.rv_sleep_fragment) : null;
        this.controller = new RecyclerCardController(requireContext(), recyclerCardLayout);
        if (recyclerCardLayout != null) {
            recyclerCardLayout.addItemDecoration(new CardTypeDecoration(new Function2() { // from class: com.oplus.aiunit.vision.n5j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepHistoryWeekFragment.F0(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            }));
        }
        if (recyclerCardLayout != null) {
            recyclerCardLayout.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.sleep.week.SleepHistoryWeekFragment.initView.2
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, dx, dy);
                    if (SleepHistoryWeekFragment.this.firstPosition > 0) {
                        CommonScrollTopLineView commonScrollTopLineView = SleepHistoryWeekFragment.this.lineView;
                        if (commonScrollTopLineView != null) {
                            commonScrollTopLineView.setAlpha(1.0f);
                            return;
                        }
                        return;
                    }
                    if (recyclerCardLayout.getChildCount() <= 0) {
                        CommonScrollTopLineView commonScrollTopLineView2 = SleepHistoryWeekFragment.this.lineView;
                        if (commonScrollTopLineView2 != null) {
                            commonScrollTopLineView2.setAlpha(0.0f);
                            return;
                        }
                        return;
                    }
                    float fAbs = Math.abs(recyclerCardLayout.getChildAt(0).getTop()) / 3.0f;
                    float f = fAbs <= 1.0f ? fAbs : 1.0f;
                    CommonScrollTopLineView commonScrollTopLineView3 = SleepHistoryWeekFragment.this.lineView;
                    if (commonScrollTopLineView3 != null) {
                        commonScrollTopLineView3.setAlpha(f);
                    }
                }
            });
        }
        RecyclerCardController recyclerCardController2 = this.controller;
        if (recyclerCardController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
        } else {
            recyclerCardController = recyclerCardController2;
        }
        recyclerCardController.j(y0());
        if (recyclerCardLayout != null) {
            recyclerCardLayout.scrollToPosition(0);
        }
        ImageView imageView = this.ivLast;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.o5j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SleepHistoryWeekFragment.G0(this.i, view2);
                }
            });
        }
        ImageView imageView2 = this.ivNext;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.p5j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SleepHistoryWeekFragment.H0(this.i, view2);
                }
            });
        }
        TextView textView = this.tvSleepDate;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.q5j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SleepHistoryWeekFragment.I0(this.i, view2);
                }
            });
        }
        ImageView imageView3 = this.ivDown;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.r5j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SleepHistoryWeekFragment.L0(this.i, view2);
                }
            });
        }
    }

    public final void x0() {
        a aVar = this.sleepWeekChartCard;
        if (aVar != null) {
            aVar.s0();
        }
    }
}
