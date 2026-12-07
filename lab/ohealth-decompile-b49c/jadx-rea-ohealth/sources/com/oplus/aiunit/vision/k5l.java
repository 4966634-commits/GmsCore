package com.oplus.aiunit.vision;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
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
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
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
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.sunshine.constant.VitaminLevel;
import java.util.List;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0013\u0010\u000e\u001a\u000f\u0010\u0014\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u0019\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001b\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010 \u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "type", "Landroidx/lifecycle/LiveData;", "Lcom/oplus/aiunit/vision/fa0;", "analyzeDataLD", "", "k", "(Landroidx/compose/ui/Modifier;ILandroidx/lifecycle/LiveData;Landroidx/compose/runtime/Composer;II)V", "analyzeData", "r", "(ILcom/oplus/aiunit/vision/fa0;Landroidx/compose/runtime/Composer;I)V", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/fa0;Landroidx/compose/runtime/Composer;I)V", "", "mostLike", "C", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "x", "v", "(Landroidx/compose/runtime/Composer;I)V", "text", "t", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "z", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "D", "B", "(ILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "Landroidx/compose/ui/graphics/Brush;", "brush", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/runtime/Composer;I)V", "sunshine_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStatDataAnalyze.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatDataAnalyze.kt\ncom/heytap/health/sunshine/ui/compose/StatDataAnalyzeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,379:1\n154#2:380\n154#2:416\n154#2:417\n154#2:418\n154#2:499\n154#2:620\n154#2:656\n154#2:702\n164#2:708\n154#2:709\n154#2:723\n154#2:724\n154#2:725\n154#2:726\n74#3,6:381\n80#3:415\n84#3:423\n74#3,6:459\n80#3:493\n84#3:498\n74#3,6:500\n80#3:534\n84#3:539\n74#3,6:580\n80#3:614\n84#3:619\n74#3,6:621\n80#3:655\n84#3:661\n74#3,6:667\n80#3:701\n84#3:707\n78#4,11:387\n91#4:422\n78#4,11:430\n78#4,11:465\n91#4:497\n78#4,11:506\n91#4:538\n91#4:543\n78#4,11:551\n78#4,11:586\n91#4:618\n78#4,11:627\n91#4:660\n91#4:665\n78#4,11:673\n91#4:706\n456#5,8:398\n464#5,3:412\n467#5,3:419\n456#5,8:441\n464#5,3:455\n456#5,8:476\n464#5,3:490\n467#5,3:494\n456#5,8:517\n464#5,3:531\n467#5,3:535\n467#5,3:540\n456#5,8:562\n464#5,3:576\n456#5,8:597\n464#5,3:611\n467#5,3:615\n456#5,8:638\n464#5,3:652\n467#5,3:657\n467#5,3:662\n456#5,8:684\n464#5,3:698\n467#5,3:703\n3737#6,6:406\n3737#6,6:449\n3737#6,6:484\n3737#6,6:525\n3737#6,6:570\n3737#6,6:605\n3737#6,6:646\n3737#6,6:692\n87#7,6:424\n93#7:458\n97#7:544\n87#7,6:545\n93#7:579\n97#7:666\n1099#8:710\n928#8,6:711\n928#8,6:717\n*S KotlinDebug\n*F\n+ 1 StatDataAnalyze.kt\ncom/heytap/health/sunshine/ui/compose/StatDataAnalyzeKt\n*L\n69#1:380\n73#1:416\n76#1:417\n79#1:418\n115#1:499\n201#1:620\n209#1:656\n261#1:702\n271#1:708\n272#1:709\n292#1:723\n294#1:724\n302#1:725\n304#1:726\n67#1:381,6\n67#1:415\n67#1:423\n92#1:459,6\n92#1:493\n92#1:498\n112#1:500,6\n112#1:534\n112#1:539\n188#1:580,6\n188#1:614\n188#1:619\n198#1:621,6\n198#1:655\n198#1:661\n230#1:667,6\n230#1:701\n230#1:707\n67#1:387,11\n67#1:422\n87#1:430,11\n92#1:465,11\n92#1:497\n112#1:506,11\n112#1:538\n87#1:543\n183#1:551,11\n188#1:586,11\n188#1:618\n198#1:627,11\n198#1:660\n183#1:665\n230#1:673,11\n230#1:706\n67#1:398,8\n67#1:412,3\n67#1:419,3\n87#1:441,8\n87#1:455,3\n92#1:476,8\n92#1:490,3\n92#1:494,3\n112#1:517,8\n112#1:531,3\n112#1:535,3\n87#1:540,3\n183#1:562,8\n183#1:576,3\n188#1:597,8\n188#1:611,3\n188#1:615,3\n198#1:638,8\n198#1:652,3\n198#1:657,3\n183#1:662,3\n230#1:684,8\n230#1:698,3\n230#1:703,3\n67#1:406,6\n87#1:449,6\n92#1:484,6\n112#1:525,6\n183#1:570,6\n188#1:605,6\n198#1:646,6\n230#1:692,6\n87#1:424,6\n87#1:458\n87#1:544\n183#1:545,6\n183#1:579\n183#1:666\n340#1:710\n341#1:711,6\n352#1:717,6\n*E\n"})
/* loaded from: classes11.dex */
public final class k5l {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VitaminLevel.values().length];
            try {
                iArr[VitaminLevel.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VitaminLevel.MIDDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VitaminLevel.ENOUGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Composable
    public static final Modifier A(Modifier composed, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceGroup(1210711018);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1210711018, i, -1, "com.heytap.health.sunshine.ui.compose.cardModifier.<anonymous> (StatDataAnalyze.kt:287)");
        }
        Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(composed, 0.0f, 1, null), ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composer, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12))), Dp.m4370constructorimpl(16));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierM554padding3ABfNKs;
    }

    @Composable
    public static final String B(int i, Composer composer, int i2) {
        String strStringResource;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1628289935, i2, -1, "com.heytap.health.sunshine.ui.compose.getSunshineTypeText (StatDataAnalyze.kt:307)");
        }
        if (i == 1) {
            composer.startReplaceGroup(1418535145);
            strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_type_dawn, composer, 0);
            composer.endReplaceGroup();
        } else if (i == 2) {
            composer.startReplaceGroup(1418537452);
            strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_type_morning, composer, 0);
            composer.endReplaceGroup();
        } else if (i == 3) {
            composer.startReplaceGroup(1418539854);
            strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_type_afternoon, composer, 0);
            composer.endReplaceGroup();
        } else if (i != 4) {
            composer.startReplaceGroup(1025215885);
            composer.endReplaceGroup();
            strStringResource = "--";
        } else {
            composer.startReplaceGroup(1418542316);
            strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_type_evening, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return strStringResource;
    }

    @Composable
    public static final String C(String str, Composer composer, int i) {
        Integer intOrNull;
        Integer intOrNull2;
        composer.startReplaceGroup(-1691600796);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1691600796, i, -1, "com.heytap.health.sunshine.ui.compose.mostLikeHourText (StatDataAnalyze.kt:215)");
        }
        if (Intrinsics.areEqual(str, "--")) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return "--";
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"-"}, false, 0, 6, (Object) null);
        String str2 = (String) CollectionsKt.getOrNull(listSplit$default, 0);
        if (str2 == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return str;
        }
        int iIntValue = intOrNull.intValue();
        String str3 = (String) CollectionsKt.getOrNull(listSplit$default, 1);
        if (str3 == null || (intOrNull2 = StringsKt.toIntOrNull(str3)) == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return str;
        }
        int iIntValue2 = intOrNull2.intValue();
        String str4 = "\u202a" + StringsKt.replace$default(StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_value_hour, new Object[]{c3d.h(iIntValue) + "-" + c3d.h(iIntValue2)}, composer, 0), ":00", ":" + d3d.h(0, 2), false, 4, (Object) null) + "\u202c";
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str4;
    }

    public static final Modifier D(Modifier modifier) {
        return ComposedModifierKt.composed$default(modifier, null, new Function3() { // from class: com.oplus.aiunit.vision.j5l
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return k5l.E((Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    @Composable
    public static final Modifier E(Modifier composed, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceGroup(1782939891);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1782939891, i, -1, "com.heytap.health.sunshine.ui.compose.shadowCard.<anonymous> (StatDataAnalyze.kt:297)");
        }
        Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(composed, 0.0f, 1, null), ColorResources_androidKt.colorResource(com.heytap.health.sunshine.R$color.health_sunshine_card_background, composer, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(14))), Dp.m4370constructorimpl(12));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierM554padding3ABfNKs;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void k(@Nullable Modifier modifier, final int i, @Nullable LiveData<AnalyzeData> liveData, @Nullable Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        LiveData<AnalyzeData> mutableLiveData;
        Modifier modifier3;
        final Modifier modifier4;
        Composer composerStartRestartGroup = composer.startRestartGroup(1360233507);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            if ((i3 & 4) == 0) {
                mutableLiveData = liveData;
                int i6 = composerStartRestartGroup.changedInstance(mutableLiveData) ? 256 : 128;
                i4 |= i6;
            } else {
                mutableLiveData = liveData;
            }
            i4 |= i6;
        } else {
            mutableLiveData = liveData;
        }
        if ((i4 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier4 = modifier2;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                modifier3 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    mutableLiveData = new MutableLiveData(new AnalyzeData(0, null, 0, null, 0, null, 0, 127, null));
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                }
                modifier3 = modifier2;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1360233507, i4, -1, "com.heytap.health.sunshine.ui.compose.DataAnalyze (StatDataAnalyze.kt:62)");
            }
            AnalyzeData analyzeData = (AnalyzeData) LiveDataAdapterKt.observeAsState(mutableLiveData, composerStartRestartGroup, (i4 >> 6) & 14).getValue();
            if (analyzeData == null) {
                composerStartRestartGroup.startReplaceGroup(-299767811);
            } else {
                composerStartRestartGroup.startReplaceGroup(-299767810);
                float f = 20;
                float f2 = 16;
                Modifier modifierZ = z(PaddingKt.m557paddingqDBjuR0(modifier3, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f)));
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierZ);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                t(StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_data_detail_title, composerStartRestartGroup, 0), composerStartRestartGroup, 0);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(10)), composerStartRestartGroup, 6);
                r(i, analyzeData, composerStartRestartGroup, (i4 >> 3) & 14);
                if (i != 7) {
                    composerStartRestartGroup.startReplaceGroup(239659117);
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(8)), composerStartRestartGroup, 6);
                    p(analyzeData, composerStartRestartGroup, 0);
                } else {
                    composerStartRestartGroup.startReplaceGroup(236515686);
                }
                composerStartRestartGroup.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(8)), composerStartRestartGroup, 6);
                x(analyzeData, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        }
        final LiveData<AnalyzeData> liveData2 = mutableLiveData;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.a5l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k5l.l(modifier4, i, liveData2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit l(Modifier modifier, int i, LiveData liveData, int i2, int i3, Composer composer, int i4) {
        k(modifier, i, liveData, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void m(final String str, final Brush brush, Composer composer, final int i) {
        int i2;
        String strSubstring;
        String strSubstring2;
        final Brush brush2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2072787021);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(brush) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            brush2 = brush;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2072787021, i2, -1, "com.heytap.health.sunshine.ui.compose.GradientValueWithUnit (StatDataAnalyze.kt:322)");
            }
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) "--", false, 2, (Object) null)) {
                composerStartRestartGroup.startReplaceGroup(1653483672);
                TextKt.m1514Text4IGK_g("--", (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getW700(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199686, 0, 131026);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.h5l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return k5l.n(str, brush, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(1641912085);
            composerStartRestartGroup.endReplaceGroup();
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, ' ', 0, false, 6, (Object) null);
            if (iIndexOf$default >= 0) {
                strSubstring = str.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = str;
            }
            if (iIndexOf$default >= 0) {
                strSubstring2 = str.substring(iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            } else {
                strSubstring2 = "";
            }
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_55alpha, composerStartRestartGroup, 0);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            String str2 = strSubstring;
            String str3 = strSubstring2;
            brush2 = brush;
            int iPushStyle = builder.pushStyle(new SpanStyle(brush2, 0.0f, TextUnitKt.getSp(24), FontWeight.INSTANCE.getW700(), null, null, null, null, 0L, BaselineShift.m4146boximpl(BaselineShift.m4147constructorimpl(-0.1f)), null, null, 0L, null, null, null, null, 130546, null));
            try {
                builder.append(str2);
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                if (str3.length() > 0) {
                    iPushStyle = builder.pushStyle(new SpanStyle(jColorResource, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                    try {
                        builder.append(str3);
                    } finally {
                    }
                }
                TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composerStartRestartGroup, 0, 0, 262142);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } finally {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.i5l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k5l.o(str, brush2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit n(String str, Brush brush, int i, Composer composer, int i2) {
        m(str, brush, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit o(String str, Brush brush, int i, Composer composer, int i2) {
        m(str, brush, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void p(final AnalyzeData analyzeData, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-595694003);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(analyzeData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-595694003, i2, -1, "com.heytap.health.sunshine.ui.compose.MostLikeTimeAndType (StatDataAnalyze.kt:181)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierD = D(IntrinsicKt.height(companion, IntrinsicSize.Max));
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierD);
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
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            t(StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_most_like_time, composerStartRestartGroup, 0), composerStartRestartGroup, 0);
            m(C(analyzeData.getMostLike(), composerStartRestartGroup, 0), Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294945830L)), Color.m2049boximpl(ColorKt.Color(4294954022L))}), 0.0f, 0.0f, 0, 14, (Object) null), composerStartRestartGroup, 48);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            v(composerStartRestartGroup, 0);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), Dp.m4370constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            t(StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_type, composerStartRestartGroup, 0), composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(B(analyzeData.getType(), composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getW600(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199728, 0, 131024);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.e5l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k5l.q(analyzeData, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q(AnalyzeData analyzeData, int i, Composer composer, int i2) {
        p(analyzeData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void r(final int i, final AnalyzeData analyzeData, Composer composer, final int i2) {
        int i3;
        String strStringResource;
        Brush brushM2008horizontalGradient8A3gB4$default;
        String strPluralStringResource;
        Composer composerStartRestartGroup = composer.startRestartGroup(863149888);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(analyzeData) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(863149888, i3, -1, "com.heytap.health.sunshine.ui.compose.ReachGoalAndCompare (StatDataAnalyze.kt:85)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierD = D(IntrinsicKt.height(companion, IntrinsicSize.Max));
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierD);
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
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            t(StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_reach_goal_count, composerStartRestartGroup, 0), composerStartRestartGroup, 0);
            Integer intOrNull = StringsKt.toIntOrNull(analyzeData.getReachGoalCount());
            int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
            String strH = "--";
            String strPluralStringResource2 = StringResources_androidKt.pluralStringResource(com.heytap.health.sunshine.R$plurals.health_sunshine_value_day, iIntValue, new Object[]{Intrinsics.areEqual(analyzeData.getReachGoalCount(), "--") ? "--" : c3d.h(iIntValue)}, composerStartRestartGroup, 0);
            Brush.Companion companion4 = Brush.INSTANCE;
            m(strPluralStringResource2, Brush.Companion.m2008horizontalGradient8A3gB4$default(companion4, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4286438656L)), Color.m2049boximpl(ColorKt.Color(4279687754L))}), 0.0f, 0.0f, 0, 14, (Object) null), composerStartRestartGroup, 48);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            v(composerStartRestartGroup, 0);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), Dp.m4370constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            if (i == 5) {
                composerStartRestartGroup.startReplaceGroup(1852974982);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_compare_to_last_week, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (i != 6) {
                composerStartRestartGroup.startReplaceGroup(1853256400);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_best_month, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1853122821);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_compare_to_last_month, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            t(strStringResource, composerStartRestartGroup, 0);
            if (i == 7) {
                composerStartRestartGroup.startReplaceGroup(1853461031);
                composerStartRestartGroup.endReplaceGroup();
                brushM2008horizontalGradient8A3gB4$default = Brush.Companion.m2008horizontalGradient8A3gB4$default(companion4, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294945830L)), Color.m2049boximpl(ColorKt.Color(4294954022L))}), 0.0f, 0.0f, 0, 14, (Object) null);
            } else {
                composerStartRestartGroup.startReplaceGroup(1853625393);
                if (analyzeData.getCompareWithLast() == Integer.MIN_VALUE) {
                    composerStartRestartGroup.startReplaceGroup(1853679085);
                    int i4 = com.heytap.health.ui.R$color.lib_ui_black;
                    brushM2008horizontalGradient8A3gB4$default = Brush.Companion.m2008horizontalGradient8A3gB4$default(companion4, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0)), Color.m2049boximpl(ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0))}), 0.0f, 0.0f, 0, 14, (Object) null);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (analyzeData.getCompareWithLast() >= 0) {
                    composerStartRestartGroup.startReplaceGroup(1854040855);
                    composerStartRestartGroup.endReplaceGroup();
                    brushM2008horizontalGradient8A3gB4$default = Brush.Companion.m2008horizontalGradient8A3gB4$default(companion4, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4286438656L)), Color.m2049boximpl(ColorKt.Color(4279687754L))}), 0.0f, 0.0f, 0, 14, (Object) null);
                } else {
                    composerStartRestartGroup.startReplaceGroup(1854201559);
                    composerStartRestartGroup.endReplaceGroup();
                    brushM2008horizontalGradient8A3gB4$default = Brush.Companion.m2008horizontalGradient8A3gB4$default(companion4, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294925690L)), Color.m2049boximpl(ColorKt.Color(4294936429L))}), 0.0f, 0.0f, 0, 14, (Object) null);
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            if (i == 7) {
                if (analyzeData.getBestMonth() != Integer.MIN_VALUE) {
                    strH = c3d.h(analyzeData.getBestMonth());
                }
            } else if (analyzeData.getCompareWithLast() != Integer.MIN_VALUE) {
                String str = analyzeData.getCompareWithLast() > 0 ? "+" : "";
                strH = str + c3d.h(analyzeData.getCompareWithLast());
            }
            if (i == 7) {
                composerStartRestartGroup.startReplaceGroup(1855029321);
                strPluralStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_value_month, new Object[]{strH}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1855144641);
                strPluralStringResource = StringResources_androidKt.pluralStringResource(com.heytap.health.sunshine.R$plurals.health_sunshine_value_minute, Math.abs(analyzeData.getCompareWithLast()), new Object[]{strH}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            m(strPluralStringResource, brushM2008horizontalGradient8A3gB4$default, composerStartRestartGroup, 0);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.b5l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k5l.s(i, analyzeData, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit s(int i, AnalyzeData analyzeData, int i2, Composer composer, int i3) {
        r(i, analyzeData, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void t(@NotNull final String text, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1780712028);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(text) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1780712028, i2, -1, "com.heytap.health.sunshine.ui.compose.SubTitle (StatDataAnalyze.kt:277)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(text, (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (14 & i2) | 199680, 0, 131026);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.c5l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k5l.u(text, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit u(String str, int i, Composer composer, int i2) {
        t(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void v(@Nullable Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(2005610532);
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2005610532, i, -1, "com.heytap.health.sunshine.ui.compose.VerticalDivider (StatDataAnalyze.kt:266)");
            }
            float f = 6;
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(PaddingKt.m558paddingqDBjuR0$default(SizeKt.m608width3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl((float) 0.33d)), 0.0f, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 5, null), ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_20alpha, composerStartRestartGroup, 0), null, 2, null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.g5l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k5l.w(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit w(int i, Composer composer, int i2) {
        v(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void x(final AnalyzeData analyzeData, Composer composer, final int i) {
        int i2;
        List listListOf;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-41515904);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(analyzeData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-41515904, i2, -1, "com.heytap.health.sunshine.ui.compose.VitaminDAndStatus (StatDataAnalyze.kt:228)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierD = D(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierD);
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
            t(StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_avg_vitamin_d, composerStartRestartGroup, 0), composerStartRestartGroup, 0);
            int i3 = a.$EnumSwitchMapping$0[analyzeData.getAvgVitaminD().ordinal()];
            if (i3 == 1) {
                composerStartRestartGroup.startReplaceGroup(1233008300);
                composerStartRestartGroup.endReplaceGroup();
                listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294925690L)), Color.m2049boximpl(ColorKt.Color(4294936429L))});
            } else if (i3 == 2) {
                composerStartRestartGroup.startReplaceGroup(1233119404);
                composerStartRestartGroup.endReplaceGroup();
                listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4281516260L)), Color.m2049boximpl(ColorKt.Color(4284259839L))});
            } else if (i3 != 3) {
                composerStartRestartGroup.startReplaceGroup(1233331258);
                int i4 = com.heytap.health.ui.R$color.lib_ui_black;
                listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0)), Color.m2049boximpl(ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0))});
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1233230508);
                composerStartRestartGroup.endReplaceGroup();
                listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4286438656L)), Color.m2049boximpl(ColorKt.Color(4279687754L))});
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(VitaminLevel.INSTANCE.a(analyzeData.getAvgVitaminD()), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, listListOf, 0.0f, 0.0f, 0, 14, (Object) null), 0.0f, TextUnitKt.getSp(20), FontWeight.INSTANCE.getW700(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33554418, (DefaultConstructorMarker) null), composer2, 48, 0, 65532);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.d5l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k5l.y(analyzeData, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit y(AnalyzeData analyzeData, int i, Composer composer, int i2) {
        x(analyzeData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final Modifier z(@NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new Function3() { // from class: com.oplus.aiunit.vision.f5l
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return k5l.A((Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }
}
