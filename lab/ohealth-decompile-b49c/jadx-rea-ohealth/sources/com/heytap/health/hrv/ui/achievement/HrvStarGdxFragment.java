package com.heytap.health.hrv.ui.achievement;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.badlogic.gdx.backends.android.AndroidFragmentApplication;
import com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.gdxui.stars.StarsGdxRender;
import com.heytap.health.hrv.R$id;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.ui.achievement.HrvStarGdxFragment;
import com.heytap.health.hrv.viewmodel.AchievementVM;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ja0;
import com.oplus.aiunit.vision.n4l;
import com.platform.account.webview.constant.Constants;
import java.io.Serializable;
import java.time.LocalDate;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n*\u0001/\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0003R\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u001f\u001a\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/HrvStarGdxFragment;", "Lcom/badlogic/gdx/backends/android/AndroidFragmentApplication;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "onPause", "onDestroyView", "onStop", "", "reason", "F0", "(Ljava/lang/String;)V", "", "M0", "()Z", "L0", "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "y", "Lkotlin/Lazy;", "D0", "()Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "viewModel", "Lcom/badlogic/gdx/backends/android/surfaceview/GLSurfaceView20;", "z", "Lcom/badlogic/gdx/backends/android/surfaceview/GLSurfaceView20;", "glSurfaceView20", "Landroid/widget/FrameLayout;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/widget/FrameLayout;", "frameLayout", "Ljava/time/LocalDate;", "B", "Ljava/time/LocalDate;", "mLocalDate", "com/heytap/health/hrv/ui/achievement/HrvStarGdxFragment$b", "C", "Lcom/heytap/health/hrv/ui/achievement/HrvStarGdxFragment$b;", "callback", "Lcom/heytap/health/gdxui/stars/StarsGdxRender;", "D", "B0", "()Lcom/heytap/health/gdxui/stars/StarsGdxRender;", "game", ExifInterface.LONGITUDE_EAST, "Z", "nudgePending", UserInfo.SEX_FEMALE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvStarGdxFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvStarGdxFragment.kt\ncom/heytap/health/hrv/ui/achievement/HrvStarGdxFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,228:1\n172#2,9:229\n*S KotlinDebug\n*F\n+ 1 HrvStarGdxFragment.kt\ncom/heytap/health/hrv/ui/achievement/HrvStarGdxFragment\n*L\n47#1:229,9\n*E\n"})
/* loaded from: classes10.dex */
public final class HrvStarGdxFragment extends AndroidFragmentApplication {

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int G = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public FrameLayout frameLayout;

