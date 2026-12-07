package com.heytap.health.sleep;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.DashPathEffect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.base.view.recyclercard.RecyclerCardLayout;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.sleep.SleepHistoryBaseFragment;
import com.heytap.health.sleep.listener.SleepHistoryChartTouchListener;
import com.heytap.health.sleep.view.CalendarPanelFragment;
import com.heytap.health.sleep.view.SleepCustBarChart;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kwi;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.wv8;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\b'\u0018\u0000 \u0098\u00012\u00020\u0001:\u0002\u0099\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H&¢\u0006\u0004\b\u0016\u0010\u0003J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0004¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00101\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u0010,R\"\u00107\u001a\u00020&8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b2\u0010(\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010;\u001a\u00020&8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b8\u0010(\u001a\u0004\b9\u00104\"\u0004\b:\u00106R\"\u0010?\u001a\u00020&8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b<\u0010(\u001a\u0004\b=\u00104\"\u0004\b>\u00106R\"\u0010G\u001a\u00020@8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010O\u001a\u00020H8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010U\u001a\u00020\u000f8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010\u0012R\"\u0010]\u001a\u00020V8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\"\u0010i\u001a\u00020b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010p\u001a\u00020\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010t\u001a\u00020\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bq\u0010k\u001a\u0004\br\u0010m\"\u0004\bs\u0010oR$\u0010|\u001a\u0004\u0018\u00010u8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R'\u0010\u0084\u0001\u001a\u00020}8\u0004@\u0004X\u0084.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R&\u0010\u008c\u0001\u001a\u00020\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010k\u001a\u0005\b\u008a\u0001\u0010m\"\u0005\b\u008b\u0001\u0010oR&\u0010\u0090\u0001\u001a\u00020\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010k\u001a\u0005\b\u008e\u0001\u0010m\"\u0005\b\u008f\u0001\u0010oR\u001f\u0010\u0094\u0001\u001a\u00020\u001b8DX\u0084\u0084\u0002¢\u0006\u000f\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0005\b\u0093\u0001\u0010mR\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u009a\u0001"}, d2 = {"Lcom/heytap/health/sleep/SleepHistoryBaseFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "T0", "L1", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "x0", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/coui/appcompat/panel/COUIPanelFragment;", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "N1", "t0", "f1", "S0", "", "Lcom/oplus/aiunit/vision/ss8;", "A0", "()Ljava/util/List;", "", "startTime", "endTime", "", "str", "r1", "(JJLjava/lang/String;)V", "Ljava/time/LocalDate;", "date", "e1", "(Ljava/time/LocalDate;)V", "Landroid/widget/TextView;", "n", "Landroid/widget/TextView;", "tvSleepDate", "Landroid/widget/ImageView;", "o", "Landroid/widget/ImageView;", "ivDown", TtmlNode.TAG_P, "ivLast", "q", "ivNext", "r", "R0", "()Landroid/widget/TextView;", "C1", "(Landroid/widget/TextView;)V", "tvTitle", CmcdData.STREAMING_FORMAT_SS, "P0", "A1", "tvNoData", "t", "Q0", "B1", "tvSleepTime", "Lcom/heytap/health/sleep/view/SleepCustBarChart;", "u", "Lcom/heytap/health/sleep/view/SleepCustBarChart;", "u0", "()Lcom/heytap/health/sleep/view/SleepCustBarChart;", "i1", "(Lcom/heytap/health/sleep/view/SleepCustBarChart;)V", "barChart", "Landroid/widget/LinearLayout;", "v", "Landroid/widget/LinearLayout;", "G0", "()Landroid/widget/LinearLayout;", "s1", "(Landroid/widget/LinearLayout;)V", "linRem", "w", "Landroid/view/View;", "H0", "()Landroid/view/View;", "t1", "loadingView", "Landroidx/core/widget/NestedScrollView;", "x", "Landroidx/core/widget/NestedScrollView;", "L0", "()Landroidx/core/widget/NestedScrollView;", "v1", "(Landroidx/core/widget/NestedScrollView;)V", "scrollView", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardLayout;", "y", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardLayout;", "rvSleepFragment", "", "z", "Z", "b1", "()Z", "u1", "(Z)V", "isNotData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "J", "D0", "()J", "o1", "(J)V", "chartLowestVisibleTime", "B", "B0", "n1", "chartHighestVisibleTime", "Lcom/oplus/aiunit/vision/kwi;", "C", "Lcom/oplus/aiunit/vision/kwi;", "M0", "()Lcom/oplus/aiunit/vision/kwi;", "z1", "(Lcom/oplus/aiunit/vision/kwi;)V", "sleepChartDataBean", "Lcom/heytap/health/sleep/listener/SleepHistoryChartTouchListener;", "D", "Lcom/heytap/health/sleep/listener/SleepHistoryChartTouchListener;", "F0", "()Lcom/heytap/health/sleep/listener/SleepHistoryChartTouchListener;", "q1", "(Lcom/heytap/health/sleep/listener/SleepHistoryChartTouchListener;)V", "chartTouchListener", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", ExifInterface.LONGITUDE_EAST, "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "controller", UserInfo.SEX_FEMALE, "w0", "k1", "borderStartTime", "G", "getBorderEndTime", "j1", "borderEndTime", "H", "Lkotlin/Lazy;", "I0", "locationTime", "I", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "calendarDialogFragment", "L", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepHistoryBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepHistoryBaseFragment.kt\ncom/heytap/health/sleep/SleepHistoryBaseFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,284:1\n1869#2,2:285\n*S KotlinDebug\n*F\n+ 1 SleepHistoryBaseFragment.kt\ncom/heytap/health/sleep/SleepHistoryBaseFragment\n*L\n253#1:285,2\n*E\n"})
/* loaded from: classes11.dex */
public abstract class SleepHistoryBaseFragment extends BaseFragment {
    public static final int M = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public long chartLowestVisibleTime;

