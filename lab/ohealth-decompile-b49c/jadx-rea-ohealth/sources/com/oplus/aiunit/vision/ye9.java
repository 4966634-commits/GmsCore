package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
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
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.te9;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\t\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/base/resposiveui/config/NearUIConfig$Status;", "foldState", "", "Lcom/oplus/aiunit/vision/te9$b;", "dataList", "Lkotlin/Function1;", "Landroid/content/Context;", "", "click", "g", "(Lcom/heytap/health/base/resposiveui/config/NearUIConfig$Status;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "data", "Landroidx/compose/ui/Modifier;", "modifier", "e", "(Lcom/oplus/aiunit/vision/te9$b;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeAdvanceData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeAdvanceData.kt\ncom/heytap/sports/home/card/badminton/HomeAdvanceDataKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,305:1\n77#2:306\n154#3:307\n154#3:320\n154#3:392\n154#3:393\n154#3:430\n154#3:436\n154#3:437\n154#3:438\n154#3:439\n154#3:485\n154#3:486\n154#3:487\n154#3:488\n154#3:489\n154#3:490\n154#3:491\n154#3:492\n154#3:499\n154#3:500\n154#3:501\n154#3:537\n154#3:538\n154#3:539\n154#3:540\n1225#4,6:308\n1225#4,6:314\n68#5,6:321\n74#5:355\n78#5:449\n78#6,11:327\n78#6,11:363\n78#6,11:401\n91#6:434\n91#6:443\n91#6:448\n78#6,11:456\n91#6:497\n78#6,11:508\n78#6,11:547\n91#6:579\n91#6:584\n456#7,8:338\n464#7,3:352\n456#7,8:374\n464#7,3:388\n456#7,8:412\n464#7,3:426\n467#7,3:431\n467#7,3:440\n467#7,3:445\n456#7,8:467\n464#7,3:481\n467#7,3:494\n456#7,8:519\n464#7,3:533\n456#7,8:558\n464#7,3:572\n467#7,3:576\n467#7,3:581\n3737#8,6:346\n3737#8,6:382\n3737#8,6:420\n3737#8,6:475\n3737#8,6:527\n3737#8,6:566\n73#9,7:356\n80#9:391\n84#9:444\n74#9,6:502\n80#9:536\n84#9:585\n86#10,7:394\n93#10:429\n97#10:435\n87#10,6:450\n93#10:484\n97#10:498\n87#10,6:541\n93#10:575\n97#10:580\n1#11:493\n*S KotlinDebug\n*F\n+ 1 HomeAdvanceData.kt\ncom/heytap/sports/home/card/badminton/HomeAdvanceDataKt\n*L\n111#1:306\n118#1:307\n124#1:320\n133#1:392\n135#1:393\n139#1:430\n145#1:436\n156#1:437\n158#1:438\n161#1:439\n174#1:485\n175#1:486\n176#1:487\n183#1:488\n206#1:489\n213#1:490\n214#1:491\n215#1:492\n234#1:499\n235#1:500\n237#1:501\n248#1:537\n259#1:538\n270#1:539\n275#1:540\n122#1:308,6\n123#1:314,6\n112#1:321,6\n112#1:355\n112#1:449\n112#1:327,11\n127#1:363,11\n137#1:401,11\n137#1:434\n127#1:443\n112#1:448\n171#1:456,11\n171#1:497\n230#1:508,11\n272#1:547,11\n272#1:579\n230#1:584\n112#1:338,8\n112#1:352,3\n127#1:374,8\n127#1:388,3\n137#1:412,8\n137#1:426,3\n137#1:431,3\n127#1:440,3\n112#1:445,3\n171#1:467,8\n171#1:481,3\n171#1:494,3\n230#1:519,8\n230#1:533,3\n272#1:558,8\n272#1:572,3\n272#1:576,3\n230#1:581,3\n112#1:346,6\n127#1:382,6\n137#1:420,6\n171#1:475,6\n230#1:527,6\n272#1:566,6\n127#1:356,7\n127#1:391\n127#1:444\n230#1:502,6\n230#1:536\n230#1:585\n137#1:394,7\n137#1:429\n137#1:435\n171#1:450,6\n171#1:484\n171#1:498\n272#1:541,6\n272#1:575\n272#1:580\n*E\n"})
/* loaded from: classes7.dex */
public final class ye9 {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void e(final te9.Data data, final Modifier modifier, Composer composer, final int i) {
        int i2;
        String desc;
        Integer numValueOf;
        Integer num;
        Composer composerStartRestartGroup = composer.startRestartGroup(1586975049);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1586975049, i2, -1, "com.heytap.sports.home.card.badminton.HighOrderItem (HomeAdvanceData.kt:169)");
            }
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement.Horizontal start = Arrangement.INSTANCE.getStart();
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            float f = 16;
            float f2 = 26;
            ImageKt.Image(PainterResources_androidKt.painterResource(data.getIconRes(), composerStartRestartGroup, 0), "", rowScopeInstance.align(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion3, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(f2)), Dp.m4370constructorimpl(f2)), companion.getCenterVertically()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(data.getTitleRes(), composerStartRestartGroup, 0), rowScopeInstance.align(RowScope.weight$default(rowScopeInstance, PaddingKt.m558paddingqDBjuR0$default(companion3, Dp.m4370constructorimpl(10), 0.0f, 0.0f, 0.0f, 14, null), 1.0f, false, 2, null), companion.getCenterVertically()), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_color_black, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131024);
            Integer numValueOf2 = null;
            if (data.getIsNoData()) {
                composerStartRestartGroup.startReplaceGroup(128738521);
                desc = StringResources_androidKt.stringResource(com.heytap.health.health_base.R$string.health_base_no_data, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
                num = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(128880408);
                composerStartRestartGroup.endReplaceGroup();
                desc = data.getDesc();
                if (data.getIsNoTrend()) {
                    numValueOf = null;
                } else {
                    int trend = data.getTrend();
                    numValueOf = Integer.valueOf(trend != -1 ? trend != 1 ? com.heytap.sports.R$drawable.sports_highorder_unchang : com.heytap.sports.R$drawable.sports_highorder_up : com.heytap.sports.R$drawable.sports_highorder_down);
                }
                num = numValueOf;
            }
            TextKt.m1514Text4IGK_g(desc, rowScopeInstance.align(PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 11, null), companion.getCenterVertically()), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_home_record_date, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131056);
            composerStartRestartGroup = composerStartRestartGroup;
            Modifier modifierAlign = rowScopeInstance.align(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 11, null), Dp.m4370constructorimpl(f)), Dp.m4370constructorimpl(f)), companion.getCenterVertically());
            if (num == null) {
                composerStartRestartGroup.startReplaceGroup(129622764);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(129622765);
                ImageKt.Image(PainterResources_androidKt.painterResource(num.intValue(), composerStartRestartGroup, 0), "", modifierAlign, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                int iIntValue = num.intValue();
                composerStartRestartGroup.endReplaceGroup();
                numValueOf2 = Integer.valueOf(iIntValue);
            }
            if (numValueOf2 == null) {
                composerStartRestartGroup.startReplaceGroup(129796954);
                BoxKt.Box(modifierAlign, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1666749125);
                composerStartRestartGroup.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xe9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ye9.f(data, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit f(te9.Data data, Modifier modifier, int i, Composer composer, int i2) {
        e(data, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void g(final NearUIConfig.Status status, final List<te9.Data> list, final Function1<? super Context, Unit> function1, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(62333084);
        int currentMarker = composerStartRestartGroup.getCurrentMarker();
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(status == null ? -1 : status.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(62333084, i2, -1, "com.heytap.sports.home.card.badminton.Items (HomeAdvanceData.kt:109)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Modifier.Companion companion = Modifier.INSTANCE;
            int i3 = 1;
            float f = 16;
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_step_card_view_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f)));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.INSTANCE;
            if (objRememberedValue == companion2.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            boolean zChangedInstance = ((i2 & 896) == 256) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion2.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.ue9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ye9.h(function1, context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(ClickableKt.m234clickableO2vRcR0$default(modifierM201backgroundbw27NRU, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null), Dp.m4370constructorimpl(f));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-2021886197);
            if (list == null || list.isEmpty()) {
                composerStartRestartGroup.endToMarker(currentMarker);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.ve9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ye9.i(status, list, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            float f2 = 0.0f;
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            if (status == NearUIConfig.Status.UNFOLD) {
                composerStartRestartGroup.startReplaceGroup(-812150357);
                float f3 = 14;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(BackgroundKt.m201backgroundbw27NRU(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_home_advance_item_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12))), 0.0f, Dp.m4370constructorimpl(f3), 0.0f, Dp.m4370constructorimpl(f3), 5, null);
                int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, list.size() - 1, 2);
                if (progressionLastElement >= 0) {
                    int i4 = 0;
                    while (true) {
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor3 = companion6.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion5);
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
                        Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy, companion6.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion6.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion6.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        e(list.get(i4), modifierM558paddingqDBjuR0$default, composerStartRestartGroup, 0);
                        float f4 = 8;
                        BoxKt.Box(SizeKt.m608width3ABfNKs(companion5, Dp.m4370constructorimpl(f4)), composerStartRestartGroup, 6);
                        if (i4 < list.size() - 1) {
                            composerStartRestartGroup.startReplaceGroup(1519522432);
                            e(list.get(i4 + 1), modifierM558paddingqDBjuR0$default, composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1573040791);
                            BoxKt.Box(RowScope.weight$default(rowScopeInstance, companion5, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i5 = i4 + 2;
                        if (i5 < list.size()) {
                            composerStartRestartGroup.startReplaceGroup(-811349875);
                            BoxKt.Box(SizeKt.m589height3ABfNKs(companion5, Dp.m4370constructorimpl(f4)), composerStartRestartGroup, 6);
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-817202334);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        if (i4 == progressionLastElement) {
                            break;
                        } else {
                            i4 = i5;
                        }
                    }
                }
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-811209414);
                int size = list.size();
                int i6 = 0;
                while (i6 < size) {
                    te9.Data data = list.get(i6);
                    Modifier.Companion companion7 = Modifier.INSTANCE;
                    int i7 = i6;
                    Modifier modifierM201backgroundbw27NRU2 = BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(companion7, f2, i3, null), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_home_advance_item_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12)));
                    float f5 = 14;
                    e(data, PaddingKt.m558paddingqDBjuR0$default(modifierM201backgroundbw27NRU2, 0.0f, Dp.m4370constructorimpl(f5), 0.0f, Dp.m4370constructorimpl(f5), 5, null), composerStartRestartGroup, 0);
                    if (i7 != list.size() - 1) {
                        composerStartRestartGroup.startReplaceGroup(-810669363);
                        BoxKt.Box(SizeKt.m589height3ABfNKs(companion7, Dp.m4370constructorimpl(8)), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-817202334);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    i3 = 1;
                    i6 = i7 + 1;
                    f2 = 0.0f;
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.we9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ye9.j(status, list, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit h(Function1 function1, Context context) {
        function1.invoke(context);
        return Unit.INSTANCE;
    }

    public static final Unit i(NearUIConfig.Status status, List list, Function1 function1, int i, Composer composer, int i2) {
        g(status, list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit j(NearUIConfig.Status status, List list, Function1 function1, int i, Composer composer, int i2) {
        g(status, list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
