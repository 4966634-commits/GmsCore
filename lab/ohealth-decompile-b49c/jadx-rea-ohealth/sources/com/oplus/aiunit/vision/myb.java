package com.oplus.aiunit.vision;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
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
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.profileinstaller.ProfileVerifier;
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

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001am\u0010\r\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/MutableState;", "", DataCollection.CONTENT, "Lkotlin/Function0;", "", "onClickLast", "onClickNext", "Lkotlin/Pair;", "", "onShowIcon", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "onClickDate", "e", "(Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "menstrual_period_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualDateBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualDateBar.kt\ncom/heytap/health/menstrual_period/view/compose/MenstrualDateBarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,133:1\n1225#2,6:134\n1225#2,6:177\n1225#2,6:183\n1225#2,6:232\n1225#2,6:238\n1225#2,6:286\n1225#2,6:292\n154#3:140\n154#3:176\n154#3:189\n154#3:224\n154#3:230\n154#3:231\n154#3:279\n154#3:285\n154#3:298\n154#3:333\n68#4,6:141\n74#4:175\n69#4,5:190\n74#4:223\n78#4:229\n69#4,5:299\n74#4:332\n78#4:338\n78#4:343\n78#5,11:147\n78#5,11:195\n91#5:228\n78#5,11:250\n91#5:283\n78#5,11:304\n91#5:337\n91#5:342\n456#6,8:158\n464#6,3:172\n456#6,8:206\n464#6,3:220\n467#6,3:225\n456#6,8:261\n464#6,3:275\n467#6,3:280\n456#6,8:315\n464#6,3:329\n467#6,3:334\n467#6,3:339\n3737#7,6:166\n3737#7,6:214\n3737#7,6:269\n3737#7,6:323\n87#8,6:244\n93#8:278\n97#8:284\n*S KotlinDebug\n*F\n+ 1 MenstrualDateBar.kt\ncom/heytap/health/menstrual_period/view/compose/MenstrualDateBarKt\n*L\n45#1:134,6\n62#1:177,6\n63#1:183,6\n88#1:232,6\n89#1:238,6\n114#1:286,6\n115#1:292,6\n51#1:140\n58#1:176\n68#1:189\n73#1:224\n84#1:230\n85#1:231\n100#1:279\n110#1:285\n120#1:298\n125#1:333\n48#1:141,6\n48#1:175\n55#1:190,5\n55#1:223\n55#1:229\n107#1:299,5\n107#1:332\n107#1:338\n48#1:343\n48#1:147,11\n55#1:195,11\n55#1:228\n81#1:250,11\n81#1:283\n107#1:304,11\n107#1:337\n48#1:342\n48#1:158,8\n48#1:172,3\n55#1:206,8\n55#1:220,3\n55#1:225,3\n81#1:261,8\n81#1:275,3\n81#1:280,3\n107#1:315,8\n107#1:329,3\n107#1:334,3\n48#1:339,3\n48#1:166,6\n55#1:214,6\n81#1:269,6\n107#1:323,6\n81#1:244,6\n81#1:278\n81#1:284\n*E\n"})
/* loaded from: classes10.dex */
public final class myb {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void e(@NotNull final MutableState<String> content, @NotNull final Function0<Unit> onClickLast, @NotNull final Function0<Unit> onClickNext, @Nullable MutableState<Pair<Boolean, Boolean>> mutableState, long j, @NotNull final Function0<Unit> onClickDate, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        long jM2094getTransparent0d7_KjU;
        final MutableState<Pair<Boolean, Boolean>> mutableStateMutableStateOf$default;
        final MutableState<Pair<Boolean, Boolean>> mutableState2;
        final long j2;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(onClickLast, "onClickLast");
        Intrinsics.checkNotNullParameter(onClickNext, "onClickNext");
        Intrinsics.checkNotNullParameter(onClickDate, "onClickDate");
        Composer composerStartRestartGroup = composer.startRestartGroup(1168513873);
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
            i3 |= ((i2 & 8) == 0 && composerStartRestartGroup.changed(mutableState)) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 != 0) {
            i3 |= 24576;
            jM2094getTransparent0d7_KjU = j;
        } else {
            jM2094getTransparent0d7_KjU = j;
            if ((i & 24576) == 0) {
                i3 |= composerStartRestartGroup.changed(jM2094getTransparent0d7_KjU) ? 16384 : 8192;
            }
        }
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClickDate) ? 131072 : 65536;
        }
        if ((i3 & 74899) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            j2 = jM2094getTransparent0d7_KjU;
            mutableState2 = mutableState;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 8) != 0) {
                    Boolean bool = Boolean.TRUE;
                    mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(bool, bool), null, 2, null);
                    i3 &= -7169;
                } else {
                    mutableStateMutableStateOf$default = mutableState;
                }
                if (i4 != 0) {
                    jM2094getTransparent0d7_KjU = Color.INSTANCE.m2094getTransparent0d7_KjU();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                mutableStateMutableStateOf$default = mutableState;
            }
            long j3 = jM2094getTransparent0d7_KjU;
            int i5 = i3;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1168513873, i5, -1, "com.heytap.health.menstrual_period.view.compose.MenstrualDateBar (MenstrualDateBar.kt:43)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(content);
                objRememberedValue = content;
            }
            MutableState mutableState3 = (MutableState) objRememberedValue;
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_90alpha, composerStartRestartGroup, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), Dp.m4370constructorimpl(44)), j3, null, 2, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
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
            float f = 60;
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.m608width3ABfNKs(boxScopeInstance.align(companion2, companion3.getCenterStart()), Dp.m4370constructorimpl(f)), 0.0f, 1, null);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue2;
            int i6 = (i5 & 7168) ^ ConfigPackage.FRAME_SIZE_4;
            boolean z = ((i6 > 2048 && composerStartRestartGroup.changed(mutableStateMutableStateOf$default)) || (i5 & ConfigPackage.FRAME_SIZE_4) == 2048) | ((i5 & 112) == 32);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.iyb
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return myb.g(mutableStateMutableStateOf$default, onClickLast);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxHeight$default, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue3, 28, null);
            float f2 = 16;
            float f3 = 12;
            float f4 = 20;
            float f5 = 8;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(modifierM234clickableO2vRcR0$default, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f5));
            Alignment topStart = companion3.getTopStart();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(topStart, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            float f6 = 24;
            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_ic_last, composerStartRestartGroup, 0), "", AlphaKt.alpha(SizeKt.m603size3ABfNKs(companion2, Dp.m4370constructorimpl(f6)), mutableStateMutableStateOf$default.getValue().getFirst().booleanValue() ? 1.0f : 0.0f), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(boxScopeInstance.align(companion2, companion3.getTopCenter()), 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(23));
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue4;
            boolean z2 = (458752 & i5) == 131072;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.jyb
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return myb.h(onClickDate);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            Modifier modifierM234clickableO2vRcR0$default2 = ClickableKt.m234clickableO2vRcR0$default(modifierM589height3ABfNKs, mutableInteractionSource2, null, false, null, null, (Function0) objRememberedValue5, 28, null);
            Alignment.Vertical centerVertically = companion3.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default2);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g((String) mutableState3.getValue(), (Modifier) null, jColorResource, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_arrow_down, composerStartRestartGroup, 0), "", SizeKt.m603size3ABfNKs(companion2, Dp.m4370constructorimpl(f6)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(SizeKt.m608width3ABfNKs(boxScopeInstance.align(companion2, companion3.getCenterEnd()), Dp.m4370constructorimpl(f)), 0.0f, 1, null);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == companion.getEmpty()) {
                objRememberedValue6 = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableInteractionSource mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue6;
            boolean z3 = ((i6 > 2048 && composerStartRestartGroup.changed(mutableStateMutableStateOf$default)) || (i5 & ConfigPackage.FRAME_SIZE_4) == 2048) | ((i5 & 896) == 256);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue7 == companion.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.oplus.aiunit.vision.kyb
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return myb.f(mutableStateMutableStateOf$default, onClickNext);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            Modifier modifierM557paddingqDBjuR02 = PaddingKt.m557paddingqDBjuR0(ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxHeight$default2, mutableInteractionSource3, null, false, null, null, (Function0) objRememberedValue7, 28, null), Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f5));
            Alignment topEnd = companion3.getTopEnd();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(topEnd, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR02);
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
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_ic_next, composerStartRestartGroup, 0), "", AlphaKt.alpha(SizeKt.m603size3ABfNKs(companion2, Dp.m4370constructorimpl(f6)), mutableStateMutableStateOf$default.getValue().getSecond().booleanValue() ? 1.0f : 0.0f), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            mutableState2 = mutableStateMutableStateOf$default;
            j2 = j3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lyb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return myb.i(content, onClickLast, onClickNext, mutableState2, j2, onClickDate, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit f(MutableState mutableState, Function0 function0) {
        if (((Boolean) ((Pair) mutableState.getValue()).getSecond()).booleanValue()) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit g(MutableState mutableState, Function0 function0) {
        if (((Boolean) ((Pair) mutableState.getValue()).getFirst()).booleanValue()) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit h(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit i(MutableState mutableState, Function0 function0, Function0 function02, MutableState mutableState2, long j, Function0 function03, int i, int i2, Composer composer, int i3) {
        e(mutableState, function0, function02, mutableState2, j, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
