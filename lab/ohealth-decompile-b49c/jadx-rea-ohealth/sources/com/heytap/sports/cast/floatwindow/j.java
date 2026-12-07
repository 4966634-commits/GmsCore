package com.heytap.sports.cast.floatwindow;

import android.content.Context;
import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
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
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.sports.cast.data.HeartRateZoneHelper;
import com.heytap.sports.cast.data.HrZoneLabelKind;
import com.heytap.sports.cast.floatwindow.FloatWindowHrZoneColorPolicy;
import com.heytap.sports.sportcast.R$drawable;
import com.heytap.sports.sportcast.R$string;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.a0p;
import com.oplus.aiunit.vision.g08;
import com.oplus.aiunit.vision.p08;
import com.oplus.aiunit.vision.tyk;
import com.oplus.aiunit.vision.wh9;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/o3p;", "data", "", "isCourseProjection", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lcom/oplus/aiunit/vision/o3p;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatWindowDataPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatWindowDataPanel.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowDataPanelKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,287:1\n77#2:288\n154#3:289\n154#3:361\n154#3:362\n154#3:368\n154#3:369\n154#3:370\n154#3:371\n154#3:407\n154#3:408\n154#3:450\n164#3:451\n154#3:457\n74#4,6:290\n80#4:324\n74#4,6:372\n80#4:406\n84#4:413\n84#4:462\n78#5,11:296\n78#5,11:332\n91#5:366\n78#5,11:378\n91#5:412\n78#5,11:421\n91#5:455\n91#5:461\n456#6,8:307\n464#6,3:321\n456#6,8:343\n464#6,3:357\n467#6,3:363\n456#6,8:389\n464#6,3:403\n467#6,3:409\n456#6,8:432\n464#6,3:446\n467#6,3:452\n467#6,3:458\n3737#7,6:315\n3737#7,6:351\n3737#7,6:397\n3737#7,6:440\n86#8,7:325\n93#8:360\n97#8:367\n86#8,7:414\n93#8:449\n97#8:456\n*S KotlinDebug\n*F\n+ 1 FloatWindowDataPanel.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowDataPanelKt\n*L\n47#1:288\n130#1:289\n146#1:361\n150#1:362\n154#1:368\n169#1:369\n192#1:370\n218#1:371\n232#1:407\n237#1:408\n257#1:450\n264#1:451\n268#1:457\n127#1:290,6\n127#1:324\n225#1:372,6\n225#1:406\n225#1:413\n127#1:462\n127#1:296,11\n133#1:332,11\n133#1:366\n225#1:378,11\n225#1:412\n244#1:421,11\n244#1:455\n127#1:461\n127#1:307,8\n127#1:321,3\n133#1:343,8\n133#1:357,3\n133#1:363,3\n225#1:389,8\n225#1:403,3\n225#1:409,3\n244#1:432,8\n244#1:446,3\n244#1:452,3\n127#1:458,3\n127#1:315,6\n133#1:351,6\n225#1:397,6\n244#1:440,6\n133#1:325,7\n133#1:360\n133#1:367\n244#1:414,7\n244#1:449\n244#1:456\n*E\n"})
/* loaded from: classes7.dex */
public final class j {
    /* JADX WARN: Removed duplicated region for block: B:101:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x07da  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x09d5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x09e0  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x039e  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(@NotNull final WatchSportDisplayData data, final boolean z, @Nullable Modifier modifier, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z2;
        HrZoneLabelKind hrZoneLabelKindL;
        HrZoneLabelKind hrZoneLabelKind;
        int i4;
        TextStyle textStyle;
        Triple<Boolean, String, String> tripleH;
        Pair pair;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        int i5;
        int i6;
        a0p a0pVar;
        Composer composer2;
        Modifier.Companion companion;
        int i7;
        tyk tykVar;
        Object obj;
        Context context;
        int i8;
        Context context2;
        Modifier.Companion companion2;
        a0p a0pVar2;
        int i9;
        Object obj2;
        tyk tykVar2;
        Composer composer3;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1169186586);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i10 = i2 & 4;
        if (i10 == 0) {
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                Modifier modifier4 = i10 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1169186586, i3, -1, "com.heytap.sports.cast.floatwindow.FloatWindowDataPanel (FloatWindowDataPanel.kt:45)");
                }
                Context context3 = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                FloatWindowHrZoneColorPolicy floatWindowHrZoneColorPolicy = FloatWindowHrZoneColorPolicy.a;
                FloatWindowHrZoneColorPolicy.Mode modeB = floatWindowHrZoneColorPolicy.b(z, data);
                boolean z3 = modeB != FloatWindowHrZoneColorPolicy.Mode.COURSE_FAT_BURN;
                a0p a0pVar3 = a0p.a;
                boolean zA = a0pVar3.a(z, data);
                z2 = modeB != FloatWindowHrZoneColorPolicy.Mode.WATCH_FAT_BURN;
                wh9 wh9Var = wh9.a;
                hrZoneLabelKindL = wh9Var.l(data, z);
                HeartRateZoneHelper heartRateZoneHelper = HeartRateZoneHelper.a;
                int iF = heartRateZoneHelper.f(data);
                hrZoneLabelKind = HrZoneLabelKind.NORMAL;
                boolean z4 = hrZoneLabelKindL != hrZoneLabelKind && iF >= 0 && iF < heartRateZoneHelper.j(data);
                if (z2) {
                    i4 = i3;
                } else {
                    i4 = i3;
                    boolean z5 = heartRateZoneHelper.m(data) == 2;
                    long sp = TextUnitKt.getSp(19.2d);
                    boolean z6 = z5;
                    PlatformTextStyle platformTextStyle = new PlatformTextStyle(false);
                    boolean z7 = z4;
                    LineHeightStyle lineHeightStyle = new LineHeightStyle(LineHeightStyle.Alignment.INSTANCE.m4241getTopPIaL0Z0(), LineHeightStyle.Trim.INSTANCE.m4254getNoneEVpEnUU(), null);
                    if (hrZoneLabelKindL != hrZoneLabelKind) {
                        textStyle = new TextStyle(Color.INSTANCE.m2096getWhite0d7_KjU(), TextUnitKt.getSp(16), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, sp, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646136, (DefaultConstructorMarker) null);
                    } else if (z2) {
                        textStyle = z6 ? new TextStyle(floatWindowHrZoneColorPolicy.a(), 0.0f, TextUnitKt.getSp(16), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, sp, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33292274, (DefaultConstructorMarker) null) : new TextStyle(Color.INSTANCE.m2096getWhite0d7_KjU(), TextUnitKt.getSp(16), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, sp, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646136, (DefaultConstructorMarker) null);
                    } else {
                        textStyle = new TextStyle(z7 ? floatWindowHrZoneColorPolicy.c(modeB, iF, false) : Color.INSTANCE.m2096getWhite0d7_KjU(), TextUnitKt.getSp(16), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, sp, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646136, (DefaultConstructorMarker) null);
                    }
                    TextStyle textStyleM3884copyp1EtxEg$default = TextStyle.m3884copyp1EtxEg$default(textStyle, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, platformTextStyle, lineHeightStyle, 0, 0, null, 15204351, null);
                    String strM = wh9Var.m(context3, data, z);
                    tyk tykVar3 = tyk.a;
                    tripleH = tykVar3.h(data.getSportMode(), data.getDistanceM(), data.getIsFatBurnMode());
                    if (tripleH.getFirst().booleanValue()) {
                        pair = TuplesKt.to(tripleH.getSecond(), tripleH.getThird());
                    } else {
                        Pair<String, String> pairC = tykVar3.c(data.getCalories());
                        pair = TuplesKt.to(pairC.getFirst(), pairC.getSecond());
                    }
                    String str = (String) pair.component1();
                    String str2 = (String) pair.component2();
                    float f = 12;
                    Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(SizeKt.wrapContentHeight$default(modifier4, null, true, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f));
                    Alignment.Companion companion3 = Alignment.INSTANCE;
                    Alignment.Horizontal start = companion3.getStart();
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    Arrangement arrangement = Arrangement.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), start, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion4.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical centerVertically = companion3.getCenterVertically();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    Modifier.Companion companion5 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion5);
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
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    Modifier modifier5 = modifier4;
                    String heartRate = data.getHeartRate();
                    Color.Companion companion6 = Color.INSTANCE;
                    long jM2096getWhite0d7_KjU = companion6.m2096getWhite0d7_KjU();
                    long sp2 = TextUnitKt.getSp(32);
                    long sp3 = TextUnitKt.getSp(38.4d);
                    FontWeight.Companion companion7 = FontWeight.INSTANCE;
                    TextKt.m1514Text4IGK_g(heartRate, (Modifier) null, jM2096getWhite0d7_KjU, sp2, (FontStyle) null, companion7.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp3, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, platformTextStyle, lineHeightStyle, 0, 0, (TextMotion) null, 15204351, (DefaultConstructorMarker) null), composerStartRestartGroup, 200064, 3078, 56274);
                    float f2 = 2;
                    SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion5, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, 6);
                    ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sport_cast_ic_float_heart_filled, composerStartRestartGroup, 0), (String) null, SizeKt.m603size3ABfNKs(companion5, Dp.m4370constructorimpl(24)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion5, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
                    if (z2) {
                        composerStartRestartGroup.startReplaceGroup(524106451);
                        i5 = 1;
                        i6 = 6;
                        a0pVar = a0pVar3;
                        composer2 = composerStartRestartGroup;
                        companion = companion5;
                        i7 = 12;
                        tykVar = tykVar3;
                        obj = null;
                        context = context3;
                        FloatWindowHeartRateZoneBarKt.d(data, modeB, SizeKt.fillMaxWidth$default(companion5, 0.0f, 1, null), composer2, (i4 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK, 0);
                        composer2.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(523952350);
                        g08.d(data, SizeKt.fillMaxWidth$default(companion5, 0.0f, 1, null), composerStartRestartGroup, (i4 & 14) | 48, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        i5 = 1;
                        i6 = 6;
                        tykVar = tykVar3;
                        a0pVar = a0pVar3;
                        obj = null;
                        composer2 = composerStartRestartGroup;
                        i7 = 12;
                        context = context3;
                        companion = companion5;
                    }
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(5)), composer2, i6);
                    if (z2) {
                        i8 = i6;
                        context2 = context;
                        companion2 = companion;
                        a0pVar2 = a0pVar;
                        Composer composer4 = composer2;
                        i9 = i5;
                        obj2 = obj;
                        tykVar2 = tykVar;
                        composer4.startReplaceGroup(524658344);
                        TextKt.m1514Text4IGK_g(strM, BasicMarqueeKt.m208basicMarquee1Mj1MLw$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, i9, obj2), Integer.MAX_VALUE, 0, 0, 0, null, 0.0f, 62, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4311getClipgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM3884copyp1EtxEg$default, composer4, 48, 3504, 51196);
                        composer3 = composer4;
                        composer3.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(524457619);
                        int i11 = i5;
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, i11, obj);
                        Composer composer5 = composer2;
                        i9 = i11;
                        i8 = i6;
                        tykVar2 = tykVar;
                        context2 = context;
                        obj2 = obj;
                        a0pVar2 = a0pVar;
                        companion2 = companion;
                        FloatWindowFatMaxZoneLabelKt.c(strM, textStyleM3884copyp1EtxEg$default, modifierFillMaxWidth$default, composer5, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
                        composer3 = composer5;
                        composer3.endReplaceGroup();
                    }
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(i8)), composer3, i8);
                    String string = !data.getIsPaused() ? context2.getString(R$string.sport_cast_watch_float_paused) : data.getDuration();
                    Intrinsics.checkNotNull(string);
                    Composer composer6 = composer3;
                    TextKt.m1514Text4IGK_g(string, BasicMarqueeKt.m208basicMarquee1Mj1MLw$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, i9, obj2), Integer.MAX_VALUE, 0, 0, 0, null, 0.0f, 62, null), companion6.m2096getWhite0d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, companion7.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(21.6d), TextOverflow.INSTANCE.m4311getClipgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, platformTextStyle, lineHeightStyle, 0, 0, (TextMotion) null, 15204351, (DefaultConstructorMarker) null), composer6, 200112, 3510, 50128);
                    composerStartRestartGroup = composer6;
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, i8);
                    if (z3) {
                        composerStartRestartGroup.startReplaceGroup(527097796);
                        Alignment.Vertical bottom = companion3.getBottom();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), bottom, composerStartRestartGroup, 48);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion2);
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
                        Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion4.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        TextKt.m1514Text4IGK_g(str, (Modifier) null, companion6.m2096getWhite0d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, companion7.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(21.6d), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, platformTextStyle, lineHeightStyle, 0, 0, (TextMotion) null, 15204351, (DefaultConstructorMarker) null), composerStartRestartGroup, 200064, 3078, 56274);
                        SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion2, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, i8);
                        Context context4 = context2;
                        TextKt.m1514Text4IGK_g(str2, OffsetKt.m515offsetVpY3zN4$default(companion2, 0.0f, Dp.m4370constructorimpl((float) (-3.5d)), 1, obj2), companion6.m2096getWhite0d7_KjU(), TextUnitKt.getSp(i7), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, platformTextStyle, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16252927, (DefaultConstructorMarker) null), composerStartRestartGroup, 3456, ConfigPackage.FRAME_SIZE_4, 57328);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (zA) {
                            composerStartRestartGroup.startReplaceGroup(528022929);
                            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, 6);
                            String strB = a0pVar2.b(data);
                            String string2 = context4.getString(R$string.sport_cast_watch_float_fat_grams);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            p08.b(strB, string2, null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(21.6d), (TextIndent) null, platformTextStyle, lineHeightStyle, 0, 0, (TextMotion) null, 15073279, (DefaultConstructorMarker) null), new TextStyle(0L, 0L, companion7.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, platformTextStyle, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16252923, (DefaultConstructorMarker) null), composerStartRestartGroup, 0, 4);
                        } else {
                            composerStartRestartGroup.startReplaceGroup(517560274);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(525980804);
                        Pair<String, String> pairC2 = tykVar2.c(data.getCalories());
                        String strComponent1 = pairC2.component1();
                        String strComponent2 = pairC2.component2();
                        String fatGrams = data.getShowFatGrams() ? data.getFatGrams() : "--";
                        String carbohydrateGrams = data.getShowCarbohydrateGrams() ? data.getCarbohydrateGrams() : "--";
                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion2, 0.0f, i9, obj2);
                        composerStartRestartGroup.startReplaceableGroup(-483455358);
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor4 = companion4.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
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
                        Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy2, companion4.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion4.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion4.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                            composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        }
                        function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        p08.b(strComponent1, strComponent2, null, null, null, composerStartRestartGroup, 0, 28);
                        SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, i8);
                        String string3 = context2.getString(R$string.sport_cast_watch_realtime_fat_label);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        p08.b(fatGrams, string3, null, null, null, composerStartRestartGroup, 0, 28);
                        SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, i8);
                        String string4 = context2.getString(R$string.sport_cast_watch_realtime_carbohydrate_label);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        p08.b(carbohydrateGrams, string4, null, null, null, composerStartRestartGroup, 0, 28);
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier5;
                }
                long sp4 = TextUnitKt.getSp(19.2d);
                boolean z62 = z5;
                PlatformTextStyle platformTextStyle2 = new PlatformTextStyle(false);
                boolean z72 = z4;
                LineHeightStyle lineHeightStyle2 = new LineHeightStyle(LineHeightStyle.Alignment.INSTANCE.m4241getTopPIaL0Z0(), LineHeightStyle.Trim.INSTANCE.m4254getNoneEVpEnUU(), null);
                if (hrZoneLabelKindL != hrZoneLabelKind) {
                }
                TextStyle textStyleM3884copyp1EtxEg$default2 = TextStyle.m3884copyp1EtxEg$default(textStyle, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, platformTextStyle2, lineHeightStyle2, 0, 0, null, 15204351, null);
                String strM2 = wh9Var.m(context3, data, z);
                tyk tykVar32 = tyk.a;
                tripleH = tykVar32.h(data.getSportMode(), data.getDistanceM(), data.getIsFatBurnMode());
                if (tripleH.getFirst().booleanValue()) {
                }
                String str3 = (String) pair.component1();
                String str22 = (String) pair.component2();
                float f3 = 12;
                Modifier modifierM557paddingqDBjuR02 = PaddingKt.m557paddingqDBjuR0(SizeKt.wrapContentHeight$default(modifier4, null, true, 1, null), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3));
                Alignment.Companion companion32 = Alignment.INSTANCE;
                Alignment.Horizontal start2 = companion32.getStart();
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Arrangement arrangement2 = Arrangement.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), start2, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion42 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor5 = companion42.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR02);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy3, companion42.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap5, companion42.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion42.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting()) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical centerVertically2 = companion32.getCenterVertically();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    Modifier.Companion companion52 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically2, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor22 = companion42.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(companion52);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy3, companion42.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion42.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion42.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting()) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        Modifier modifier52 = modifier4;
                        String heartRate2 = data.getHeartRate();
                        Color.Companion companion62 = Color.INSTANCE;
                        long jM2096getWhite0d7_KjU2 = companion62.m2096getWhite0d7_KjU();
                        long sp22 = TextUnitKt.getSp(32);
                        long sp32 = TextUnitKt.getSp(38.4d);
                        FontWeight.Companion companion72 = FontWeight.INSTANCE;
                        TextKt.m1514Text4IGK_g(heartRate2, (Modifier) null, jM2096getWhite0d7_KjU2, sp22, (FontStyle) null, companion72.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp32, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, platformTextStyle2, lineHeightStyle2, 0, 0, (TextMotion) null, 15204351, (DefaultConstructorMarker) null), composerStartRestartGroup, 200064, 3078, 56274);
                        float f22 = 2;
                        SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion52, Dp.m4370constructorimpl(f22)), composerStartRestartGroup, 6);
                        ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sport_cast_ic_float_heart_filled, composerStartRestartGroup, 0), (String) null, SizeKt.m603size3ABfNKs(companion52, Dp.m4370constructorimpl(24)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion52, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
                        if (z2) {
                        }
                        SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(5)), composer2, i6);
                        if (z2) {
                        }
                        SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(i8)), composer3, i8);
                        if (!data.getIsPaused()) {
                        }
                        Intrinsics.checkNotNull(string);
                        Composer composer62 = composer3;
                        TextKt.m1514Text4IGK_g(string, BasicMarqueeKt.m208basicMarquee1Mj1MLw$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, i9, obj2), Integer.MAX_VALUE, 0, 0, 0, null, 0.0f, 62, null), companion62.m2096getWhite0d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, companion72.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(21.6d), TextOverflow.INSTANCE.m4311getClipgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, platformTextStyle2, lineHeightStyle2, 0, 0, (TextMotion) null, 15204351, (DefaultConstructorMarker) null), composer62, 200112, 3510, 50128);
                        composerStartRestartGroup = composer62;
                        SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(f22)), composerStartRestartGroup, i8);
                        if (z3) {
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        modifier3 = modifier52;
                    }
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.oz7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return com.heytap.sports.cast.floatwindow.j.c(data, z, modifier3, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        modifier2 = modifier;
        if ((i3 & 147) == 146) {
            if (i10 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Context context32 = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            FloatWindowHrZoneColorPolicy floatWindowHrZoneColorPolicy2 = FloatWindowHrZoneColorPolicy.a;
            FloatWindowHrZoneColorPolicy.Mode modeB2 = floatWindowHrZoneColorPolicy2.b(z, data);
            if (modeB2 != FloatWindowHrZoneColorPolicy.Mode.COURSE_FAT_BURN) {
            }
            a0p a0pVar32 = a0p.a;
            boolean zA2 = a0pVar32.a(z, data);
            if (modeB2 != FloatWindowHrZoneColorPolicy.Mode.WATCH_FAT_BURN) {
            }
            wh9 wh9Var2 = wh9.a;
            hrZoneLabelKindL = wh9Var2.l(data, z);
            HeartRateZoneHelper heartRateZoneHelper2 = HeartRateZoneHelper.a;
            int iF2 = heartRateZoneHelper2.f(data);
            hrZoneLabelKind = HrZoneLabelKind.NORMAL;
            if (hrZoneLabelKindL != hrZoneLabelKind) {
                if (z2) {
                }
                long sp42 = TextUnitKt.getSp(19.2d);
                boolean z622 = z5;
                PlatformTextStyle platformTextStyle22 = new PlatformTextStyle(false);
                boolean z722 = z4;
                LineHeightStyle lineHeightStyle22 = new LineHeightStyle(LineHeightStyle.Alignment.INSTANCE.m4241getTopPIaL0Z0(), LineHeightStyle.Trim.INSTANCE.m4254getNoneEVpEnUU(), null);
                if (hrZoneLabelKindL != hrZoneLabelKind) {
                }
                TextStyle textStyleM3884copyp1EtxEg$default22 = TextStyle.m3884copyp1EtxEg$default(textStyle, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, platformTextStyle22, lineHeightStyle22, 0, 0, null, 15204351, null);
                String strM22 = wh9Var2.m(context32, data, z);
                tyk tykVar322 = tyk.a;
                tripleH = tykVar322.h(data.getSportMode(), data.getDistanceM(), data.getIsFatBurnMode());
                if (tripleH.getFirst().booleanValue()) {
                }
                String str32 = (String) pair.component1();
                String str222 = (String) pair.component2();
                float f32 = 12;
                Modifier modifierM557paddingqDBjuR022 = PaddingKt.m557paddingqDBjuR0(SizeKt.wrapContentHeight$default(modifier4, null, true, 1, null), Dp.m4370constructorimpl(f32), Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(f32), Dp.m4370constructorimpl(f32));
                Alignment.Companion companion322 = Alignment.INSTANCE;
                Alignment.Horizontal start22 = companion322.getStart();
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Arrangement arrangement22 = Arrangement.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy32 = ColumnKt.columnMeasurePolicy(arrangement22.getTop(), start22, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap52 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion422 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor52 = companion422.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf52 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR022);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy32, companion422.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap52, companion422.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion422.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting()) {
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit c(WatchSportDisplayData watchSportDisplayData, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        b(watchSportDisplayData, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
