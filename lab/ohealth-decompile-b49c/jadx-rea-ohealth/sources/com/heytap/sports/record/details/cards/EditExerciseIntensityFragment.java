package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import com.heytap.health.base.R$id;
import com.heytap.health.base.ui.dialog.HealthToolbarPanelFragment;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.cards.EditExerciseIntensityFragment;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.ExerciseIntensityRecordState;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.vr5;
import com.platform.account.webview.constant.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0017\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/sports/record/details/cards/EditExerciseIntensityFragment;", "Lcom/heytap/health/base/ui/dialog/HealthToolbarPanelFragment;", "<init>", "()V", "", Constants.JS_ACTION_ON_RESUME, "onPause", "Landroid/view/View;", "panelView", "initView", "(Landroid/view/View;)V", "", "touchIndex", "I", "Landroid/view/MenuItem;", "doneMenuItem", "Landroid/view/MenuItem;", "Lcom/heytap/sports/record/details/vm/SportRecordViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/heytap/sports/record/details/vm/SportRecordViewModel;", "viewModel", "com/heytap/sports/record/details/cards/EditExerciseIntensityFragment$deviceConnListener$1", "deviceConnListener", "Lcom/heytap/sports/record/details/cards/EditExerciseIntensityFragment$deviceConnListener$1;", "Lcom/oplus/aiunit/vision/g47;", "getRecordEditState", "()Lcom/oplus/aiunit/vision/g47;", "recordEditState", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseIntensityCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseIntensityCard.kt\ncom/heytap/sports/record/details/cards/EditExerciseIntensityFragment\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1001:1\n1225#2,6:1002\n1225#2,6:1008\n*S KotlinDebug\n*F\n+ 1 ExerciseIntensityCard.kt\ncom/heytap/sports/record/details/cards/EditExerciseIntensityFragment\n*L\n869#1:1002,6\n885#1:1008,6\n*E\n"})
/* loaded from: classes7.dex */
public final class EditExerciseIntensityFragment extends HealthToolbarPanelFragment {
    public static final int $stable = 8;

    @Nullable
    private MenuItem doneMenuItem;
    private int touchIndex = -1;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.tr6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EditExerciseIntensityFragment.viewModel_delegate$lambda$0(this.i);
        }
    });

    @NotNull
    private final EditExerciseIntensityFragment$deviceConnListener$1 deviceConnListener = new vr5() { // from class: com.heytap.sports.record.details.cards.EditExerciseIntensityFragment$deviceConnListener$1
        @Override // com.oplus.aiunit.vision.vr5
        public void M6(UserDeviceInfo info, int state) {
            Intrinsics.checkNotNullParameter(info, "info");
            if (this.i.getRecordEditState().getIsThirdPartyTaycanRecord()) {
                return;
            }
            f2b.o("ExerciseIntensityCard", "conn stat changed state(" + state + ")");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.i), null, null, new EditExerciseIntensityFragment$deviceConnListener$1$notifyConnectionState$1(this.i, this.i.getViewModel().N().getValue(), null), 3, null);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public final ExerciseIntensityRecordState getRecordEditState() {
        return getViewModel().O().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SportRecordViewModel getViewModel() {
        return (SportRecordViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initView$lambda$2$lambda$1(EditExerciseIntensityFragment editExerciseIntensityFragment, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("ExerciseIntensityCard", "edit click complete!");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(editExerciseIntensityFragment), null, null, new EditExerciseIntensityFragment$initView$1$1$1(editExerciseIntensityFragment, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit initView$lambda$7(final EditExerciseIntensityFragment editExerciseIntensityFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1703387087, i, -1, "com.heytap.sports.record.details.cards.EditExerciseIntensityFragment.initView.<anonymous> (ExerciseIntensityCard.kt:866)");
            }
            MutableState<ExerciseIntensity> mutableStateN = editExerciseIntensityFragment.getViewModel().N();
            boolean zChangedInstance = composer.changedInstance(editExerciseIntensityFragment);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.ur6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditExerciseIntensityFragment.initView$lambda$7$lambda$4$lambda$3(this.i, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(editExerciseIntensityFragment);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.vr6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditExerciseIntensityFragment.initView$lambda$7$lambda$6$lambda$5(this.i, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ExerciseIntensityCardKt.E(mutableStateN, function1, (Function1) objRememberedValue2, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7$lambda$4$lambda$3(EditExerciseIntensityFragment editExerciseIntensityFragment, int i) {
        editExerciseIntensityFragment.touchIndex = i;
        f2b.o("ExerciseIntensityCard", "edit intensity!");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(editExerciseIntensityFragment), null, null, new EditExerciseIntensityFragment$initView$2$1$1$1(editExerciseIntensityFragment, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7$lambda$6$lambda$5(EditExerciseIntensityFragment editExerciseIntensityFragment, boolean z) {
        Fragment parentFragment = editExerciseIntensityFragment.getParentFragment();
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = parentFragment instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) parentFragment : null;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.setDraggable(!z);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SportRecordViewModel viewModel_delegate$lambda$0(EditExerciseIntensityFragment editExerciseIntensityFragment) {
        FragmentActivity fragmentActivityRequireActivity = editExerciseIntensityFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (SportRecordViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SportRecordViewModel.class);
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) {
        Context contextRequireContext;
        Menu menu;
        MenuItem menuItemFindItem;
        String string = getString(R$string.sports_exercise_intensity_card_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setTitle(string);
        COUIToolbar toolbar = getToolbar();
        if (toolbar != null && (menu = toolbar.getMenu()) != null && (menuItemFindItem = menu.findItem(R$id.add)) != null) {
            this.doneMenuItem = menuItemFindItem;
            menuItemFindItem.setTitle(com.heytap.health.health_base.R$string.health_base_finish);
            menuItemFindItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.wr6
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    return EditExerciseIntensityFragment.initView$lambda$2$lambda$1(this.i, menuItem);
                }
            });
        }
        if (panelView == null || (contextRequireContext = panelView.getContext()) == null) {
            contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        }
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        View contentView = getContentView();
        Intrinsics.checkNotNull(contentView, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) contentView).addView(composeView);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1703387087, true, new Function2() { // from class: com.oplus.aiunit.vision.xr6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return EditExerciseIntensityFragment.initView$lambda$7(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        f2b.o("ExerciseIntensityCard", "removeDeviceConnectListener");
        lo4.managerApi.B(this.deviceConnListener);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getRecordEditState().getIsThirdPartyTaycanRecord()) {
            return;
        }
        f2b.o("ExerciseIntensityCard", "addDeviceConnectListener");
        lo4.managerApi.q(this.deviceConnListener);
    }
}
