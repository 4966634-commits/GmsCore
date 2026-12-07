package com.heytap.sports.home.frag.badminton;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.home.SportsHomeViewModel;
import com.heytap.sports.home.frag.SportsBaseFragment;
import com.heytap.sports.home.frag.badminton.BadmintonHomeFragment;
import com.oplus.aiunit.vision.SportsHomeRecordData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw6;
import com.oplus.aiunit.vision.h2l;
import com.oplus.aiunit.vision.odk;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.p01;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rfa;
import com.oplus.aiunit.vision.te9;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wg9;
import com.platform.account.webview.constant.Constants;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 (2\u00020\u0001:\u0002)*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0003R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006+"}, d2 = {"Lcom/heytap/sports/home/frag/badminton/BadmintonHomeFragment;", "Lcom/heytap/sports/home/frag/SportsBaseFragment;", "<init>", "()V", "Landroid/view/View;", "o0", "()Landroid/view/View;", "", "n0", "()Z", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "onDestroyView", "", "h0", "()I", "initView", "(Landroid/view/View;)V", "initData", "Landroidx/recyclerview/widget/RecyclerView;", "t", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerCardLayout", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "u", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "recyclerCardController", "Lcom/heytap/sports/home/frag/badminton/BadmintonHomeVM;", "v", "Lcom/heytap/sports/home/frag/badminton/BadmintonHomeVM;", "mViewModel", "Lcom/heytap/sports/home/frag/badminton/BadmintonHomeFragment$b;", "w", "Lcom/heytap/sports/home/frag/badminton/BadmintonHomeFragment$b;", "mReceiver", "x", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBadmintonHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadmintonHomeFragment.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeFragment\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,176:1\n1225#2,6:177\n*S KotlinDebug\n*F\n+ 1 BadmintonHomeFragment.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeFragment\n*L\n134#1:177,6\n*E\n"})
/* loaded from: classes7.dex */
public final class BadmintonHomeFragment extends SportsBaseFragment {

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int y = 8;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public RecyclerView recyclerCardLayout;

    /* renamed from: u, reason: from kotlin metadata */
    public RecyclerCardController recyclerCardController;

    /* renamed from: v, reason: from kotlin metadata */
    public BadmintonHomeVM mViewModel;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public b mReceiver;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/sports/home/frag/badminton/BadmintonHomeFragment$a;", "", "<init>", "()V", "Lcom/heytap/sports/home/frag/badminton/BadmintonHomeFragment;", "b", "()Lcom/heytap/sports/home/frag/badminton/BadmintonHomeFragment;", "Lcom/heytap/sports/home/frag/badminton/BadmintonHomeVM;", "", "c", "(Lcom/heytap/sports/home/frag/badminton/BadmintonHomeVM;)V", "", "TAG", "Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.home.frag.badminton.BadmintonHomeFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final BadmintonHomeFragment b() {
            return new BadmintonHomeFragment();
        }

