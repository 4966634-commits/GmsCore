package com.oplus.aiunit.vision;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.dialog.BaseCOUIBottomSheetDialog;
import com.heytap.health.devicemanager.api.WatchPairService;
import com.heytap.health.step.R$array;
import com.heytap.health.step.detail.viewmodel.StepGoalViewModel;
import com.heytap.health.ui.widget.listselector.BaseSelectPicker;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 #2\u00020\u0001:\u0002\u0010\u0015B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/tcl;", "", "Lcom/heytap/health/base/base/BaseActivity;", "activity", "Lkotlin/Function1;", "", "", "onQueryGoalSuccess", "<init>", "(Lcom/heytap/health/base/base/BaseActivity;Lkotlin/jvm/functions/Function1;)V", "setGoalSuccess", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function1;)V", "selectGoal", "j", "(ILkotlin/jvm/functions/Function1;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/base/base/BaseActivity;", "getActivity", "()Lcom/heytap/health/base/base/BaseActivity;", "Lcom/heytap/health/step/detail/viewmodel/StepGoalViewModel;", "b", "Lcom/heytap/health/step/detail/viewmodel/StepGoalViewModel;", "viewModel", "Lcom/heytap/health/devicemanager/api/WatchPairService;", "c", "Lcom/heytap/health/devicemanager/api/WatchPairService;", "watchPairService", "d", "I", CmcdData.STREAMING_FORMAT_HLS, "()I", "setStepGoal", "(I)V", "stepGoal", "e", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class tcl {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final BaseActivity activity;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public StepGoalViewModel viewModel;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final WatchPairService watchPairService;

    /* renamed from: d, reason: from kotlin metadata */
    public int stepGoal;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/tcl$b;", "Landroidx/lifecycle/Observer;", "", "Lkotlin/Function1;", "", "", "setGoalSuccess", "<init>", "(Lcom/oplus/aiunit/vision/tcl;Lkotlin/jvm/functions/Function1;)V", "value", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function1;", "getSetGoalSuccess", "()Lkotlin/jvm/functions/Function1;", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b implements Observer<String> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final Function1<Integer, Unit> setGoalSuccess;
        public final /* synthetic */ tcl j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull tcl tclVar, Function1<? super Integer, Unit> setGoalSuccess) {
            Intrinsics.checkNotNullParameter(setGoalSuccess, "setGoalSuccess");
            this.j = tclVar;
            this.setGoalSuccess = setGoalSuccess;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.j.j(Integer.parseInt(value), this.setGoalSuccess);
            this.j.viewModel.n().removeObserver(this);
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

    public tcl(@NotNull BaseActivity activity, @NotNull final Function1<? super Integer, Unit> onQueryGoalSuccess) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onQueryGoalSuccess, "onQueryGoalSuccess");
        this.activity = activity;
        this.viewModel = (StepGoalViewModel) new ViewModelProvider(activity).get(StepGoalViewModel.class);
        Object objNavigation = u1.c().a("/watch/WatchPairServiceImpl").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.devicemanager.api.WatchPairService");
        this.watchPairService = (WatchPairService) objNavigation;
        this.stepGoal = 8000;
        this.viewModel.o().observe(activity, new Observer() { // from class: com.oplus.aiunit.vision.rcl
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws NumberFormatException {
                tcl.f(this.i, onQueryGoalSuccess, (String) obj);
            }
        });
    }

    public static void a(tcl tclVar) {
        f2b.o("StepDetailGoalLogic", "send goal to watch");
        tclVar.watchPairService.K3(tclVar.stepGoal);
    }

    public static final void f(final tcl tclVar, Function1 function1, String str) throws NumberFormatException {
        f2b.o("StepDetailGoalLogic", "step goal setting finish , sync data to watch");
        if (str == null || str.length() == 0) {
            f2b.g("StepDetailGoalLogic", "step goal is null!");
            return;
        }
        Integer numValueOf = Integer.valueOf(str);
        Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
        int iIntValue = numValueOf.intValue();
        tclVar.stepGoal = iIntValue;
        function1.invoke(Integer.valueOf(iIntValue));
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.scl
            @Override // java.lang.Runnable
            public final void run() {
                tcl.a(this.i);
            }
        });
    }

    public static final void k(COUIBottomSheetDialog cOUIBottomSheetDialog, View view) {
        cOUIBottomSheetDialog.dismiss();
    }

    public static final void l(final tcl tclVar, BaseSelectPicker baseSelectPicker, COUIBottomSheetDialog cOUIBottomSheetDialog, final int i, final Function1 function1, View view) {
        f2b.o("StepDetailGoalLogic", "setStepGoalDialog  onClick");
        if (!wrc.e()) {
            iin.e(tclVar.activity.getString(com.heytap.health.base.R$string.lib_base_share_network_not_connected));
            return;
        }
        final int selectedData = baseSelectPicker.getSelectedData();
        tclVar.viewModel.p(selectedData).observe(tclVar.activity, new c(new Function1() { // from class: com.oplus.aiunit.vision.qcl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return tcl.m(i, selectedData, tclVar, function1, (String) obj);
            }
        }));
        cOUIBottomSheetDialog.dismiss();
    }

    public static final Unit m(int i, int i2, tcl tclVar, Function1 function1, String integer) {
        Intrinsics.checkNotNullParameter(integer, "integer");
        if (i == i2) {
            f2b.g("StepDetailGoalLogic", "showStepGoalDialog step goal equal, do nothing");
            return Unit.INSTANCE;
        }
        tclVar.stepGoal = i2;
        function1.invoke(Integer.valueOf(i2));
        f2b.o("StepDetailGoalLogic", "set step goal, return code : " + integer);
        iin.e(xt7.f(com.heytap.health.base.R$string.lib_base_goal_setting_success));
        return Unit.INSTANCE;
    }

    /* renamed from: h, reason: from getter */
    public final int getStepGoal() {
        return this.stepGoal;
    }

    public final void i(@NotNull Function1<? super Integer, Unit> setGoalSuccess) {
        Intrinsics.checkNotNullParameter(setGoalSuccess, "setGoalSuccess");
        if (this.viewModel.n().getValue() == null) {
            this.viewModel.n().observe(this.activity, new b(this, setGoalSuccess));
        } else {
            j(this.stepGoal, setGoalSuccess);
        }
    }

    public final void j(final int selectGoal, @NotNull final Function1<? super Integer, Unit> setGoalSuccess) {
        Intrinsics.checkNotNullParameter(setGoalSuccess, "setGoalSuccess");
        View viewInflate = LayoutInflater.from(this.activity).inflate(com.heytap.health.ui.R$layout.lib_core_list_select_dialog_view, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(com.heytap.health.ui.R$id.picker);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        final BaseSelectPicker baseSelectPicker = (BaseSelectPicker) viewFindViewById;
        baseSelectPicker.initBasicDataInfo(this.activity.getResources().getIntArray(R$array.steps_goal_for_selector), xt7.f(com.heytap.health.step.R$string.step_stat_step_unit));
        baseSelectPicker.setSelectedData(this.stepGoal);
        final BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(this.activity, com.support.panel.R$style.DefaultBottomSheetDialog);
        baseCOUIBottomSheetDialog.setTitle(com.heytap.health.step.R$string.step_health_step_goal);
        baseCOUIBottomSheetDialog.setContentView(viewInflate);
        baseCOUIBottomSheetDialog.setBottomButtonBar(false, xt7.f(com.heytap.health.base.R$string.lib_base_share_dialog_cancel), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ocl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tcl.k(baseCOUIBottomSheetDialog, view);
            }
        }, null, null, xt7.f(com.heytap.health.step.R$string.step_health_step_dialog_save), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.pcl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tcl.l(this.i, baseSelectPicker, baseCOUIBottomSheetDialog, selectGoal, setGoalSuccess, view);
            }
        });
        baseCOUIBottomSheetDialog.show();
    }
}
