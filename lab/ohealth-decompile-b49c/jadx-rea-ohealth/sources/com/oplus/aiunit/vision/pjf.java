package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.RendererCapabilities;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.health.cardiovascular.bean.QuicklyCheckupV2CardType;
import com.heytap.health.cardiovascular.model.UserBodyInfo;
import com.heytap.health.cardiovascular.util.QuicklyCheckupV2DateUtil;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0007\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a[\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2&\u0010\u000e\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/cardiovascular/model/UserBodyInfo;", "userInfo", "Lkotlin/Function0;", "Lkotlin/Pair;", "", "nameToAvatarProvider", "", "k", "(Lcom/heytap/health/cardiovascular/model/UserBodyInfo;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "", "isAllValid", "Ljava/util/LinkedHashMap;", "Lcom/heytap/health/cardiovascular/bean/QuicklyCheckupV2CardType;", "Lkotlin/collections/LinkedHashMap;", "riskItemMap", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "data", "Lkotlin/Function1;", "tagSelectCallBack", "g", "(ZLjava/util/LinkedHashMap;Lcom/heytap/databaseengine/model/AssessmentRecord;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "cardiovascular_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckupV2UserInfoCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupV2UserInfoCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetailv2/QuicklyCheckupV2UserInfoComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,332:1\n154#2:333\n154#2:405\n154#2:418\n154#2:425\n154#2:426\n154#2:432\n154#2:433\n154#2:434\n154#2:506\n154#2:512\n154#2:513\n154#2:514\n154#2:515\n154#2:521\n154#2:522\n154#2:523\n154#2:524\n154#2:532\n154#2:533\n154#2:546\n154#2:549\n154#2:550\n74#3,6:334\n80#3:368\n84#3:431\n74#3,6:435\n80#3:469\n84#3:520\n78#4,11:340\n78#4,11:376\n91#4:422\n91#4:430\n78#4,11:441\n78#4,11:477\n91#4:510\n91#4:519\n456#5,8:351\n464#5,3:365\n456#5,8:387\n464#5,3:401\n467#5,3:419\n467#5,3:427\n456#5,8:452\n464#5,3:466\n456#5,8:488\n464#5,3:502\n467#5,3:507\n467#5,3:516\n3737#6,6:359\n3737#6,6:395\n3737#6,6:460\n3737#6,6:496\n86#7,7:369\n93#7:404\n97#7:423\n86#7,7:470\n93#7:505\n97#7:511\n1225#8,6:406\n1225#8,6:412\n1225#8,6:525\n1225#8,6:534\n1225#8,6:540\n1#9:424\n216#10:531\n217#10:547\n1869#11:548\n1870#11:551\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupV2UserInfoCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetailv2/QuicklyCheckupV2UserInfoComposeKt\n*L\n76#1:333\n83#1:405\n100#1:418\n146#1:425\n154#1:426\n180#1:432\n182#1:433\n183#1:434\n208#1:506\n216#1:512\n217#1:513\n218#1:514\n268#1:515\n283#1:521\n295#1:522\n296#1:523\n297#1:524\n234#1:532\n237#1:533\n247#1:546\n312#1:549\n314#1:550\n74#1:334,6\n74#1:368\n74#1:431\n178#1:435,6\n178#1:469\n178#1:520\n74#1:340,11\n80#1:376,11\n80#1:422\n74#1:430\n178#1:441,11\n185#1:477,11\n185#1:510\n178#1:519\n74#1:351,8\n74#1:365,3\n80#1:387,8\n80#1:401,3\n80#1:419,3\n74#1:427,3\n178#1:452,8\n178#1:466,3\n185#1:488,8\n185#1:502,3\n185#1:507,3\n178#1:516,3\n74#1:359,6\n80#1:395,6\n178#1:460,6\n185#1:496,6\n80#1:369,7\n80#1:404\n80#1:423\n185#1:470,7\n185#1:505\n185#1:511\n83#1:406,6\n91#1:412,6\n326#1:525,6\n241#1:534,6\n242#1:540,6\n220#1:531\n220#1:547\n299#1:548\n299#1:551\n*E\n"})
/* loaded from: classes8.dex */
public final class pjf {
    /* JADX WARN: Multi-variable type inference failed */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void g(final boolean z, @Nullable final LinkedHashMap<QuicklyCheckupV2CardType, String> linkedHashMap, @NotNull final AssessmentRecord data, @NotNull final Function1<? super QuicklyCheckupV2CardType, Unit> tagSelectCallBack, @Nullable Composer composer, final int i) {
        int i2;
        int i3;
        String strStringResource;
        String strPluralStringResource;
        Composer composer2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(tagSelectCallBack, "tagSelectCallBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1890482377);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(linkedHashMap) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(data) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(tagSelectCallBack) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1890482377, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.HeaderRiskCard (QuicklyCheckupV2UserInfoCompose.kt:172)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composerStartRestartGroup, 0);
            int size = QuicklyCheckupV2DateUtil.INSTANCE.d(data).size();
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 12;
            Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(24), 0.0f, 0.0f, 13, null), 0.0f, 1, null), jColorResource, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f))), Dp.m4370constructorimpl(16));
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
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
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
            boolean z2 = linkedHashMap == null || linkedHashMap.isEmpty();
            if (z2) {
                i3 = 0;
                composerStartRestartGroup.startReplaceGroup(-1393414921);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_result_normal, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1393554793);
                int i4 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_result_unusual;
                Intrinsics.checkNotNull(linkedHashMap);
                i3 = 0;
                strStringResource = StringResources_androidKt.stringResource(i4, new Object[]{String.valueOf(linkedHashMap.size())}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            long sp = TextUnitKt.getSp(20);
            FontWeight fontWeight = new FontWeight(TypedValues.TransitionType.TYPE_DURATION);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, i3);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            boolean z3 = i3;
            TextKt.m1514Text4IGK_g(strStringResource, rowScopeInstance.alignByBaseline(companion), ColorKt.Color(!z2 ? 4294055776L : 4282761364L), sp, (FontStyle) null, fontWeight, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 130960);
            String strI = z45.I(data.getTimestamp());
            Intrinsics.checkNotNullExpressionValue(strI, "xxYxxMxxDxxHxxM(...)");
            long sp2 = TextUnitKt.getSp(12);
            int i5 = com.heytap.health.ui.R$color.lib_ui_black;
            float f2 = 8;
            TextKt.m1514Text4IGK_g(strI, rowScopeInstance.alignByBaseline(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null)), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, z3 ? 1 : 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), sp2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131056);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (linkedHashMap == null || linkedHashMap.isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(458452930);
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(458499120);
                    strPluralStringResource = StringResources_androidKt.pluralStringResource(((Number) CollectionsKt.random(CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(com.heytap.health.cardiovascular.R$plurals.health_cardiovascular_60s_v2_head_no_risk_content2), Integer.valueOf(com.heytap.health.cardiovascular.R$plurals.health_cardiovascular_60s_v2_head_no_risk_content3), Integer.valueOf(com.heytap.health.cardiovascular.R$plurals.health_cardiovascular_60s_v2_head_no_risk_content4), Integer.valueOf(com.heytap.health.cardiovascular.R$plurals.health_cardiovascular_60s_v2_head_no_risk_content5)}), Random.INSTANCE)).intValue(), size, new Object[]{String.valueOf(size)}, composerStartRestartGroup, z3 ? 1 : 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(459021067);
                    strPluralStringResource = StringResources_androidKt.pluralStringResource(com.heytap.health.cardiovascular.R$plurals.health_cardiovascular_60s_v2_head_no_risk_content1, size, new Object[]{String.valueOf(size)}, composerStartRestartGroup, z3 ? 1 : 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(strPluralStringResource, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, z3 ? 1 : 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3120, 0, 131056);
                composer2.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(456734383);
                e28.b(PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(companion, null, z3, 3, null), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2), 0, ComposableLambdaKt.rememberComposableLambda(-2071302109, true, new Function2() { // from class: com.oplus.aiunit.vision.mjf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return pjf.h(linkedHashMap, tagSelectCallBack, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 25014, 8);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.njf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return pjf.j(z, linkedHashMap, data, tagSelectCallBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit h(LinkedHashMap linkedHashMap, final Function1 function1, Composer composer, int i) {
        Composer composer2 = composer;
        if ((i & 3) == 2 && composer2.getSkipping()) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2071302109, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.HeaderRiskCard.<anonymous>.<anonymous> (QuicklyCheckupV2UserInfoCompose.kt:219)");
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                final QuicklyCheckupV2CardType quicklyCheckupV2CardType = (QuicklyCheckupV2CardType) entry.getKey();
                f2b.c("UserBodyInfoCard()", "flowLayout text=" + entry);
                String str = (String) entry.getValue();
                int iM4312getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8();
                long jColor = ColorKt.Color(4294055776L);
                long sp = TextUnitKt.getSp(14);
                Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                TextStyle textStyle = new TextStyle(jColor, sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null);
                Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(SizeKt.m610widthInVpY3zN4$default(IntrinsicKt.requiredHeight(Modifier.INSTANCE, IntrinsicSize.Min), 0.0f, Dp.m4370constructorimpl(270), 1, null), ColorKt.Color(452073312), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(14)));
                Object objRememberedValue = composer2.rememberedValue();
                Composer.Companion companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composer2.updateRememberedValue(objRememberedValue);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                boolean zChanged = composer2.changed(quicklyCheckupV2CardType.ordinal()) | composer2.changed(function1);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.ojf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return pjf.i(quicklyCheckupV2CardType, function1);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                TextKt.m1514Text4IGK_g(str, PaddingKt.m555paddingVpY3zN4(ClickableKt.m234clickableO2vRcR0$default(modifierM201backgroundbw27NRU, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null), Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(4)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM4312getEllipsisgIe3tQ8, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer, 0, 3120, 55292);
                composer2 = composer;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit i(QuicklyCheckupV2CardType quicklyCheckupV2CardType, Function1 function1) {
        f2b.c("UserBodyInfoCard()", "click item type=" + quicklyCheckupV2CardType);
        function1.invoke(quicklyCheckupV2CardType);
        return Unit.INSTANCE;
    }

    public static final Unit j(boolean z, LinkedHashMap linkedHashMap, AssessmentRecord assessmentRecord, Function1 function1, int i, Composer composer, int i2) {
        g(z, linkedHashMap, assessmentRecord, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void k(@Nullable final UserBodyInfo userBodyInfo, @NotNull final Function0<Pair<String, String>> nameToAvatarProvider, @Nullable Composer composer, final int i) {
        int i2;
        float fFloatValue;
        String strStringResource;
        Composer composer2;
        String deviceName;
        Intrinsics.checkNotNullParameter(nameToAvatarProvider, "nameToAvatarProvider");
        Composer composerStartRestartGroup = composer.startRestartGroup(235788378);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(userBodyInfo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(nameToAvatarProvider) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(235788378, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetailv2.UserBodyInfoCardV2 (QuicklyCheckupV2UserInfoCompose.kt:66)");
            }
            f2b.c("UserBodyInfoCard", "UserBodyInfoCard() onRecompose()");
            Float height = userBodyInfo != null ? userBodyInfo.getHeight() : null;
            Float weight = userBodyInfo != null ? userBodyInfo.getWeight() : null;
            Pair<String, String> pairInvoke = nameToAvatarProvider.invoke();
            String strComponent1 = pairInvoke.component1();
            final String strComponent2 = pairInvoke.component2();
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 12;
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(f), 0.0f, 0.0f, 12, null), 0.0f, 1, null), null, false, 3, null);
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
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
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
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
            Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(34));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion4 = Composer.INSTANCE;
            if (objRememberedValue == companion4.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.jjf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return pjf.l((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChanged = composerStartRestartGroup.changed(strComponent2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == companion4.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.kjf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return pjf.m(strComponent2, (COUIRoundImageView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            AndroidView_androidKt.AndroidView(function1, modifierM603size3ABfNKs, (Function1) objRememberedValue2, composerStartRestartGroup, 54, 0);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null);
            long sp = TextUnitKt.getSp(16);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate);
            int i3 = com.heytap.health.ui.R$color.lib_ui_black;
            TextKt.m1514Text4IGK_g(strComponent1, modifierM558paddingqDBjuR0$default, ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), sp, (FontStyle) null, (FontWeight) null, FontFamily, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 130992);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            String str = "--";
            String string = (height == null || height.floatValue() <= 0.0f) ? "--" : height.toString();
            String string2 = (weight == null || weight.floatValue() <= 0.0f) ? "--" : weight.toString();
            if (height == null || weight == null || height.floatValue() <= 0.0f || weight.floatValue() <= 0.0f) {
                composerStartRestartGroup.startReplaceGroup(1567827058);
                composerStartRestartGroup.endReplaceGroup();
                fFloatValue = 0.0f;
                strStringResource = "--";
            } else {
                composerStartRestartGroup.startReplaceGroup(1572460039);
                float fFloatValue2 = height.floatValue() / 100.0f;
                fFloatValue = new BigDecimal(String.valueOf(weight.floatValue() / (fFloatValue2 * fFloatValue2))).setScale(1, RoundingMode.HALF_UP).floatValue();
                Integer numValueOf = fFloatValue < 18.5f ? Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_bmi_low) : (fFloatValue < 18.5f || fFloatValue >= 24.0f) ? (fFloatValue < 24.0f || fFloatValue >= 28.0f) ? fFloatValue >= 28.0f ? Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_bmi_fat) : null : Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_bmi_high) : Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_bmi_normal);
                if (numValueOf == null) {
                    composerStartRestartGroup.startReplaceGroup(1573134226);
                    composerStartRestartGroup.endReplaceGroup();
                    strStringResource = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1573134227);
                    strStringResource = StringResources_androidKt.stringResource(numValueOf.intValue(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (strStringResource == null) {
                    strStringResource = "";
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_userinfo_long, new Object[]{string, string2, String.valueOf(fFloatValue), strStringResource}, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 131056);
            if (userBodyInfo != null && (deviceName = userBodyInfo.getDeviceName()) != null) {
                str = deviceName;
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_checkup_device, new Object[]{str}, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3120, 0, 131056);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ljf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return pjf.n(userBodyInfo, nameToAvatarProvider, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final COUIRoundImageView l(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        COUIRoundImageView cOUIRoundImageView = new COUIRoundImageView(it);
        cOUIRoundImageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        cOUIRoundImageView.setType(0);
        return cOUIRoundImageView;
    }

    public static final Unit m(String str, COUIRoundImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        xyg xygVar = new xyg();
        int i = com.heytap.health.base.R$drawable.lib_base_avatar_def;
        xyg xygVarO0 = xygVar.d0(i).j(i).o0(true);
        Intrinsics.checkNotNullExpressionValue(xygVarO0, "skipMemoryCache(...)");
        m3a.g(it.getContext(), str, it, xygVarO0);
        return Unit.INSTANCE;
    }

    public static final Unit n(UserBodyInfo userBodyInfo, Function0 function0, int i, Composer composer, int i2) {
        k(userBodyInfo, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
