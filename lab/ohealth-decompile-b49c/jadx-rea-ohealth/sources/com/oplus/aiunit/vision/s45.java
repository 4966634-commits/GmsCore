package com.oplus.aiunit.vision;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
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
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.core.ConfigPackage;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001ac\u0010\u000b\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/runtime/MutableState;", "", DataCollection.CONTENT, "Lkotlin/Function0;", "", "onClickLast", "onClickNext", "Lkotlin/Pair;", "", "onShowIcon", "onClickDate", "e", "(Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "sunshine_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\ncom/heytap/health/sunshine/ui/compose/DatePickerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,76:1\n1225#2,6:77\n1225#2,6:117\n1225#2,6:123\n1225#2,6:171\n154#3:83\n154#3:84\n154#3:116\n154#3:164\n154#3:170\n91#4,2:85\n93#4:115\n87#4,6:129\n93#4:163\n97#4:169\n97#4:181\n78#5,11:87\n78#5,11:135\n91#5:168\n91#5:180\n456#6,8:98\n464#6,3:112\n456#6,8:146\n464#6,3:160\n467#6,3:165\n467#6,3:177\n3737#7,6:106\n3737#7,6:154\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\ncom/heytap/health/sunshine/ui/compose/DatePickerKt\n*L\n36#1:77,6\n50#1:117,6\n54#1:123,6\n70#1:171,6\n40#1:83\n42#1:84\n48#1:116\n61#1:164\n68#1:170\n37#1:85,2\n37#1:115\n54#1:129,6\n54#1:163\n54#1:169\n37#1:181\n37#1:87,11\n54#1:135,11\n54#1:168\n37#1:180\n37#1:98,8\n37#1:112,3\n54#1:146,8\n54#1:160,3\n54#1:165,3\n37#1:177,3\n37#1:106,6\n54#1:154,6\n*E\n"})
/* loaded from: classes11.dex */
public final class s45 {
    /* JADX WARN: Removed duplicated region for block: B:102:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0264  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(@NotNull final MutableState<String> content, @NotNull final Function0<Unit> onClickLast, @NotNull final Function0<Unit> onClickNext, @Nullable MutableState<Pair<Boolean, Boolean>> mutableState, @NotNull final Function0<Unit> onClickDate, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        MutableState<Pair<Boolean, Boolean>> mutableState2;
        MutableState<Pair<Boolean, Boolean>> mutableStateMutableStateOf$default;
        Object objRememberedValue;
        Composer.Companion companion;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        boolean z;
        Object objRememberedValue2;
        boolean z2;
        Object objRememberedValue3;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        boolean z3;
        Object objRememberedValue4;
        final MutableState<Pair<Boolean, Boolean>> mutableState3;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(onClickLast, "onClickLast");
        Intrinsics.checkNotNullParameter(onClickNext, "onClickNext");
        Intrinsics.checkNotNullParameter(onClickDate, "onClickDate");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1889483409);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(content) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClickLast) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClickNext) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            if ((i2 & 8) == 0) {
                mutableState2 = mutableState;
                int i4 = composerStartRestartGroup.changed(mutableState2) ? 2048 : 1024;
                i3 |= i4;
            } else {
                mutableState2 = mutableState;
            }
            i3 |= i4;
        } else {
            mutableState2 = mutableState;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClickDate) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            mutableState3 = mutableState2;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 8) != 0) {
                    Boolean bool = Boolean.TRUE;
                    i3 &= -7169;
                    mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(bool, bool), null, 2, null);
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1889483409, i3, -1, "com.heytap.health.sunshine.ui.compose.DatePicker (DatePicker.kt:34)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    composerStartRestartGroup.updateRememberedValue(content);
                    objRememberedValue = content;
                }
                MutableState mutableState4 = (MutableState) objRememberedValue;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                float f = 16;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), Dp.m4370constructorimpl(56)), ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composerStartRestartGroup, 0), null, 2, null), Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 10, null);
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.HorizontalOrVertical spaceBetween = arrangement.getSpaceBetween();
                Alignment.Companion companion3 = Alignment.INSTANCE;
                Alignment.Vertical centerVertically = companion3.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                float f2 = 24;
                Modifier modifierAlpha = AlphaKt.alpha(SizeKt.m603size3ABfNKs(companion2, Dp.m4370constructorimpl(f2)), !mutableStateMutableStateOf$default.getValue().getFirst().booleanValue() ? 1.0f : 0.0f);
                boolean zBooleanValue = mutableStateMutableStateOf$default.getValue().getFirst().booleanValue();
                z = (i3 & 112) != 32;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.k45
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return s45.f(onClickLast);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                int i5 = i3;
                ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.health_base.R$drawable.lib_base_ic_last, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_previous_day, composerStartRestartGroup, 0), ClickableKt.m236clickableXHw0xAI$default(modifierAlpha, zBooleanValue, null, null, (Function0) objRememberedValue2, 6, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 0, 120);
                z2 = (57344 & i5) != 16384;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!z2 || objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.m45
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return s45.g(onClickDate);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(companion2, false, null, null, (Function0) objRememberedValue3, 7, null);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion3.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy2, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                TextKt.m1514Text4IGK_g((String) mutableState4.getValue(), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131058);
                composerStartRestartGroup = composerStartRestartGroup;
                float f3 = 20;
                ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_arrow_down, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_select_date, composerStartRestartGroup, 0), SizeKt.m605sizeVpY3zN4(companion2, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 120);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                Modifier modifierAlpha2 = AlphaKt.alpha(SizeKt.m605sizeVpY3zN4(companion2, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2)), !mutableStateMutableStateOf$default.getValue().getSecond().booleanValue() ? 1.0f : 0.0f);
                boolean zBooleanValue2 = mutableStateMutableStateOf$default.getValue().getSecond().booleanValue();
                z3 = (i5 & 896) != 256;
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!z3 || objRememberedValue4 == companion.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.o45
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return s45.h(onClickNext);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.health_base.R$drawable.lib_base_ic_next, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_next_day, composerStartRestartGroup, 0), ClickableKt.m236clickableXHw0xAI$default(modifierAlpha2, zBooleanValue2, null, null, (Function0) objRememberedValue4, 6, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 0, 120);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                mutableState3 = mutableStateMutableStateOf$default;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            }
            mutableStateMutableStateOf$default = mutableState2;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
            }
            MutableState mutableState42 = (MutableState) objRememberedValue;
            Modifier.Companion companion22 = Modifier.INSTANCE;
            float f4 = 16;
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion22, 0.0f, 1, null), Dp.m4370constructorimpl(56)), ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composerStartRestartGroup, 0), null, 2, null), Dp.m4370constructorimpl(f4), 0.0f, Dp.m4370constructorimpl(f4), 0.0f, 10, null);
            Arrangement arrangement2 = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical spaceBetween2 = arrangement2.getSpaceBetween();
            Alignment.Companion companion32 = Alignment.INSTANCE;
            Alignment.Vertical centerVertically2 = companion32.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically2, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion42 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor3 = companion42.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy3, companion42.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap3, companion42.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion42.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                float f22 = 24;
                Modifier modifierAlpha3 = AlphaKt.alpha(SizeKt.m603size3ABfNKs(companion22, Dp.m4370constructorimpl(f22)), !mutableStateMutableStateOf$default.getValue().getFirst().booleanValue() ? 1.0f : 0.0f);
                boolean zBooleanValue3 = mutableStateMutableStateOf$default.getValue().getFirst().booleanValue();
                if ((i3 & 112) != 32) {
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.k45
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return s45.f(onClickLast);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    int i52 = i3;
                    ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.health_base.R$drawable.lib_base_ic_last, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_previous_day, composerStartRestartGroup, 0), ClickableKt.m236clickableXHw0xAI$default(modifierAlpha3, zBooleanValue3, null, null, (Function0) objRememberedValue2, 6, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 0, 120);
                    if ((57344 & i52) != 16384) {
                    }
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!z2) {
                        objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.m45
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return s45.g(onClickDate);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        Modifier modifierM236clickableXHw0xAI$default2 = ClickableKt.m236clickableXHw0xAI$default(companion22, false, null, null, (Function0) objRememberedValue3, 7, null);
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy22 = RowKt.rowMeasurePolicy(arrangement2.getStart(), companion32.getTop(), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor22 = companion42.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default2);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy22, companion42.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion42.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion42.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl2.getInserting()) {
                            composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            TextKt.m1514Text4IGK_g((String) mutableState42.getValue(), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131058);
                            composerStartRestartGroup = composerStartRestartGroup;
                            float f32 = 20;
                            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_arrow_down, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_select_date, composerStartRestartGroup, 0), SizeKt.m605sizeVpY3zN4(companion22, Dp.m4370constructorimpl(f32), Dp.m4370constructorimpl(f32)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 120);
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            Modifier modifierAlpha22 = AlphaKt.alpha(SizeKt.m605sizeVpY3zN4(companion22, Dp.m4370constructorimpl(f22), Dp.m4370constructorimpl(f22)), !mutableStateMutableStateOf$default.getValue().getSecond().booleanValue() ? 1.0f : 0.0f);
                            boolean zBooleanValue22 = mutableStateMutableStateOf$default.getValue().getSecond().booleanValue();
                            if ((i52 & 896) != 256) {
                            }
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (!z3) {
                                objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.o45
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return s45.h(onClickNext);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.health_base.R$drawable.lib_base_ic_next, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_next_day, composerStartRestartGroup, 0), ClickableKt.m236clickableXHw0xAI$default(modifierAlpha22, zBooleanValue22, null, null, (Function0) objRememberedValue4, 6, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 0, 120);
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                mutableState3 = mutableStateMutableStateOf$default;
                            }
                        }
                    }
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.q45
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return s45.i(content, onClickLast, onClickNext, mutableState3, onClickDate, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit f(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit g(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit h(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit i(MutableState mutableState, Function0 function0, Function0 function02, MutableState mutableState2, Function0 function03, int i, int i2, Composer composer, int i3) {
        e(mutableState, function0, function02, mutableState2, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
