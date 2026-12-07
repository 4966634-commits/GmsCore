package com.heytap.sports.home.compose;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.home.compose.SportsHomeFatMaxUI;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wyk;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/runtime/MutableState;", "Lcom/heytap/sports/home/compose/SportsHomeFatMaxUI;", "fatMax", "", "e", "(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsHomeFatMaxCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeFatMaxCard.kt\ncom/heytap/sports/home/compose/SportsHomeFatMaxCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,172:1\n1225#2,6:173\n1225#2,6:181\n1225#2,6:187\n1225#2,6:265\n1225#2,6:271\n1225#2,6:380\n1225#2,6:386\n1225#2,6:392\n1225#2,6:398\n154#3:179\n154#3:180\n154#3:193\n154#3:194\n154#3:312\n154#3:313\n154#3:319\n154#3:333\n154#3:339\n87#4,6:195\n93#4:229\n87#4,6:277\n93#4:311\n97#4:318\n97#4:344\n78#5,11:201\n78#5,11:236\n78#5,11:283\n91#5:317\n91#5:337\n91#5:343\n78#5,11:351\n91#5:407\n456#6,8:212\n464#6,3:226\n456#6,8:247\n464#6,3:261\n456#6,8:294\n464#6,3:308\n467#6,3:314\n467#6,3:334\n467#6,3:340\n456#6,8:362\n464#6,3:376\n467#6,3:404\n3737#7,6:220\n3737#7,6:255\n3737#7,6:302\n3737#7,6:370\n74#8,6:230\n80#8:264\n84#8:338\n74#8,6:345\n80#8:379\n84#8:408\n1099#9:320\n928#9,6:321\n928#9,6:327\n*S KotlinDebug\n*F\n+ 1 SportsHomeFatMaxCard.kt\ncom/heytap/sports/home/compose/SportsHomeFatMaxCardKt\n*L\n61#1:173,6\n80#1:181,6\n81#1:187,6\n94#1:265,6\n95#1:271,6\n158#1:380,6\n161#1:386,6\n164#1:392,6\n167#1:398,6\n73#1:179\n76#1:180\n85#1:193\n86#1:194\n110#1:312\n111#1:313\n124#1:319\n134#1:333\n148#1:339\n69#1:195,6\n69#1:229\n90#1:277,6\n90#1:311\n90#1:318\n69#1:344\n69#1:201,11\n89#1:236,11\n90#1:283,11\n90#1:317\n89#1:337\n69#1:343\n157#1:351,11\n157#1:407\n69#1:212,8\n69#1:226,3\n89#1:247,8\n89#1:261,3\n90#1:294,8\n90#1:308,3\n90#1:314,3\n89#1:334,3\n69#1:340,3\n157#1:362,8\n157#1:376,3\n157#1:404,3\n69#1:220,6\n89#1:255,6\n90#1:302,6\n157#1:370,6\n89#1:230,6\n89#1:264\n89#1:338\n157#1:345,6\n157#1:379\n157#1:408\n128#1:320\n129#1:321,6\n130#1:327,6\n*E\n"})
/* loaded from: classes7.dex */
public final class a {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.home.compose.a$a, reason: collision with other inner class name */
    public static final /* synthetic */ class C0488a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportsHomeFatMaxUI.Level.values().length];
            try {
                iArr[SportsHomeFatMaxUI.Level.Up.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportsHomeFatMaxUI.Level.Down.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x04bd  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(@NotNull final MutableState<SportsHomeFatMaxUI> fatMax, @Nullable Composer composer, final int i) {
        int i2;
        Integer numValueOf;
        Integer num;
        Object objRememberedValue;
        Composer.Companion companion;
        Object objRememberedValue2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        Object objRememberedValue3;
        Object objRememberedValue4;
        int currentCompositeKeyHash3;
        Composer composerM1583constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        Modifier.Companion companion2;
        int i3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(fatMax, "fatMax");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1941283531);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(fatMax) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1941283531, i2, -1, "com.heytap.sports.home.compose.SportsHomeFatMaxCard (SportsHomeFatMaxCard.kt:58)");
            }
            if (!fatMax.getValue().getIsSupported()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.f0l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return com.heytap.sports.home.compose.a.f(fatMax, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            boolean zChanged = composerStartRestartGroup.changed(fatMax.getValue());
            SportsHomeFatMaxUI sportsHomeFatMaxUIRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || sportsHomeFatMaxUIRememberedValue == Composer.INSTANCE.getEmpty()) {
                sportsHomeFatMaxUIRememberedValue = fatMax.getValue();
                composerStartRestartGroup.updateRememberedValue(sportsHomeFatMaxUIRememberedValue);
            }
            SportsHomeFatMaxUI sportsHomeFatMaxUI = (SportsHomeFatMaxUI) sportsHomeFatMaxUIRememberedValue;
            if (sportsHomeFatMaxUI.getHr() <= 0) {
                numValueOf = Integer.valueOf(R$drawable.sports_home_fat_max_no_data);
            } else {
                int i4 = C0488a.$EnumSwitchMapping$0[sportsHomeFatMaxUI.getLevel().ordinal()];
                if (i4 == 1) {
                    numValueOf = Integer.valueOf(R$drawable.sports_home_fat_max_up);
                } else if (i4 != 2) {
                    num = null;
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    float f = 12;
                    float f2 = 16;
                    Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion3, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), 0.0f, 8, null), ColorResources_androidKt.colorResource(R$color.sports_stat_card_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(20)));
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    companion = Composer.INSTANCE;
                    if (objRememberedValue == companion.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == companion.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.g0l
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return com.heytap.sports.home.compose.a.i();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(ClickableKt.m234clickableO2vRcR0$default(modifierM201backgroundbw27NRU, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null), 0.0f, Dp.m4370constructorimpl(f2), 1, null), Dp.m4370constructorimpl(f2), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 10, null);
                    Alignment.Companion companion4 = Alignment.INSTANCE;
                    Alignment.Vertical bottom = companion4.getBottom();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    Arrangement arrangement = Arrangement.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), bottom, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion5.getConstructor();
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
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion5.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion5.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion5.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, companion3, 1.0f, false, 2, null);
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion4.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion5.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical centerVertically = companion4.getCenterVertically();
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue3;
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == companion.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.h0l
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return com.heytap.sports.home.compose.a.g();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(companion3, mutableInteractionSource2, null, false, null, null, (Function0) objRememberedValue4, 28, null);
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor3 = companion5.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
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
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion5.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion5.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = companion5.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    int i5 = R$string.sports_fat_max;
                    String strStringResource = StringResources_androidKt.stringResource(i5, composerStartRestartGroup, 0);
                    long sp = TextUnitKt.getSp(14);
                    FontWeight.Companion companion6 = FontWeight.INSTANCE;
                    TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, ColorKt.Color(4294940928L), sp, (FontStyle) null, companion6.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 131026);
                    ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_more_info, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(i5, composerStartRestartGroup, 0), SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion3, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(f2)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 120);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (sportsHomeFatMaxUI.getHr() > 0) {
                        composerStartRestartGroup.startReplaceGroup(-238984832);
                        TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_home_fat_max_nodata_desc, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, TextUnitKt.getSp(18), (FontStyle) null, companion6.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(Brush.Companion.m2010linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294940928L)), Color.m2049boximpl(ColorKt.Color(4294928184L))}), 0L, 0L, 0, 14, (Object) null), 0.0f, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33554430, (DefaultConstructorMarker) null), composerStartRestartGroup, 199728, 1572864, 65492);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                        companion2 = companion3;
                        i3 = i5;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-238453306);
                        composerStartRestartGroup.startReplaceGroup(-1947353657);
                        AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
                        int iPushStyle = builder.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(28), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65533, (DefaultConstructorMarker) null));
                        try {
                            String str = String.format("%s ", Arrays.copyOf(new Object[]{Integer.valueOf(sportsHomeFatMaxUI.getHr())}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            builder.append(str);
                            Unit unit = Unit.INSTANCE;
                            builder.pop(iPushStyle);
                            composerStartRestartGroup.startReplaceGroup(-1947349215);
                            iPushStyle = builder.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(18), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65533, (DefaultConstructorMarker) null));
                            try {
                                builder.append(StringResources_androidKt.stringResource(R$string.sports_running_avg_hr_unit, composerStartRestartGroup, 0));
                                builder.pop(iPushStyle);
                                composerStartRestartGroup.endReplaceGroup();
                                AnnotatedString annotatedString = builder.toAnnotatedString();
                                composerStartRestartGroup.endReplaceGroup();
                                FontWeight semiBold = companion6.getSemiBold();
                                companion2 = companion3;
                                i3 = i5;
                                TextKt.m1515TextIbK3jfQ(annotatedString, PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_90alpha, composerStartRestartGroup, 0), 0L, null, semiBold, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composerStartRestartGroup, 196656, 0, 262104);
                                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_home_fat_max_desc, composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130994);
                                composerStartRestartGroup = composerStartRestartGroup;
                                composerStartRestartGroup.endReplaceGroup();
                            } finally {
                            }
                        } finally {
                        }
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (num == null) {
                        composerStartRestartGroup.startReplaceGroup(-1010755764);
                        ImageKt.Image(PainterResources_androidKt.painterResource(num.intValue(), composerStartRestartGroup, 0), StringResources_androidKt.stringResource(i3, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 0.0f, 14, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 120);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1016496623);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    numValueOf = Integer.valueOf(R$drawable.sports_home_fat_max_down);
                }
            }
            num = numValueOf;
            Modifier.Companion companion32 = Modifier.INSTANCE;
            float f3 = 12;
            float f22 = 16;
            Modifier modifierM201backgroundbw27NRU2 = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion32, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f22), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f22), 0.0f, 8, null), ColorResources_androidKt.colorResource(R$color.sports_stat_card_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(20)));
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
            }
            MutableInteractionSource mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
            }
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(ClickableKt.m234clickableO2vRcR0$default(modifierM201backgroundbw27NRU2, mutableInteractionSource3, null, false, null, null, (Function0) objRememberedValue2, 28, null), 0.0f, Dp.m4370constructorimpl(f22), 1, null), Dp.m4370constructorimpl(f22), 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 10, null);
            Alignment.Companion companion42 = Alignment.INSTANCE;
            Alignment.Vertical bottom2 = companion42.getBottom();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement2 = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement2.getStart(), bottom2, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion52 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor4 = companion52.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy3, companion52.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap4, companion52.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion52.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                Modifier modifierWeight$default2 = RowScope.weight$default(RowScopeInstance.INSTANCE, companion32, 1.0f, false, 2, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), companion42.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor22 = companion52.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierWeight$default2);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion52.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion52.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion52.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting()) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical centerVertically2 = companion42.getCenterVertically();
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == companion.getEmpty()) {
                    }
                    MutableInteractionSource mutableInteractionSource22 = (MutableInteractionSource) objRememberedValue3;
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == companion.getEmpty()) {
                    }
                    Modifier modifierM234clickableO2vRcR0$default2 = ClickableKt.m234clickableO2vRcR0$default(companion32, mutableInteractionSource22, null, false, null, null, (Function0) objRememberedValue4, 28, null);
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy22 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically2, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap32 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor32 = companion52.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default2);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy22, companion52.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap32, companion52.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = companion52.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl3.getInserting()) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        function3ModifierMaterializerOf32.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        int i52 = R$string.sports_fat_max;
                        String strStringResource2 = StringResources_androidKt.stringResource(i52, composerStartRestartGroup, 0);
                        long sp2 = TextUnitKt.getSp(14);
                        FontWeight.Companion companion62 = FontWeight.INSTANCE;
                        TextKt.m1514Text4IGK_g(strStringResource2, (Modifier) null, ColorKt.Color(4294940928L), sp2, (FontStyle) null, companion62.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 131026);
                        ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_more_info, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(i52, composerStartRestartGroup, 0), SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion32, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(f22)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 120);
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (sportsHomeFatMaxUI.getHr() > 0) {
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (num == null) {
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        composerStartRestartGroup.skipToGroupEnd();
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.i0l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.home.compose.a.h(fatMax, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit f(MutableState mutableState, int i, Composer composer, int i2) {
        e(mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit g() {
        u1.c().a("/sports/FatMaxInstructionActivity").navigation();
        return Unit.INSTANCE;
    }

    public static final Unit h(MutableState mutableState, int i, Composer composer, int i2) {
        e(mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit i() {
        u1.c().a("/sports/FatMaxTrendActivity").navigation();
        return Unit.INSTANCE;
    }
}