    /* renamed from: B, reason: from kotlin metadata */
    public LocalDate mLocalDate;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final b callback = new b();

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy game = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lk9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HrvStarGdxFragment.A0(this.i);
        }
    });

    /* renamed from: E, reason: from kotlin metadata */
    public boolean nudgePending;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel;

    /* renamed from: z, reason: from kotlin metadata */
    public GLSurfaceView20 glSurfaceView20;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/HrvStarGdxFragment$a;", "", "<init>", "()V", "Ljava/time/LocalDate;", "localDate", "Lcom/heytap/health/hrv/ui/achievement/HrvStarGdxFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)Lcom/heytap/health/hrv/ui/achievement/HrvStarGdxFragment;", "", "TAG", "Ljava/lang/String;", "", "SCREEN_WIDTH", "I", "SCREEN_HEIGHT", "TEXT_PX", "TEXT_HORIZONTAL_MARGIN", "PNG_QUALITY", "FIRST_BG_DELAY", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.hrv.ui.achievement.HrvStarGdxFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final HrvStarGdxFragment a(@NotNull LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "localDate");
            Bundle bundle = new Bundle();
            bundle.putSerializable("LOCAL_DATE", localDate);
            HrvStarGdxFragment hrvStarGdxFragment = new HrvStarGdxFragment();
            hrvStarGdxFragment.setArguments(bundle);
            return hrvStarGdxFragment;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\f"}, d2 = {"com/heytap/health/hrv/ui/achievement/HrvStarGdxFragment$b", "Lcom/oplus/aiunit/vision/n4l;", "", "success", "", "b", "(Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "", "I", "firstBg", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements n4l {

        /* renamed from: a, reason: from kotlin metadata */
        public int firstBg = 5;

        @Override // com.oplus.aiunit.vision.n4l
        public void a() {
        }

        @Override // com.oplus.aiunit.vision.n4l
        public void b(boolean success) {
            int i = this.firstBg;
            if (i > 0) {
                this.firstBg = i - 1;
            }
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

    public HrvStarGdxFragment() {
        final Function0 function0 = null;
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(AchievementVM.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.hrv.ui.achievement.HrvStarGdxFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                ViewModelStore store = this.requireActivity().getStore();
                Intrinsics.checkNotNullExpressionValue(store, "requireActivity().viewModelStore");
                return store;
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.hrv.ui.achievement.HrvStarGdxFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = function0;
                if (function02 != null && (creationExtras = (CreationExtras) function02.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.hrv.ui.achievement.HrvStarGdxFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    public static final StarsGdxRender A0(HrvStarGdxFragment hrvStarGdxFragment) {
        return new StarsGdxRender(1.43f, hrvStarGdxFragment.callback);
    }

    public static final void G0(HrvStarGdxFragment hrvStarGdxFragment) {
        hrvStarGdxFragment.nudgePending = false;
        if (hrvStarGdxFragment.isAdded()) {
            GLSurfaceView20 gLSurfaceView20 = hrvStarGdxFragment.glSurfaceView20;
            if (gLSurfaceView20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glSurfaceView20");
                gLSurfaceView20 = null;
            }
            gLSurfaceView20.setVisibility(0);
        }
    }

    public static final void H0(HrvStarGdxFragment hrvStarGdxFragment) {
        hrvStarGdxFragment.F0("firstLayout");
    }

    public static final Unit I0(HrvStarGdxFragment hrvStarGdxFragment, Pair pair) {
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        hrvStarGdxFragment.B0().k(iIntValue, iIntValue2);
        if (iIntValue == 0 && iIntValue2 == 0 && hrvStarGdxFragment.B0().getNoStarPixmap() == null) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new HrvStarGdxFragment$onViewCreated$2$1(null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public final StarsGdxRender B0() {
        return (StarsGdxRender) this.game.getValue();
    }

    public final AchievementVM D0() {
        return (AchievementVM) this.viewModel.getValue();
    }

    public final void F0(String reason) {
        if (!isAdded() || getView() == null || this.nudgePending) {
            return;
        }
        GLSurfaceView20 gLSurfaceView20 = this.glSurfaceView20;
        GLSurfaceView20 gLSurfaceView202 = null;
        if (gLSurfaceView20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glSurfaceView20");
            gLSurfaceView20 = null;
        }
        Surface surface = gLSurfaceView20.getHolder().getSurface();
        if (surface == null || !surface.isValid()) {
            this.nudgePending = true;
            f2b.o("HrvStarGdxFragment", "nudgeSurface(" + reason + ")");
            GLSurfaceView20 gLSurfaceView203 = this.glSurfaceView20;
            if (gLSurfaceView203 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glSurfaceView20");
                gLSurfaceView203 = null;
            }
            gLSurfaceView203.setVisibility(4);
            GLSurfaceView20 gLSurfaceView204 = this.glSurfaceView20;
            if (gLSurfaceView204 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glSurfaceView20");
            } else {
                gLSurfaceView202 = gLSurfaceView204;
            }
            gLSurfaceView202.post(new Runnable() { // from class: com.oplus.aiunit.vision.mk9
                @Override // java.lang.Runnable
                public final void run() {
                    HrvStarGdxFragment.G0(this.i);
                }
            });
        }
    }

    public final void L0() {
        if (ec8.a != this) {
            return;
        }
        ec8.a = null;
        ec8.b = null;
        ec8.c = null;
        ec8.d = null;
        ec8.e = null;
        ec8.f = null;
        ec8.g = null;
        ec8.h = null;
        ec8.i = null;
    }

    public final boolean M0() {
        FragmentActivity activity = getActivity();
        if ((activity != null && activity.isFinishing()) || isRemoving()) {
            return true;
        }
        for (Fragment parentFragment = getParentFragment(); parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment.isRemoving()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        f2b.o("HrvStarGdxFragment", "onCreateView()");
        t0(3);
        Bundle arguments = getArguments();
        GLSurfaceView20 gLSurfaceView20 = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("LOCAL_DATE") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.time.LocalDate");
        this.mLocalDate = (LocalDate) serializable;
        StarsGdxRender starsGdxRenderB0 = B0();
        ja0 ja0Var = new ja0();
        ja0Var.t = true;
        ja0Var.g = 2;
        ja0Var.k = false;
        ja0Var.i = true;
        ja0Var.s = false;
        Unit unit = Unit.INSTANCE;
        View viewQ0 = q0(starsGdxRenderB0, ja0Var);
        Intrinsics.checkNotNull(viewQ0, "null cannot be cast to non-null type com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20");
        GLSurfaceView20 gLSurfaceView202 = (GLSurfaceView20) viewQ0;
        this.glSurfaceView20 = gLSurfaceView202;
        if (gLSurfaceView202 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glSurfaceView20");
            gLSurfaceView202 = null;
        }
        gLSurfaceView202.onPause();
        View viewInflate = inflater.inflate(R$layout.health_hrv_gdx_fragment, container, false);
        View viewFindViewById = viewInflate.findViewById(R$id.fl_gdx);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.frameLayout = (FrameLayout) viewFindViewById;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = this.frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("frameLayout");
            frameLayout = null;
        }
        GLSurfaceView20 gLSurfaceView203 = this.glSurfaceView20;
        if (gLSurfaceView203 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glSurfaceView20");
        } else {
            gLSurfaceView20 = gLSurfaceView203;
        }
        frameLayout.addView(gLSurfaceView20, layoutParams);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.nudgePending = false;
        super.onDestroyView();
    }

    @Override // com.badlogic.gdx.backends.android.AndroidFragmentApplication, androidx.fragment.app.Fragment
    public void onPause() {
        f2b.o("HrvStarGdxFragment", "onPause()");
        boolean zM0 = M0();
        super.onPause();
        if (zM0) {
            L0();
        }
    }

    @Override // com.badlogic.gdx.backends.android.AndroidFragmentApplication, androidx.fragment.app.Fragment
    public void onResume() {
        f2b.o("HrvStarGdxFragment", "onResume()");
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        f2b.o("HrvStarGdxFragment", "onStop()");
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        GLSurfaceView20 gLSurfaceView20 = null;
        this.i.p().setOnGenericMotionListener(null);
        GLSurfaceView20 gLSurfaceView202 = this.glSurfaceView20;
        if (gLSurfaceView202 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glSurfaceView20");
        } else {
            gLSurfaceView20 = gLSurfaceView202;
        }
        gLSurfaceView20.post(new Runnable() { // from class: com.oplus.aiunit.vision.jk9
            @Override // java.lang.Runnable
            public final void run() {
                HrvStarGdxFragment.H0(this.i);
            }
        });
        D0().R().observe(requireActivity(), new c(new Function1() { // from class: com.oplus.aiunit.vision.kk9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HrvStarGdxFragment.I0(this.i, (Pair) obj);
            }
        }));
    }
}
