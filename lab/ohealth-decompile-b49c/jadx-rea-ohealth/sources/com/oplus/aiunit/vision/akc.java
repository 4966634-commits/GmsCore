package com.oplus.aiunit.vision;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.VectorResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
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
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.datahandler.SymptomStateHelper;
import com.heytap.health.menstrual_period.viewmodel.AddSymptomViewModel;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.core.ConfigPackage;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a7\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/heytap/health/menstrual_period/viewmodel/AddSymptomViewModel;", "viewModel", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "symptomType", "", "symptomState", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "symptomValueBase", "", "e", "(Landroidx/compose/ui/Modifier;Lcom/heytap/health/menstrual_period/viewmodel/AddSymptomViewModel;Lcom/heytap/health/menstrual_period/data/SymptomType;ILcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;Landroidx/compose/runtime/Composer;I)V", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/menstrual_period/viewmodel/AddSymptomViewModel;Lcom/heytap/health/menstrual_period/data/SymptomType;ILandroidx/compose/runtime/Composer;I)V", "menstrual_period_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiChoiceItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiChoiceItem.kt\ncom/heytap/health/menstrual_period/view/compose/multichoice/MultiChoiceItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,145:1\n1225#2,6:146\n1225#2,6:187\n1225#2,6:283\n1225#2,6:290\n74#3,6:152\n80#3:186\n84#3:282\n74#3,6:296\n80#3:330\n84#3:377\n78#4,11:158\n78#4,11:199\n78#4,11:236\n91#4:270\n91#4:275\n91#4:281\n78#4,11:302\n78#4,11:338\n91#4:371\n91#4:376\n456#5,8:169\n464#5,3:183\n456#5,8:210\n464#5,3:224\n456#5,8:247\n464#5,3:261\n467#5,3:267\n467#5,3:272\n467#5,3:278\n456#5,8:313\n464#5,3:327\n456#5,8:349\n464#5,3:363\n467#5,3:368\n467#5,3:373\n3737#6,6:177\n3737#6,6:218\n3737#6,6:255\n3737#6,6:321\n3737#6,6:357\n68#7,6:193\n74#7:227\n68#7,6:230\n74#7:264\n78#7:271\n78#7:276\n154#8:228\n154#8:229\n154#8:265\n154#8:266\n154#8:277\n154#8:289\n154#8:331\n154#8:367\n87#9,6:332\n93#9:366\n97#9:372\n*S KotlinDebug\n*F\n+ 1 MultiChoiceItem.kt\ncom/heytap/health/menstrual_period/view/compose/multichoice/MultiChoiceItemKt\n*L\n45#1:146,6\n54#1:187,6\n118#1:283,6\n124#1:290,6\n51#1:152,6\n51#1:186\n51#1:282\n121#1:296,6\n121#1:330\n121#1:377\n51#1:158,11\n52#1:199,11\n63#1:236,11\n63#1:270\n52#1:275\n51#1:281\n121#1:302,11\n128#1:338,11\n128#1:371\n121#1:376\n51#1:169,8\n51#1:183,3\n52#1:210,8\n52#1:224,3\n63#1:247,8\n63#1:261,3\n63#1:267,3\n52#1:272,3\n51#1:278,3\n121#1:313,8\n121#1:327,3\n128#1:349,8\n128#1:363,3\n128#1:368,3\n121#1:373,3\n51#1:177,6\n52#1:218,6\n63#1:255,6\n121#1:321,6\n128#1:357,6\n52#1:193,6\n52#1:227\n63#1:230,6\n63#1:264\n63#1:271\n52#1:276\n65#1:228\n66#1:229\n87#1:265\n88#1:266\n95#1:277\n123#1:289\n131#1:331\n135#1:367\n128#1:332,6\n128#1:366\n128#1:372\n*E\n"})
/* loaded from: classes10.dex */
public final class akc {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void e(@NotNull final Modifier modifier, @NotNull final AddSymptomViewModel viewModel, @NotNull final SymptomType symptomType, final int i, @NotNull final SymptomType.SymptomValueBase symptomValueBase, @Nullable Composer composer, final int i2) {
        int i3;
        int i4;
        MutableState mutableState;
        BoxScopeInstance boxScopeInstance;
        Modifier.Companion companion;
        int i5;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(symptomType, "symptomType");
        Intrinsics.checkNotNullParameter(symptomValueBase, "symptomValueBase");
        Composer composerStartRestartGroup = composer.startRestartGroup(769709922);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(symptomType) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (i2 & 32768) == 0 ? composerStartRestartGroup.changed(symptomValueBase) : composerStartRestartGroup.changedInstance(symptomValueBase) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(769709922, i3, -1, "com.heytap.health.menstrual_period.view.compose.multichoice.NewMultiChoiceItem (MultiChoiceItem.kt:41)");
            }
            String str = symptomType.getTypeValue().getType() + "#" + symptomValueBase.getBitPos() + "#" + i;
            f2b.o("MenstrualMultiChoiceItem", "NewMultiChoiceItem uniqueKey:" + str);
            boolean zChanged = composerStartRestartGroup.changed(str);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                SymptomStateHelper.SymptomState symptomStateC = SymptomStateHelper.INSTANCE.c(i, symptomValueBase, symptomType);
                StringBuilder sb = new StringBuilder();
                i4 = 32768;
                sb.append("NewMultiChoiceItem ");
                sb.append(i);
                sb.append(Consistents.SPLIT_DOS);
                sb.append(symptomValueBase);
                sb.append(", checkState:");
                sb.append(symptomStateC);
                f2b.o("MenstrualMultiChoiceItem", sb.toString());
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(symptomStateC, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                i4 = 32768;
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue;
            f2b.o("MenstrualMultiChoiceItem", "NewMultiChoiceItem, symptom:" + i + Consistents.SPLIT_DOS + symptomValueBase + ", checkedState:" + mutableState2);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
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
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifierAlign = columnScopeInstance.align(companion4, companion2.getCenterHorizontally());
            boolean zChanged2 = ((57344 & i3) == 16384 || ((i3 & i4) != 0 && composerStartRestartGroup.changedInstance(symptomValueBase))) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(symptomType) | composerStartRestartGroup.changedInstance(viewModel);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.yjc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return akc.f(symptomValueBase, mutableState2, symptomType, viewModel);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierAlign, false, null, null, (Function0) objRememberedValue2, 7, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            float f = 46;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion4, Dp.m4370constructorimpl(f)), Dp.m4370constructorimpl(f));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            if (symptomValueBase == SymptomType.Skin.VALUE.Sensitive) {
                composerStartRestartGroup.startReplaceGroup(-1693077583);
                mutableState = mutableState2;
                boxScopeInstance = boxScopeInstance2;
                companion = companion4;
                i5 = 6;
                ImageKt.Image(PainterResources_androidKt.painterResource(symptomValueBase.getDrawableId(), composerStartRestartGroup, 0), "", AlphaKt.alpha(companion4, mutableState2.getValue() == SymptomStateHelper.SymptomState.UNCHECKED ? 0.39215687f : 1.0f), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                mutableState = mutableState2;
                boxScopeInstance = boxScopeInstance2;
                companion = companion4;
                i5 = 6;
                composerStartRestartGroup.startReplaceGroup(-1692678210);
                ImageKt.Image(VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, symptomValueBase.getDrawableId(), composerStartRestartGroup, 6), "", AlphaKt.alpha(companion, mutableState.getValue() == SymptomStateHelper.SymptomState.UNCHECKED ? 0.39215687f : 1.0f), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (mutableState.getValue() == SymptomStateHelper.SymptomState.CHECKED) {
                composerStartRestartGroup.startReplaceGroup(-1692215721);
                float f2 = 24;
                ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.menstrual_period.R$drawable.ic_menstrual_checked, composerStartRestartGroup, 0), "", SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(boxScopeInstance.align(companion, companion2.getBottomEnd()), Dp.m4370constructorimpl(f2)), Dp.m4370constructorimpl(f2)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1696029186);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(8)), composerStartRestartGroup, i5);
            TextKt.m1514Text4IGK_g(w0h.j(symptomValueBase.getTextId()), SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8(), true, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorKt.Color(w0h.e(com.heytap.health.menstrual_period.R$color.menstrual_55_8C000000)), TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), composerStartRestartGroup, 48, 3504, 50684);
            composerStartRestartGroup = composerStartRestartGroup;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zjc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return akc.g(modifier, viewModel, symptomType, i, symptomValueBase, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit f(SymptomType.SymptomValueBase symptomValueBase, MutableState mutableState, SymptomType symptomType, AddSymptomViewModel addSymptomViewModel) {
        f2b.o("MenstrualMultiChoiceItem", "NewMultiChoiceItem click:" + symptomValueBase);
        mutableState.setValue(SymptomStateHelper.INSTANCE.d((SymptomStateHelper.SymptomState) mutableState.getValue(), symptomType));
        addSymptomViewModel.G(symptomType, symptomValueBase, mutableState.getValue() == SymptomStateHelper.SymptomState.CHECKED);
        return Unit.INSTANCE;
    }

    public static final Unit g(Modifier modifier, AddSymptomViewModel addSymptomViewModel, SymptomType symptomType, int i, SymptomType.SymptomValueBase symptomValueBase, int i2, Composer composer, int i3) {
        e(modifier, addSymptomViewModel, symptomType, i, symptomValueBase, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void h(@NotNull AddSymptomViewModel addSymptomViewModel, @NotNull final SymptomType symptomType, final int i, @Nullable Composer composer, final int i2) {
        int i3;
        int i4;
        int i5;
        final AddSymptomViewModel viewModel = addSymptomViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(symptomType, "symptomType");
        Composer composerStartRestartGroup = composer.startRestartGroup(1299365071);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(symptomType) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        int i6 = i3;
        if ((i6 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1299365071, i6, -1, "com.heytap.health.menstrual_period.view.compose.multichoice.NewMultiChoiceLine (MultiChoiceItem.kt:116)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(oth.e(w0h.d())), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            List<SymptomType.SymptomValueBase> allDefineSymptom = symptomType.getAllDefineSymptom();
            float f = 0.0f;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m4370constructorimpl(14), 0.0f, 2, null);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.wjc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return akc.j(mutableState, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierM556paddingVpY3zN4$default, (Function1) objRememberedValue2);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierOnSizeChanged);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            double dFloor = Math.floor(((Number) mutableState.getValue()).intValue() / o96.a(60.0f));
            double dIntValue = ((Number) mutableState.getValue()).intValue() / dFloor;
            composerStartRestartGroup.startReplaceGroup(1746776492);
            int size = allDefineSymptom.size() - 1;
            int i7 = (int) dFloor;
            if (i7 <= 0) {
                throw new IllegalArgumentException("Step must be positive, was: " + i7 + ".");
            }
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, size, i7);
            if (progressionLastElement >= 0) {
                int i8 = 0;
                int i9 = 0;
                while (true) {
                    int i10 = i8;
                    Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, null), Dp.m4370constructorimpl(86));
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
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
                    composerStartRestartGroup.startReplaceGroup(-37805849);
                    int i11 = i10;
                    int i12 = 0;
                    while (i12 < i7) {
                        if (i11 < allDefineSymptom.size()) {
                            composerStartRestartGroup.startReplaceGroup(-1171894455);
                            i5 = i9;
                            i4 = i12;
                            e(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(w0h.q((float) dIntValue))), addSymptomViewModel, symptomType, i, allDefineSymptom.get(i11), composerStartRestartGroup, (i6 << 3) & 8176);
                        } else {
                            i4 = i12;
                            i5 = i9;
                            composerStartRestartGroup.startReplaceGroup(-1177451081);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i11++;
                        i12 = i4 + 1;
                        i9 = i5;
                    }
                    viewModel = addSymptomViewModel;
                    int i13 = i9;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (i13 == progressionLastElement) {
                        break;
                    }
                    i9 = i13 + i7;
                    i8 = i11;
                    f = 0.0f;
                }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xjc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return akc.i(viewModel, symptomType, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit i(AddSymptomViewModel addSymptomViewModel, SymptomType symptomType, int i, int i2, Composer composer, int i3) {
        h(addSymptomViewModel, symptomType, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit j(MutableState mutableState, IntSize intSize) {
        mutableState.setValue(Integer.valueOf(IntSize.m4540getWidthimpl(intSize.getPackedValue())));
        return Unit.INSTANCE;
    }
}
