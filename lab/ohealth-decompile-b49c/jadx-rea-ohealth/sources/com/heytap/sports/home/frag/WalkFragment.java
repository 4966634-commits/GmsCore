package com.heytap.sports.home.frag;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.home.SportViewModel;
import com.heytap.sports.home.SportsHomeViewModel;
import com.heytap.sports.home.compose.SportsWalkComposeKt;
import com.heytap.sports.home.frag.WalkFragment;
import com.heytap.sports.home.util.SportsLinkageWatch;
import com.heytap.sports.move.activity.MovingSettingsActivity;
import com.heytap.sports.move.activity.SetGoalActivity;
import com.heytap.sports.move.moving.MovingActivity;
import com.oplus.aiunit.vision.SportsHomeRecordData;
import com.oplus.aiunit.vision.f0b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.odk;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rfa;
import com.oplus.aiunit.vision.tic;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.uhk;
import com.oplus.aiunit.vision.zde;
import java.util.List;
import kotlin.Function;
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
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001;B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u0019\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ!\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010\u0004J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\rR\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R \u00109\u001a\f\u0012\u0006\u0012\u0004\u0018\u000106\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/heytap/sports/home/frag/WalkFragment;", "Lcom/heytap/sports/home/frag/SportsBaseFragment;", "Lcom/heytap/sports/home/util/SportsLinkageWatch$b;", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/odk;", "G0", "()Ljava/util/List;", "Landroid/content/Context;", "context", "", "S0", "(Landroid/content/Context;)V", "onAttach", "Landroid/view/View;", "o0", "()Landroid/view/View;", "", "n0", "()Z", "", "h0", "()I", "view", "initView", "(Landroid/view/View;)V", "initData", "Lcom/heytap/sports/home/util/SportsLinkageWatch;", "ins", "d0", "(Lcom/heytap/sports/home/util/SportsLinkageWatch;)V", "r", "code", "K", "(ILcom/heytap/sports/home/util/SportsLinkageWatch;)V", "W0", "V0", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "t", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "cardController", "Landroidx/recyclerview/widget/RecyclerView;", "u", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerCardLayout", "v", "Lcom/heytap/sports/home/util/SportsLinkageWatch;", "sportsLinkageWatch", "Lcom/heytap/sports/home/SportViewModel;", "w", "Lcom/heytap/sports/home/SportViewModel;", "sportViewModel", "Landroidx/activity/result/ActivityResultLauncher;", "Ljava/lang/Void;", "x", "Landroidx/activity/result/ActivityResultLauncher;", "mResultLauncher", "y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkFragment.kt\ncom/heytap/sports/home/frag/WalkFragment\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,257:1\n1225#2,6:258\n1225#2,6:264\n1225#2,6:270\n1225#2,6:276\n*S KotlinDebug\n*F\n+ 1 WalkFragment.kt\ncom/heytap/sports/home/frag/WalkFragment\n*L\n121#1:258,6\n128#1:264,6\n145#1:270,6\n168#1:276,6\n*E\n"})
/* loaded from: classes7.dex */
public final class WalkFragment extends SportsBaseFragment implements SportsLinkageWatch.b {

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int z = 8;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public RecyclerCardController cardController;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public RecyclerView recyclerCardLayout;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public SportsLinkageWatch sportsLinkageWatch;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public SportViewModel sportViewModel;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public ActivityResultLauncher<Void> mResultLauncher;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/sports/home/frag/WalkFragment$a;", "", "<init>", "()V", "Lcom/heytap/sports/home/frag/WalkFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/sports/home/frag/WalkFragment;", "", "TAG", "Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.home.frag.WalkFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WalkFragment a() {
            WalkFragment walkFragment = new WalkFragment();
            walkFragment.setArguments(new Bundle());
            return walkFragment;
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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/sports/home/frag/WalkFragment$c", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements zde.f {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() throws Resources.NotFoundException {
            if (WalkFragment.this.getActivity() == null) {
                f2b.o("WalkFragment", "getActivity() null");
                return;
            }
            if (f0b.a(WalkFragment.this.getActivity())) {
                WalkFragment walkFragment = WalkFragment.this;
                Context context = walkFragment.getContext();
                Intrinsics.checkNotNull(context);
                walkFragment.V0(context);
                return;
            }
            WalkFragment walkFragment2 = WalkFragment.this;
            Context context2 = walkFragment2.getContext();
            Intrinsics.checkNotNull(context2);
            walkFragment2.S0(context2);
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public static final Unit F0(WalkFragment walkFragment, int i) {
        f2b.o("WalkFragment", "startWalkMoving.observe " + i);
        if (1 != i) {
            return Unit.INSTANCE;
        }
        walkFragment.d0(walkFragment.sportsLinkageWatch);
        return Unit.INSTANCE;
    }

    private final List<odk> G0() {
        odk.Companion companion = odk.INSTANCE;
        return CollectionsKt.listOf((Object[]) new odk[]{companion.b(true, this, ComposableLambdaKt.composableLambdaInstance(-1567686837, true, new Function3() { // from class: com.oplus.aiunit.vision.lro
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return WalkFragment.L0(this.i, (SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        })), odk.Companion.d(companion, false, this, ComposableLambdaKt.composableLambdaInstance(-281204532, true, new Function3() { // from class: com.oplus.aiunit.vision.mro
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return WalkFragment.H0(this.i, (SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 1, null)});
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit H0(final WalkFragment walkFragment, SportsHomeViewModel vm, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-281204532, i, -1, "com.heytap.sports.home.frag.WalkFragment.listCard.<anonymous> (WalkFragment.kt:167)");
        }
        MutableLiveData<SportsHomeRecordData> mutableLiveDataC0 = vm.c0();
        boolean zChangedInstance = composer.changedInstance(walkFragment);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function3() { // from class: com.oplus.aiunit.vision.sro
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return WalkFragment.I0(this.i, (String) obj, ((Integer) obj2).intValue(), (TrackMetadataStat) obj3);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        SportsWalkComposeKt.p(mutableLiveDataC0, (Function3) objRememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit I0(WalkFragment walkFragment, String title, int i, TrackMetadataStat record) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(record, "record");
        FragmentActivity activity = walkFragment.getActivity();
        if (activity != null) {
            pqc.a().a("moduleid", 15).a("position1", Integer.valueOf(i + 2)).c("element", title);
            if (TextUtils.isEmpty(record.getClientDataId())) {
                f2b.o("WalkFragment", "onBindViewHolder: data exception ");
            } else {
                u1.c().a("/sports/RecordDetailsActivity").withString("EXTRA_KEY_RECORD_SPORT", record.getClientDataId()).withInt("EXTRA_KEY_MOVEMENT_TYPE", record.getSportMode()).navigation(activity, record.getSportMode());
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit L0(final WalkFragment walkFragment, SportsHomeViewModel it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1567686837, i, -1, "com.heytap.sports.home.frag.WalkFragment.listCard.<anonymous> (WalkFragment.kt:117)");
        }
        MutableLiveData<Long> mutableLiveDataQ = it.Q();
        MutableLiveData<Boolean> mutableLiveDataZ0 = it.z0();
        boolean zChangedInstance = composer.changedInstance(walkFragment);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.pro
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WalkFragment.M0(this.i);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function0 function0 = (Function0) objRememberedValue;
        boolean zChangedInstance2 = composer.changedInstance(walkFragment);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.qro
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WalkFragment.P0(this.i);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        Function0 function02 = (Function0) objRememberedValue2;
        boolean zChangedInstance3 = composer.changedInstance(walkFragment);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.rro
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WalkFragment.Q0(this.i);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        SportsWalkComposeKt.k(mutableLiveDataQ, mutableLiveDataZ0, function0, function02, (Function0) objRememberedValue3, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit M0(WalkFragment walkFragment) {
        SportsLinkageWatch sportsLinkageWatch;
        if (iln.b() && walkFragment.getActivity() != null) {
            tic ticVar = tic.a;
            FragmentActivity fragmentActivityRequireActivity = walkFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            if (!ticVar.e(fragmentActivityRequireActivity, 1) && (sportsLinkageWatch = walkFragment.sportsLinkageWatch) != null) {
                SportsLinkageWatch.g(sportsLinkageWatch, false, false, 1, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit P0(WalkFragment walkFragment) {
        if (iln.b()) {
            pqc.a().a("moduleid", 2).a("position1", 5).a("position2", 2).a("sport_card_name", walkFragment.getString(R$string.sports_index_tab_walk)).b();
            Intent intent = new Intent(walkFragment.getActivity(), (Class<?>) MovingSettingsActivity.class);
            intent.putExtra("EXTRA_KEY_MOVEMENT_TYPE", 1);
            walkFragment.startActivity(intent);
        }
        return Unit.INSTANCE;
    }

    public static final Unit Q0(WalkFragment walkFragment) {
        if (iln.b()) {
            pqc.a().a("moduleid", 2).a("position1", 5).a("position2", 4).a("sport_card_name", walkFragment.getString(R$string.sports_index_tab_walk)).b();
            Intent intent = new Intent(walkFragment.getActivity(), (Class<?>) SetGoalActivity.class);
            intent.putExtra("EXTRA_KEY_MOVEMENT_GOAL", new MovingGoal(1));
            walkFragment.startActivity(intent);
        }
        return Unit.INSTANCE;
    }

    public static final void R0(WalkFragment walkFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (walkFragment.getActivity() == null) {
            f2b.o("WalkFragment", "ACTION_LOCATION_SOURCE_SETTINGS getActivity null");
        } else if (f0b.a(walkFragment.getActivity())) {
            FragmentActivity fragmentActivityRequireActivity = walkFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            walkFragment.V0(fragmentActivityRequireActivity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S0(Context context) throws Resources.NotFoundException {
        new COUIAlertDialogBuilder(context).setTitle(R$string.sports_dialog_title_enable_locate).setMessage(R$string.sports_dialog_message_need_locate).setNegativeButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.tro
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WalkFragment.T0(dialogInterface, i);
            }
        }).setPositiveButton(com.heytap.health.base.R$string.lib_base_open, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.uro
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WalkFragment.U0(this.i, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public static final void U0(WalkFragment walkFragment, DialogInterface dialogInterface, int i) {
        ActivityResultLauncher<Void> activityResultLauncher = walkFragment.mResultLauncher;
        if (activityResultLauncher != null) {
            activityResultLauncher.launch(null);
        }
        dialogInterface.dismiss();
    }

    @Override // com.heytap.sports.home.util.SportsLinkageWatch.b
    public void K(int code, @Nullable SportsLinkageWatch ins) {
        SportsLinkageWatch sportsLinkageWatch = this.sportsLinkageWatch;
        if (sportsLinkageWatch != null) {
            sportsLinkageWatch.j(code);
        }
    }

    public final void V0(Context context) {
        Intent intent = new Intent(context, (Class<?>) MovingActivity.class);
        MovingGoal movingGoal = new MovingGoal(1);
        movingGoal.setLocateError(23);
        intent.putExtra("EXTRA_KEY_MOVEMENT_GOAL", movingGoal);
        startActivity(intent);
    }

    public final void W0() {
        new uhk().a((BaseActivity) getActivity(), this.recyclerCardLayout, rfa.a().g(1), new c());
    }

    @Override // com.heytap.sports.home.util.SportsLinkageWatch.b
    public void d0(@Nullable SportsLinkageWatch ins) {
        W0();
        pqc.a aVarA = pqc.a().a("moduleid", 2).a("position1", 5).a("position2", 3).a("element", 2);
        Context context = getContext();
        aVarA.a("sport_card_name", context != null ? context.getString(R$string.sports_index_tab_walk) : null).b();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.sports_home_walk_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        OLiveData<Integer> oLiveDataO;
        SportViewModel sportViewModel = this.sportViewModel;
        if (sportViewModel == null || (oLiveDataO = sportViewModel.o()) == null) {
            return;
        }
        oLiveDataO.observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.oro
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WalkFragment.F0(this.i, ((Integer) obj).intValue());
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        this.recyclerCardLayout = (RecyclerView) g0(R$id.recycler_card_layout);
        RecyclerCardController recyclerCardController = new RecyclerCardController(requireContext(), this.recyclerCardLayout);
        this.cardController = recyclerCardController;
        Intrinsics.checkNotNull(recyclerCardController);
        recyclerCardController.j(G0());
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.sportViewModel = (SportViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SportViewModel.class);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.sportsLinkageWatch = new SportsLinkageWatch(contextRequireContext, this);
    }

    @Override // com.heytap.sports.home.frag.SportsBaseFragment
    public boolean n0() {
        return false;
    }

    @Override // com.heytap.sports.home.frag.SportsBaseFragment
    @Nullable
    public View o0() {
        return this.recyclerCardLayout;
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mResultLauncher = registerForActivityResult(new ActivityResultContract<Void, Unit>() { // from class: com.heytap.sports.home.frag.WalkFragment.onAttach.1
            public void a(int resultCode, Intent intent) {
            }

            @Override // androidx.activity.result.contract.ActivityResultContract
            public /* bridge */ /* synthetic */ Unit parseResult(int i, Intent intent) {
                a(i, intent);
                return Unit.INSTANCE;
            }

            @Override // androidx.activity.result.contract.ActivityResultContract
            public Intent createIntent(Context context2, Void input) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            }
        }, new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.nro
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                WalkFragment.R0(this.a, (Unit) obj);
            }
        });
    }

    @Override // com.heytap.sports.home.util.SportsLinkageWatch.b
    public void r(@Nullable SportsLinkageWatch ins) {
        SportsLinkageWatch sportsLinkageWatch = this.sportsLinkageWatch;
        if (sportsLinkageWatch != null) {
            SportsLinkageWatch.i(sportsLinkageWatch, 1, 0, 0, 6, null);
        }
        pqc.a aVarA = pqc.a().a("moduleid", 2).a("position1", 5).a("position2", 3).a("element", 1);
        Context context = getContext();
        aVarA.a("sport_card_name", context != null ? context.getString(R$string.sports_index_tab_running) : null).b();
    }
}
