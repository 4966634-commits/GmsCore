package com.heytap.health.sleep.snore.week;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.snore.week.SnoreHistoryWeekFragment;
import com.heytap.health.sleep.snore.week.viewmodel.SnoreRangeControlModel;
import com.oplus.aiunit.vision.arj;
import com.oplus.aiunit.vision.mqj;
import com.oplus.aiunit.vision.npj;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.wv8;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0016\u0010%\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\u0016\u0010'\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010 R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0018\u00104\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010 R\u0016\u0010@\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010 R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/heytap/health/sleep/snore/week/SnoreHistoryWeekFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "r0", "Lcom/oplus/aiunit/vision/npj;", "snoreRangeControlBean", "u0", "(Lcom/oplus/aiunit/vision/npj;)V", "", "startTime", "endTime", "w0", "(JJ)V", "", "str", "x0", "(JJLjava/lang/String;)V", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "Landroidx/fragment/app/FragmentActivity;", "n", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "o", "J", "borderStartTime", TtmlNode.TAG_P, "borderEndTime", "q", "curDayStartTime", "r", "curDayEndTime", "Landroid/widget/TextView;", CmcdData.STREAMING_FORMAT_SS, "Landroid/widget/TextView;", "tvDate", "Landroid/widget/ImageView;", "t", "Landroid/widget/ImageView;", "ivLast", "u", "ivNext", "v", "Landroid/view/View;", "mLoadingLayout", "Landroid/view/ViewGroup;", "w", "Landroid/view/ViewGroup;", "parentViewGroup", "Lcom/heytap/health/sleep/snore/week/viewmodel/SnoreRangeControlModel;", "x", "Lcom/heytap/health/sleep/snore/week/viewmodel/SnoreRangeControlModel;", "snoreRangeControlModel", "y", "chartLowestVisibleTime", "z", "chartHighestVisibleTime", "Lcom/oplus/aiunit/vision/arj;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/aiunit/vision/arj;", "factory", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoreHistoryWeekFragment extends BaseFragment {

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public arj factory;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public FragmentActivity fragmentActivity;

    /* renamed from: o, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: p, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: q, reason: from kotlin metadata */
    public long curDayStartTime;

    /* renamed from: r, reason: from kotlin metadata */
    public long curDayEndTime;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public TextView tvDate;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public ImageView ivLast;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public ImageView ivNext;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public View mLoadingLayout;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public ViewGroup parentViewGroup;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public SnoreRangeControlModel snoreRangeControlModel;

    /* renamed from: y, reason: from kotlin metadata */
    public long chartLowestVisibleTime;

    /* renamed from: z, reason: from kotlin metadata */
    public long chartHighestVisibleTime;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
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

    public static final Unit p0(SnoreHistoryWeekFragment snoreHistoryWeekFragment, npj snoreRangeControlBean) {
        Intrinsics.checkNotNullParameter(snoreRangeControlBean, "snoreRangeControlBean");
        snoreHistoryWeekFragment.u0(snoreRangeControlBean);
        return Unit.INSTANCE;
    }

    public static final Unit q0(SnoreHistoryWeekFragment snoreHistoryWeekFragment, Boolean bool) {
        View view = snoreHistoryWeekFragment.mLoadingLayout;
        Intrinsics.checkNotNull(view);
        view.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    private final void r0() {
        ((CommonScrollTopLineView) g0(R$id.top_line_consumption_history)).m(getContext(), (NestedScrollView) g0(R$id.scrollView));
    }

    public static final void s0(SnoreHistoryWeekFragment snoreHistoryWeekFragment, View view) {
        pqc.a().a("moduleid", 3).a("position1", 1).b();
        arj arjVar = snoreHistoryWeekFragment.factory;
        Intrinsics.checkNotNull(arjVar);
        mqj snoreRiskWeekView = arjVar.getSnoreRiskWeekView();
        Intrinsics.checkNotNull(snoreRiskWeekView);
        snoreRiskWeekView.R();
    }

    public static final void t0(SnoreHistoryWeekFragment snoreHistoryWeekFragment, View view) {
        pqc.a().a("moduleid", 3).a("position1", 2).b();
        arj arjVar = snoreHistoryWeekFragment.factory;
        Intrinsics.checkNotNull(arjVar);
        mqj snoreRiskWeekView = arjVar.getSnoreRiskWeekView();
        Intrinsics.checkNotNull(snoreRiskWeekView);
        snoreRiskWeekView.H();
    }

    private final void u0(npj snoreRangeControlBean) {
        w0(snoreRangeControlBean.getStartTime(), snoreRangeControlBean.getEndTime());
    }

    private final void w0(long startTime, long endTime) {
        if (LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate().getYear() == LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()).toLocalDate().getYear()) {
            x0(startTime, endTime, op9.d(startTime, "MMMd") + "-" + op9.d(endTime, "MMMd"));
            return;
        }
        x0(startTime, endTime, op9.d(startTime, "yyyMMMd") + "-" + op9.d(endTime, "yyyMMMd"));
    }

    private final void x0(long startTime, long endTime, String str) {
        ImageView imageView = this.ivLast;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(startTime <= this.borderStartTime ? 8 : 0);
        ImageView imageView2 = this.ivNext;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setVisibility(endTime >= this.borderEndTime ? 8 : 0);
        TextView textView = this.tvDate;
        Intrinsics.checkNotNull(textView);
        textView.setText(str);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_sleep_frg_snore_history_week;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        FragmentActivity fragmentActivity = this.fragmentActivity;
        Intrinsics.checkNotNull(fragmentActivity);
        SnoreRangeControlModel snoreRangeControlModel = (SnoreRangeControlModel) new ViewModelProvider(fragmentActivity).get(SnoreRangeControlModel.class);
        this.snoreRangeControlModel = snoreRangeControlModel;
        Intrinsics.checkNotNull(snoreRangeControlModel);
        OLiveData<npj> oLiveDataN = snoreRangeControlModel.n();
        FragmentActivity fragmentActivity2 = this.fragmentActivity;
        Intrinsics.checkNotNull(fragmentActivity2);
        oLiveDataN.observe(fragmentActivity2, new a(new Function1() { // from class: com.oplus.aiunit.vision.pnj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoreHistoryWeekFragment.p0(this.i, (npj) obj);
            }
        }));
        SnoreRangeControlModel snoreRangeControlModel2 = this.snoreRangeControlModel;
        Intrinsics.checkNotNull(snoreRangeControlModel2);
        OLiveData<Boolean> oLiveDataO = snoreRangeControlModel2.o();
        FragmentActivity fragmentActivity3 = this.fragmentActivity;
        Intrinsics.checkNotNull(fragmentActivity3);
        oLiveDataO.observe(fragmentActivity3, new a(new Function1() { // from class: com.oplus.aiunit.vision.qnj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoreHistoryWeekFragment.q0(this.i, (Boolean) obj);
            }
        }));
        arj arjVar = this.factory;
        Intrinsics.checkNotNull(arjVar);
        mqj snoreRiskWeekView = arjVar.getSnoreRiskWeekView();
        Intrinsics.checkNotNull(snoreRiskWeekView);
        snoreRiskWeekView.Q();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.fragmentActivity = requireActivity();
        this.tvDate = (TextView) view.findViewById(R$id.tvDate);
        this.ivLast = (ImageView) view.findViewById(R$id.ivLast);
        this.ivNext = (ImageView) view.findViewById(R$id.ivNext);
        this.mLoadingLayout = view.findViewById(R$id.rank_loading_layout);
        this.parentViewGroup = (ViewGroup) view.findViewById(R$id.parentViewGroup);
        ImageView imageView = this.ivLast;
        Intrinsics.checkNotNull(imageView);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nnj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SnoreHistoryWeekFragment.s0(this.i, view2);
            }
        });
        ImageView imageView2 = this.ivNext;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.onj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SnoreHistoryWeekFragment.t0(this.i, view2);
            }
        });
        r0();
        FragmentActivity fragmentActivity = this.fragmentActivity;
        Intrinsics.checkNotNull(fragmentActivity);
        this.borderStartTime = fragmentActivity.getIntent().getLongExtra("borderStartTime", 0L);
        FragmentActivity fragmentActivity2 = this.fragmentActivity;
        Intrinsics.checkNotNull(fragmentActivity2);
        this.borderEndTime = fragmentActivity2.getIntent().getLongExtra("borderEndTime", 0L);
        FragmentActivity fragmentActivity3 = this.fragmentActivity;
        Intrinsics.checkNotNull(fragmentActivity3);
        this.curDayStartTime = fragmentActivity3.getIntent().getLongExtra("curDayStartTime", 0L);
        FragmentActivity fragmentActivity4 = this.fragmentActivity;
        Intrinsics.checkNotNull(fragmentActivity4);
        this.curDayEndTime = fragmentActivity4.getIntent().getLongExtra("curDayEndTime", 0L);
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.borderEndTime), zoneIdSystemDefault).minusDays(7L).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        if (this.borderStartTime > epochMilli) {
            this.borderStartTime = epochMilli;
        }
        wv8 wv8Var = wv8.a;
        this.borderStartTime = wv8Var.n(this.borderStartTime);
        long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.borderEndTime), ZoneId.systemDefault()).toLocalDate().minusDays(6L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long jB = wv8Var.b(this.curDayEndTime);
        this.chartLowestVisibleTime = jB;
        if (jB > epochMilli2) {
            this.chartLowestVisibleTime = epochMilli2;
        }
        this.chartHighestVisibleTime = LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(this.chartLowestVisibleTime), zoneIdSystemDefault).toLocalDate().plusDays(6L), LocalTime.MAX).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        ViewGroup viewGroup = this.parentViewGroup;
        Intrinsics.checkNotNull(viewGroup);
        this.factory = new arj(this, viewGroup, this.borderStartTime, this.borderEndTime, this.chartLowestVisibleTime, this.chartHighestVisibleTime);
    }
}
