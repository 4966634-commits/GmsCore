package com.heytap.sports.home.frag;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.base.view.recyclercard.a;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.home.SportViewModel;
import com.heytap.sports.home.SportsHomeViewModel;
import com.heytap.sports.home.compose.SportsRunComposeKt;
import com.heytap.sports.home.frag.RunningFragment;
import com.heytap.sports.home.util.SportsLinkageWatch;
import com.heytap.sports.move.activity.MovingSettingsActivity;
import com.heytap.sports.move.activity.SetGoalActivity;
import com.oplus.aiunit.vision.SportsHomeGeneralReviewBean;
import com.oplus.aiunit.vision.f0b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ho3;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.odk;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.qfa;
import com.oplus.aiunit.vision.rfa;
import com.oplus.aiunit.vision.sg9;
import com.oplus.aiunit.vision.tic;
import com.oplus.aiunit.vision.uhk;
import com.oplus.aiunit.vision.zde;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 L2\u00020\u00012\u00020\u0002:\u0001MB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0019\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0013J\u0019\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ!\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020 2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020 H\u0014¢\u0006\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R \u00109\u001a\f\u0012\u0006\u0012\u0004\u0018\u000106\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R!\u0010G\u001a\b\u0012\u0004\u0012\u00020B0A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006N"}, d2 = {"Lcom/heytap/sports/home/frag/RunningFragment;", "Lcom/heytap/sports/home/frag/SportsBaseFragment;", "Lcom/heytap/sports/home/util/SportsLinkageWatch$b;", "<init>", "()V", "", "Lcom/heytap/health/base/view/recyclercard/a;", "M0", "()Ljava/util/List;", "", "W0", "V0", "", "location", "c1", "(Z)V", "Landroid/content/Context;", "context", "Z0", "(Landroid/content/Context;)V", "H0", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "onAttach", "Lcom/heytap/sports/home/util/SportsLinkageWatch;", "ins", "d0", "(Lcom/heytap/sports/home/util/SportsLinkageWatch;)V", "r", "", "code", "K", "(ILcom/heytap/sports/home/util/SportsLinkageWatch;)V", "o0", "()Landroid/view/View;", "n0", "()Z", "h0", "()I", "Landroidx/recyclerview/widget/RecyclerView;", "t", "Landroidx/recyclerview/widget/RecyclerView;", "recycleView", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "u", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "cardController", "v", "Lcom/heytap/sports/home/util/SportsLinkageWatch;", "sportsLinkageWatch", "Landroidx/activity/result/ActivityResultLauncher;", "Ljava/lang/Void;", "w", "Landroidx/activity/result/ActivityResultLauncher;", "mResultLauncher", "x", "I", "mSportMode", "Lcom/heytap/sports/home/SportsHomeViewModel;", "y", "Lcom/heytap/sports/home/SportsHomeViewModel;", "model", "Landroidx/compose/runtime/MutableState;", "Lcom/oplus/aiunit/vision/e1l;", "z", "Lkotlin/Lazy;", "G0", "()Landroidx/compose/runtime/MutableState;", "mCoachTipsState", "Lcom/heytap/sports/home/SportViewModel;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/sports/home/SportViewModel;", "sportViewModel", "B", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunningFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningFragment.kt\ncom/heytap/sports/home/frag/RunningFragment\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,308:1\n1225#2,6:309\n1225#2,6:315\n1225#2,6:321\n*S KotlinDebug\n*F\n+ 1 RunningFragment.kt\ncom/heytap/sports/home/frag/RunningFragment\n*L\n108#1:309,6\n119#1:315,6\n134#1:321,6\n*E\n"})
/* loaded from: classes7.dex */
public final class RunningFragment extends SportsBaseFragment implements SportsLinkageWatch.b {

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int C = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public SportViewModel sportViewModel;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public RecyclerView recycleView;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public RecyclerCardController cardController;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public SportsLinkageWatch sportsLinkageWatch;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public ActivityResultLauncher<Void> mResultLauncher;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public SportsHomeViewModel model;

