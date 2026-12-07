package com.oplus.aiunit.vision;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import com.oplus.aiunit.core.ConfigPackage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordHeaderCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordHeaderCompose.kt\ncom/heytap/sports/record/details/cards/widget/ComposableSingletons$SportRecordHeaderComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,1449:1\n154#2:1450\n154#2:1451\n154#2:1458\n1225#3,6:1452\n74#4,6:1459\n80#4:1493\n84#4:1511\n78#5,11:1465\n91#5:1510\n456#6,8:1476\n464#6,3:1490\n467#6,3:1507\n3737#7,6:1484\n1099#8:1494\n928#8,6:1495\n928#8,6:1501\n*S KotlinDebug\n*F\n+ 1 SportRecordHeaderCompose.kt\ncom/heytap/sports/record/details/cards/widget/ComposableSingletons$SportRecordHeaderComposeKt\n*L\n357#1:1450\n358#1:1451\n612#1:1458\n363#1:1452,6\n612#1:1459,6\n612#1:1493\n612#1:1511\n612#1:1465,11\n612#1:1510\n612#1:1476,8\n612#1:1490,3\n612#1:1507,3\n612#1:1484,6\n614#1:1494\n615#1:1495,6\n621#1:1501,6\n*E\n"})
/* loaded from: classes7.dex */
public final class ro3 {

    @NotNull
    public static final ro3 a = new ro3();

    @NotNull
    public static Function4<Integer, Function0<Unit>, Composer, Integer, Unit> b = ComposableLambdaKt.composableLambdaInstance(-519065149, false, new Function4() { // from class: com.oplus.aiunit.vision.po3
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return ro3.e(((Integer) obj).intValue(), (Function0) obj2, (Composer) obj3, ((Integer) obj4).intValue());
        }
    });

    @NotNull
    public static Function6<String, String, String, Integer, Composer, Integer, Unit> c = ComposableLambdaKt.composableLambdaInstance(-1694624016, false, new Function6() { // from class: com.oplus.aiunit.vision.qo3
        @Override // kotlin.jvm.functions.Function6
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            return ro3.d((String) obj, (String) obj2, (String) obj3, ((Integer) obj4).intValue(), (Composer) obj5, ((Integer) obj6).intValue());
        }
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit d(String v, String unit, String label, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(label, "label");
        if ((i2 & 6) == 0) {
            i3 = (composer.changed(v) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composer.changed(unit) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composer.changed(label) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composer.changed(i) ? 2048 : 1024;
        }
        int i4 = i3;
        if ((i4 & 9363) == 9362 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1694624016, i4, -1, "com.heytap.sports.record.details.cards.widget.ComposableSingletons$SportRecordHeaderComposeKt.lambda$-1694624016.<anonymous> (SportRecordHeaderCompose.kt:611)");
            }
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(i), 0.0f, 0.0f, 0.0f, 14, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            int iPushStyle = builder.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(24), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.a(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65501, (DefaultConstructorMarker) null));
            try {
                builder.append(v);
                Unit unit2 = Unit.INSTANCE;
                builder.pop(iPushStyle);
                iPushStyle = builder.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.c(0, 1, null), (String) null, 0L, BaselineShift.m4146boximpl(BaselineShift.m4147constructorimpl(0.1f)), (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65245, (DefaultConstructorMarker) null));
                try {
                    builder.append(unit);
                    builder.pop(iPushStyle);
                    TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), null, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_90alpha, composer, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 0, 0, 262138);
                    TextKt.m1514Text4IGK_g(label, (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_color_black, composer, 0), 0.72f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ((i4 >> 6) & 14) | ConfigPackage.FRAME_SIZE_4, 0, 130994);
                    composer.endReplaceableGroup();
                    composer.endNode();
                    composer.endReplaceableGroup();
                    composer.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } finally {
                }
            } finally {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit e(int i, Function0 function0, Composer composer, int i2) {
        int i3;
        Modifier modifierM234clickableO2vRcR0$default;
        if ((i2 & 6) == 0) {
            i3 = (composer.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composer.changedInstance(function0) ? 32 : 16;
        }
        if ((i3 & 147) == 146 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-519065149, i3, -1, "com.heytap.sports.record.details.cards.widget.ComposableSingletons$SportRecordHeaderComposeKt.lambda$-519065149.<anonymous> (SportRecordHeaderCompose.kt:352)");
            }
            Painter painterPainterResource = PainterResources_androidKt.painterResource(i, composer, i3 & 14);
            composer.startReplaceGroup(-605393495);
            Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(36));
            if (function0 == null) {
                composer.startReplaceGroup(-640760802);
                composer.endReplaceGroup();
                modifierM234clickableO2vRcR0$default = null;
            } else {
                composer.startReplaceGroup(-640760801);
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composer.updateRememberedValue(objRememberedValue);
                }
                modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierM603size3ABfNKs, (MutableInteractionSource) objRememberedValue, null, false, null, null, function0, 28, null);
                composer.endReplaceGroup();
            }
            Modifier modifier = modifierM234clickableO2vRcR0$default == null ? modifierM603size3ABfNKs : modifierM234clickableO2vRcR0$default;
            composer.endReplaceGroup();
            ImageKt.Image(painterPainterResource, (String) null, modifier, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 48, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function6<String, String, String, Integer, Composer, Integer, Unit> c() {
        return c;
    }
}