    /* renamed from: B, reason: from kotlin metadata */
    public long chartHighestVisibleTime;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public kwi sleepChartDataBean;

    /* renamed from: D, reason: from kotlin metadata */
    public SleepHistoryChartTouchListener chartTouchListener;

    /* renamed from: E, reason: from kotlin metadata */
    public RecyclerCardController controller;

    /* renamed from: F, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: G, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment calendarDialogFragment;

    /* renamed from: n, reason: from kotlin metadata */
    public TextView tvSleepDate;

    /* renamed from: o, reason: from kotlin metadata */
    public ImageView ivDown;

    /* renamed from: p, reason: from kotlin metadata */
    public ImageView ivLast;

    /* renamed from: q, reason: from kotlin metadata */
    public ImageView ivNext;

    /* renamed from: r, reason: from kotlin metadata */
    public TextView tvTitle;

    /* renamed from: s, reason: from kotlin metadata */
    public TextView tvNoData;

    /* renamed from: t, reason: from kotlin metadata */
    public TextView tvSleepTime;

    /* renamed from: u, reason: from kotlin metadata */
    public SleepCustBarChart barChart;

    /* renamed from: v, reason: from kotlin metadata */
    public LinearLayout linRem;

    /* renamed from: w, reason: from kotlin metadata */
    public View loadingView;

    /* renamed from: x, reason: from kotlin metadata */
    public NestedScrollView scrollView;

