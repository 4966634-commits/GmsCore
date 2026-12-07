package com.heytap.sports.recommend.ui;

import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.ui.R$color;
import com.heytap.sports.recommend.R$drawable;
import com.heytap.sports.recommend.R$string;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.service.AiCoachRegionState;
import com.heytap.sports.recommend.ui.AnalyzeCardKt;
import com.heytap.sports.recommend.viewmodel.RecommendDataVM;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.tlo;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xye;
import com.oplus.aiunit.vision.ytf;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/sports/recommend/bean/HealthStatus;", "healthData", "", "regionVerified", "", "c", "(Lcom/heytap/sports/recommend/bean/HealthStatus;ZLandroidx/compose/runtime/Composer;II)V", "isAnalyzing", "isAutoAnalyzing", CmcdData.STREAMING_FORMAT_HLS, "(ZZ)Z", "popWindow", "f", "(Z)Z", "recommend_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyzeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyzeCard.kt\ncom/heytap/sports/recommend/ui/AnalyzeCardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n154#2:190\n154#2:232\n154#2:279\n154#2:316\n154#2:317\n154#2:328\n154#2:330\n74#3,6:191\n80#3:225\n84#3:335\n78#4,11:197\n78#4,11:250\n78#4,11:287\n91#4:321\n91#4:326\n91#4:334\n456#5,8:208\n464#5,3:222\n456#5,8:261\n464#5,3:275\n456#5,8:298\n464#5,3:312\n467#5,3:318\n467#5,3:323\n467#5,3:331\n3737#6,6:216\n3737#6,6:269\n3737#6,6:306\n1225#7,6:226\n1225#7,6:233\n1225#7,6:239\n69#8,5:245\n74#8:278\n78#8:327\n86#9,7:280\n93#9:315\n97#9:322\n1#10:329\n*S KotlinDebug\n*F\n+ 1 AnalyzeCard.kt\ncom/heytap/sports/recommend/ui/AnalyzeCardKt\n*L\n57#1:190\n88#1:232\n111#1:279\n118#1:316\n124#1:317\n139#1:328\n154#1:330\n54#1:191,6\n54#1:225\n54#1:335\n54#1:197,11\n86#1:250,11\n114#1:287,11\n114#1:321\n86#1:326\n54#1:334\n54#1:208,8\n54#1:222,3\n86#1:261,8\n86#1:275,3\n114#1:298,8\n114#1:312,3\n114#1:318,3\n86#1:323,3\n54#1:331,3\n54#1:216,6\n86#1:269,6\n114#1:306,6\n76#1:226,6\n93#1:233,6\n94#1:239,6\n86#1:245,5\n86#1:278\n86#1:327\n114#1:280,7\n114#1:315\n114#1:322\n*E\n"})
/* loaded from: classes7.dex */
public final class AnalyzeCardKt {
    /* JADX WARN: Removed duplicated region for block: B:100:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x03ad  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(@Nullable final HealthStatus healthStatus, boolean z, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        final boolean z2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        boolean z3;
        final boolean zAreEqual;
        boolean z4;
        boolean zChanged;
        Object objRememberedValue;
        Object objRememberedValue2;
        Composer.Companion companion;
        boolean zChanged2;
        Object objRememberedValue3;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        int currentCompositeKeyHash3;
        Composer composerM1583constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        String strC;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-225301697);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(healthStatus) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = 2 & i2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                boolean z5 = i4 == 0 ? false : z2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-225301697, i3, -1, "com.heytap.sports.recommend.ui.AnalyzeCard (AnalyzeCard.kt:52)");
                }
                Modifier.Companion companion2 = Modifier.INSTANCE;
                float f = 16;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 0.0f, 8, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.Vertical top = arrangement.getTop();
                Alignment.Companion companion3 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                String strStringResource = StringResources_androidKt.stringResource(R$string.recommend_analyze_title, composerStartRestartGroup, 0);
                long sp = TextUnitKt.getSp(16);
                int i5 = R$color.lib_ui_black;
                long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null);
                FontWeight.Companion companion5 = FontWeight.INSTANCE;
                z3 = z5;
                TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, jM2058copywmQWz5c$default, sp, (FontStyle) null, companion5.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                RecommendDataVM recommendDataVM = RecommendDataVM.a;
                zAreEqual = Intrinsics.areEqual(SnapshotStateKt.collectAsState(recommendDataVM.s(), null, composerStartRestartGroup, 0, 1).getValue(), tlo.b.a);
                boolean zBooleanValue = ((Boolean) SnapshotStateKt.collectAsState(recommendDataVM.m(), null, composerStartRestartGroup, 0, 1).getValue()).booleanValue();
                State stateCollectAsState = SnapshotStateKt.collectAsState(recommendDataVM.r(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState2 = SnapshotStateKt.collectAsState(recommendDataVM.q(), null, composerStartRestartGroup, 0, 1);
                z4 = !z3 && stateCollectAsState.getValue() == AiCoachRegionState.AVAILABLE;
                boolean z6 = (z3 || stateCollectAsState.getValue() == AiCoachRegionState.DISABLED || ((Boolean) stateCollectAsState2.getValue()).booleanValue() || zAreEqual) ? false : true;
                Integer numValueOf = healthStatus == null ? Integer.valueOf(healthStatus.getUpdateTimestamp()) : null;
                Boolean boolValueOf = Boolean.valueOf(zAreEqual);
                Boolean boolValueOf2 = Boolean.valueOf(z4);
                zChanged = composerStartRestartGroup.changed(zAreEqual) | composerStartRestartGroup.changed(z4) | composerStartRestartGroup.changedInstance(healthStatus);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new AnalyzeCardKt$AnalyzeCard$1$1$1(zAreEqual, z4, healthStatus, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                EffectsKt.LaunchedEffect(numValueOf, boolValueOf, boolValueOf2, (Function2) objRememberedValue, composerStartRestartGroup, 0);
                Modifier modifierAlpha = AlphaKt.alpha(PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(34), 0.0f, Dp.m4370constructorimpl(23), 5, null), (!z6 || zAreEqual) ? 1.0f : 0.4f);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue2;
                zChanged2 = composerStartRestartGroup.changed(zAreEqual) | composerStartRestartGroup.changedInstance(healthStatus);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2 || objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.da0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AnalyzeCardKt.d(zAreEqual, healthStatus);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierAlpha, mutableInteractionSource, null, z6, null, null, (Function0) objRememberedValue3, 24, null);
                Alignment center = companion3.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor2);
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.recommend_btn_analyze, composerStartRestartGroup, 0), (String) null, SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion2, Dp.m4370constructorimpl(297)), Dp.m4370constructorimpl(45)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                Alignment.Vertical centerVertically = companion3.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion2);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor3);
                }
                composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                float f2 = 24;
                ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.ui.R$drawable.lib_ui_ic_ai, composerStartRestartGroup, 0), (String) null, SizeKt.m603size3ABfNKs(companion2, Dp.m4370constructorimpl(f2)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(!h(zAreEqual, zBooleanValue) ? R$string.recommend_sport_analyzing : R$string.recommend_sport_analyze, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 0.0f, 14, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, 0), 0.8f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 131056);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (z3 || stateCollectAsState.getValue() == AiCoachRegionState.AVAILABLE) {
                    composerStartRestartGroup.startReplaceGroup(-2022636967);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2016708744);
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(stateCollectAsState.getValue() == AiCoachRegionState.DISABLED ? R$string.recommend_region_unsupported : R$string.recommend_region_check_failed, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 7, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black, composerStartRestartGroup, 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 131056);
                    composerStartRestartGroup = composerStartRestartGroup;
                }
                composerStartRestartGroup.endReplaceGroup();
                ip4 ip4Var = lo4.managerApi;
                UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(ip4Var.getCurrActiveMac());
                strC = boundDeviceInfoByMac == null ? ytf.c(boundDeviceInfoByMac) : null;
                if (strC != null) {
                    composerStartRestartGroup.startReplaceGroup(-2016049747);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2016049746);
                    Composer composer2 = composerStartRestartGroup;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_data_source, new Object[]{strC}, composerStartRestartGroup, 0), (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black, composerStartRestartGroup, 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, companion5.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 131026);
                    composerStartRestartGroup = composer2;
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, 6);
                    Unit unit = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z2 = z3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ea0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AnalyzeCardKt.e(healthStatus, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 48;
        z2 = z;
        if ((i3 & 19) == 18) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Modifier.Companion companion22 = Modifier.INSTANCE;
            float f3 = 16;
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion22, 0.0f, 1, null), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), 0.0f, 8, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement2 = Arrangement.INSTANCE;
            Arrangement.Vertical top2 = arrangement2.getTop();
            Alignment.Companion companion32 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(top2, companion32.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion42 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor4 = companion42.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion42.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap4, companion42.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion42.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                String strStringResource2 = StringResources_androidKt.stringResource(R$string.recommend_analyze_title, composerStartRestartGroup, 0);
                long sp2 = TextUnitKt.getSp(16);
                int i52 = R$color.lib_ui_black;
                long jM2058copywmQWz5c$default2 = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i52, composerStartRestartGroup, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null);
                FontWeight.Companion companion52 = FontWeight.INSTANCE;
                z3 = z5;
                TextKt.m1514Text4IGK_g(strStringResource2, (Modifier) null, jM2058copywmQWz5c$default2, sp2, (FontStyle) null, companion52.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                RecommendDataVM recommendDataVM2 = RecommendDataVM.a;
                zAreEqual = Intrinsics.areEqual(SnapshotStateKt.collectAsState(recommendDataVM2.s(), null, composerStartRestartGroup, 0, 1).getValue(), tlo.b.a);
                boolean zBooleanValue2 = ((Boolean) SnapshotStateKt.collectAsState(recommendDataVM2.m(), null, composerStartRestartGroup, 0, 1).getValue()).booleanValue();
                State stateCollectAsState3 = SnapshotStateKt.collectAsState(recommendDataVM2.r(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState22 = SnapshotStateKt.collectAsState(recommendDataVM2.q(), null, composerStartRestartGroup, 0, 1);
                if (z3) {
                    if (z3) {
                        if (healthStatus == null) {
                        }
                        Boolean boolValueOf3 = Boolean.valueOf(zAreEqual);
                        Boolean boolValueOf22 = Boolean.valueOf(z4);
                        zChanged = composerStartRestartGroup.changed(zAreEqual) | composerStartRestartGroup.changed(z4) | composerStartRestartGroup.changedInstance(healthStatus);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new AnalyzeCardKt$AnalyzeCard$1$1$1(zAreEqual, z4, healthStatus, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            EffectsKt.LaunchedEffect(numValueOf, boolValueOf3, boolValueOf22, (Function2) objRememberedValue, composerStartRestartGroup, 0);
                            if (z6) {
                                Modifier modifierAlpha2 = AlphaKt.alpha(PaddingKt.m558paddingqDBjuR0$default(companion22, 0.0f, Dp.m4370constructorimpl(34), 0.0f, Dp.m4370constructorimpl(23), 5, null), (!z6 || zAreEqual) ? 1.0f : 0.4f);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                companion = Composer.INSTANCE;
                                if (objRememberedValue2 == companion.getEmpty()) {
                                }
                                MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue2;
                                zChanged2 = composerStartRestartGroup.changed(zAreEqual) | composerStartRestartGroup.changedInstance(healthStatus);
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.da0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return AnalyzeCardKt.d(zAreEqual, healthStatus);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                    Modifier modifierM234clickableO2vRcR0$default2 = ClickableKt.m234clickableO2vRcR0$default(modifierAlpha2, mutableInteractionSource2, null, z6, null, null, (Function0) objRememberedValue3, 24, null);
                                    Alignment center2 = companion32.getCenter();
                                    composerStartRestartGroup.startReplaceableGroup(733328855);
                                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composerStartRestartGroup, 6);
                                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                    CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                    Function0<ComposeUiNode> constructor22 = companion42.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default2);
                                    if (composerStartRestartGroup.getApplier() == null) {
                                    }
                                    composerStartRestartGroup.startReusableNode();
                                    if (composerStartRestartGroup.getInserting()) {
                                    }
                                    composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion42.getSetMeasurePolicy());
                                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion42.getSetResolvedCompositionLocals());
                                    setCompositeKeyHash2 = companion42.getSetCompositeKeyHash();
                                    if (!composerM1583constructorimpl2.getInserting()) {
                                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                        function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                        ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.recommend_btn_analyze, composerStartRestartGroup, 0), (String) null, SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion22, Dp.m4370constructorimpl(297)), Dp.m4370constructorimpl(45)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                                        Alignment.Vertical centerVertically2 = companion32.getCenterVertically();
                                        composerStartRestartGroup.startReplaceableGroup(693286680);
                                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically2, composerStartRestartGroup, 48);
                                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                        CompositionLocalMap currentCompositionLocalMap32 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                        Function0<ComposeUiNode> constructor32 = companion42.getConstructor();
                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(companion22);
                                        if (composerStartRestartGroup.getApplier() == null) {
                                        }
                                        composerStartRestartGroup.startReusableNode();
                                        if (composerStartRestartGroup.getInserting()) {
                                        }
                                        composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                                        Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion42.getSetMeasurePolicy());
                                        Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap32, companion42.getSetResolvedCompositionLocals());
                                        setCompositeKeyHash3 = companion42.getSetCompositeKeyHash();
                                        if (!composerM1583constructorimpl3.getInserting()) {
                                            composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                            composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                            function3ModifierMaterializerOf32.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                            float f22 = 24;
                                            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.ui.R$drawable.lib_ui_ic_ai, composerStartRestartGroup, 0), (String) null, SizeKt.m603size3ABfNKs(companion22, Dp.m4370constructorimpl(f22)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                                            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(!h(zAreEqual, zBooleanValue2) ? R$string.recommend_sport_analyzing : R$string.recommend_sport_analyze, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion22, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 0.0f, 14, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i52, composerStartRestartGroup, 0), 0.8f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 131056);
                                            composerStartRestartGroup = composerStartRestartGroup;
                                            composerStartRestartGroup.endReplaceableGroup();
                                            composerStartRestartGroup.endNode();
                                            composerStartRestartGroup.endReplaceableGroup();
                                            composerStartRestartGroup.endReplaceableGroup();
                                            composerStartRestartGroup.endReplaceableGroup();
                                            composerStartRestartGroup.endNode();
                                            composerStartRestartGroup.endReplaceableGroup();
                                            composerStartRestartGroup.endReplaceableGroup();
                                            if (z3) {
                                                composerStartRestartGroup.startReplaceGroup(-2022636967);
                                                composerStartRestartGroup.endReplaceGroup();
                                                ip4 ip4Var2 = lo4.managerApi;
                                                UserDeviceInfo boundDeviceInfoByMac2 = ip4Var2.getBoundDeviceInfoByMac(ip4Var2.getCurrActiveMac());
                                                if (boundDeviceInfoByMac2 == null) {
                                                }
                                                if (strC != null) {
                                                }
                                                composerStartRestartGroup.endReplaceGroup();
                                                composerStartRestartGroup.endReplaceableGroup();
                                                composerStartRestartGroup.endNode();
                                                composerStartRestartGroup.endReplaceableGroup();
                                                composerStartRestartGroup.endReplaceableGroup();
                                                if (ComposerKt.isTraceInProgress()) {
                                                }
                                                z2 = z3;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit d(boolean z, HealthStatus healthStatus) {
        if (!f(true)) {
            return Unit.INSTANCE;
        }
        pqc.a().a("moduleid", 2).a("position1", 15).a("position2", 4).b();
        RecommendDataVM recommendDataVM = RecommendDataVM.a;
        recommendDataVM.x(false);
        if (!z) {
            RecommendDataVM.z(recommendDataVM, healthStatus, false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit e(HealthStatus healthStatus, boolean z, int i, int i2, Composer composer, int i3) {
        c(healthStatus, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final boolean f(boolean z) {
        euf eufVar = euf.a;
        if (!eufVar.s()) {
            if (z) {
                eufVar.w();
            }
            return false;
        }
        if (xye.f()) {
            if (z) {
                xye.i();
            }
            return false;
        }
        if (eufVar.b()) {
            return true;
        }
        if (z) {
            u1.c().a("/recommend/AiTrainerSettingsActivity").navigation();
        }
        return false;
    }

    public static /* synthetic */ boolean g(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return f(z);
    }

    public static final boolean h(boolean z, boolean z2) {
        return z && !z2;
    }
}
