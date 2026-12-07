package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.sleep.snore.week.viewmodel.SnoreRangeControlModel;
import com.platform.account.webview.constant.Constants;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010$\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R$\u0010,\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u00104\u001a\u0004\u0018\u00010-8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010;\u001a\u0002058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000b\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/oplus/aiunit/vision/mpj;", "Lcom/oplus/aiunit/vision/ow9;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;Landroid/view/ViewGroup;)V", "", CmcdData.STREAM_TYPE_LIVE, "()V", "f", "o", "n", "Lcom/oplus/aiunit/vision/npj;", "snoreRangeControlBean", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/npj;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/base/base/BaseFragment;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/base/base/BaseFragment;", "setFragment", "(Lcom/heytap/health/base/base/BaseFragment;)V", "b", "Landroid/view/ViewGroup;", "getViewGroup", "()Landroid/view/ViewGroup;", "setViewGroup", "(Landroid/view/ViewGroup;)V", "", "kotlin.jvm.PlatformType", "c", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "TAG", "Landroid/view/View;", "d", "Landroid/view/View;", "g", "()Landroid/view/View;", "setChildView", "(Landroid/view/View;)V", "childView", "Lcom/heytap/health/sleep/snore/week/viewmodel/SnoreRangeControlModel;", "e", "Lcom/heytap/health/sleep/snore/week/viewmodel/SnoreRangeControlModel;", "j", "()Lcom/heytap/health/sleep/snore/week/viewmodel/SnoreRangeControlModel;", "setSnoreRangeControlModel", "(Lcom/heytap/health/sleep/snore/week/viewmodel/SnoreRangeControlModel;)V", "snoreRangeControlModel", "Landroidx/fragment/app/FragmentActivity;", "Landroidx/fragment/app/FragmentActivity;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Landroidx/fragment/app/FragmentActivity;", "setFragmentActivity", "(Landroidx/fragment/app/FragmentActivity;)V", "fragmentActivity", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public abstract class mpj implements ow9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public BaseFragment fragment;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public ViewGroup viewGroup;

    /* renamed from: c, reason: from kotlin metadata */
    public final String TAG;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public View childView;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public SnoreRangeControlModel snoreRangeControlModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public FragmentActivity fragmentActivity;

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

    public mpj(@NotNull BaseFragment fragment, @NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.fragment = fragment;
        this.viewGroup = viewGroup;
        this.TAG = getClass().getSimpleName();
        FragmentActivity fragmentActivityRequireActivity = this.fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.fragmentActivity = fragmentActivityRequireActivity;
        gua.b(this.fragment.getViewLifecycleOwner().getLifecycle(), new LifecycleEventObserver() { // from class: com.oplus.aiunit.vision.kpj
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                mpj.e(this.i, lifecycleOwner, event);
            }
        });
        l();
        f();
    }

    public static final void e(mpj mpjVar, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            mpjVar.o();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            mpjVar.n();
        }
    }

    private final void f() {
        View viewInflate = View.inflate(this.fragment.requireContext(), a(), null);
        this.childView = viewInflate;
        b(viewInflate);
        f2b.c(this.TAG, "initView");
    }

    private final void l() {
        SnoreRangeControlModel snoreRangeControlModel = (SnoreRangeControlModel) new ViewModelProvider(this.fragmentActivity).get(SnoreRangeControlModel.class);
        this.snoreRangeControlModel = snoreRangeControlModel;
        Intrinsics.checkNotNull(snoreRangeControlModel);
        snoreRangeControlModel.n().observe(this.fragmentActivity, new a(new Function1() { // from class: com.oplus.aiunit.vision.lpj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return mpj.m(this.i, (npj) obj);
            }
        }));
    }

    public static final Unit m(mpj mpjVar, npj snoreRangeControlBean) {
        Intrinsics.checkNotNullParameter(snoreRangeControlBean, "snoreRangeControlBean");
        mpjVar.p(snoreRangeControlBean);
        return Unit.INSTANCE;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final View getChildView() {
        return this.childView;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final BaseFragment getFragment() {
        return this.fragment;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final FragmentActivity getFragmentActivity() {
        return this.fragmentActivity;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final SnoreRangeControlModel getSnoreRangeControlModel() {
        return this.snoreRangeControlModel;
    }

    /* renamed from: k, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    public void n() {
        f2b.c(this.TAG, "onDestroy");
    }

    public void o() {
        f2b.c(this.TAG, Constants.JS_ACTION_ON_RESUME);
    }

    public void p(@NotNull npj snoreRangeControlBean) {
        Intrinsics.checkNotNullParameter(snoreRangeControlBean, "snoreRangeControlBean");
        f2b.c(this.TAG, "refreshView");
    }
}
