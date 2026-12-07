package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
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
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.health.base.R$array;
import com.heytap.health.cardiovascular.model.HrvFocusBehaviorItem;
import com.heytap.health.cardiovascular.model.HrvInfo;
import com.heytap.health.cardiovascular.model.TimeToIntValueInfo;
import com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.QuickCheckupV2ChartComposeKt;
import com.heytap.health.cardiovascular.util.QuicklyCheckupV2DateUtil;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.mdf;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/databaseengine/model/AssessmentRecord;", "data", "", "r", "(Lcom/heytap/databaseengine/model/AssessmentRecord;Landroidx/compose/runtime/Composer;I)V", "u", "", "canJumpToOtherPage", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/databaseengine/model/AssessmentRecord;ZLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "Lcom/heytap/health/cardiovascular/model/HrvFocusBehaviorItem;", "list", "", "measureTime", TtmlNode.TAG_P, "(Landroidx/compose/ui/Modifier;Ljava/util/List;ILandroidx/compose/runtime/Composer;I)V", "cardiovascular_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckupV2HrvCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupV2HrvCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetailv2/QuicklyCheckupV2HrvComposeKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 QuicklyCheckupV2DateUtil.kt\ncom/heytap/health/cardiovascular/util/QuicklyCheckupV2DateUtil$Companion\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 13 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 14 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,402:1\n543#2,6:403\n1208#2,2:409\n1236#2,4:411\n1252#2,2:427\n1255#2:435\n1563#2:453\n1634#2,3:454\n774#2:457\n865#2,2:458\n1761#2,3:460\n1869#2:501\n1788#2,4:502\n1878#2,2:584\n1880#2:588\n1878#2,2:630\n1880#2:633\n1870#2:639\n1252#2,4:731\n1617#2,9:762\n1869#2:771\n1870#2:773\n1626#2:774\n183#3,10:415\n193#3,6:429\n200#3,17:436\n478#4:425\n424#4:426\n77#5:463\n154#6:464\n154#6:465\n154#6:506\n154#6:548\n154#6:586\n154#6:587\n154#6:594\n154#6:632\n154#6:686\n154#6:687\n154#6:688\n154#6:730\n154#6:735\n154#6:736\n154#6:761\n154#6:836\n154#6:837\n154#6:838\n74#7,6:466\n80#7:500\n84#7:644\n78#8,11:472\n78#8,11:513\n91#8:546\n78#8,11:555\n91#8:592\n78#8,11:601\n91#8:637\n91#8:643\n78#8,11:652\n91#8:684\n78#8,11:696\n91#8:728\n78#8,11:802\n91#8:834\n456#9,8:483\n464#9,3:497\n456#9,8:524\n464#9,3:538\n467#9,3:543\n456#9,8:566\n464#9,3:580\n467#9,3:589\n456#9,8:612\n464#9,3:626\n467#9,3:634\n467#9,3:640\n456#9,8:663\n464#9,3:677\n467#9,3:681\n456#9,8:707\n464#9,3:721\n467#9,3:725\n456#9,8:813\n464#9,3:827\n467#9,3:831\n3737#10,6:491\n3737#10,6:532\n3737#10,6:574\n3737#10,6:620\n3737#10,6:671\n3737#10,6:715\n3737#10,6:821\n87#11,6:507\n93#11:541\n97#11:547\n87#11,6:549\n93#11:583\n97#11:593\n87#11,6:595\n93#11:629\n97#11:638\n86#11,7:645\n93#11:680\n97#11:685\n86#11,7:689\n93#11:724\n97#11:729\n86#11,7:795\n93#11:830\n97#11:835\n1#12:542\n1#12:772\n1225#13,6:737\n1225#13,6:743\n1225#13,6:749\n1225#13,6:755\n37#14:775\n36#14,3:776\n37#14:779\n36#14,3:780\n37#14:783\n36#14,3:784\n37#14:787\n36#14,3:788\n37#14:791\n36#14,3:792\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupV2HrvCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetailv2/QuicklyCheckupV2HrvComposeKt\n*L\n71#1:403,6\n152#1:409,2\n152#1:411,4\n151#1:427,2\n151#1:435\n161#1:453\n161#1:454,3\n161#1:457\n161#1:458,2\n165#1:460,3\n346#1:501\n349#1:502,4\n370#1:584,2\n370#1:588\n384#1:630,2\n384#1:633\n346#1:639\n189#1:731,4\n263#1:762,9\n263#1:771\n263#1:773\n263#1:774\n151#1:415,10\n151#1:429,6\n151#1:436,17\n151#1:425\n151#1:426\n243#1:463\n343#1:464\n344#1:465\n352#1:506\n368#1:548\n371#1:586\n375#1:587\n382#1:594\n385#1:632\n103#1:686\n116#1:687\n124#1:688\n187#1:730\n202#1:735\n203#1:736\n222#1:761\n296#1:836\n299#1:837\n304#1:838\n341#1:466,6\n341#1:500\n341#1:644\n341#1:472,11\n350#1:513,11\n350#1:546\n366#1:555,11\n366#1:592\n380#1:601,11\n380#1:637\n341#1:643\n85#1:652,11\n85#1:684\n175#1:696,11\n175#1:728\n283#1:802,11\n283#1:834\n341#1:483,8\n341#1:497,3\n350#1:524,8\n350#1:538,3\n350#1:543,3\n366#1:566,8\n366#1:580,3\n366#1:589,3\n380#1:612,8\n380#1:626,3\n380#1:634,3\n341#1:640,3\n85#1:663,8\n85#1:677,3\n85#1:681,3\n175#1:707,8\n175#1:721,3\n175#1:725,3\n283#1:813,8\n283#1:827,3\n283#1:831,3\n341#1:491,6\n350#1:532,6\n366#1:574,6\n380#1:620,6\n85#1:671,6\n175#1:715,6\n283#1:821,6\n350#1:507,6\n350#1:541\n350#1:547\n366#1:549,6\n366#1:583\n366#1:593\n380#1:595,6\n380#1:629\n380#1:638\n85#1:645,7\n85#1:680\n85#1:685\n175#1:689,7\n175#1:724\n175#1:729\n283#1:795,7\n283#1:830\n283#1:835\n263#1:772\n205#1:737,6\n213#1:743,6\n214#1:749,6\n215#1:755,6\n274#1:775\n274#1:776,3\n275#1:779\n275#1:780,3\n276#1:783\n276#1:784,3\n277#1:787\n277#1:788,3\n278#1:791\n278#1:792,3\n*E\n"})
/* loaded from: classes8.dex */
public final class bif {
    public static final Unit A(AssessmentRecord assessmentRecord, int i, Composer composer, int i2) {
        u(assessmentRecord, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void l(@NotNull final AssessmentRecord data, final boolean z, @Nullable Composer composer, final int i) {
        int i2;
        final List<HrvFocusBehaviorItem> listEmptyList;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(1266543572);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1266543572, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.HrvFocusActionCardV2 (QuicklyCheckupV2HrvCompose.kt:232)");
            }
            HrvInfo hrvInfo = (HrvInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getHrvInfo(), HrvInfo.class);
            if (hrvInfo == null || (listEmptyList = hrvInfo.getHrvFocusBehaviorList()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            final int timestamp = (int) (data.getTimestamp() / 1000);
            final Resources resources = ((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext())).getResources();
            final boolean z2 = !listEmptyList.isEmpty();
            ijf.g(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_focus_action_title, null, null, ComposableLambdaKt.rememberComposableLambda(733466553, true, new Function3() { // from class: com.oplus.aiunit.vision.qhf
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return bif.m(listEmptyList, z2, timestamp, resources, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3456, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.shf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bif.o(data, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit m(List list, boolean z, int i, Resources resources, ColumnScope CommonCard, Composer composer, int i2) throws Resources.NotFoundException {
        String strN;
        Intrinsics.checkNotNullParameter(CommonCard, "$this$CommonCard");
        if ((i2 & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(733466553, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.HrvFocusActionCardV2.<anonymous> (QuicklyCheckupV2HrvCompose.kt:256)");
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Integer numH = QuicklyCheckupV2DateUtil.INSTANCE.h(Integer.valueOf(((HrvFocusBehaviorItem) it.next()).getBehaviorType()));
                String string = numH != null ? resources.getString(numH.intValue()) : null;
                if (string != null) {
                    arrayList.add(string);
                }
            }
            int size = list.size();
            if (size == 1) {
                Intrinsics.checkNotNull(resources);
                int i3 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao1;
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                strN = n(resources, i3, Arrays.copyOf(strArr, strArr.length));
            } else if (size == 2) {
                Intrinsics.checkNotNull(resources);
                int i4 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao2;
                String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
                strN = n(resources, i4, Arrays.copyOf(strArr2, strArr2.length));
            } else if (size == 3) {
                Intrinsics.checkNotNull(resources);
                int i5 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao3;
                String[] strArr3 = (String[]) arrayList.toArray(new String[0]);
                strN = n(resources, i5, Arrays.copyOf(strArr3, strArr3.length));
            } else if (size == 4) {
                Intrinsics.checkNotNull(resources);
                int i6 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao4;
                String[] strArr4 = (String[]) arrayList.toArray(new String[0]);
                strN = n(resources, i6, Arrays.copyOf(strArr4, strArr4.length));
            } else if (size != 5) {
                strN = "";
            } else {
                Intrinsics.checkNotNull(resources);
                int i7 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_dunhao5;
                String[] strArr5 = (String[]) arrayList.toArray(new String[0]);
                strN = n(resources, i7, Arrays.copyOf(strArr5, strArr5.length));
            }
            composer.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (z) {
                composer.startReplaceGroup(1995522972);
            } else {
                composer.startReplaceGroup(1995523463);
                strN = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_focus_action_normal, composer, 0);
            }
            composer.endReplaceGroup();
            TextKt.m1514Text4IGK_g(strN, rowScopeInstance.alignByBaseline(companion), 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.m(z, composer, 0), composer, ConfigPackage.FRAME_SIZE_4, 0, 65524);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (z) {
                composer.startReplaceGroup(-2090016759);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_focus_action_week_title, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composer, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer, 0), composer, 48, 0, 65528);
                p(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), list, i, composer, 6);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-2089532818);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_focus_action_normal_content, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer, 0), composer, 48, 0, 65532);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final String n(Resources resources, int i, Object... objArr) throws Resources.NotFoundException {
        String string = resources.getString(i, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final Unit o(AssessmentRecord assessmentRecord, boolean z, int i, Composer composer, int i2) {
        l(assessmentRecord, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void p(@NotNull final Modifier modifier, @NotNull final List<HrvFocusBehaviorItem> list, final int i, @Nullable Composer composer, final int i2) throws Resources.NotFoundException {
        Composer composer2;
        int i3;
        int i4;
        String strStringResource;
        char c;
        char c2;
        int iM4263getEnde0LSkKk;
        ArrayList arrayList;
        int i5 = 7;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(list, "list");
        Composer composerStartRestartGroup = composer.startRestartGroup(-920397965);
        int i6 = (i2 & 6) == 0 ? (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-920397965, i6, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.HrvFocusActionChart (QuicklyCheckupV2HrvCompose.kt:320)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0);
            LocalDate localDateT = z45.t(i * 1000);
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNull(localDateNow);
            Integer numValueOf = Intrinsics.areEqual(z45.k(localDateNow), z45.k(localDateT)) ? Integer.valueOf(localDateNow.getDayOfWeek().getValue()) : null;
            String[] strArrStringArrayResource = StringResources_androidKt.stringArrayResource(R$array.lib_base_week_sun_to_sat, composerStartRestartGroup, 0);
            ArrayList arrayList2 = new ArrayList(7);
            int i7 = 0;
            while (i7 < 7) {
                i7++;
                arrayList2.add((numValueOf != null && numValueOf.intValue() == i7) ? w0h.j(com.heytap.health.base.R$string.lib_base_chart_today) : strArrStringArrayResource[i7 % 7]);
            }
            Object obj = null;
            ArrayList arrayList3 = arrayList2;
            float f = 12;
            float f2 = 8;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(BackgroundKt.m201backgroundbw27NRU(modifier, Color.m2058copywmQWz5c$default(jColorResource, 0.02f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(10))), Dp.m4370constructorimpl(f2), 0.0f, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            int i8 = 12;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            int i9 = 0;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            int i10 = 1;
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1667390223);
            for (HrvFocusBehaviorItem hrvFocusBehaviorItem : list) {
                QuicklyCheckupV2DateUtil.Companion companion2 = QuicklyCheckupV2DateUtil.INSTANCE;
                Integer numH = companion2.h(Integer.valueOf(hrvFocusBehaviorItem.getBehaviorType()));
                List<Boolean> listC = companion2.c(hrvFocusBehaviorItem.getFocusDayData(), i5);
                List<Boolean> list2 = listC;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    i3 = i9;
                } else {
                    Iterator<T> it = list2.iterator();
                    int i11 = i9;
                    while (it.hasNext()) {
                        if (((Boolean) it.next()).booleanValue() && (i11 = i11 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                    i3 = i11;
                }
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), 0.0f, i10, obj);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.Horizontal start = arrangement.getStart();
                Alignment.Companion companion4 = Alignment.INSTANCE;
                int i12 = i9;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion4.getTop(), composerStartRestartGroup, i12);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, i12);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion5.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
                if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                if (numH == null) {
                    composerStartRestartGroup.startReplaceGroup(-443438319);
                    composerStartRestartGroup.endReplaceGroup();
                    strStringResource = null;
                    i4 = 0;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-443438318);
                    i4 = 0;
                    strStringResource = StringResources_androidKt.stringResource(numH.intValue(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (strStringResource == null) {
                    strStringResource = "";
                }
                long j = jColorResource;
                float f3 = f;
                int i13 = i8;
                Composer composer3 = composerStartRestartGroup;
                ArrayList arrayList4 = arrayList3;
                TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, j, TextUnitKt.getSp(i8), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 131058);
                SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion3, 1.0f, false, 2, null), composer3, i4);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_day_unit, new Object[]{c3d.h(i3)}, composer3, i4), (Modifier) null, j, TextUnitKt.getSp(i13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 131058);
                jColorResource = j;
                composerStartRestartGroup = composer3;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                float f4 = 5;
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion4.getTop(), composerStartRestartGroup, i4);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, i4);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion5.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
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
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion5.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion5.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion5.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, Integer.valueOf(i4));
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                composerStartRestartGroup.startReplaceGroup(-1215167172);
                int i14 = i4;
                for (Object obj2 : list2) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceGroup(558932955);
                        SpacerKt.Spacer(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(2)), composerStartRestartGroup, 6);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(544440827);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(RowScope.weight$default(rowScopeInstance, SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(f3)), 1.0f, false, 2, null), ColorKt.Color(zBooleanValue ? 4294055776L : 4292993505L), RoundedCornerShapeKt.RoundedCornerShape(50)), composerStartRestartGroup, i4);
                    i14 = i15;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                Object obj3 = null;
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, i4);
                char c3 = 17958;
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, i4);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor4 = companion6.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default3);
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
                int i16 = i4;
                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy3, companion6.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion6.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion6.getSetCompositeKeyHash();
                if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, Integer.valueOf(i16));
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(2014833121);
                int i17 = i16;
                for (Object obj4 : list2) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    ((Boolean) obj4).getClass();
                    if (i17 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1904686170);
                        c = 2;
                        c2 = 6;
                        SpacerKt.Spacer(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(2)), composerStartRestartGroup, 6);
                    } else {
                        c = 2;
                        c2 = 6;
                        composerStartRestartGroup.startReplaceGroup(1889634554);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (i17 == 0) {
                        iM4263getEnde0LSkKk = TextAlign.INSTANCE.m4267getStarte0LSkKk();
                        arrayList = arrayList4;
                    } else {
                        iM4263getEnde0LSkKk = i17 == listC.size() + (-1) ? TextAlign.INSTANCE.m4263getEnde0LSkKk() : TextAlign.INSTANCE.m4262getCentere0LSkKk();
                        arrayList = arrayList4;
                    }
                    ArrayList arrayList5 = arrayList;
                    RowScopeInstance rowScopeInstance3 = rowScopeInstance2;
                    Composer composer4 = composerStartRestartGroup;
                    TextKt.m1514Text4IGK_g((String) arrayList.get(i17), RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), Color.m2058copywmQWz5c$default(jColorResource, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4263getEnde0LSkKk), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, ConfigPackage.FRAME_SIZE_4, 0, 130544);
                    obj3 = obj3;
                    composerStartRestartGroup = composer4;
                    i17 = i18;
                    jColorResource = jColorResource;
                    rowScopeInstance2 = rowScopeInstance3;
                    c3 = c3;
                    arrayList4 = arrayList5;
                }
                Composer composer5 = composerStartRestartGroup;
                i10 = 1;
                composer5.endReplaceGroup();
                composer5.endReplaceableGroup();
                composer5.endNode();
                composer5.endReplaceableGroup();
                composer5.endReplaceableGroup();
                obj = obj3;
                i9 = i16;
                f = f3;
                arrayList3 = arrayList4;
                i8 = i13;
                i5 = 7;
            }
            composer2 = composerStartRestartGroup;
            composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xhf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj5, Object obj6) {
                    return bif.q(modifier, list, i, i2, (Composer) obj5, ((Integer) obj6).intValue());
                }
            });
        }
    }

    public static final Unit q(Modifier modifier, List list, int i, int i2, Composer composer, int i3) throws Resources.NotFoundException {
        p(modifier, list, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void r(@NotNull final AssessmentRecord data, @Nullable Composer composer, final int i) {
        int i2;
        List<TimeToIntValueInfo> hrvValueList;
        TimeToIntValueInfo timeToIntValueInfoPrevious;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(583131155);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(583131155, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.HrvStateCardV2 (QuicklyCheckupV2HrvCompose.kt:60)");
            }
            HrvInfo hrvInfo = (HrvInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getHrvInfo(), HrvInfo.class);
            LocalDate localDateT = z45.t(data.getTimestamp());
            final int hrvLatestValue = hrvInfo != null ? hrvInfo.getHrvLatestValue() : 0;
            Integer numValueOf = null;
            if (hrvInfo != null && (hrvValueList = hrvInfo.getHrvValueList()) != null) {
                ListIterator<TimeToIntValueInfo> listIterator = hrvValueList.listIterator(hrvValueList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        timeToIntValueInfoPrevious = null;
                        break;
                    } else {
                        timeToIntValueInfoPrevious = listIterator.previous();
                        if (Intrinsics.areEqual(z45.t(timeToIntValueInfoPrevious.getTime() * 1000), localDateT)) {
                            break;
                        }
                    }
                }
                TimeToIntValueInfo timeToIntValueInfo = timeToIntValueInfoPrevious;
                if (timeToIntValueInfo != null) {
                    numValueOf = Integer.valueOf(timeToIntValueInfo.getTime());
                }
            }
            final Integer num = numValueOf;
            final int hrvState = hrvInfo != null ? hrvInfo.getHrvState() : 0;
            final Boolean boolA = mdf.g.b.a(data);
            final boolean z = boolA != null;
            ijf.g(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_state_title, null, null, ComposableLambdaKt.rememberComposableLambda(-1536800584, true, new Function3() { // from class: com.oplus.aiunit.vision.thf
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return bif.s(hrvState, z, num, hrvLatestValue, boolA, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.uhf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bif.t(data, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit s(int i, boolean z, Integer num, int i2, Boolean bool, ColumnScope CommonCard, Composer composer, int i3) {
        String strStringResource;
        String strValueOf;
        Intrinsics.checkNotNullParameter(CommonCard, "$this$CommonCard");
        if ((i3 & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1536800584, i3, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.HrvStateCardV2.<anonymous> (QuicklyCheckupV2HrvCompose.kt:77)");
            }
            if (i == 1) {
                composer.startReplaceGroup(603390435);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_state_level4, composer, 0);
                composer.endReplaceGroup();
            } else if (i == 2) {
                composer.startReplaceGroup(603393411);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_state_level3, composer, 0);
                composer.endReplaceGroup();
            } else if (i == 3) {
                composer.startReplaceGroup(603396387);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_state_level2, composer, 0);
                composer.endReplaceGroup();
            } else if (i != 4) {
                composer.startReplaceGroup(1525605540);
                composer.endReplaceGroup();
                strStringResource = "--";
            } else {
                composer.startReplaceGroup(603399363);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_state_level1, composer, 0);
                composer.endReplaceGroup();
            }
            composer.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Boolean bool2 = Boolean.TRUE;
            String str = strStringResource;
            TextKt.m1514Text4IGK_g(str, rowScopeInstance.alignByBaseline(companion), 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.m(Intrinsics.areEqual(bool, bool2), composer, 0), composer, ConfigPackage.FRAME_SIZE_4, 0, 65524);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (z) {
                composer.startReplaceGroup(1525903407);
                if (num == null || num.intValue() <= 0) {
                    strValueOf = String.valueOf(i2);
                } else {
                    strValueOf = i2 + "(" + z45.C(num.intValue() * 1000) + ")";
                }
                float f = 12;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_value_prefix, new Object[]{strValueOf}, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer, 0), composer, 48, 0, 65532);
                float fFloatValue = ((Number) RangesKt.coerceIn(Float.valueOf(i2 / 100.0f), RangesKt.rangeTo(0.0f, 1.0f))).floatValue();
                List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{0, 25, 50, 75, 100});
                Boolean bool3 = Boolean.FALSE;
                QuickCheckupV2ChartComposeKt.i(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), new MultiProgressBarBean(fFloatValue, 4, listListOf, CollectionsKt.listOf((Object[]) new Boolean[]{bool2, bool3, bool3, bool3, bool2}), CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4292993505L)), Color.m2049boximpl(ColorKt.Color(4292993505L)), Color.m2049boximpl(ColorKt.Color(4292993505L)), Color.m2049boximpl(ColorKt.Color(4292993505L))}), null, null, 64, null), composer, 6);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1526896616);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_no_data, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer, 0), composer, 48, 0, 65532);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit t(AssessmentRecord assessmentRecord, int i, Composer composer, int i2) {
        r(assessmentRecord, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0225  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void u(@NotNull final AssessmentRecord data, @Nullable Composer composer, final int i) {
        List<TimeToIntValueInfo> listEmptyList;
        boolean z;
        List listReversed;
        QuicklyCheckupV2DateUtil.Companion.TimeStepType timeStepType;
        LocalDate localDateMinusMonths;
        LocalDate localDate;
        char c;
        final boolean z2;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-296714881);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i : i;
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            char c2 = 65535;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-296714881, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.HrvWeekStateCardV2 (QuicklyCheckupV2HrvCompose.kt:137)");
            }
            HrvInfo hrvInfo = (HrvInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(data.getHrvInfo(), HrvInfo.class);
            final int hrvWeekState = hrvInfo != null ? hrvInfo.getHrvWeekState() : 0;
            if (hrvInfo == null || (listEmptyList = hrvInfo.getHrvValueList()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            final LocalDate localDateT = z45.t(data.getTimestamp());
            final boolean zAreEqual = Intrinsics.areEqual(localDateT, LocalDate.now());
            QuicklyCheckupV2DateUtil.Companion companion = QuicklyCheckupV2DateUtil.INSTANCE;
            List<TimeToIntValueInfo> list = listEmptyList;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(Integer.valueOf(((TimeToIntValueInfo) obj).getTime()), obj);
            }
            QuicklyCheckupV2DateUtil.Companion.TimeStepType timeStepType2 = QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day;
            LocalDate localDateP = z45.p(localDateT);
            Intrinsics.checkNotNullExpressionValue(localDateP, "sundayOfWeek(...)");
            long j = 1000;
            int iN = (int) (z45.n(localDateP) / j);
            if (linkedHashMap.isEmpty()) {
                listReversed = CollectionsKt.emptyList();
                z = true;
            } else {
                LocalDate localDateT2 = z45.t(iN * 1000);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    linkedHashMap2.put(timeStepType2 == QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day ? z45.t(((Number) entry.getKey()).longValue() * 1000) : z45.o(z45.t(((Number) entry.getKey()).longValue() * 1000)), entry.getValue());
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                int i3 = 0;
                while (i3 < 7) {
                    if (timeStepType2 == QuicklyCheckupV2DateUtil.Companion.TimeStepType.Day) {
                        timeStepType = timeStepType2;
                        localDateMinusMonths = localDateT2.minusDays(i3);
                    } else {
                        timeStepType = timeStepType2;
                        localDateMinusMonths = localDateT2.minusMonths(i3);
                    }
                    if (linkedHashMap2.containsKey(localDateMinusMonths)) {
                        Object obj2 = linkedHashMap2.get(localDateMinusMonths);
                        Intrinsics.checkNotNull(obj2);
                        linkedHashMap3.put(localDateMinusMonths, obj2);
                        c = c2;
                        localDate = localDateT2;
                    } else {
                        Intrinsics.checkNotNull(localDateMinusMonths);
                        localDate = localDateT2;
                        c = 65535;
                        linkedHashMap3.put(localDateMinusMonths, new TimeToIntValueInfo((int) (z45.n(localDateMinusMonths) / j), -1));
                    }
                    i3++;
                    c2 = c;
                    timeStepType2 = timeStepType;
                    localDateT2 = localDate;
                }
                z = true;
                Collection collectionValues = linkedHashMap3.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                listReversed = CollectionsKt.reversed(collectionValues);
            }
            final List list2 = listReversed;
            List list3 = list2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((TimeToIntValueInfo) it.next()).getValue()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : arrayList) {
                if (((Number) obj3).intValue() > 0) {
                    arrayList2.add(obj3);
                }
            }
            final int iAverageOfInt = (int) CollectionsKt.averageOfInt(arrayList2);
            final Boolean boolA = mdf.h.b.a(data);
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                z2 = false;
                ijf.g(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_week_state_title_v2, null, null, ComposableLambdaKt.rememberComposableLambda(-1063908444, z, new Function3() { // from class: com.oplus.aiunit.vision.vhf
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        return bif.v(hrvWeekState, z2, iAverageOfInt, list2, zAreEqual, localDateT, boolA, (ColumnScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    if (((TimeToIntValueInfo) it2.next()).getValue() > 0) {
                        z2 = z;
                        break;
                    }
                }
                z2 = false;
                ijf.g(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_week_state_title_v2, null, null, ComposableLambdaKt.rememberComposableLambda(-1063908444, z, new Function3() { // from class: com.oplus.aiunit.vision.vhf
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        return bif.v(hrvWeekState, z2, iAverageOfInt, list2, zAreEqual, localDateT, boolA, (ColumnScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.whf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return bif.A(data, i, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit v(int i, boolean z, int i2, List list, final boolean z2, final LocalDate localDate, Boolean bool, ColumnScope CommonCard, Composer composer, int i3) throws Resources.NotFoundException {
        String strStringResource;
        Intrinsics.checkNotNullParameter(CommonCard, "$this$CommonCard");
        if ((i3 & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1063908444, i3, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.HrvWeekStateCardV2.<anonymous> (QuicklyCheckupV2HrvCompose.kt:167)");
            }
            if (i == 1) {
                composer.startReplaceGroup(-213796273);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_state_level4, composer, 0);
                composer.endReplaceGroup();
            } else if (i == 2) {
                composer.startReplaceGroup(-213793297);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_state_level3, composer, 0);
                composer.endReplaceGroup();
            } else if (i == 3) {
                composer.startReplaceGroup(-213790321);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_state_level2, composer, 0);
                composer.endReplaceGroup();
            } else if (i != 4) {
                composer.startReplaceGroup(1962621368);
                composer.endReplaceGroup();
                strStringResource = "--";
            } else {
                composer.startReplaceGroup(-213787345);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_state_level1, composer, 0);
                composer.endReplaceGroup();
            }
            composer.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            TextKt.m1514Text4IGK_g(strStringResource, RowScopeInstance.INSTANCE.alignByBaseline(companion), 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.m(Intrinsics.areEqual(bool, Boolean.TRUE), composer, 0), composer, ConfigPackage.FRAME_SIZE_4, 0, 65524);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (z) {
                composer.startReplaceGroup(1962938455);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_week_avg, new Object[]{c3d.h(i2)}, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer, 0), composer, 48, 0, 65532);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    TimeToIntValueInfo timeToIntValueInfo = (TimeToIntValueInfo) it.next();
                    linkedHashMap.put(Integer.valueOf(timeToIntValueInfo.getTime()), Float.valueOf(timeToIntValueInfo.getValue() > 0 ? timeToIntValueInfo.getValue() : -1.0f));
                }
                final String[] strArrStringArrayResource = StringResources_androidKt.stringArrayResource(R$array.lib_base_week_sun_to_sat, composer, 0);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                List listListOf = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(25.0f), Float.valueOf(50.0f), Float.valueOf(75.0f), Float.valueOf(100.0f)});
                float fM4370constructorimpl = Dp.m4370constructorimpl(96);
                float fM4370constructorimpl2 = Dp.m4370constructorimpl(24);
                boolean zChanged = composer.changed(z2) | composer.changedInstance(localDate) | composer.changedInstance(strArrStringArrayResource);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function2() { // from class: com.oplus.aiunit.vision.yhf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return bif.w(z2, localDate, strArrStringArrayResource, ((Integer) obj).intValue(), ((Float) obj2).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function2 function2 = (Function2) objRememberedValue;
                Object objRememberedValue2 = composer.rememberedValue();
                Composer.Companion companion4 = Composer.INSTANCE;
                if (objRememberedValue2 == companion4.getEmpty()) {
                    objRememberedValue2 = new Function2() { // from class: com.oplus.aiunit.vision.zhf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return bif.x(((Integer) obj).intValue(), ((Float) obj2).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function2 function22 = (Function2) objRememberedValue2;
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == companion4.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.aif
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return bif.y(((Float) obj).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Function1 function1 = (Function1) objRememberedValue3;
                Object objRememberedValue4 = composer.rememberedValue();
                if (objRememberedValue4 == companion4.getEmpty()) {
                    objRememberedValue4 = new Function2() { // from class: com.oplus.aiunit.vision.rhf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Boolean.valueOf(bif.z(((Integer) obj).intValue(), ((Float) obj2).floatValue()));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                QuickCheckupV2ChartComposeKt.r(companion3, linkedHashMap, listListOf, fM4370constructorimpl, fM4370constructorimpl2, false, function2, function22, function1, (Function2) objRememberedValue4, null, composer, 918777222, 0, 1024);
                composer.endReplaceGroup();
            } else {
                Composer composer2 = composer;
                if (i == 0) {
                    composer2.startReplaceGroup(1964485913);
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_hrv_week_no_data, composer2, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, ijf.l(composer2, 0), composer, 48, 0, 65532);
                    composer2 = composer;
                } else {
                    composer2.startReplaceGroup(1955837502);
                }
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Pair w(boolean z, LocalDate localDate, String[] strArr, int i, float f) {
        return (z && Intrinsics.areEqual(localDate, z45.t(((long) ((int) f)) * 1000))) ? TuplesKt.to(w0h.j(com.heytap.health.base.R$string.lib_base_chart_today), Boolean.TRUE) : TuplesKt.to(strArr[z45.A(z45.t(((int) f) * 1000)) % 7], Boolean.FALSE);
    }

    public static final String x(int i, float f) {
        return String.valueOf((int) f);
    }

    public static final String y(float f) {
        return String.valueOf((int) f);
    }

    public static final boolean z(int i, float f) {
        return false;
    }
}
