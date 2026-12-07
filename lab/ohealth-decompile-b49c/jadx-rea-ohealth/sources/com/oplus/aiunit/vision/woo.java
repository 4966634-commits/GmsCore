package com.oplus.aiunit.vision;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.IconKt;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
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
import com.heytap.health.sunshine.bean.VitaminIntakeRecord;
import com.oplus.aiunit.core.ConfigPackage;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\u001a\u001d\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0014¨\u0006\u0019"}, d2 = {"", "Lcom/heytap/health/sunshine/bean/VitaminIntakeRecord;", "records", "", "o", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "", "month", "", "expanded", "Lkotlin/Function0;", "onToggle", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "record", "j", "(Lcom/heytap/health/sunshine/bean/VitaminIntakeRecord;Landroidx/compose/runtime/Composer;I)V", "", "timestampMillis", "x", "(J)Ljava/lang/String;", "key", "w", "(Ljava/lang/String;)Ljava/lang/String;", "v", "sunshine_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVitaminIntakeRecordActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VitaminIntakeRecordActivity.kt\ncom/heytap/health/sunshine/ui/detail/VitaminIntakeRecordActivityKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,282:1\n69#2,5:283\n74#2:316\n78#2:369\n78#3,11:288\n78#3,11:324\n91#3:363\n91#3:368\n78#3,11:430\n91#3:463\n78#3,11:468\n91#3:500\n78#3,11:521\n91#3:563\n456#4,8:299\n464#4,3:313\n456#4,8:335\n464#4,3:349\n467#4,3:360\n467#4,3:365\n456#4,8:441\n464#4,3:455\n467#4,3:460\n456#4,8:479\n464#4,3:493\n467#4,3:497\n456#4,8:532\n464#4,3:546\n467#4,3:560\n3737#5,6:307\n3737#5,6:343\n3737#5,6:449\n3737#5,6:487\n3737#5,6:540\n73#6,7:317\n80#6:352\n84#6:364\n74#6,6:515\n80#6:549\n84#6:564\n1225#7,6:353\n1225#7,3:370\n1228#7,3:387\n1225#7,6:390\n1225#7,6:396\n1225#7,6:402\n1225#7,6:409\n1225#7,6:415\n1225#7,6:421\n1225#7,6:550\n154#8:359\n154#8:408\n154#8:427\n154#8:459\n154#8:465\n154#8:512\n154#8:513\n154#8:514\n154#8:558\n1491#9:373\n1516#9,3:374\n1519#9,3:384\n1374#9:502\n1460#9,2:503\n1563#9:505\n1634#9,3:506\n1462#9,3:509\n1878#9,2:556\n1880#9:559\n1869#9:565\n1068#9:566\n1870#9:567\n382#10,7:377\n91#11,2:428\n93#11:458\n97#11:464\n91#11,2:466\n93#11:496\n97#11:501\n*S KotlinDebug\n*F\n+ 1 VitaminIntakeRecordActivity.kt\ncom/heytap/health/sunshine/ui/detail/VitaminIntakeRecordActivityKt\n*L\n112#1:283,5\n112#1:316\n112#1:369\n112#1:288,11\n116#1:324,11\n116#1:363\n112#1:368\n187#1:430,11\n187#1:463\n221#1:468,11\n221#1:500\n150#1:521,11\n150#1:563\n112#1:299,8\n112#1:313,3\n116#1:335,8\n116#1:349,3\n116#1:360,3\n112#1:365,3\n187#1:441,8\n187#1:455,3\n187#1:460,3\n221#1:479,8\n221#1:493,3\n221#1:497,3\n150#1:532,8\n150#1:546,3\n150#1:560,3\n112#1:307,6\n116#1:343,6\n187#1:449,6\n221#1:487,6\n150#1:540,6\n116#1:317,7\n116#1:352\n116#1:364\n150#1:515,6\n150#1:549\n150#1:564\n121#1:353,6\n134#1:370,3\n134#1:387,3\n135#1:390,6\n136#1:396,6\n137#1:402,6\n143#1:409,6\n192#1:415,6\n193#1:421,6\n163#1:550,6\n122#1:359\n141#1:408\n194#1:427\n213#1:459\n224#1:465\n152#1:512\n156#1:513\n158#1:514\n171#1:558\n134#1:373\n134#1:374,3\n134#1:384,3\n272#1:502\n272#1:503,2\n273#1:505\n273#1:506,3\n272#1:509,3\n168#1:556,2\n168#1:559\n144#1:565\n146#1:566\n144#1:567\n134#1:377,7\n187#1:428,2\n187#1:458\n187#1:464\n221#1:466,2\n221#1:496\n221#1:501\n*E\n"})
/* loaded from: classes11.dex */
public final class woo {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 VitaminIntakeRecordActivity.kt\ncom/heytap/health/sunshine/ui/detail/VitaminIntakeRecordActivityKt\n*L\n1#1,328:1\n146#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((VitaminIntakeRecord) t2).getTimestampMillis()), Long.valueOf(((VitaminIntakeRecord) t).getTimestampMillis()));
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void j(final VitaminIntakeRecord vitaminIntakeRecord, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(789218937);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(vitaminIntakeRecord) : composerStartRestartGroup.changedInstance(vitaminIntakeRecord) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(789218937, i2, -1, "com.heytap.health.sunshine.ui.detail.IntakeRow (VitaminIntakeRecordActivity.kt:219)");
            }
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(16), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String strV = v(vitaminIntakeRecord.getTimestampMillis());
            long sp = TextUnitKt.getSp(14);
            int i3 = com.heytap.health.health_base.R$color.health_base_black_90alpha;
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(strV, (Modifier) null, ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_vitamin_iu_format, new Object[]{Integer.valueOf(vitaminIntakeRecord.getIntakeIU())}, composer2, 0), (Modifier) null, ColorResources_androidKt.colorResource(i3, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.too
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return woo.k(vitaminIntakeRecord, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit k(VitaminIntakeRecord vitaminIntakeRecord, int i, Composer composer, int i2) {
        j(vitaminIntakeRecord, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void l(final String str, boolean z, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        String strStringResource;
        Composer composer2;
        final boolean z2 = z;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1568781920);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1568781920, i2, -1, "com.heytap.health.sunshine.ui.detail.MonthSection (VitaminIntakeRecordActivity.kt:185)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.INSTANCE;
            if (objRememberedValue == companion2.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            boolean z3 = (i2 & 896) == 256;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue2 == companion2.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.uoo
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return woo.m(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            float f = 12;
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxWidth$default, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f));
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            long sp = TextUnitKt.getSp(16);
            FontWeight medium = FontWeight.INSTANCE.getMedium();
            int i3 = com.heytap.health.health_base.R$color.health_base_black_90alpha;
            TextKt.m1514Text4IGK_g(str, (Modifier) null, ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i2 & 14) | 199680, 0, 131026);
            Painter painterPainterResource = PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_ic_arrow_right, composerStartRestartGroup, 0);
            z2 = z;
            if (z2) {
                composerStartRestartGroup.startReplaceGroup(273650920);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_collapse, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(273742122);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_expand, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            IconKt.m1364Iconww6aTOc(painterPainterResource, strStringResource, RotateKt.rotate(SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(16)), z2 ? -90.0f : 90.0f), ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0);
            composer2 = composerStartRestartGroup;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.voo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return woo.n(str, z2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit m(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit n(String str, boolean z, Function0 function0, int i, Composer composer, int i2) {
        l(str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0234  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(@NotNull final List<VitaminIntakeRecord> records, @Nullable Composer composer, final int i) {
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(records, "records");
        Composer composerStartRestartGroup = composer.startRestartGroup(1970250163);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(records) ? 4 : 2) | i : i;
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1970250163, i2, -1, "com.heytap.health.sunshine.ui.detail.VitaminIntakePanelContent (VitaminIntakeRecordActivity.kt:109)");
            }
            if (!records.isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(695591631);
                composerStartRestartGroup.endReplaceGroup();
                boolean zChanged = composerStartRestartGroup.changed(records);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    Object obj = objRememberedValue;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj2 : records) {
                            String strX = x(((VitaminIntakeRecord) obj2).getTimestampMillis());
                            Object arrayList = linkedHashMap.get(strX);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                linkedHashMap.put(strX, arrayList);
                            }
                            ((List) arrayList).add(obj2);
                        }
                        composerStartRestartGroup.updateRememberedValue(linkedHashMap);
                        obj = linkedHashMap;
                    }
                    final Map map = (Map) obj;
                    boolean zChanged2 = composerStartRestartGroup.changed(map);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = CollectionsKt.sortedDescending(map.keySet());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final List list = (List) objRememberedValue2;
                    boolean zChanged3 = composerStartRestartGroup.changed(list);
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = CollectionsKt.toSet(CollectionsKt.take(list, 2));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final Set set = (Set) objRememberedValue3;
                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    Composer.Companion companion = Composer.INSTANCE;
                    if (objRememberedValue4 == companion.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt.mutableStateMapOf();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objRememberedValue4;
                    final boolean zIsSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0);
                    float f = 16;
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 2, null), 0.0f, 1, null);
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(map) | composerStartRestartGroup.changedInstance(set) | composerStartRestartGroup.changed(zIsSystemInDarkTheme);
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue5 == companion.getEmpty()) {
                        Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.poo
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return woo.p(list, map, snapshotStateMap, set, zIsSystemInDarkTheme, (LazyListScope) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function1);
                        objRememberedValue5 = function1;
                    }
                    composer2 = composerStartRestartGroup;
                    LazyDslKt.LazyColumn(modifierFillMaxWidth$default, null, null, false, null, null, null, false, (Function1) objRememberedValue5, composer2, 6, 254);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                scopeUpdateScopeEndRestartGroup.updateScope(function2);
            }
            composerStartRestartGroup.startReplaceGroup(699677679);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion2, 0.0f, 1, null);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            Alignment center = companion3.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default);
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
            Alignment.Horizontal centerHorizontally = companion3.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion2);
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
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Painter painterPainterResource = PainterResources_androidKt.painterResource(com.heytap.health.sunshine.R$drawable.health_sunshine_empty_record, composerStartRestartGroup, 0);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.oplus.aiunit.vision.noo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return woo.t((SemanticsPropertyReceiver) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            ImageKt.Image(painterPainterResource, (String) null, SizeKt.m603size3ABfNKs(SemanticsModifierKt.clearAndSetSemantics(companion2, (Function1) objRememberedValue6), Dp.m4370constructorimpl(120)), (Alignment) null, ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, 104);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_no_record, composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                function2 = new Function2() { // from class: com.oplus.aiunit.vision.ooo
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return woo.u(records, i, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                };
                scopeUpdateScopeEndRestartGroup.updateScope(function2);
            }
            return;
        }
        composerStartRestartGroup.skipToGroupEnd();
        composer2 = composerStartRestartGroup;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.qoo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return woo.s(records, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit p(List list, Map map, final SnapshotStateMap snapshotStateMap, final Set set, boolean z, LazyListScope lazyListScope) {
        LazyListScope LazyColumn = lazyListScope;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final String str = (String) it.next();
            final String strW = w(str);
            List listEmptyList = (List) map.get(str);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            final List listSortedWith = CollectionsKt.sortedWith(listEmptyList, new a());
            Boolean bool = (Boolean) snapshotStateMap.get(str);
            final boolean zBooleanValue = bool != null ? bool.booleanValue() : set.contains(str);
            final long jColor = ColorKt.Color(z ? 4279834905L : 4294967295L);
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-625773071, true, new Function3() { // from class: com.oplus.aiunit.vision.roo
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return woo.q(jColor, strW, zBooleanValue, str, set, listSortedWith, snapshotStateMap, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            LazyColumn = lazyListScope;
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit q(long j, String str, boolean z, final String str2, final Set set, List list, final SnapshotStateMap snapshotStateMap, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-625773071, i, -1, "com.heytap.health.sunshine.ui.detail.VitaminIntakePanelContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VitaminIntakeRecordActivity.kt:149)");
            }
            float f = 16;
            Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), 0.0f, 1, null), j, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12))), Dp.m4370constructorimpl(f));
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            boolean zChanged = composer.changed(str2) | composer.changedInstance(set);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.soo
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return woo.r(snapshotStateMap, str2, set);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            l(str, z, (Function0) objRememberedValue, composer, 0);
            if (z) {
                composer.startReplaceGroup(536956495);
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    j((VitaminIntakeRecord) obj, composer, 0);
                    if (i2 != CollectionsKt.getLastIndex(list)) {
                        composer.startReplaceGroup(1309105504);
                        SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(8)), composer, 6);
                    } else {
                        composer.startReplaceGroup(1302433064);
                    }
                    composer.endReplaceGroup();
                    i2 = i3;
                }
            } else {
                composer.startReplaceGroup(530455547);
            }
            composer.endReplaceGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit r(SnapshotStateMap snapshotStateMap, String str, Set set) {
        snapshotStateMap.put(str, Boolean.valueOf(!(((Boolean) snapshotStateMap.get(str)) != null ? r0.booleanValue() : set.contains(str))));
        return Unit.INSTANCE;
    }

    public static final Unit s(List list, int i, Composer composer, int i2) {
        o(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit t(SemanticsPropertyReceiver clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    public static final Unit u(List list, int i, Composer composer, int i2) {
        o(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final String v(long j) {
        String strD = op9.d(j, "MMMdd HH:mm");
        Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
        return strD;
    }

    public static final String w(String str) {
        String str2;
        Integer intOrNull;
        Integer intOrNull2;
        LocalDate localDateNow;
        try {
            str2 = str;
        } catch (Exception unused) {
            str2 = str;
        }
        try {
            List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{"-"}, false, 0, 6, (Object) null);
            String str3 = (String) CollectionsKt.getOrNull(listSplit$default, 0);
            if (str3 != null && (intOrNull = StringsKt.toIntOrNull(str3)) != null) {
                int iIntValue = intOrNull.intValue();
                String str4 = (String) CollectionsKt.getOrNull(listSplit$default, 1);
                if (str4 != null && (intOrNull2 = StringsKt.toIntOrNull(str4)) != null) {
                    try {
                        localDateNow = LocalDate.of(iIntValue, intOrNull2.intValue(), 1);
                    } catch (Exception unused2) {
                        localDateNow = LocalDate.now();
                    }
                    Intrinsics.checkNotNull(localDateNow);
                    String strD = op9.d(z45.x(localDateNow), "yyyyMMM");
                    Intrinsics.checkNotNull(strD);
                    return strD;
                }
            }
            return str2;
        } catch (Exception unused3) {
            return str2;
        }
    }

    public static final String x(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%04d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
