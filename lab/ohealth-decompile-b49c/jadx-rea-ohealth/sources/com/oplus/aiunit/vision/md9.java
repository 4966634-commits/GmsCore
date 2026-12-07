package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.ui.MenstrualSymptomStatActivity;
import com.heytap.health.menstrual_period.ui.MenstrualTimeDataActivity;
import com.heytap.health.menstrual_period.viewmodel.HistoryAnalysisViewModel;
import com.oplus.aiunit.core.ConfigPackage;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001aM\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0002\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a/\u0010\u0017\u001a\u00020\u000b2\u001e\u0010\u0016\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\u00130\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0010\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006$\u0010\u0016\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\u00130\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;", "vm", "", "Lcom/oplus/aiunit/vision/xh4;", "cycleList", "", "Ljava/time/LocalDate;", "Lcom/oplus/aiunit/vision/tzl;", "allSymptom", "", "showSymptomCard", "", "g", "(Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;Ljava/util/List;Ljava/util/Map;ZLandroidx/compose/runtime/Composer;II)V", "", "avgPeriodDays", "avgCycleDays", "r", "(IILandroidx/compose/runtime/Composer;I)V", "Lkotlin/Triple;", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "symptomList", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "u", "()V", "position", "isExpand", "v", "(IZ)V", "menstrual_period_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHistoryAnalysisCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryAnalysisCard.kt\ncom/heytap/health/menstrual_period/view/compose/HistoryAnalysisCardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,353:1\n154#2:354\n154#2:356\n154#2:357\n154#2:393\n154#2:470\n154#2:471\n164#2:482\n154#2:483\n154#2:515\n154#2:521\n154#2:553\n154#2:571\n154#2:572\n154#2:608\n164#2:649\n154#2:652\n154#2:726\n154#2:727\n154#2:739\n154#2:740\n154#2:782\n154#2:783\n154#2:830\n77#3:355\n77#3:564\n74#4,6:358\n80#4:392\n84#4:563\n74#4,6:573\n80#4:607\n84#4:793\n73#4,7:794\n80#4:829\n84#4:835\n78#5,11:364\n78#5,11:400\n78#5,11:441\n91#5:475\n91#5:480\n78#5,11:486\n91#5:519\n78#5,11:524\n91#5:557\n91#5:562\n78#5,11:579\n78#5,11:615\n91#5:647\n78#5,11:661\n78#5,11:697\n91#5:731\n91#5:736\n78#5,11:753\n91#5:787\n91#5:792\n78#5,11:801\n91#5:834\n456#6,8:375\n464#6,3:389\n456#6,8:411\n464#6,3:425\n456#6,8:452\n464#6,3:466\n467#6,3:472\n467#6,3:477\n456#6,8:497\n464#6,3:511\n467#6,3:516\n456#6,8:535\n464#6,3:549\n467#6,3:554\n467#6,3:559\n456#6,8:590\n464#6,3:604\n456#6,8:626\n464#6,3:640\n467#6,3:644\n456#6,8:672\n464#6,3:686\n456#6,8:708\n464#6,3:722\n467#6,3:728\n467#6,3:733\n456#6,8:764\n464#6,3:778\n467#6,3:784\n467#6,3:789\n456#6,8:812\n464#6,3:826\n467#6,3:831\n3737#7,6:383\n3737#7,6:419\n3737#7,6:460\n3737#7,6:505\n3737#7,6:543\n3737#7,6:598\n3737#7,6:634\n3737#7,6:680\n3737#7,6:716\n3737#7,6:772\n3737#7,6:820\n87#8,6:394\n93#8:428\n87#8,6:435\n93#8:469\n97#8:476\n97#8:481\n91#8,2:484\n93#8:514\n97#8:520\n91#8,2:522\n93#8:552\n97#8:558\n87#8,6:609\n93#8:643\n97#8:648\n91#8,2:659\n93#8:689\n86#8,7:690\n93#8:725\n97#8:732\n97#8:737\n87#8,6:747\n93#8:781\n97#8:788\n1225#9,6:429\n1225#9,6:565\n1225#9,6:653\n1225#9,6:741\n1878#10,2:650\n1880#10:738\n81#11:836\n81#11:837\n81#11:838\n81#11:839\n107#11,2:840\n*S KotlinDebug\n*F\n+ 1 HistoryAnalysisCard.kt\ncom/heytap/health/menstrual_period/view/compose/HistoryAnalysisCardKt\n*L\n79#1:354\n97#1:356\n99#1:357\n102#1:393\n135#1:470\n136#1:471\n146#1:482\n152#1:483\n159#1:515\n180#1:521\n188#1:553\n226#1:571\n228#1:572\n231#1:608\n244#1:649\n254#1:652\n284#1:726\n285#1:727\n298#1:739\n299#1:740\n321#1:782\n322#1:783\n339#1:830\n92#1:355\n218#1:564\n93#1:358,6\n93#1:392\n93#1:563\n222#1:573,6\n222#1:607\n222#1:793\n337#1:794,7\n337#1:829\n337#1:835\n93#1:364,11\n101#1:400,11\n112#1:441,11\n112#1:475\n101#1:480\n150#1:486,11\n150#1:519\n178#1:524,11\n178#1:557\n93#1:562\n222#1:579,11\n230#1:615,11\n230#1:647\n252#1:661,11\n273#1:697,11\n273#1:731\n252#1:736\n295#1:753,11\n295#1:787\n222#1:792\n337#1:801,11\n337#1:834\n93#1:375,8\n93#1:389,3\n101#1:411,8\n101#1:425,3\n112#1:452,8\n112#1:466,3\n112#1:472,3\n101#1:477,3\n150#1:497,8\n150#1:511,3\n150#1:516,3\n178#1:535,8\n178#1:549,3\n178#1:554,3\n93#1:559,3\n222#1:590,8\n222#1:604,3\n230#1:626,8\n230#1:640,3\n230#1:644,3\n252#1:672,8\n252#1:686,3\n273#1:708,8\n273#1:722,3\n273#1:728,3\n252#1:733,3\n295#1:764,8\n295#1:778,3\n295#1:784,3\n222#1:789,3\n337#1:812,8\n337#1:826,3\n337#1:831,3\n93#1:383,6\n101#1:419,6\n112#1:460,6\n150#1:505,6\n178#1:543,6\n222#1:598,6\n230#1:634,6\n252#1:680,6\n273#1:716,6\n295#1:772,6\n337#1:820,6\n101#1:394,6\n101#1:428\n112#1:435,6\n112#1:469\n112#1:476\n101#1:481\n150#1:484,2\n150#1:514\n150#1:520\n178#1:522,2\n178#1:552\n178#1:558\n230#1:609,6\n230#1:643\n230#1:648\n252#1:659,2\n252#1:689\n273#1:690,7\n273#1:725\n273#1:732\n252#1:737\n295#1:747,6\n295#1:781\n295#1:788\n115#1:429,6\n220#1:565,6\n256#1:653,6\n301#1:741,6\n248#1:650,2\n248#1:738\n70#1:836\n71#1:837\n72#1:838\n220#1:839\n220#1:840,2\n*E\n"})
/* loaded from: classes10.dex */
public final class md9 {
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(@NotNull final HistoryAnalysisViewModel vm, @Nullable final List<Cycle> list, @Nullable final Map<LocalDate, List<SymptomWithTime>> map, boolean z, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        final boolean z2;
        boolean z3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Composer composerStartRestartGroup = composer.startRestartGroup(1527798396);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(map) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                z3 = i4 == 0 ? true : z2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1527798396, i3, -1, "com.heytap.health.menstrual_period.view.compose.HistoryAnalysisCard (HistoryAnalysisCard.kt:66)");
                }
                LocalDate localDateMinusMonths = LocalDate.now().minusMonths(6L);
                Intrinsics.checkNotNullExpressionValue(localDateMinusMonths, "minusMonths(...)");
                long jV = y45.v(localDateMinusMonths);
                long jCurrentTimeMillis = System.currentTimeMillis();
                State stateObserveAsState = LiveDataAdapterKt.observeAsState(vm.I(), 0, composerStartRestartGroup, 48);
                State stateObserveAsState2 = LiveDataAdapterKt.observeAsState(vm.H(), 0, composerStartRestartGroup, 48);
                State stateObserveAsState3 = LiveDataAdapterKt.observeAsState(vm.N(), CollectionsKt.emptyList(), composerStartRestartGroup, 48);
                vm.C(jV, jCurrentTimeMillis, list);
                vm.E(jV, jCurrentTimeMillis, map, list);
                r(h(stateObserveAsState), i(stateObserveAsState2), composerStartRestartGroup, 0);
                if (z3 || j(stateObserveAsState3).isEmpty()) {
                    composerStartRestartGroup.startReplaceGroup(870899142);
                } else {
                    composerStartRestartGroup.startReplaceGroup(874379605);
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(16)), composerStartRestartGroup, 6);
                    l(j(stateObserveAsState3), composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z2 = z3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.jd9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return md9.k(vm, list, map, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= ConfigPackage.FRAME_SIZE_4;
        z2 = z;
        if ((i3 & 1171) == 1170) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            LocalDate localDateMinusMonths2 = LocalDate.now().minusMonths(6L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusMonths2, "minusMonths(...)");
            long jV2 = y45.v(localDateMinusMonths2);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            State stateObserveAsState4 = LiveDataAdapterKt.observeAsState(vm.I(), 0, composerStartRestartGroup, 48);
            State stateObserveAsState22 = LiveDataAdapterKt.observeAsState(vm.H(), 0, composerStartRestartGroup, 48);
            State stateObserveAsState32 = LiveDataAdapterKt.observeAsState(vm.N(), CollectionsKt.emptyList(), composerStartRestartGroup, 48);
            vm.C(jV2, jCurrentTimeMillis2, list);
            vm.E(jV2, jCurrentTimeMillis2, map, list);
            r(h(stateObserveAsState4), i(stateObserveAsState22), composerStartRestartGroup, 0);
            if (z3) {
                composerStartRestartGroup.startReplaceGroup(870899142);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
                z2 = z3;
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final int h(State<Integer> state) {
        return state.getValue().intValue();
    }

    public static final int i(State<Integer> state) {
        return state.getValue().intValue();
    }

    public static final List<Triple<SymptomType, SymptomType.SymptomValueBase, Integer>> j(State<? extends List<? extends Triple<? extends SymptomType, ? extends SymptomType.SymptomValueBase, Integer>>> state) {
        return (List) state.getValue();
    }

    public static final Unit k(HistoryAnalysisViewModel historyAnalysisViewModel, List list, Map map, boolean z, int i, int i2, Composer composer, int i3) {
        g(historyAnalysisViewModel, list, map, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void l(@NotNull final List<? extends Triple<? extends SymptomType, ? extends SymptomType.SymptomValueBase, Integer>> symptomList, @Nullable Composer composer, final int i) {
        final MutableState mutableState;
        String strStringResource;
        SymptomType.SymptomValueBase symptomValueBase;
        MutableState mutableState2;
        MutableState mutableState3;
        float f;
        Intrinsics.checkNotNullParameter(symptomList, "symptomList");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1088027562);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(symptomList) ? 4 : 2) | i : i;
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1088027562, i2, -1, "com.heytap.health.menstrual_period.view.compose.MenstrualSymptomCard (HistoryAnalysisCard.kt:216)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue;
            int size = m(mutableState4) ? symptomList.size() : 50;
            Modifier.Companion companion = Modifier.INSTANCE;
            float f2 = 12;
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(companion, ColorResources_androidKt.colorResource(com.heytap.health.menstrual_period.R$color.menstrual_common_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2))), Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(6));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            float f3 = 48;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f3));
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            int i3 = size;
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = i3;
            Object obj = null;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.menstrual_period.R$string.menstrual_record_symptoms, composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            float f4 = 0.0f;
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl((float) 0.33d)), ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.black_10alpha, composerStartRestartGroup, 0), null, 2, null), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(938794406);
            final int i5 = 0;
            for (Object obj2 : symptomList) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Triple triple = (Triple) obj2;
                final SymptomType symptomType = (SymptomType) triple.component1();
                final SymptomType.SymptomValueBase symptomValueBase2 = (SymptomType.SymptomValueBase) triple.component2();
                int iIntValue = ((Number) triple.component3()).intValue();
                int i7 = i4;
                if (i5 >= i7) {
                    f = f4;
                    i4 = i7;
                    mutableState3 = mutableState4;
                } else {
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(f3)), f4, 1, obj);
                    boolean zChanged = composerStartRestartGroup.changed(i5) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(symptomType) | composerStartRestartGroup.changedInstance(symptomValueBase2);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState5 = mutableState4;
                        Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.gd9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return md9.o(i5, context, symptomType, symptomValueBase2, mutableState5);
                            }
                        };
                        symptomValueBase = symptomValueBase2;
                        mutableState2 = mutableState5;
                        composerStartRestartGroup.updateRememberedValue(function0);
                        objRememberedValue2 = function0;
                    } else {
                        symptomValueBase = symptomValueBase2;
                        mutableState2 = mutableState4;
                    }
                    Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) objRememberedValue2, 7, null);
                    Arrangement arrangement2 = Arrangement.INSTANCE;
                    Arrangement.HorizontalOrVertical spaceBetween = arrangement2.getSpaceBetween();
                    Alignment.Companion companion5 = Alignment.INSTANCE;
                    Alignment.Vertical centerVertically2 = companion5.getCenterVertically();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically2, composerStartRestartGroup, 54);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor3 = companion6.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion6.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion6.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion6.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    String strStringResource2 = StringResources_androidKt.stringResource(symptomValueBase.getTextId(), composerStartRestartGroup, 0);
                    int i8 = com.heytap.health.ui.R$color.black_90alpha;
                    MutableState mutableState6 = mutableState2;
                    long jColorResource = ColorResources_androidKt.colorResource(i8, composerStartRestartGroup, 0);
                    FontWeight.Companion companion7 = FontWeight.INSTANCE;
                    Composer composer2 = composerStartRestartGroup;
                    i4 = i7;
                    mutableState3 = mutableState6;
                    f = 0.0f;
                    TextKt.m1514Text4IGK_g(strStringResource2, (Modifier) null, jColorResource, TextUnitKt.getSp(14), (FontStyle) null, companion7.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 131026);
                    Alignment.Vertical centerVertically3 = companion5.getCenterVertically();
                    composer2.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically3, composer2, 48);
                    composer2.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor4 = companion6.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(companion4);
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor4);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer2);
                    Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy3, companion6.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion6.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion6.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    }
                    function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.pluralStringResource(com.heytap.health.menstrual_period.R$plurals.menstrual_symptom_num, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, composer2, 0), (Modifier) null, ColorResources_androidKt.colorResource(i8, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, companion7.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 131026);
                    composerStartRestartGroup = composer2;
                    ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_ic_arrow_right, composerStartRestartGroup, 0), "change", hw0.b(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion4, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(f2))), companion5.getCenterEnd(), (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 3120, 112);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                }
                i5 = i6;
                f4 = f;
                mutableState4 = mutableState3;
                obj = null;
            }
            MutableState mutableState7 = mutableState4;
            composerStartRestartGroup.endReplaceGroup();
            if (symptomList.size() > 50) {
                composerStartRestartGroup.startReplaceGroup(-960186958);
                Modifier.Companion companion8 = Modifier.INSTANCE;
                Alignment.Companion companion9 = Alignment.INSTANCE;
                float f5 = 10;
                Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(columnScopeInstance.align(companion8, companion9.getCenterHorizontally()), 0.0f, Dp.m4370constructorimpl(8), 0.0f, Dp.m4370constructorimpl(f5), 5, null), Dp.m4370constructorimpl(24));
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                Composer.Companion companion10 = Composer.INSTANCE;
                if (objRememberedValue3 == companion10.getEmpty()) {
                    objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue3;
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == companion10.getEmpty()) {
                    mutableState = mutableState7;
                    objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.hd9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return md9.p(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    mutableState = mutableState7;
                }
                Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierM589height3ABfNKs2, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue4, 28, null);
                Alignment.Vertical centerVertically4 = companion9.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor5 = companion11.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor5);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRowMeasurePolicy4, companion11.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion11.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion11.getSetCompositeKeyHash();
                if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                if (m(mutableState)) {
                    composerStartRestartGroup.startReplaceGroup(-1910233986);
                    strStringResource = StringResources_androidKt.stringResource(com.heytap.health.menstrual_period.R$string.menstrual_symptom_collapse, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1910129888);
                    strStringResource = StringResources_androidKt.stringResource(com.heytap.health.menstrual_period.R$string.menstrual_symptom_expand, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                Composer composer3 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.menstrual_period.R$color.menstrual_8A_000000, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 199680, 0, 131026);
                composerStartRestartGroup = composer3;
                ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_ic_arrow_right, composerStartRestartGroup, 0), (String) null, RotateKt.rotate(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance3.align(companion8, companion9.getCenterVertically()), Dp.m4370constructorimpl(f5), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(f2)), m(mutableState) ? 270.0f : 90.0f), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-971766078);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.id9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return md9.q(symptomList, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    public static final boolean m(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void n(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final Unit o(int i, Context context, SymptomType symptomType, SymptomType.SymptomValueBase symptomValueBase, MutableState mutableState) {
        v(i + 1, m(mutableState));
        MenstrualSymptomStatActivity.INSTANCE.b(context, symptomType, symptomValueBase);
        return Unit.INSTANCE;
    }

    public static final Unit p(MutableState mutableState) {
        n(mutableState, !m(mutableState));
        return Unit.INSTANCE;
    }

    public static final Unit q(List list, int i, Composer composer, int i2) {
        l(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void r(final int i, final int i2, Composer composer, final int i3) {
        int i4;
        int i5;
        String strStringResource;
        int i6;
        String strStringResource2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-332394884);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-332394884, i4, -1, "com.heytap.health.menstrual_period.view.compose.MenstrualTimeCard (HistoryAnalysisCard.kt:90)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(companion, ColorResources_androidKt.colorResource(com.heytap.health.menstrual_period.R$color.menstrual_common_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12))), Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(6));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            float f = 48;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f));
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String strStringResource3 = StringResources_androidKt.stringResource(com.heytap.health.menstrual_period.R$string.menstrual_time_data, composerStartRestartGroup, 0);
            int i7 = com.heytap.health.ui.R$color.black_90alpha;
            long jColorResource = ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0);
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            int i8 = i4;
            TextKt.m1514Text4IGK_g(strStringResource3, (Modifier) null, jColorResource, TextUnitKt.getSp(16), (FontStyle) null, companion4.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(companion, 0.0f, 1, null);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.kd9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return md9.s(context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierFillMaxHeight$default, false, null, null, (Function0) objRememberedValue, 7, null);
            Alignment.Vertical centerVertically2 = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically2, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.menstrual_period.R$string.menstrual_history_all_record, composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.menstrual_period.R$color.menstrual_8A_000000, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, companion4.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_ic_arrow_right, composerStartRestartGroup, 0), "", hw0.b(SizeKt.m605sizeVpY3zN4(PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.align(companion, companion2.getCenterVertically()), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(14))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl((float) 0.33d)), ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.black_10alpha, composerStartRestartGroup, 0), null, 2, null), composerStartRestartGroup, 0);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = arrangement.getSpaceBetween();
            Alignment.Vertical centerVertically3 = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically3, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy3, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            float f2 = 10;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.menstrual_period.R$string.menstrual_6_avg_period, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), 0.0f, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 11, null), ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, companion4.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131024);
            Modifier modifierWrapContentWidth$default = SizeKt.wrapContentWidth$default(companion, null, false, 3, null);
            if (i > 0) {
                composerStartRestartGroup.startReplaceGroup(-618615261);
                strStringResource = StringResources_androidKt.pluralStringResource(com.heytap.health.menstrual_period.R$plurals.menstrual_days, i, new Object[]{Integer.valueOf(i)}, composerStartRestartGroup, (i8 << 3) & 112);
                composerStartRestartGroup.endReplaceGroup();
                i5 = 0;
            } else {
                composerStartRestartGroup.startReplaceGroup(-618495074);
                i5 = 0;
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.menstrual_period.R$string.menstrual_none_days_text, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            long jColorResource2 = ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, i5);
            FontWeight medium = companion4.getMedium();
            long sp = TextUnitKt.getSp(14);
            TextAlign.Companion companion5 = TextAlign.INSTANCE;
            TextKt.m1514Text4IGK_g(strStringResource, modifierWrapContentWidth$default, jColorResource2, sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(companion5.m4266getRighte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199728, 0, 130512);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween2 = arrangement.getSpaceBetween();
            Alignment.Vertical centerVertically4 = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically4, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor5 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor5);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRowMeasurePolicy4, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.menstrual_period.R$string.menstrual_6_avg_cycle, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), 0.0f, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 11, null), ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, companion4.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131024);
            Modifier modifierWrapContentWidth$default2 = SizeKt.wrapContentWidth$default(companion, null, false, 3, null);
            if (i2 > 0) {
                composerStartRestartGroup.startReplaceGroup(1853166694);
                strStringResource2 = StringResources_androidKt.pluralStringResource(com.heytap.health.menstrual_period.R$plurals.menstrual_days, i2, new Object[]{Integer.valueOf(i2)}, composerStartRestartGroup, i8 & 112);
                composerStartRestartGroup.endReplaceGroup();
                i6 = 0;
            } else {
                composerStartRestartGroup.startReplaceGroup(1853284959);
                i6 = 0;
                strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.menstrual_period.R$string.menstrual_none_days_text, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(strStringResource2, modifierWrapContentWidth$default2, ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, i6), TextUnitKt.getSp(14), (FontStyle) null, companion4.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(companion5.m4266getRighte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199728, 0, 130512);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ld9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return md9.t(i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit s(Context context) {
        u();
        context.startActivity(new Intent(context, (Class<?>) MenstrualTimeDataActivity.class));
        return Unit.INSTANCE;
    }

    public static final Unit t(int i, int i2, int i3, Composer composer, int i4) {
        r(i, i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    public static final void u() {
        pqc.a().a("moduleid", 6).b();
    }

    public static final void v(int i, boolean z) {
        pqc.a().a("moduleid", 7).a("position1", Integer.valueOf(i)).a("type", Integer.valueOf(z ? 1 : 2)).b();
    }
}
