package com.oplus.aiunit.vision;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.graphics.Color;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.viewmodel.CycleViewModel;
import com.oplus.aiunit.core.ConfigPackage;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001aM\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\u00138\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "viewModel", "Lkotlin/Function0;", "", "onClickLastBtn", "onClickNextBtn", "onClickDate", "e", "(Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Ljava/time/LocalDate;", "curDate", "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/time/LocalDate;)Z", "k", "date", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/time/LocalDate;)Ljava/lang/String;", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel$b;", "menstrual_period_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTopDateController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopDateController.kt\ncom/heytap/health/menstrual_period/view/compose/TopDateControllerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,70:1\n1225#2,6:71\n1225#2,6:77\n1225#2,6:83\n1225#2,6:89\n1225#2,6:95\n81#3:101\n*S KotlinDebug\n*F\n+ 1 TopDateController.kt\ncom/heytap/health/menstrual_period/view/compose/TopDateControllerKt\n*L\n36#1:71,6\n38#1:77,6\n43#1:83,6\n47#1:89,6\n53#1:95,6\n32#1:101\n*E\n"})
/* loaded from: classes10.dex */
public final class win {
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0198  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(@NotNull final CycleViewModel viewModel, @Nullable Function0<Unit> function0, @Nullable Function0<Unit> function02, @Nullable Function0<Unit> function03, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function04;
        int i4;
        Function0<Unit> function05;
        int i5;
        Function0<Unit> function06;
        final Function0<Unit> function07;
        final Function0<Unit> function08;
        final Function0<Unit> function09;
        final dsn dsnVar;
        CycleViewModel.CycleDate cycleDateF;
        LocalDate localDateNow;
        Object objRememberedValue;
        Composer.Companion companion;
        final MutableState mutableState;
        Object objRememberedValue2;
        boolean zChanged;
        Object objRememberedValue3;
        boolean zChanged2;
        Object objRememberedValue4;
        boolean z;
        Object objRememberedValue5;
        final Function0<Unit> function010;
        final Function0<Unit> function011;
        final Function0<Unit> function012;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1774859806);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                function04 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function04) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    function05 = function02;
                    i3 |= composerStartRestartGroup.changedInstance(function05) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 == 0) {
                    if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                        function06 = function03;
                        i3 |= composerStartRestartGroup.changedInstance(function06) ? 2048 : 1024;
                    }
                    if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                        function07 = i6 == 0 ? null : function04;
                        function08 = i4 == 0 ? null : function05;
                        function09 = i5 == 0 ? null : function06;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1774859806, i3, -1, "com.heytap.health.menstrual_period.view.compose.TopDateController (TopDateController.kt:29)");
                        }
                        dsnVar = new dsn();
                        State stateObserveAsState = LiveDataAdapterKt.observeAsState(viewModel.Y(), composerStartRestartGroup, 0);
                        f2b.o("TopDateController", "TopDateController rebuild:" + f(stateObserveAsState));
                        cycleDateF = f(stateObserveAsState);
                        if (cycleDateF != null || (localDateNow = cycleDateF.getLocalDate()) == null) {
                            localDateNow = LocalDate.now();
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        companion = Composer.INSTANCE;
                        if (objRememberedValue == companion.getEmpty()) {
                            Intrinsics.checkNotNull(localDateNow);
                            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(m(localDateNow), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableState = (MutableState) objRememberedValue;
                        Intrinsics.checkNotNull(localDateNow);
                        mutableState.setValue(m(localDateNow));
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == companion.getEmpty()) {
                            Boolean bool = Boolean.TRUE;
                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(bool, bool), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        MutableState mutableState2 = (MutableState) objRememberedValue2;
                        mutableState2.setValue(new Pair(Boolean.valueOf(l(localDateNow)), Boolean.valueOf(k(localDateNow))));
                        zChanged = composerStartRestartGroup.changed(dsnVar) | ((i3 & 112) != 32);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue3 == companion.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.sin
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return win.g(dsnVar, mutableState, function07);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function013 = (Function0) objRememberedValue3;
                        zChanged2 = composerStartRestartGroup.changed(dsnVar) | ((i3 & 896) != 256);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2 || objRememberedValue4 == companion.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.tin
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return win.h(dsnVar, mutableState, function08);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        Function0 function014 = (Function0) objRememberedValue4;
                        long jM2094getTransparent0d7_KjU = Color.INSTANCE.m2094getTransparent0d7_KjU();
                        z = (i3 & 7168) == 2048;
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!z || objRememberedValue5 == companion.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.uin
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return win.i(function09);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        Function0 function015 = (Function0) objRememberedValue5;
                        Function0<Unit> function016 = function08;
                        Function0<Unit> function017 = function09;
                        myb.e(mutableState, function013, function014, mutableState2, jM2094getTransparent0d7_KjU, function015, composerStartRestartGroup, 27654, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        Function0<Unit> function018 = function07;
                        function010 = function017;
                        function011 = function018;
                        function012 = function016;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function011 = function04;
                        function012 = function05;
                        function010 = function06;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.vin
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return win.j(viewModel, function011, function012, function010, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i3 |= ConfigPackage.FRAME_SIZE_4;
                function06 = function03;
                if ((i3 & 1171) == 1170) {
                    if (i6 == 0) {
                    }
                    if (i4 == 0) {
                    }
                    if (i5 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    dsnVar = new dsn();
                    State stateObserveAsState2 = LiveDataAdapterKt.observeAsState(viewModel.Y(), composerStartRestartGroup, 0);
                    f2b.o("TopDateController", "TopDateController rebuild:" + f(stateObserveAsState2));
                    cycleDateF = f(stateObserveAsState2);
                    if (cycleDateF != null) {
                        localDateNow = LocalDate.now();
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        companion = Composer.INSTANCE;
                        if (objRememberedValue == companion.getEmpty()) {
                        }
                        mutableState = (MutableState) objRememberedValue;
                        Intrinsics.checkNotNull(localDateNow);
                        mutableState.setValue(m(localDateNow));
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == companion.getEmpty()) {
                        }
                        MutableState mutableState22 = (MutableState) objRememberedValue2;
                        mutableState22.setValue(new Pair(Boolean.valueOf(l(localDateNow)), Boolean.valueOf(k(localDateNow))));
                        zChanged = composerStartRestartGroup.changed(dsnVar) | ((i3 & 112) != 32);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.sin
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return win.g(dsnVar, mutableState, function07);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            Function0 function0132 = (Function0) objRememberedValue3;
                            zChanged2 = composerStartRestartGroup.changed(dsnVar) | ((i3 & 896) != 256);
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.tin
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return win.h(dsnVar, mutableState, function08);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                Function0 function0142 = (Function0) objRememberedValue4;
                                long jM2094getTransparent0d7_KjU2 = Color.INSTANCE.m2094getTransparent0d7_KjU();
                                if ((i3 & 7168) == 2048) {
                                }
                                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                if (!z) {
                                    objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.uin
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return win.i(function09);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                                    Function0 function0152 = (Function0) objRememberedValue5;
                                    Function0<Unit> function0162 = function08;
                                    Function0<Unit> function0172 = function09;
                                    myb.e(mutableState, function0132, function0142, mutableState22, jM2094getTransparent0d7_KjU2, function0152, composerStartRestartGroup, 27654, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    Function0<Unit> function0182 = function07;
                                    function010 = function0172;
                                    function011 = function0182;
                                    function012 = function0162;
                                }
                            }
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            function05 = function02;
            i5 = i2 & 8;
            if (i5 == 0) {
            }
            function06 = function03;
            if ((i3 & 1171) == 1170) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        function04 = function0;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function05 = function02;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        function06 = function03;
        if ((i3 & 1171) == 1170) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final CycleViewModel.CycleDate f(State<CycleViewModel.CycleDate> state) {
        return state.getValue();
    }

    public static final Unit g(dsn dsnVar, MutableState mutableState, Function0 function0) {
        dsnVar.e((String) mutableState.getValue());
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit h(dsn dsnVar, MutableState mutableState, Function0 function0) {
        dsnVar.c((String) mutableState.getValue());
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit i(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit j(CycleViewModel cycleViewModel, Function0 function0, Function0 function02, Function0 function03, int i, int i2, Composer composer, int i3) {
        e(cycleViewModel, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final boolean k(LocalDate localDate) {
        return !y45.o(localDate, CycleDataHandler.INSTANCE.b());
    }

    public static final boolean l(LocalDate localDate) {
        Intrinsics.checkNotNullExpressionValue(CycleDataHandler.INSTANCE.a(), "<get-EARLIEST_DAY>(...)");
        return !y45.o(localDate, r0);
    }

    @NotNull
    public static final String m(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return y45.K(date);
    }
}
