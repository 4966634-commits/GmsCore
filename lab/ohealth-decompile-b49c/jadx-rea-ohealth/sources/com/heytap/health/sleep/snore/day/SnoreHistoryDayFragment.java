package com.heytap.health.sleep.snore.day;

import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.widget.NestedScrollView;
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
import com.heytap.health.sleep.snore.day.SnoreHistoryDayFragment;
import com.heytap.health.sleep.snore.day.view.SnoreDayViewPageView;
import com.heytap.health.sleep.snore.day.viewmodel.SnoreDayControlModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.tij;
import com.oplus.aiunit.vision.uij;
import com.oplus.aiunit.vision.vgp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.Date;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010!\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0016\u0010#\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/heytap/health/sleep/snore/day/SnoreHistoryDayFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "p0", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "Lcom/oplus/aiunit/vision/tij;", "curSnoreDayBean", "u0", "(Lcom/oplus/aiunit/vision/tij;)V", "", "n", "Ljava/lang/String;", "TAG", "Landroidx/fragment/app/FragmentActivity;", "o", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "", TtmlNode.TAG_P, "J", "borderStartTime", "q", "borderEndTime", "r", "curDayStartTime", CmcdData.STREAMING_FORMAT_SS, "curDayEndTime", "Landroid/widget/TextView;", "t", "Landroid/widget/TextView;", "tvDate", "Landroid/widget/ImageView;", "u", "Landroid/widget/ImageView;", "ivLast", "v", "ivNext", "Landroid/view/ViewGroup;", "w", "Landroid/view/ViewGroup;", "parentViewGroup", "x", "Landroid/view/View;", "mLoadingLayout", "Lcom/oplus/aiunit/vision/uij;", "y", "Lcom/oplus/aiunit/vision/uij;", "util", "Lcom/heytap/health/sleep/snore/day/viewmodel/SnoreDayControlModel;", "z", "Lcom/heytap/health/sleep/snore/day/viewmodel/SnoreDayControlModel;", "snoreDayControlModel", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoreHistoryDayFragment extends BaseFragment {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SnoreHistoryDay";

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public FragmentActivity fragmentActivity;

    /* renamed from: p, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: q, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: r, reason: from kotlin metadata */
    public long curDayStartTime;

    /* renamed from: s, reason: from kotlin metadata */
    public long curDayEndTime;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public TextView tvDate;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public ImageView ivLast;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public ImageView ivNext;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public ViewGroup parentViewGroup;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public View mLoadingLayout;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public uij util;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public SnoreDayControlModel snoreDayControlModel;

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

    private final void p0() {
        ((CommonScrollTopLineView) g0(R$id.top_line_consumption_history)).m(getContext(), (NestedScrollView) g0(R$id.scrollView));
    }

    public static final void q0(SnoreHistoryDayFragment snoreHistoryDayFragment, View view) {
        pqc.a().a("moduleid", 3).a("position1", 1).b();
        uij uijVar = snoreHistoryDayFragment.util;
        Intrinsics.checkNotNull(uijVar);
        SnoreDayViewPageView snoreDayViewPageView = uijVar.getSnoreDayViewPageView();
        Intrinsics.checkNotNull(snoreDayViewPageView);
        snoreDayViewPageView.F();
    }

    public static final void r0(SnoreHistoryDayFragment snoreHistoryDayFragment, View view) {
        pqc.a().a("moduleid", 3).a("position1", 2).b();
        uij uijVar = snoreHistoryDayFragment.util;
        Intrinsics.checkNotNull(uijVar);
        SnoreDayViewPageView snoreDayViewPageView = uijVar.getSnoreDayViewPageView();
        Intrinsics.checkNotNull(snoreDayViewPageView);
        snoreDayViewPageView.u();
    }

    public static final Unit s0(SnoreHistoryDayFragment snoreHistoryDayFragment, tij curSnoreDayBean) {
        Intrinsics.checkNotNullParameter(curSnoreDayBean, "curSnoreDayBean");
        snoreHistoryDayFragment.u0(curSnoreDayBean);
        return Unit.INSTANCE;
    }

    public static final Unit t0(SnoreHistoryDayFragment snoreHistoryDayFragment, Boolean bool) {
        View view = snoreHistoryDayFragment.mLoadingLayout;
        Intrinsics.checkNotNull(view);
        view.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_sleep_frg_snore_history_day;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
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
        f2b.c(this.TAG, "initData:" + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", new Date(this.borderStartTime))) + "/" + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", new Date(this.borderEndTime))) + "/" + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", new Date(this.curDayStartTime))) + "/" + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", new Date(this.curDayEndTime))));
        uij uijVar = this.util;
        Intrinsics.checkNotNull(uijVar);
        SnoreDayViewPageView snoreDayViewPageView = uijVar.getSnoreDayViewPageView();
        Intrinsics.checkNotNull(snoreDayViewPageView);
        snoreDayViewPageView.E(this.borderStartTime, this.borderEndTime, this.curDayStartTime, this.curDayEndTime);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.tvDate = (TextView) view.findViewById(R$id.tvDate);
        this.ivLast = (ImageView) view.findViewById(R$id.ivLast);
        this.ivNext = (ImageView) view.findViewById(R$id.ivNext);
        this.parentViewGroup = (ViewGroup) view.findViewById(R$id.parentViewGroup);
        this.mLoadingLayout = view.findViewById(R$id.rank_loading_layout);
        ViewGroup viewGroup = this.parentViewGroup;
        Intrinsics.checkNotNull(viewGroup);
        this.util = new uij(this, viewGroup);
        ImageView imageView = this.ivLast;
        Intrinsics.checkNotNull(imageView);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jnj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SnoreHistoryDayFragment.q0(this.i, view2);
            }
        });
        ImageView imageView2 = this.ivNext;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.knj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SnoreHistoryDayFragment.r0(this.i, view2);
            }
        });
        this.fragmentActivity = requireActivity();
        FragmentActivity fragmentActivity = this.fragmentActivity;
        Intrinsics.checkNotNull(fragmentActivity);
        SnoreDayControlModel snoreDayControlModel = (SnoreDayControlModel) new ViewModelProvider(fragmentActivity).get(SnoreDayControlModel.class);
        this.snoreDayControlModel = snoreDayControlModel;
        Intrinsics.checkNotNull(snoreDayControlModel);
        OLiveData<tij> oLiveDataN = snoreDayControlModel.n();
        FragmentActivity fragmentActivity2 = this.fragmentActivity;
        Intrinsics.checkNotNull(fragmentActivity2);
        oLiveDataN.observe(fragmentActivity2, new a(new Function1() { // from class: com.oplus.aiunit.vision.lnj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoreHistoryDayFragment.s0(this.i, (tij) obj);
            }
        }));
        SnoreDayControlModel snoreDayControlModel2 = this.snoreDayControlModel;
        Intrinsics.checkNotNull(snoreDayControlModel2);
        OLiveData<Boolean> oLiveDataO = snoreDayControlModel2.o();
        FragmentActivity fragmentActivity3 = this.fragmentActivity;
        Intrinsics.checkNotNull(fragmentActivity3);
        oLiveDataO.observe(fragmentActivity3, new a(new Function1() { // from class: com.oplus.aiunit.vision.mnj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoreHistoryDayFragment.t0(this.i, (Boolean) obj);
            }
        }));
        p0();
    }

    public final void u0(@NotNull tij curSnoreDayBean) {
        Intrinsics.checkNotNullParameter(curSnoreDayBean, "curSnoreDayBean");
        f2b.c(this.TAG, "refreshView");
        if (LocalDateTime.ofInstant(Instant.ofEpochMilli(curSnoreDayBean.getCurDayEndTime()), ZoneId.systemDefault()).getYear() == LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()).getYear()) {
            TextView textView = this.tvDate;
            Intrinsics.checkNotNull(textView);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s, %s", Arrays.copyOf(new Object[]{op9.d(curSnoreDayBean.getCurDayEndTime(), "MMMdd"), vgp.e(curSnoreDayBean.getCurDayEndTime())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        } else {
            TextView textView2 = this.tvDate;
            Intrinsics.checkNotNull(textView2);
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("%s, %s", Arrays.copyOf(new Object[]{op9.d(curSnoreDayBean.getCurDayEndTime(), "yyyMMMd"), vgp.e(curSnoreDayBean.getCurDayEndTime())}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
        }
        ImageView imageView = this.ivLast;
        Intrinsics.checkNotNull(imageView);
        SnoreDayControlModel snoreDayControlModel = this.snoreDayControlModel;
        Intrinsics.checkNotNull(snoreDayControlModel);
        imageView.setVisibility(snoreDayControlModel.getIsFirstDay() ? 8 : 0);
        ImageView imageView2 = this.ivNext;
        Intrinsics.checkNotNull(imageView2);
        SnoreDayControlModel snoreDayControlModel2 = this.snoreDayControlModel;
        Intrinsics.checkNotNull(snoreDayControlModel2);
        imageView2.setVisibility(snoreDayControlModel2.getIsLastDay() ? 8 : 0);
    }
}