    /* renamed from: y, reason: from kotlin metadata */
    public RecyclerCardLayout rvSleepFragment;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean isNotData = true;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final Lazy locationTime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.p4j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(SleepHistoryBaseFragment.c1(this.i));
        }
    });

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/sleep/SleepHistoryBaseFragment$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements OnChartValueSelectedListener {
        public b() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            SleepHistoryBaseFragment.this.u0().j = -1;
            SleepHistoryBaseFragment.this.N1();
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            int iRoundToInt = MathKt.roundToInt(e != null ? e.getX() : -1.0f);
            f2b.c("SleepHistoryBaseFragment", "onValueSelected index=" + iRoundToInt);
            SleepHistoryBaseFragment.this.u0().j = iRoundToInt;
            SleepHistoryBaseFragment.this.N1();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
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

    private final void L1() {
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment;
        if (this.sleepChartDataBean == null || (activity = getActivity()) == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (fragments = supportFragmentManager.getFragments()) == null) {
            return;
        }
        Iterator<T> it = fragments.iterator();
        while (it.hasNext()) {
            if (((Fragment) it.next()) instanceof SleepHistoryBaseFragment) {
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = this.calendarDialogFragment;
                if (cOUIBottomSheetDialogFragment2 != null) {
                    cOUIBottomSheetDialogFragment2.dismiss();
                }
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = new COUIBottomSheetDialogFragment();
                this.calendarDialogFragment = cOUIBottomSheetDialogFragment3;
                cOUIBottomSheetDialogFragment3.setMainPanelFragment(x0(cOUIBottomSheetDialogFragment3));
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (cOUIBottomSheetDialogFragment = this.calendarDialogFragment) != null) {
                    cOUIBottomSheetDialogFragment.show(activity2.getSupportFragmentManager(), "calendar Panel fragment");
                }
            }
        }
    }

    private final void T0() {
        ((CommonScrollTopLineView) g0(R$id.top_line_consumption_history)).m(getContext(), L0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String U0(int i, double d) {
        return c3d.h((int) (d / 3600000)) + "H";
    }

    public static final void V0(SleepHistoryBaseFragment sleepHistoryBaseFragment, View view) {
        float fA = sleepHistoryBaseFragment.F0().a(false);
        sleepHistoryBaseFragment.u0().animateWaveY(Float.valueOf(fA), Float.valueOf(fA + sleepHistoryBaseFragment.u0().getVisibleXRange()));
        pqc.a aVarA = pqc.a().a("moduleid", 3).a("position1", 1);
        TextView textView = sleepHistoryBaseFragment.tvSleepDate;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSleepDate");
            textView = null;
        }
        aVarA.a("element", textView.getText().toString()).b();
    }

    public static final void W0(SleepHistoryBaseFragment sleepHistoryBaseFragment, View view) {
        float fA = sleepHistoryBaseFragment.F0().a(true);
        sleepHistoryBaseFragment.u0().animateWaveY(Float.valueOf(fA), Float.valueOf(fA + sleepHistoryBaseFragment.u0().getVisibleXRange()));
        pqc.a aVarA = pqc.a().a("moduleid", 3).a("position1", 2);
        TextView textView = sleepHistoryBaseFragment.tvSleepDate;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSleepDate");
            textView = null;
        }
        aVarA.a("element", textView.getText().toString()).b();
    }

    public static final void X0(SleepHistoryBaseFragment sleepHistoryBaseFragment, View view) {
        sleepHistoryBaseFragment.L1();
    }

    public static final void Z0(SleepHistoryBaseFragment sleepHistoryBaseFragment, View view) {
        sleepHistoryBaseFragment.L1();
    }

    public static final Unit a1(final SleepHistoryBaseFragment sleepHistoryBaseFragment, LifecycleOwner lifecycleOwner) {
        final Lifecycle lifecycle;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: com.heytap.health.sleep.SleepHistoryBaseFragment$initView$7$1$1

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final /* synthetic */ class a {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[Lifecycle.Event.values().length];
                        try {
                            iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    int i = a.$EnumSwitchMapping$0[event.ordinal()];
                    if (i == 1 || i == 2) {
                        this.i.f1();
                    } else {
                        if (i != 3) {
                            return;
                        }
                        lifecycle.removeObserver(this);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final long c1(SleepHistoryBaseFragment sleepHistoryBaseFragment) {
        Bundle arguments = sleepHistoryBaseFragment.getArguments();
        return arguments != null ? arguments.getLong("location_Time") : RangesKt.coerceAtMost(0L, System.currentTimeMillis());
    }

    private final COUIPanelFragment x0(final COUIBottomSheetDialogFragment dialogFragment) {
        return new CalendarPanelFragment(null, LocalDateTime.ofInstant(Instant.ofEpochMilli(this.chartLowestVisibleTime), ZoneId.systemDefault()).toLocalDate(), Long.valueOf(this.borderStartTime), new Function1() { // from class: com.oplus.aiunit.vision.w4j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepHistoryBaseFragment.y0(this.i, dialogFragment, (LocalDate) obj);
            }
        });
    }

    public static final Unit y0(SleepHistoryBaseFragment sleepHistoryBaseFragment, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        sleepHistoryBaseFragment.e1(date);
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public abstract List<ss8> A0();

    public final void A1(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvNoData = textView;
    }

    /* renamed from: B0, reason: from getter */
    public final long getChartHighestVisibleTime() {
        return this.chartHighestVisibleTime;
    }

    public final void B1(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvSleepTime = textView;
    }

    public final void C1(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvTitle = textView;
    }

    /* renamed from: D0, reason: from getter */
    public final long getChartLowestVisibleTime() {
        return this.chartLowestVisibleTime;
    }

    @NotNull
    public final SleepHistoryChartTouchListener F0() {
        SleepHistoryChartTouchListener sleepHistoryChartTouchListener = this.chartTouchListener;
        if (sleepHistoryChartTouchListener != null) {
            return sleepHistoryChartTouchListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chartTouchListener");
        return null;
    }

    @NotNull
    public final LinearLayout G0() {
        LinearLayout linearLayout = this.linRem;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linRem");
        return null;
    }

    @NotNull
    public final View H0() {
        View view = this.loadingView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        return null;
    }

    public final long I0() {
        return ((Number) this.locationTime.getValue()).longValue();
    }

    @NotNull
    public final NestedScrollView L0() {
        NestedScrollView nestedScrollView = this.scrollView;
        if (nestedScrollView != null) {
            return nestedScrollView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scrollView");
        return null;
    }

    @Nullable
    /* renamed from: M0, reason: from getter */
    public final kwi getSleepChartDataBean() {
        return this.sleepChartDataBean;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void N1() {
        boolean z;
        float fCeil = (float) Math.ceil(u0().getLowestVisibleX());
        float fFloor = (float) Math.floor(u0().getHighestVisibleX());
        double xAxisOffset = u0().getXAxisOffset();
        int i = u0().j;
        f2b.c("SleepHistoryBaseFragment", "updateRangeValueVisible() xStart=" + xAxisOffset + " low=" + fCeil + "; high=" + fFloor + "; selectedIndex=" + u0().j + " ");
        if (i >= 0) {
            float f = i;
            z = f >= fCeil && f <= fFloor;
        }
        float alpha = R0().getAlpha();
        float f2 = z ? 0.0f : 1.0f;
        if (alpha == f2) {
            return;
        }
        R0().setAlpha(f2);
        Q0().setAlpha(f2);
        P0().setAlpha(f2);
    }

    @NotNull
    public final TextView P0() {
        TextView textView = this.tvNoData;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvNoData");
        return null;
    }

    @NotNull
    public final TextView Q0() {
        TextView textView = this.tvSleepTime;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvSleepTime");
        return null;
    }

    @NotNull
    public final TextView R0() {
        TextView textView = this.tvTitle;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
        return null;
    }

    public abstract void S0();

    /* renamed from: b1, reason: from getter */
    public final boolean getIsNotData() {
        return this.isNotData;
    }

    public abstract void e1(@NotNull LocalDate date);

    public void f1() {
        Lifecycle lifecycle;
        FragmentActivity activity = getActivity();
        if (((activity == null || (lifecycle = activity.getLifecycle()) == null) ? null : lifecycle.getState()) == Lifecycle.State.RESUMED && this.barChart != null) {
            u0().animateReset();
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_sleep_history_fragment;
    }

    public final void i1(@NotNull SleepCustBarChart sleepCustBarChart) {
        Intrinsics.checkNotNullParameter(sleepCustBarChart, "<set-?>");
        this.barChart = sleepCustBarChart;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    @SuppressLint({"ClickableViewAccessibility"})
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(com.heytap.health.health_base.R$id.tv_date);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvSleepDate = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(com.heytap.health.health_base.R$id.iv_down);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivDown = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(com.heytap.health.health_base.R$id.iv_last);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivLast = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(com.heytap.health.health_base.R$id.iv_next);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivNext = (ImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.tv_all_sleep_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        C1((TextView) viewFindViewById5);
        View viewFindViewById6 = view.findViewById(R$id.tv_no_data);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        A1((TextView) viewFindViewById6);
        View viewFindViewById7 = view.findViewById(R$id.tv_sleep_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        B1((TextView) viewFindViewById7);
        View viewFindViewById8 = view.findViewById(R$id.view_sleep_history_chart);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        i1((SleepCustBarChart) viewFindViewById8);
        View viewFindViewById9 = view.findViewById(R$id.lin_rem);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        s1((LinearLayout) viewFindViewById9);
        View viewFindViewById10 = view.findViewById(R$id.rank_loading_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        t1(viewFindViewById10);
        View viewFindViewById11 = view.findViewById(R$id.scrollView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        v1((NestedScrollView) viewFindViewById11);
        View viewFindViewById12 = view.findViewById(R$id.rv_sleep_fragment);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.rvSleepFragment = (RecyclerCardLayout) viewFindViewById12;
        rlo.d(this, g0(R$id.fl_sleep_date_container));
        rlo.d(this, g0(R$id.top_line_consumption_history));
        rlo.d(this, g0(R$id.ll_sleep_base_container));
        rlo.e(this, g0(R$id.sleep_chart_container));
        SleepCustBarChart sleepCustBarChartU0 = u0();
        sleepCustBarChartU0.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.q4j
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return SleepHistoryBaseFragment.U0(i, d);
            }
        });
        sleepCustBarChartU0.setHighlightPerTapEnabled(true);
        sleepCustBarChartU0.setHighlightPerDragEnabled(false);
        sleepCustBarChartU0.setYAxisLabelCount(3);
        sleepCustBarChartU0.setUseDefaultLabelPosition(true);
        sleepCustBarChartU0.getXAxis().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(sleepCustBarChartU0.getContext(), 3.67f), UIUtil.dip(sleepCustBarChartU0.getContext(), 3.67f)}, 0.0f));
        sleepCustBarChartU0.getXAxis().setGranularityEnabled(true);
        sleepCustBarChartU0.enableSkipBarWidthOffset();
        sleepCustBarChartU0.setShowYAxisStartLine(false);
        u0().setOnChartValueSelectedListener(new b());
        ImageView imageView = this.ivLast;
        RecyclerCardLayout recyclerCardLayout = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLast");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.r4j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SleepHistoryBaseFragment.V0(this.i, view2);
            }
        });
        ImageView imageView2 = this.ivNext;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivNext");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.s4j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SleepHistoryBaseFragment.W0(this.i, view2);
            }
        });
        TextView textView = this.tvSleepDate;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSleepDate");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.t4j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SleepHistoryBaseFragment.X0(this.i, view2);
            }
        });
        ImageView imageView3 = this.ivDown;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDown");
            imageView3 = null;
        }
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.u4j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SleepHistoryBaseFragment.Z0(this.i, view2);
            }
        });
        Context contextRequireContext = requireContext();
        RecyclerCardLayout recyclerCardLayout2 = this.rvSleepFragment;
        if (recyclerCardLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSleepFragment");
        } else {
            recyclerCardLayout = recyclerCardLayout2;
        }
        RecyclerCardController recyclerCardController = new RecyclerCardController(contextRequireContext, recyclerCardLayout);
        this.controller = recyclerCardController;
        recyclerCardController.j(A0());
        u0().setFocusableInTouchMode(true);
        u0().requestFocus();
        T0();
        S0();
        getViewLifecycleOwnerLiveData().observe(requireActivity(), new c(new Function1() { // from class: com.oplus.aiunit.vision.v4j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepHistoryBaseFragment.a1(this.i, (LifecycleOwner) obj);
            }
        }));
    }

    public final void j1(long j) {
        this.borderEndTime = j;
    }

    public final void k1(long j) {
        this.borderStartTime = j;
    }

    public final void n1(long j) {
        this.chartHighestVisibleTime = j;
    }

    public final void o1(long j) {
        this.chartLowestVisibleTime = j;
    }

    public final void q1(@NotNull SleepHistoryChartTouchListener sleepHistoryChartTouchListener) {
        Intrinsics.checkNotNullParameter(sleepHistoryChartTouchListener, "<set-?>");
        this.chartTouchListener = sleepHistoryChartTouchListener;
    }

    public final void r1(long startTime, long endTime, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        ImageView imageView = this.ivLast;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLast");
            imageView = null;
        }
        imageView.setVisibility(startTime <= this.borderStartTime ? 8 : 0);
        ImageView imageView2 = this.ivNext;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivNext");
            imageView2 = null;
        }
        wv8 wv8Var = wv8.a;
        imageView2.setVisibility(wv8Var.d(endTime) >= wv8Var.d(this.borderEndTime) ? 8 : 0);
        TextView textView2 = this.tvSleepDate;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSleepDate");
        } else {
            textView = textView2;
        }
        textView.setText(str);
    }

    public final void s1(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.linRem = linearLayout;
    }

    public void t0() {
    }

    public final void t1(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.loadingView = view;
    }

    @NotNull
    public final SleepCustBarChart u0() {
        SleepCustBarChart sleepCustBarChart = this.barChart;
        if (sleepCustBarChart != null) {
            return sleepCustBarChart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("barChart");
        return null;
    }

    public final void u1(boolean z) {
        this.isNotData = z;
    }

    public final void v1(@NotNull NestedScrollView nestedScrollView) {
        Intrinsics.checkNotNullParameter(nestedScrollView, "<set-?>");
        this.scrollView = nestedScrollView;
    }

    /* renamed from: w0, reason: from getter */
    public final long getBorderStartTime() {
        return this.borderStartTime;
    }

    public final void z1(@Nullable kwi kwiVar) {
        this.sleepChartDataBean = kwiVar;
    }
}
