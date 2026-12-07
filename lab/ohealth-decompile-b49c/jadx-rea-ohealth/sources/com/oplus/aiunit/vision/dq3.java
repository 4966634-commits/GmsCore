package com.oplus.aiunit.vision;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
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
import androidx.compose.ui.tooling.preview.Preview;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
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

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ac\u0010\u000b\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0015\u001a\u00020\u0014*\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/runtime/MutableState;", "", DataCollection.CONTENT, "Lkotlin/Function0;", "", "onClickLast", "onClickNext", "Lkotlin/Pair;", "", "onShowIcon", "onClickDate", "g", "(Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "n", "(Landroidx/compose/runtime/Composer;I)V", "text", "Landroidx/compose/ui/graphics/Color;", "color", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/Modifier;", TtmlNode.TAG_P, "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "hrv_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeItem.kt\ncom/heytap/health/hrv/ui/item/ComposeItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n*L\n1#1,192:1\n1225#2,6:193\n1225#2,6:233\n1225#2,6:239\n1225#2,6:287\n154#3:199\n154#3:200\n154#3:232\n154#3:280\n154#3:286\n154#3:298\n154#3:379\n154#3:380\n154#3:386\n154#3:387\n154#3:388\n91#4,2:201\n93#4:231\n87#4,6:245\n93#4:279\n97#4:285\n97#4:297\n86#4,7:343\n93#4:378\n97#4:385\n78#5,11:203\n78#5,11:251\n91#5:284\n91#5:296\n78#5,11:309\n91#5:341\n78#5,11:350\n91#5:384\n456#6,8:214\n464#6,3:228\n456#6,8:262\n464#6,3:276\n467#6,3:281\n467#6,3:293\n456#6,8:320\n464#6,3:334\n467#6,3:338\n456#6,8:361\n464#6,3:375\n467#6,3:381\n3737#7,6:222\n3737#7,6:270\n3737#7,6:328\n3737#7,6:369\n63#8,10:299\n73#8:337\n77#8:342\n*S KotlinDebug\n*F\n+ 1 ComposeItem.kt\ncom/heytap/health/hrv/ui/item/ComposeItemKt\n*L\n65#1:193,6\n81#1:233,6\n91#1:239,6\n111#1:287,6\n70#1:199\n72#1:200\n79#1:232\n101#1:280\n109#1:286\n129#1:298\n163#1:379\n174#1:380\n187#1:386\n189#1:387\n190#1:388\n67#1:201,2\n67#1:231\n90#1:245,6\n90#1:279\n90#1:285\n67#1:297\n157#1:343,7\n157#1:378\n157#1:385\n67#1:203,11\n90#1:251,11\n90#1:284\n67#1:296\n126#1:309,11\n126#1:341\n157#1:350,11\n157#1:384\n67#1:214,8\n67#1:228,3\n90#1:262,8\n90#1:276,3\n90#1:281,3\n67#1:293,3\n126#1:320,8\n126#1:334,3\n126#1:338,3\n157#1:361,8\n157#1:375,3\n157#1:381,3\n67#1:222,6\n90#1:270,6\n126#1:328,6\n157#1:369,6\n126#1:299,10\n126#1:337\n126#1:342\n*E\n"})
/* loaded from: classes10.dex */
public final class dq3 {
    /* JADX WARN: Removed duplicated region for block: B:101:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03c1 A[PHI: r1
  0x03c1: PHI (r1v18 androidx.compose.runtime.MutableState<kotlin.Pair<java.lang.Boolean, java.lang.Boolean>>) = 
  (r1v16 androidx.compose.runtime.MutableState<kotlin.Pair<java.lang.Boolean, java.lang.Boolean>>)
  (r1v19 androidx.compose.runtime.MutableState<kotlin.Pair<java.lang.Boolean, java.lang.Boolean>>)
 binds: [B:131:0x03bf, B:127:0x03b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0210  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(@NotNull final MutableState<String> content, @NotNull final Function0<Unit> onClickLast, @NotNull final Function0<Unit> onClickNext, @Nullable MutableState<Pair<Boolean, Boolean>> mutableState, @NotNull final Function0<Unit> onClickDate, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        MutableState<Pair<Boolean, Boolean>> mutableState2;
        int i4;
        final MutableState<Pair<Boolean, Boolean>> mutableStateMutableStateOf$default;
        Object objRememberedValue;
        Composer.Companion companion;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int i5;
        boolean z;
        Object objRememberedValue2;
        int i6;
        boolean z2;
        Object objRememberedValue3;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        final MutableState<Pair<Boolean, Boolean>> mutableState3;
        boolean z3;
        boolean z4;
        Object objRememberedValue4;
        final MutableState<Pair<Boolean, Boolean>> mutableState4;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(onClickLast, "onClickLast");
        Intrinsics.checkNotNullParameter(onClickNext, "onClickNext");
        Intrinsics.checkNotNullParameter(onClickDate, "onClickDate");
        Composer composerStartRestartGroup = composer.startRestartGroup(1056249090);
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
                int i7 = composerStartRestartGroup.changed(mutableState2) ? 2048 : 1024;
                i3 |= i7;
            } else {
                mutableState2 = mutableState;
            }
            i3 |= i7;
        } else {
            mutableState2 = mutableState;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClickDate) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            mutableState4 = mutableState2;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 8) != 0) {
                    Boolean bool = Boolean.TRUE;
                    i4 = i3 & (-7169);
                    mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(bool, bool), null, 2, null);
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1056249090, i4, -1, "com.heytap.health.hrv.ui.item.DatePicker (ComposeItem.kt:63)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    composerStartRestartGroup.updateRememberedValue(content);
                    objRememberedValue = content;
                }
                MutableState mutableState5 = (MutableState) objRememberedValue;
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
                i5 = (i4 & 7168) ^ ConfigPackage.FRAME_SIZE_4;
                z = ((i4 & 112) == 32) | ((i5 <= 2048 && composerStartRestartGroup.changed(mutableStateMutableStateOf$default)) || (i4 & ConfigPackage.FRAME_SIZE_4) == 2048);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.yp3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return dq3.h(mutableStateMutableStateOf$default, onClickLast);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                i6 = i4;
                MutableState<Pair<Boolean, Boolean>> mutableState6 = mutableStateMutableStateOf$default;
                ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.health_base.R$drawable.lib_base_ic_last, composerStartRestartGroup, 0), "", ClickableKt.m236clickableXHw0xAI$default(modifierAlpha, false, null, null, (Function0) objRememberedValue2, 7, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                z2 = (57344 & i6) != 16384;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!z2 || objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.zp3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return dq3.i(onClickDate);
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
                TextKt.m1514Text4IGK_g((String) mutableState5.getValue(), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131058);
                composerStartRestartGroup = composerStartRestartGroup;
                float f3 = 20;
                ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_arrow_down, composerStartRestartGroup, 0), "", SizeKt.m605sizeVpY3zN4(companion2, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                Modifier modifierAlpha2 = AlphaKt.alpha(SizeKt.m605sizeVpY3zN4(companion2, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2)), !mutableState6.getValue().getSecond().booleanValue() ? 1.0f : 0.0f);
                if (i5 <= 2048) {
                    mutableState3 = mutableState6;
                    if (composerStartRestartGroup.changed(mutableState3)) {
                        z3 = true;
                        z4 = ((i6 & 896) == 256) | z3;
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (z4 || objRememberedValue4 == companion.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.aq3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return dq3.j(mutableState3, onClickNext);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.health_base.R$drawable.lib_base_ic_next, composerStartRestartGroup, 0), "", ClickableKt.m236clickableXHw0xAI$default(modifierAlpha2, false, null, null, (Function0) objRememberedValue4, 7, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        mutableState4 = mutableState3;
                    }
                } else {
                    mutableState3 = mutableState6;
                }
                if ((i6 & ConfigPackage.FRAME_SIZE_4) == 2048) {
                    z3 = false;
                }
                z4 = ((i6 & 896) == 256) | z3;
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (z4) {
                    objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.aq3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return dq3.j(mutableState3, onClickNext);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.health_base.R$drawable.lib_base_ic_next, composerStartRestartGroup, 0), "", ClickableKt.m236clickableXHw0xAI$default(modifierAlpha2, false, null, null, (Function0) objRememberedValue4, 7, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    mutableState4 = mutableState3;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            }
            i4 = i3;
            mutableStateMutableStateOf$default = mutableState2;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
            }
            MutableState mutableState52 = (MutableState) objRememberedValue;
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
                i5 = (i4 & 7168) ^ ConfigPackage.FRAME_SIZE_4;
                if (i5 <= 2048) {
                    z = ((i4 & 112) == 32) | ((i5 <= 2048 && composerStartRestartGroup.changed(mutableStateMutableStateOf$default)) || (i4 & ConfigPackage.FRAME_SIZE_4) == 2048);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.yp3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return dq3.h(mutableStateMutableStateOf$default, onClickLast);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        i6 = i4;
                        MutableState<Pair<Boolean, Boolean>> mutableState62 = mutableStateMutableStateOf$default;
                        ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.health_base.R$drawable.lib_base_ic_last, composerStartRestartGroup, 0), "", ClickableKt.m236clickableXHw0xAI$default(modifierAlpha3, false, null, null, (Function0) objRememberedValue2, 7, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                        if ((57344 & i6) != 16384) {
                        }
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!z2) {
                            objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.zp3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return dq3.i(onClickDate);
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
                                TextKt.m1514Text4IGK_g((String) mutableState52.getValue(), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131058);
                                composerStartRestartGroup = composerStartRestartGroup;
                                float f32 = 20;
                                ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_arrow_down, composerStartRestartGroup, 0), "", SizeKt.m605sizeVpY3zN4(companion22, Dp.m4370constructorimpl(f32), Dp.m4370constructorimpl(f32)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                                Modifier modifierAlpha22 = AlphaKt.alpha(SizeKt.m605sizeVpY3zN4(companion22, Dp.m4370constructorimpl(f22), Dp.m4370constructorimpl(f22)), !mutableState62.getValue().getSecond().booleanValue() ? 1.0f : 0.0f);
                                if (i5 <= 2048) {
                                }
                                if ((i6 & ConfigPackage.FRAME_SIZE_4) == 2048) {
                                }
                                z4 = ((i6 & 896) == 256) | z3;
                                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                if (z4) {
                                }
                            }
                        }
                    }
                } else {
                    z = ((i4 & 112) == 32) | ((i5 <= 2048 && composerStartRestartGroup.changed(mutableStateMutableStateOf$default)) || (i4 & ConfigPackage.FRAME_SIZE_4) == 2048);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (z) {
                    }
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.bq3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return dq3.k(content, onClickLast, onClickNext, mutableState4, onClickDate, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit h(MutableState mutableState, Function0 function0) {
        if (((Boolean) ((Pair) mutableState.getValue()).getFirst()).booleanValue()) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit i(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit j(MutableState mutableState, Function0 function0) {
        if (((Boolean) ((Pair) mutableState.getValue()).getSecond()).booleanValue()) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit k(MutableState mutableState, Function0 function0, Function0 function02, MutableState mutableState2, Function0 function03, int i, int i2, Composer composer, int i3) {
        g(mutableState, function0, function02, mutableState2, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void l(final String str, long j, Composer composer, final int i, final int i2) {
        int i3;
        final long jColor;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(432801469);
        if ((i & 6) == 0) {
            i3 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
            jColor = j;
        } else {
            jColor = j;
            if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changed(jColor) ? 32 : 16;
            }
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (i4 != 0) {
                jColor = ColorKt.Color(4294937957L);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(432801469, i3, -1, "com.heytap.health.hrv.ui.item.LevelItem (ComposeItem.kt:155)");
            }
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(6)), jColor, RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
            long j2 = jColor;
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(str, PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_8A000000, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 & 14) | 3120, 0, 130544);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            jColor = j2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cq3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return dq3.m(str, jColor, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit m(String str, long j, int i, int i2, Composer composer, int i3) {
        l(str, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    @Preview
    public static final void n(@Nullable Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(851816000);
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(851816000, i, -1, "com.heytap.health.hrv.ui.item.StatusLevel (ComposeItem.kt:124)");
            }
            float f = 18;
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(PaddingKt.m557paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(10)), null, false, 3, null);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical spaceBetween = arrangement.getSpaceBetween();
            composerStartRestartGroup.startReplaceableGroup(1098475987);
            MeasurePolicy measurePolicyRowMeasurementHelper = FlowLayoutKt.rowMeasurementHelper(spaceBetween, arrangement.getTop(), Integer.MAX_VALUE, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurementHelper, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            FlowRowScopeInstance flowRowScopeInstance = FlowRowScopeInstance.INSTANCE;
            l(StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_status_excellent, composerStartRestartGroup, 0), ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_excellent, composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0);
            l(StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_status_good, composerStartRestartGroup, 0), ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_good, composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0);
            l(StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_status_normal_v1, composerStartRestartGroup, 0), ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_normal, composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0);
            l(StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_status_stress_over_v1, composerStartRestartGroup, 0), ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_over, composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xp3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return dq3.o(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit o(int i, Composer composer, int i2) {
        n(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final Modifier p(@NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        float f = 16;
        float f2 = 12;
        return SizeKt.fillMaxWidth$default(PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(modifier, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), 0.0f, 8, null), ColorKt.Color(jf8.a().getColor(com.heytap.health.base.R$color.lib_base_card_white_bg)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2))), Dp.m4370constructorimpl(f)), 0.0f, 1, null);
    }
}