    /* renamed from: x, reason: from kotlin metadata */
    public int mSportMode = 2;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Lazy mCoachTipsState = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ubh
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RunningFragment.U0(this.i);
        }
    });

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/sports/home/frag/RunningFragment$a;", "", "<init>", "()V", "Lcom/heytap/sports/home/frag/RunningFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/sports/home/frag/RunningFragment;", "", "TAG", "Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.home.frag.RunningFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RunningFragment a() {
            RunningFragment runningFragment = new RunningFragment();
            runningFragment.setArguments(new Bundle());
            return runningFragment;
        }

        public Companion() {
        }
    }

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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/sports/home/frag/RunningFragment$c", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements zde.f {
        public final /* synthetic */ boolean b;

        public c(boolean z) {
            this.b = z;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() throws Resources.NotFoundException {
            if (RunningFragment.this.getActivity() == null) {
                f2b.o("RunningFragment", "getActivity() null");
                return;
            }
            if (!this.b || f0b.a(RunningFragment.this.getActivity())) {
                RunningFragment.this.H0(this.b);
                return;
            }
            RunningFragment runningFragment = RunningFragment.this;
            FragmentActivity activity = runningFragment.getActivity();
            Intrinsics.checkNotNull(activity);
            runningFragment.Z0(activity);
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H0(boolean location) {
        MovingGoal movingGoal = new MovingGoal(this.mSportMode);
        if (location) {
            movingGoal.setLocateError(23);
        }
        rfa.a().e(movingGoal);
    }

    public static final Unit I0(RunningFragment runningFragment, Integer num) {
        Intrinsics.checkNotNull(num);
        runningFragment.mSportMode = num.intValue();
        return Unit.INSTANCE;
    }

    public static final Unit L0(RunningFragment runningFragment, Integer num) {
        f2b.o("RunningFragment", "startRunningMoving.observe " + num);
        if (num != null && num.intValue() == 2) {
            SportsHomeViewModel sportsHomeViewModel = runningFragment.model;
            if (sportsHomeViewModel != null) {
                sportsHomeViewModel.P0(2);
            }
        } else {
            if (num == null || num.intValue() != 10) {
                return Unit.INSTANCE;
            }
            SportsHomeViewModel sportsHomeViewModel2 = runningFragment.model;
            if (sportsHomeViewModel2 != null) {
                sportsHomeViewModel2.P0(10);
            }
        }
        runningFragment.d0(runningFragment.sportsLinkageWatch);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit P0(final RunningFragment runningFragment, SportsHomeViewModel it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1336620441, i, -1, "com.heytap.sports.home.frag.RunningFragment.listCard.<anonymous> (RunningFragment.kt:105)");
        }
        boolean zChangedInstance = composer.changedInstance(runningFragment);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.wbh
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RunningFragment.Q0(this.i);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function0 function0 = (Function0) objRememberedValue;
        boolean zChangedInstance2 = composer.changedInstance(runningFragment);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.xbh
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RunningFragment.R0(this.i);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        Function0 function02 = (Function0) objRememberedValue2;
        boolean zChangedInstance3 = composer.changedInstance(runningFragment);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.ybh
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RunningFragment.S0(this.i);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        SportsRunComposeKt.y(it, function0, function02, (Function0) objRememberedValue3, composer, i & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Q0(RunningFragment runningFragment) {
        if (iln.b() && runningFragment.getActivity() != null) {
            tic ticVar = tic.a;
            FragmentActivity fragmentActivityRequireActivity = runningFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            if (!ticVar.e(fragmentActivityRequireActivity, runningFragment.mSportMode)) {
                SportsLinkageWatch sportsLinkageWatch = runningFragment.sportsLinkageWatch;
                Intrinsics.checkNotNull(sportsLinkageWatch);
                SportsLinkageWatch.g(sportsLinkageWatch, false, false, runningFragment.mSportMode, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit R0(RunningFragment runningFragment) {
        if (iln.b()) {
            pqc.a aVarA = pqc.a().a("moduleid", 2).a("position1", 2).a("position2", 4);
            Context context = runningFragment.getContext();
            aVarA.a("sport_card_name", context != null ? context.getString(R$string.sports_index_tab_running) : null).b();
            Intent intent = new Intent(runningFragment.getActivity(), (Class<?>) MovingSettingsActivity.class);
            intent.putExtra("EXTRA_KEY_MOVEMENT_TYPE", runningFragment.mSportMode);
            runningFragment.startActivity(intent);
        }
        return Unit.INSTANCE;
    }

    public static final Unit S0(RunningFragment runningFragment) {
        if (iln.b()) {
            runningFragment.V0();
        }
        return Unit.INSTANCE;
    }

    @Composable
    public static final Unit T0(RunningFragment runningFragment, SportsHomeViewModel it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2096513253, i, -1, "com.heytap.sports.home.frag.RunningFragment.listCard.<anonymous> (RunningFragment.kt:144)");
        }
        rfa.a().k(runningFragment.G0(), it.I(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final MutableState U0(RunningFragment runningFragment) {
        qfa qfaVarA = rfa.a();
        FragmentActivity fragmentActivityRequireActivity = runningFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return qfaVarA.f(fragmentActivityRequireActivity);
    }

    public static final void X0(RunningFragment runningFragment, Void r1) {
        if (runningFragment.getActivity() == null) {
            f2b.o("RunningFragment", "ACTION_LOCATION_SOURCE_SETTINGS getActivity null");
        } else if (f0b.a(runningFragment.getActivity())) {
            runningFragment.H0(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z0(Context context) throws Resources.NotFoundException {
        new COUIAlertDialogBuilder(context).setTitle(R$string.sports_dialog_title_enable_locate).setMessage(R$string.sports_dialog_message_need_locate).setNegativeButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.zbh
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                RunningFragment.a1(dialogInterface, i);
            }
        }).setPositiveButton(com.heytap.health.base.R$string.lib_base_open, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.qbh
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                RunningFragment.b1(this.i, dialogInterface, i);
            }
        }).show();
    }

    public static final void a1(DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public static final void b1(RunningFragment runningFragment, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ActivityResultLauncher<Void> activityResultLauncher = runningFragment.mResultLauncher;
        if (activityResultLauncher != null) {
            activityResultLauncher.launch(null);
        }
        dialog.dismiss();
    }

    private final void c1(boolean location) {
        List<String> listG = rfa.a().g(this.mSportMode);
        if (listG.isEmpty()) {
            H0(false);
        } else {
            new uhk().a((BaseActivity) getActivity(), this.recycleView, listG, new c(location));
        }
    }

    public final MutableState<SportsHomeGeneralReviewBean> G0() {
        return (MutableState) this.mCoachTipsState.getValue();
    }

    @Override // com.heytap.sports.home.util.SportsLinkageWatch.b
    public void K(int code, @Nullable SportsLinkageWatch ins) {
        SportsLinkageWatch sportsLinkageWatch = this.sportsLinkageWatch;
        Intrinsics.checkNotNull(sportsLinkageWatch);
        sportsLinkageWatch.j(code);
    }

    public final List<a> M0() {
        odk.Companion companion = odk.INSTANCE;
        odk odkVarB = companion.b(true, this, ComposableLambdaKt.composableLambdaInstance(1336620441, true, new Function3() { // from class: com.oplus.aiunit.vision.pbh
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return RunningFragment.P0(this.i, (SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }));
        SportsHomeViewModel sportsHomeViewModel = this.model;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sg9 sg9Var = new sg9(sportsHomeViewModel, fragmentActivityRequireActivity);
        odk odkVarB2 = companion.b(true, this, ComposableLambdaKt.composableLambdaInstance(-2096513253, true, new Function3() { // from class: com.oplus.aiunit.vision.rbh
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return RunningFragment.T0(this.i, (SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }));
        qfa qfaVarA = rfa.a();
        SportsHomeViewModel sportsHomeViewModel2 = this.model;
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        return CollectionsKt.listOf((Object[]) new a[]{odkVarB, sg9Var, odkVarB2, qfaVarA.s(sportsHomeViewModel2, fragmentActivityRequireActivity2), companion.b(true, this, ho3.a.b())});
    }

    public final void V0() {
        pqc.a aVarA = pqc.a().a("moduleid", 2).a("position1", 2).a("position2", 6);
        Context context = getContext();
        aVarA.a("sport_card_name", context != null ? context.getString(R$string.sports_index_tab_running) : null).b();
        Intent intent = new Intent(getActivity(), (Class<?>) SetGoalActivity.class);
        intent.putExtra("EXTRA_KEY_MOVEMENT_GOAL", new MovingGoal(this.mSportMode));
        startActivity(intent);
    }

    public final void W0() {
        int i = this.mSportMode;
        if (i == 2) {
            c1(true);
        } else if (i == 10) {
            c1(false);
        }
    }

    @Override // com.heytap.sports.home.util.SportsLinkageWatch.b
    public void d0(@Nullable SportsLinkageWatch ins) {
        W0();
        pqc.a aVarA = pqc.a().a("moduleid", 2).a("position1", 2).a("position2", 5).a("element", 2);
        Context context = getContext();
        aVarA.a("sport_card_name", context != null ? context.getString(R$string.sports_index_tab_running) : null).b();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.sports_fragment_running2;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.sportsLinkageWatch = new SportsLinkageWatch(contextRequireContext, this);
        SportsHomeViewModel sportsHomeViewModel = this.model;
        if (sportsHomeViewModel != null) {
            sportsHomeViewModel.x0().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.sbh
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RunningFragment.I0(this.i, (Integer) obj);
                }
            }));
        }
        SportViewModel sportViewModel = this.sportViewModel;
        if (sportViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sportViewModel");
            sportViewModel = null;
        }
        sportViewModel.n().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.tbh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RunningFragment.L0(this.i, (Integer) obj);
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.model = (SportsHomeViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SportsHomeViewModel.class);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.sportViewModel = (SportViewModel) new ViewModelProvider(fragmentActivityRequireActivity2).get(SportViewModel.class);
        this.recycleView = (RecyclerView) g0(R$id.sports_running_keep_recycle);
        RecyclerCardController recyclerCardController = new RecyclerCardController(requireContext(), this.recycleView);
        this.cardController = recyclerCardController;
        Intrinsics.checkNotNull(recyclerCardController);
        recyclerCardController.j(M0());
    }

    @Override // com.heytap.sports.home.frag.SportsBaseFragment
    public boolean n0() {
        return true;
    }

    @Override // com.heytap.sports.home.frag.SportsBaseFragment
    @Nullable
    public View o0() {
        f2b.c("RunningFragment", "scrollview | mScrollView = " + this.recycleView);
        return this.recycleView;
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mResultLauncher = registerForActivityResult(new ActivityResultContract<Void, Void>() { // from class: com.heytap.sports.home.frag.RunningFragment.onAttach.1
            @Override // androidx.activity.result.contract.ActivityResultContract
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void parseResult(int resultCode, Intent intent) {
                return null;
            }

            @Override // androidx.activity.result.contract.ActivityResultContract
            public Intent createIntent(Context context2, Void input) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            }
        }, new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.vbh
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                RunningFragment.X0(this.a, (Void) obj);
            }
        });
    }

    @Override // com.heytap.sports.home.util.SportsLinkageWatch.b
    public void r(@Nullable SportsLinkageWatch ins) {
        int i = this.mSportMode;
        int i2 = i == 2 ? 13 : i == 10 ? 14 : -1;
        f2b.o("RunningFragment", "sportType:" + i2);
        SportsLinkageWatch sportsLinkageWatch = this.sportsLinkageWatch;
        Intrinsics.checkNotNull(sportsLinkageWatch);
        SportsLinkageWatch.i(sportsLinkageWatch, i2, 0, 0, 6, null);
        pqc.a aVarA = pqc.a().a("moduleid", 2).a("position1", 2).a("position2", 5).a("element", 1);
        Context context = getContext();
        aVarA.a("sport_card_name", context != null ? context.getString(R$string.sports_index_tab_running) : null).b();
    }
}
