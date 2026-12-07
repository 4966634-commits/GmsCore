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
import androidx.profileinstaller.ProfileVerifier;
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

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ag\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019²\u0006\u000e\u0010\u0018\u001a\u0004\u0018\u00010\u00178\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "viewModel", "Lcom/oplus/aiunit/vision/xh4;", "currentCycle", "", "currentPosition", "totalCount", "Lkotlin/Function0;", "", "onClickLastBtn", "onClickNextBtn", "onClickDate", "e", "(Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;Lcom/oplus/aiunit/vision/xh4;IILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "cycle", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/xh4;)Ljava/lang/String;", "", CmcdData.STREAM_TYPE_LIVE, "(I)Z", "k", "(II)Z", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel$b;", "curDate", "menstrual_period_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCycleTopDateController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleTopDateController.kt\ncom/heytap/health/menstrual_period/view/compose/CycleTopDateControllerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,85:1\n1225#2,6:86\n1225#2,6:92\n1225#2,6:98\n1225#2,6:104\n1225#2,6:110\n81#3:116\n*S KotlinDebug\n*F\n+ 1 CycleTopDateController.kt\ncom/heytap/health/menstrual_period/view/compose/CycleTopDateControllerKt\n*L\n44#1:86,6\n46#1:92,6\n54#1:98,6\n58#1:104,6\n64#1:110,6\n37#1:116\n*E\n"})
/* loaded from: classes10.dex */
public final class pl4 {
    /* JADX WARN: Removed duplicated region for block: B:100:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a6  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(@NotNull final CycleViewModel viewModel, @Nullable final Cycle cycle, final int i, final int i2, @Nullable Function0<Unit> function0, @Nullable Function0<Unit> function02, @Nullable Function0<Unit> function03, @Nullable Composer composer, final int i3, final int i4) {
        int i5;
        Function0<Unit> function04;
        int i6;
        Function0<Unit> function05;
        int i7;
        Function0<Unit> function06;
        final Function0<Unit> function07;
        final Function0<Unit> function08;
        final Function0<Unit> function09;
        final dsn dsnVar;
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
        Composer composer2;
        final Function0<Unit> function010;
        final Function0<Unit> function011;
        final Function0<Unit> function012;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1999132642);
        if ((i3 & 6) == 0) {
            i5 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(cycle) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i5 |= composerStartRestartGroup.changed(i2) ? 2048 : 1024;
        }
        int i8 = i4 & 16;
        if (i8 != 0) {
            i5 |= 24576;
        } else {
            if ((i3 & 24576) == 0) {
                function04 = function0;
                i5 |= composerStartRestartGroup.changedInstance(function04) ? 16384 : 8192;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                if ((196608 & i3) == 0) {
                    function05 = function02;
                    i5 |= composerStartRestartGroup.changedInstance(function05) ? 131072 : 65536;
                }
                i7 = i4 & 64;
                if (i7 != 0) {
                    i5 |= 1572864;
                    function06 = function03;
                } else {
                    function06 = function03;
                    if ((i3 & 1572864) == 0) {
                        i5 |= composerStartRestartGroup.changedInstance(function06) ? 1048576 : 524288;
                    }
                }
                if ((i5 & 599187) == 599186 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    composer2 = composerStartRestartGroup;
                    function011 = function04;
                    function012 = function06;
                    function010 = function05;
                } else {
                    function07 = i8 == 0 ? null : function04;
                    function08 = i6 == 0 ? null : function05;
                    function09 = i7 == 0 ? null : function06;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1999132642, i5, -1, "com.heytap.health.menstrual_period.view.compose.CycleTopDateController (CycleTopDateController.kt:34)");
                    }
                    dsnVar = new dsn();
                    f2b.o("CycleTopDateController", "CycleTopDateController rebuild: curDate=" + f(LiveDataAdapterKt.observeAsState(viewModel.Y(), composerStartRestartGroup, 0)) + ", currentCycle=" + cycle + ", position=" + i + "/" + i2);
                    String strM = m(cycle);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    companion = Composer.INSTANCE;
                    if (objRememberedValue == companion.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(strM, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    mutableState.setValue(strM);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == companion.getEmpty()) {
                        Boolean bool = Boolean.TRUE;
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(bool, bool), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    MutableState mutableState2 = (MutableState) objRememberedValue2;
                    mutableState2.setValue(new Pair(Boolean.valueOf(l(i)), Boolean.valueOf(k(i, i2))));
                    zChanged = composerStartRestartGroup.changed(dsnVar) | ((57344 & i5) != 16384);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.ll4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return pl4.g(dsnVar, mutableState, function07);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    Function0 function013 = (Function0) objRememberedValue3;
                    zChanged2 = composerStartRestartGroup.changed(dsnVar) | ((458752 & i5) != 131072);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2 || objRememberedValue4 == companion.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.ml4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return pl4.h(dsnVar, mutableState, function08);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    Function0 function014 = (Function0) objRememberedValue4;
                    long jM2094getTransparent0d7_KjU = Color.INSTANCE.m2094getTransparent0d7_KjU();
                    z = (i5 & 3670016) != 1048576;
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!z || objRememberedValue5 == companion.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.nl4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return pl4.i(function09);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    Function0 function015 = (Function0) objRememberedValue5;
                    composer2 = composerStartRestartGroup;
                    Function0<Unit> function016 = function08;
                    Function0<Unit> function017 = function09;
                    Function0<Unit> function018 = function07;
                    myb.e(mutableState, function013, function014, mutableState2, jM2094getTransparent0d7_KjU, function015, composer2, 27654, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function010 = function016;
                    function011 = function018;
                    function012 = function017;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ol4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return pl4.j(viewModel, cycle, i, i2, function011, function010, function012, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function05 = function02;
            i7 = i4 & 64;
            if (i7 != 0) {
            }
            if ((i5 & 599187) == 599186) {
                if (i8 == 0) {
                }
                if (i6 == 0) {
                }
                if (i7 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                dsnVar = new dsn();
                f2b.o("CycleTopDateController", "CycleTopDateController rebuild: curDate=" + f(LiveDataAdapterKt.observeAsState(viewModel.Y(), composerStartRestartGroup, 0)) + ", currentCycle=" + cycle + ", position=" + i + "/" + i2);
                String strM2 = m(cycle);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                }
                mutableState = (MutableState) objRememberedValue;
                mutableState.setValue(strM2);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == companion.getEmpty()) {
                }
                MutableState mutableState22 = (MutableState) objRememberedValue2;
                mutableState22.setValue(new Pair(Boolean.valueOf(l(i)), Boolean.valueOf(k(i, i2))));
                zChanged = composerStartRestartGroup.changed(dsnVar) | ((57344 & i5) != 16384);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.ll4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return pl4.g(dsnVar, mutableState, function07);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    Function0 function0132 = (Function0) objRememberedValue3;
                    zChanged2 = composerStartRestartGroup.changed(dsnVar) | ((458752 & i5) != 131072);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.ml4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return pl4.h(dsnVar, mutableState, function08);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        Function0 function0142 = (Function0) objRememberedValue4;
                        long jM2094getTransparent0d7_KjU2 = Color.INSTANCE.m2094getTransparent0d7_KjU();
                        if ((i5 & 3670016) != 1048576) {
                        }
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.nl4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return pl4.i(function09);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                            Function0 function0152 = (Function0) objRememberedValue5;
                            composer2 = composerStartRestartGroup;
                            Function0<Unit> function0162 = function08;
                            Function0<Unit> function0172 = function09;
                            Function0<Unit> function0182 = function07;
                            myb.e(mutableState, function0132, function0142, mutableState22, jM2094getTransparent0d7_KjU2, function0152, composer2, 27654, 0);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            function010 = function0162;
                            function011 = function0182;
                            function012 = function0172;
                        }
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        function04 = function0;
        i6 = i4 & 32;
        if (i6 != 0) {
        }
        function05 = function02;
        i7 = i4 & 64;
        if (i7 != 0) {
        }
        if ((i5 & 599187) == 599186) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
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

    public static final Unit j(CycleViewModel cycleViewModel, Cycle cycle, int i, int i2, Function0 function0, Function0 function02, Function0 function03, int i3, int i4, Composer composer, int i5) {
        e(cycleViewModel, cycle, i, i2, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    public static final boolean k(int i, int i2) {
        return i < i2 - 1;
    }

    public static final boolean l(int i) {
        return i > 0;
    }

    public static final String m(Cycle cycle) {
        if (cycle == null) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            String strG = z45.G(localDateNow);
            Intrinsics.checkNotNullExpressionValue(strG, "xxYxxM(...)");
            return strG;
        }
        LocalDate localDateT = z45.t(cycle.getStartDate());
        LocalDate localDateT2 = z45.t(cycle.getEndDate());
        return z45.H(localDateT) + " - " + z45.E(localDateT2);
    }
}