        public final void c(BadmintonHomeVM badmintonHomeVM) {
            badmintonHomeVM.C();
            badmintonHomeVM.B();
            badmintonHomeVM.A();
            badmintonHomeVM.z();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/heytap/sports/home/frag/badminton/BadmintonHomeFragment$b;", "Landroid/content/BroadcastReceiver;", "Lcom/heytap/sports/home/frag/badminton/BadmintonHomeFragment;", "f", "<init>", "(Lcom/heytap/sports/home/frag/badminton/BadmintonHomeFragment;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Ljava/lang/ref/WeakReference;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/ref/WeakReference;", "weakReference", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends BroadcastReceiver {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final WeakReference<BadmintonHomeFragment> weakReference;

        public b(@NotNull BadmintonHomeFragment f) {
            Intrinsics.checkNotNullParameter(f, "f");
            this.weakReference = new WeakReference<>(f);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.areEqual("com.heytap.health.action_data_refresh", intent.getAction())) {
                f2b.o("SportsBadminton_BHF", "onReceive: BroadcastAction.ACTION_DATA_REFRESH");
                if (2 == intent.getIntExtra("refresh_type", 0)) {
                    f2b.o("SportsBadminton_BHF", "onReceive: RefreshType.TRACK_DATA");
                    BadmintonHomeFragment badmintonHomeFragment = this.weakReference.get();
                    if (badmintonHomeFragment != null) {
                        BadmintonHomeFragment.INSTANCE.c((BadmintonHomeVM) new ViewModelProvider(badmintonHomeFragment).get(BadmintonHomeVM.class));
                    }
                }
            }
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit t0(final BadmintonHomeFragment badmintonHomeFragment, SportsHomeViewModel it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1570334304, i, -1, "com.heytap.sports.home.frag.badminton.BadmintonHomeFragment.initData.<anonymous> (BadmintonHomeFragment.kt:130)");
        }
        BadmintonHomeVM badmintonHomeVM = badmintonHomeFragment.mViewModel;
        if (badmintonHomeVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            badmintonHomeVM = null;
        }
        MutableLiveData<SportsHomeRecordData> mutableLiveDataT = badmintonHomeVM.t();
        boolean zChangedInstance = composer.changedInstance(badmintonHomeFragment);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function3() { // from class: com.oplus.aiunit.vision.o01
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return BadmintonHomeFragment.u0(this.i, (String) obj, ((Integer) obj2).intValue(), (TrackMetadataStat) obj3);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        h2l.y(2, mutableLiveDataT, (Function3) objRememberedValue, composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit u0(BadmintonHomeFragment badmintonHomeFragment, String str, int i, TrackMetadataStat trackMetadataStat) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(trackMetadataStat, "<unused var>");
        BadmintonHomeVM badmintonHomeVM = badmintonHomeFragment.mViewModel;
        if (badmintonHomeVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            badmintonHomeVM = null;
        }
        SportsHomeRecordData value = badmintonHomeVM.t().getValue();
        if (value != null) {
            pqc.a aVarA = pqc.a().a("moduleid", 7).a("position1", 2);
            Context context = badmintonHomeFragment.getContext();
            pqc.a aVarA2 = aVarA.a("element", context != null ? context.getString(R$string.sports_badminton) : null);
            Context context2 = badmintonHomeFragment.getContext();
            aVarA2.a("sport_card_name", context2 != null ? context2.getString(R$string.sports_index_tab_badminton) : null).b();
            u1.c().a("/sports/RecordDetailsActivity").withString("EXTRA_KEY_RECORD_SPORT", value.b().get(0).getClientDataId()).withInt("EXTRA_KEY_MOVEMENT_TYPE", 31).navigation();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit w0(BadmintonHomeFragment badmintonHomeFragment, SportsHomeViewModel it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1689885757, i, -1, "com.heytap.sports.home.frag.badminton.BadmintonHomeFragment.initData.<anonymous> (BadmintonHomeFragment.kt:165)");
        }
        BadmintonHomeVM badmintonHomeVM = badmintonHomeFragment.mViewModel;
        if (badmintonHomeVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            badmintonHomeVM = null;
        }
        fw6.b(31, badmintonHomeVM.t(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit x0(List list) {
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.sports_home_badminton_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        f2b.c("SportsBadminton_BHF", "initData");
        this.recyclerCardController = new RecyclerCardController(requireContext(), this.recyclerCardLayout);
        this.mViewModel = (BadmintonHomeVM) new ViewModelProvider(this).get(BadmintonHomeVM.class);
        RecyclerCardController recyclerCardController = this.recyclerCardController;
        BadmintonHomeVM badmintonHomeVM = null;
        if (recyclerCardController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerCardController");
            recyclerCardController = null;
        }
        BadmintonHomeVM badmintonHomeVM2 = this.mViewModel;
        if (badmintonHomeVM2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            badmintonHomeVM2 = null;
        }
        wg9 wg9Var = new wg9(badmintonHomeVM2, this);
        com.heytap.health.base.view.recyclercard.a aVarD = rfa.a().d();
        odk.Companion companion = odk.INSTANCE;
        odk odkVarD = odk.Companion.d(companion, false, this, ComposableLambdaKt.composableLambdaInstance(-1570334304, true, new Function3() { // from class: com.oplus.aiunit.vision.l01
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BadmintonHomeFragment.t0(this.i, (SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 1, null);
        BadmintonHomeVM badmintonHomeVM3 = this.mViewModel;
        if (badmintonHomeVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            badmintonHomeVM3 = null;
        }
        recyclerCardController.j(CollectionsKt.listOf((Object[]) new com.heytap.health.base.view.recyclercard.a[]{wg9Var, aVarD, odkVarD, new te9(badmintonHomeVM3), rfa.a().i(), odk.Companion.d(companion, false, this, ComposableLambdaKt.composableLambdaInstance(1689885757, true, new Function3() { // from class: com.oplus.aiunit.vision.m01
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BadmintonHomeFragment.w0(this.i, (SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 1, null)}));
        Companion companion2 = INSTANCE;
        BadmintonHomeVM badmintonHomeVM4 = this.mViewModel;
        if (badmintonHomeVM4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            badmintonHomeVM4 = null;
        }
        companion2.c(badmintonHomeVM4);
        BadmintonHomeVM badmintonHomeVM5 = this.mViewModel;
        if (badmintonHomeVM5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            badmintonHomeVM = badmintonHomeVM5;
        }
        badmintonHomeVM.s().observe(this, new p01(new Function1() { // from class: com.oplus.aiunit.vision.n01
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BadmintonHomeFragment.x0((List) obj);
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        this.recyclerCardLayout = (RecyclerView) g0(R$id.layout_recycler_card);
    }

    @Override // com.heytap.sports.home.frag.SportsBaseFragment
    public boolean n0() {
        return true;
    }

    @Override // com.heytap.sports.home.frag.SportsBaseFragment
    @Nullable
    public View o0() {
        return this.recyclerCardLayout;
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.mReceiver != null) {
            try {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.unregisterReceiver(this.mReceiver);
                }
            } catch (Exception unused) {
                f2b.o("SportsBadminton_BHF", "unregisterReceiver exception");
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null || !parentFragment.getUserVisibleHint()) {
            return;
        }
        Companion companion = INSTANCE;
        BadmintonHomeVM badmintonHomeVM = this.mViewModel;
        if (badmintonHomeVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            badmintonHomeVM = null;
        }
        companion.c(badmintonHomeVM);
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (getActivity() != null) {
            this.mReceiver = new b(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.heytap.health.action_data_refresh");
            orf.a(requireActivity(), this.mReceiver, intentFilter, 4);
        }
    }
}
