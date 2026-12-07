package com.heytap.health.heartrate.ui;

import android.graphics.DashPathEffect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.heytap.health.base.R$color;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.listener.HeartRateChartTouchListener;
import com.heytap.health.core.widget.charts.listener.OnCandleHighestAllMiddleIndexListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedChartYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.heartrate.R$id;
import com.heytap.health.heartrate.R$layout;
import com.heytap.health.heartrate.R$string;
import com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment;
import com.heytap.health.heartrate.ui.card.AtrialFibrilWarnCard;
import com.heytap.health.heartrate.ui.card.HeartWarnCard;
import com.heytap.health.heartrate.ui.card.RestingChartCard;
import com.heytap.health.heartrate.ui.card.SleepChartCard;
import com.heytap.health.heartrate.view.HeartRateDayChart;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.q49;
import com.oplus.aiunit.vision.rlo;
import com.platform.account.webview.constant.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u0000 \u008c\u00012\u00020\u0001:\u0002\u008d\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\r\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H&¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H&¢\u0006\u0004\b%\u0010$J\u001f\u0010(\u001a\u00020\r2\u0006\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020 H&¢\u0006\u0004\b(\u0010)J'\u0010,\u001a\u00020\r2\u0006\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020 2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-R\"\u00105\u001a\u00020.8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00109\u001a\u00020.8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b6\u00100\u001a\u0004\b7\u00102\"\u0004\b8\u00104R\"\u0010=\u001a\u00020.8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b:\u00100\u001a\u0004\b;\u00102\"\u0004\b<\u00104R\"\u0010A\u001a\u00020.8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b>\u00100\u001a\u0004\b?\u00102\"\u0004\b@\u00104R\"\u0010I\u001a\u00020B8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010Q\u001a\u00020J8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010Y\u001a\u00020R8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010a\u001a\u00020Z8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010i\u001a\u00020b8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010o\u001a\u00020*8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bj\u0010K\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u001b\u0010t\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010q\u001a\u0004\br\u0010sR\"\u0010x\u001a\u00020*8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bu\u0010K\u001a\u0004\bv\u0010l\"\u0004\bw\u0010nR\u001b\u0010|\u001a\u00020\r8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\by\u0010q\u001a\u0004\bz\u0010{R\u001b\u0010\u007f\u001a\u00020\r8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b}\u0010q\u001a\u0004\b~\u0010{R.\u0010\u0087\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0082\u00010\u0081\u00010\u0080\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R&\u0010\u008b\u0001\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010K\u001a\u0005\b\u0089\u0001\u0010l\"\u0005\b\u008a\u0001\u0010n¨\u0006\u008e\u0001"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateNonDayBaseFragment;", "Lcom/heytap/health/heartrate/ui/HeartRateHistoryBaseFragment;", "<init>", "()V", "", "w3", "Lcom/github/mikephil/charting/data/Entry;", "e", "i4", "(Lcom/github/mikephil/charting/data/Entry;)V", "", "min", "max", "", "u3", "(II)Ljava/lang/String;", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", Constants.JS_ACTION_ON_RESUME, "u1", "t1", "v1", "s1", "P3", "", "xValue", "M3", "(D)V", "", "curStartTime", "curEndTime", "T2", "(JJ)J", "S2", "startTime", "endTime", "v3", "(JJ)Ljava/lang/String;", "", "isCurrent", "U2", "(JJZ)Ljava/lang/String;", "Landroid/widget/TextView;", "Q", "Landroid/widget/TextView;", "l3", "()Landroid/widget/TextView;", "a4", "(Landroid/widget/TextView;)V", "mRangeTitleTv", "R", "g3", "Y3", "mEmptyDataTv", ExifInterface.LONGITUDE_WEST, "j3", "Z3", "mRangeDataTv", "X", "s3", "d4", "mUnitTv", "Lcom/heytap/health/heartrate/view/HeartRateDayChart;", "Y", "Lcom/heytap/health/heartrate/view/HeartRateDayChart;", "c3", "()Lcom/heytap/health/heartrate/view/HeartRateDayChart;", "V3", "(Lcom/heytap/health/heartrate/view/HeartRateDayChart;)V", "mChart", "Lcom/heytap/health/heartrate/ui/card/RestingChartCard;", "Z", "Lcom/heytap/health/heartrate/ui/card/RestingChartCard;", "m3", "()Lcom/heytap/health/heartrate/ui/card/RestingChartCard;", "b4", "(Lcom/heytap/health/heartrate/ui/card/RestingChartCard;)V", "mRestingChartCard", "Lcom/heytap/health/heartrate/ui/card/SleepChartCard;", "d0", "Lcom/heytap/health/heartrate/ui/card/SleepChartCard;", "q3", "()Lcom/heytap/health/heartrate/ui/card/SleepChartCard;", "c4", "(Lcom/heytap/health/heartrate/ui/card/SleepChartCard;)V", "mSleepChartCard", "Lcom/heytap/health/heartrate/ui/card/HeartWarnCard;", "e0", "Lcom/heytap/health/heartrate/ui/card/HeartWarnCard;", "t3", "()Lcom/heytap/health/heartrate/ui/card/HeartWarnCard;", "g4", "(Lcom/heytap/health/heartrate/ui/card/HeartWarnCard;)V", "mWarnCard", "Lcom/heytap/health/heartrate/ui/card/AtrialFibrilWarnCard;", "f0", "Lcom/heytap/health/heartrate/ui/card/AtrialFibrilWarnCard;", "b3", "()Lcom/heytap/health/heartrate/ui/card/AtrialFibrilWarnCard;", "Q3", "(Lcom/heytap/health/heartrate/ui/card/AtrialFibrilWarnCard;)V", "mAtrialFibrilWarnCard", "g0", "n3", "()Z", "setMSelected", "(Z)V", "mSelected", "Lcom/heytap/health/core/widget/charts/listener/HeartRateChartTouchListener;", "Lkotlin/Lazy;", "d3", "()Lcom/heytap/health/core/widget/charts/listener/HeartRateChartTouchListener;", "mChartTouchListener", "i0", "C3", "h4", "isNotData", "j0", "Y2", "()Ljava/lang/String;", "contentFormat", "k0", "a3", "contentFormat2", "Landroidx/lifecycle/Observer;", "", "Lcom/oplus/aiunit/vision/q49;", "l0", "Landroidx/lifecycle/Observer;", "h3", "()Landroidx/lifecycle/Observer;", "mObserverStat", "m0", "getFirstOnResume", "setFirstOnResume", "firstOnResume", "n0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class HeartRateNonDayBaseFragment extends HeartRateHistoryBaseFragment {

    /* renamed from: Q, reason: from kotlin metadata */
    public TextView mRangeTitleTv;

    /* renamed from: R, reason: from kotlin metadata */
    public TextView mEmptyDataTv;

    /* renamed from: W, reason: from kotlin metadata */
    public TextView mRangeDataTv;

    /* renamed from: X, reason: from kotlin metadata */
    public TextView mUnitTv;

    /* renamed from: Y, reason: from kotlin metadata */
    public HeartRateDayChart mChart;

    /* renamed from: Z, reason: from kotlin metadata */
    public RestingChartCard mRestingChartCard;

    /* renamed from: d0, reason: from kotlin metadata */
    public SleepChartCard mSleepChartCard;

    /* renamed from: e0, reason: from kotlin metadata */
    public HeartWarnCard mWarnCard;

    /* renamed from: f0, reason: from kotlin metadata */
    public AtrialFibrilWarnCard mAtrialFibrilWarnCard;

    /* renamed from: g0, reason: from kotlin metadata */
    public boolean mSelected;

    /* renamed from: i0, reason: from kotlin metadata */
    public boolean isNotData;

    /* renamed from: h0, reason: from kotlin metadata */
    @NotNull
    public final Lazy mChartTouchListener = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.w79
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HeartRateNonDayBaseFragment.E3(this.i);
        }
    });

    /* renamed from: j0, reason: from kotlin metadata */
    @NotNull
    public final Lazy contentFormat = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.x79
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HeartRateNonDayBaseFragment.P2(this.i);
        }
    });

    /* renamed from: k0, reason: from kotlin metadata */
    @NotNull
    public final Lazy contentFormat2 = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.y79
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HeartRateNonDayBaseFragment.O2(this.i);
        }
    });

    /* renamed from: l0, reason: from kotlin metadata */
    @NotNull
    public final Observer<List<q49>> mObserverStat = new Observer() { // from class: com.oplus.aiunit.vision.z79
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            HeartRateNonDayBaseFragment.F3(this.i, (List) obj);
        }
    };

    /* renamed from: m0, reason: from kotlin metadata */
    public boolean firstOnResume = true;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/heartrate/ui/HeartRateNonDayBaseFragment$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements OnChartValueSelectedListener {
        public b() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            HeartRateNonDayBaseFragment.this.i4(null);
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            HeartRateNonDayBaseFragment.this.i4(e);
        }
    }

    public static final void A3(HeartRateNonDayBaseFragment heartRateNonDayBaseFragment) {
        if (heartRateNonDayBaseFragment.c3().getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
            float[] fArr = {heartRateNonDayBaseFragment.c3().getViewPortHandler().contentLeft(), heartRateNonDayBaseFragment.c3().getViewPortHandler().contentRight()};
            XAxisRenderer rendererXAxis = heartRateNonDayBaseFragment.c3().getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis).setGridLinePos(fArr);
        }
    }

    public static final void B3(HeartRateNonDayBaseFragment heartRateNonDayBaseFragment, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
        if (heartRateNonDayBaseFragment.getMFirstHighestYValueCount() < 2) {
            if (f >= f4) {
                heartRateNonDayBaseFragment.c3().c((int) f4, (int) f);
            } else {
                heartRateNonDayBaseFragment.c3().setYAxisRightValues(new float[]{40.0f, 80.0f, 120.0f});
            }
            heartRateNonDayBaseFragment.Z1(heartRateNonDayBaseFragment.getMFirstHighestYValueCount() + 1);
        }
    }

    public static final HeartRateChartTouchListener E3(HeartRateNonDayBaseFragment heartRateNonDayBaseFragment) {
        return new HeartRateChartTouchListener(heartRateNonDayBaseFragment, heartRateNonDayBaseFragment.c3(), heartRateNonDayBaseFragment.c3().getViewPortHandler().getMatrixTouch(), 3.0f, heartRateNonDayBaseFragment.y0());
    }

    public static final void F3(HeartRateNonDayBaseFragment heartRateNonDayBaseFragment, List heartRateDataStats) {
        Intrinsics.checkNotNullParameter(heartRateDataStats, "heartRateDataStats");
        long jT2 = heartRateNonDayBaseFragment.T2(heartRateNonDayBaseFragment.getMLastStartTime(), heartRateNonDayBaseFragment.getMLastStartTime());
        long jS2 = heartRateNonDayBaseFragment.S2(heartRateNonDayBaseFragment.getMLastStartTime(), heartRateNonDayBaseFragment.getMLastEndTime());
        String strU2 = heartRateNonDayBaseFragment.U2(jT2, jS2, false);
        String strU22 = heartRateNonDayBaseFragment.U2(heartRateNonDayBaseFragment.getMLastStartTime(), heartRateNonDayBaseFragment.getMLastEndTime(), true);
        if (heartRateDataStats.isEmpty()) {
            heartRateNonDayBaseFragment.j3().setVisibility(8);
            heartRateNonDayBaseFragment.s3().setVisibility(8);
            heartRateNonDayBaseFragment.g3().setVisibility(0);
            heartRateNonDayBaseFragment.t3().b(null, false);
            heartRateNonDayBaseFragment.m3().r(jT2, jS2, heartRateNonDayBaseFragment.getMLastStartTime(), heartRateNonDayBaseFragment.getMLastEndTime(), strU2, strU22, null);
            heartRateNonDayBaseFragment.q3().r(jT2, jS2, heartRateNonDayBaseFragment.getMLastStartTime(), heartRateNonDayBaseFragment.getMLastEndTime(), strU2, strU22, null);
            return;
        }
        q49 q49Var = (q49) heartRateDataStats.get(0);
        heartRateNonDayBaseFragment.j3().setVisibility(0);
        heartRateNonDayBaseFragment.j3().setText(heartRateNonDayBaseFragment.u3(q49Var.i(), q49Var.h()));
        heartRateNonDayBaseFragment.s3().setVisibility(0);
        heartRateNonDayBaseFragment.g3().setVisibility(8);
        heartRateNonDayBaseFragment.t3().b(q49Var, true);
        heartRateNonDayBaseFragment.m3().r(jT2, jS2, heartRateNonDayBaseFragment.getMLastStartTime(), heartRateNonDayBaseFragment.getMLastEndTime(), strU2, strU22, q49Var);
        heartRateNonDayBaseFragment.q3().r(jT2, jS2, heartRateNonDayBaseFragment.getMLastStartTime(), heartRateNonDayBaseFragment.getMLastEndTime(), strU2, strU22, q49Var);
    }

    public static final String O2(HeartRateNonDayBaseFragment heartRateNonDayBaseFragment) {
        return heartRateNonDayBaseFragment.getString(R$string.health_heart_rate_charts_line_marker_content_format);
    }

    public static final void O3(HeartRateNonDayBaseFragment heartRateNonDayBaseFragment) {
        heartRateNonDayBaseFragment.c3().setVisibility(0);
        View mLoadingView = heartRateNonDayBaseFragment.getMLoadingView();
        if (mLoadingView != null) {
            mLoadingView.setVisibility(8);
        }
    }

    public static final String P2(HeartRateNonDayBaseFragment heartRateNonDayBaseFragment) {
        return heartRateNonDayBaseFragment.getString(R$string.health_heart_rate_charts_marker_content_format);
    }

    private final void w3() {
        c3().initLifecycle(this);
        c3().setOnTouchListener((ChartTouchListener) d3());
        c3().customOffsetsEnabled(true);
        c3().setOffsets(0.0f, 84.0f, 34.0f, 40.0f);
        c3().enableSkipBarWidthOffset();
        HeartRateDayChart heartRateDayChartC3 = c3();
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
        heartRateDayChartC3.setGridLineStartPos(linePosition, 0.0f);
        c3().setGridLineEndPos(linePosition, 26.0f);
        c3().getAxisRight().setXOffset(12.0f);
        c3().getXAxis().setYOffset(8.0f);
        c3().getXAxis().setDrawAxisLine(true);
        c3().getXAxis().setAxisLineWidth(0.6f);
        XAxis xAxis = c3().getXAxis();
        float[] fArr = new float[2];
        for (int i = 0; i < 2; i++) {
            fArr[i] = oth.a(getContext(), 3.0f);
        }
        xAxis.setAxisLineDashedLine(new DashPathEffect(fArr, 0.0f));
        c3().setYAxisRightValues(new float[]{40.0f, 80.0f, 120.0f});
        c3().setCandleRadius(2.0f);
        c3().getAxisRight().setLabelCount(3, true);
        YAxis axisRight = c3().getAxisRight();
        float[] fArr2 = new float[2];
        for (int i2 = 0; i2 < 2; i2++) {
            fArr2[i2] = oth.a(getContext(), 3.0f);
        }
        axisRight.setAxisLineDashedLine(new DashPathEffect(fArr2, 0.0f));
        c3().getAxisRight().setGridLineWidth(0.6f);
        YAxis axisRight2 = c3().getAxisRight();
        float[] fArr3 = new float[2];
        for (int i3 = 0; i3 < 2; i3++) {
            fArr3[i3] = oth.a(getContext(), 3.0f);
        }
        axisRight2.setGridDashedLine(new DashPathEffect(fArr3, 0.0f));
        if (c3().getRendererRightYAxis() instanceof BaseYAxisRenderer) {
            YAxisRenderer rendererRightYAxis = c3().getRendererRightYAxis();
            Intrinsics.checkNotNull(rendererRightYAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer");
            ((BaseYAxisRenderer) rendererRightYAxis).setUseDefaultLabelPosition(true);
        }
        if (c3().getRendererRightYAxis() instanceof LineCombinedChartYAxisRenderer) {
            YAxisRenderer rendererRightYAxis2 = c3().getRendererRightYAxis();
            Intrinsics.checkNotNull(rendererRightYAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedChartYAxisRenderer");
            ((LineCombinedChartYAxisRenderer) rendererRightYAxis2).setDrawZeroGridLine(true);
            c3().setShowYAxisStartLine(true);
        }
        c3().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.oplus.aiunit.vision.a89
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                HeartRateNonDayBaseFragment.A3(this.i);
            }
        });
        c3().setOnCandleHighestIndexListener(new OnCandleHighestAllMiddleIndexListener() { // from class: com.oplus.aiunit.vision.b89
            @Override // com.heytap.health.core.widget.charts.listener.OnCandleHighestAllMiddleIndexListener
            public final void onHighestVisibleChange(int i4, int i5, int i6, int i7, float f, float f2, float f3, float f4) {
                HeartRateNonDayBaseFragment.B3(this.a, i4, i5, i6, i7, f, f2, f3, f4);
            }
        });
        c3().setOnChartValueSelectedListener(new b());
        c3().setHighlightPerTapEnabled(true);
        c3().setHighlightPerDragEnabled(false);
    }

    /* renamed from: C3, reason: from getter */
    public final boolean getIsNotData() {
        return this.isNotData;
    }

    public final void M3(double xValue) {
        c3().moveToDataX(xValue);
        c3().postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.c89
            @Override // java.lang.Runnable
            public final void run() {
                HeartRateNonDayBaseFragment.O3(this.i);
            }
        }, 100L);
    }

    public final void P3() {
        ChartAnimator animator = c3().getAnimator();
        if (animator instanceof CustomChartAnimator) {
            ((CustomChartAnimator) animator).resetChartYAxisToZeroState();
        } else {
            animator.setPhaseY(0.0f);
        }
    }

    public final void Q3(@NotNull AtrialFibrilWarnCard atrialFibrilWarnCard) {
        Intrinsics.checkNotNullParameter(atrialFibrilWarnCard, "<set-?>");
        this.mAtrialFibrilWarnCard = atrialFibrilWarnCard;
    }

    public abstract long S2(long curStartTime, long curEndTime);

    public abstract long T2(long curStartTime, long curEndTime);

    @NotNull
    public String U2(long startTime, long endTime, boolean isCurrent) {
        return v3(startTime, endTime);
    }

    public final void V3(@NotNull HeartRateDayChart heartRateDayChart) {
        Intrinsics.checkNotNullParameter(heartRateDayChart, "<set-?>");
        this.mChart = heartRateDayChart;
    }

    @NotNull
    public final String Y2() {
        return (String) this.contentFormat.getValue();
    }

    public final void Y3(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mEmptyDataTv = textView;
    }

    public final void Z3(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mRangeDataTv = textView;
    }

    @NotNull
    public final String a3() {
        return (String) this.contentFormat2.getValue();
    }

    public final void a4(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mRangeTitleTv = textView;
    }

    @NotNull
    public final AtrialFibrilWarnCard b3() {
        AtrialFibrilWarnCard atrialFibrilWarnCard = this.mAtrialFibrilWarnCard;
        if (atrialFibrilWarnCard != null) {
            return atrialFibrilWarnCard;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAtrialFibrilWarnCard");
        return null;
    }

    public final void b4(@NotNull RestingChartCard restingChartCard) {
        Intrinsics.checkNotNullParameter(restingChartCard, "<set-?>");
        this.mRestingChartCard = restingChartCard;
    }

    @NotNull
    public final HeartRateDayChart c3() {
        HeartRateDayChart heartRateDayChart = this.mChart;
        if (heartRateDayChart != null) {
            return heartRateDayChart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mChart");
        return null;
    }

    public final void c4(@NotNull SleepChartCard sleepChartCard) {
        Intrinsics.checkNotNullParameter(sleepChartCard, "<set-?>");
        this.mSleepChartCard = sleepChartCard;
    }

    public final HeartRateChartTouchListener d3() {
        return (HeartRateChartTouchListener) this.mChartTouchListener.getValue();
    }

    public final void d4(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mUnitTv = textView;
    }

    @NotNull
    public final TextView g3() {
        TextView textView = this.mEmptyDataTv;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mEmptyDataTv");
        return null;
    }

    public final void g4(@NotNull HeartWarnCard heartWarnCard) {
        Intrinsics.checkNotNullParameter(heartWarnCard, "<set-?>");
        this.mWarnCard = heartWarnCard;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_heart_rate_fragment_history_base;
    }

    @NotNull
    public final Observer<List<q49>> h3() {
        return this.mObserverStat;
    }

    public final void h4(boolean z) {
        this.isNotData = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i4(Entry e) {
        float f;
        if (e == null) {
            f = 1.0f;
        } else {
            float fCeil = (float) Math.ceil(c3().getLowestVisibleX());
            float fFloor = (float) Math.floor(c3().getHighestVisibleX());
            f2b.c("HeartRateNonDayBaseFragment", "onValueSelected entry:" + e + " ,low:" + fCeil + ", high:" + fFloor + ", xStart:" + c3().getXStart());
            f = 0.0f;
            if (e.getY() <= 0.0f || e.getX() > fFloor || e.getX() < fCeil) {
            }
        }
        float alpha = l3().getAlpha();
        f2b.c("HeartRateNonDayBaseFragment", "viewAlpha:" + f + " ,curAlpha:" + alpha);
        if (alpha == f) {
            return;
        }
        l3().setAlpha(f);
        j3().setAlpha(f);
        s3().setAlpha(f);
        g3().setAlpha(f);
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        View viewFindViewById = view.findViewById(R$id.tv_heart_rate_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        a4((TextView) viewFindViewById);
        View viewFindViewById2 = view.findViewById(R$id.tv_no_data);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        Y3((TextView) viewFindViewById2);
        View viewFindViewById3 = view.findViewById(R$id.tv_heart_rate_range);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        Z3((TextView) viewFindViewById3);
        View viewFindViewById4 = view.findViewById(R$id.tv_heart_rate_unit);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        d4((TextView) viewFindViewById4);
        View viewFindViewById5 = view.findViewById(R$id.view_heart_rate_history_chart_common);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        V3((HeartRateDayChart) viewFindViewById5);
        View viewFindViewById6 = view.findViewById(R$id.resting_chart_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        b4((RestingChartCard) viewFindViewById6);
        View viewFindViewById7 = view.findViewById(R$id.sleep_chart_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        c4((SleepChartCard) viewFindViewById7);
        View viewFindViewById8 = view.findViewById(R$id.heart_warn_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        g4((HeartWarnCard) viewFindViewById8);
        t3().setShowArrow(false);
        View viewFindViewById9 = view.findViewById(R$id.heart_atrial_fibril_warn_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        Q3((AtrialFibrilWarnCard) viewFindViewById9);
        AtrialFibrilWarnCard atrialFibrilWarnCardB3 = b3();
        FamilyMoreDataDetailConfigBean familyDetailConfig = getFamilyDetailConfig();
        atrialFibrilWarnCardB3.setViewModelSsoid(familyDetailConfig != null ? familyDetailConfig.getSsoid() : null);
        int i = R$id.layout_date_picker;
        rlo.d(this, view.findViewById(i));
        rlo.d(this, view.findViewById(R$id.scroll_line));
        rlo.d(this, view.findViewById(R$id.content_container));
        rlo.e(this, view.findViewById(R$id.constraint_heart_rate_chart));
        view.findViewById(i).setBackgroundResource(R$color.lib_base_card_white_bg);
        w3();
    }

    @NotNull
    public final TextView j3() {
        TextView textView = this.mRangeDataTv;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRangeDataTv");
        return null;
    }

    @NotNull
    public final TextView l3() {
        TextView textView = this.mRangeTitleTv;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRangeTitleTv");
        return null;
    }

    @NotNull
    public final RestingChartCard m3() {
        RestingChartCard restingChartCard = this.mRestingChartCard;
        if (restingChartCard != null) {
            return restingChartCard;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRestingChartCard");
        return null;
    }

    /* renamed from: n3, reason: from getter */
    public final boolean getMSelected() {
        return this.mSelected;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.firstOnResume) {
            S0().scrollBy(0, 1);
            this.firstOnResume = false;
        }
    }

    @NotNull
    public final SleepChartCard q3() {
        SleepChartCard sleepChartCard = this.mSleepChartCard;
        if (sleepChartCard != null) {
            return sleepChartCard;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSleepChartCard");
        return null;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void s1() {
        this.mSelected = false;
        P3();
    }

    @NotNull
    public final TextView s3() {
        TextView textView = this.mUnitTv;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mUnitTv");
        return null;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void t1() {
        d3().scrollToNextPage(true);
        c3().animateWaveY();
    }

    @NotNull
    public final HeartWarnCard t3() {
        HeartWarnCard heartWarnCard = this.mWarnCard;
        if (heartWarnCard != null) {
            return heartWarnCard;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mWarnCard");
        return null;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void u1() {
        d3().scrollToNextPage(false);
        c3().animateWaveY();
    }

    public final String u3(int min, int max) {
        return (min == 0 && max == 0) ? "-- " : c3d.c(min, max);
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void v1() {
        this.mSelected = true;
        c3().animateWaveY();
        m3().l();
        q3().l();
    }

    @NotNull
    public abstract String v3(long startTime, long endTime);
}
