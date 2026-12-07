package com.oplus.aiunit.vision;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.ContentScale;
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
import androidx.media3.common.C;
import com.oplus.aiunit.core.ConfigPackage;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLactateThresholdsCards.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LactateThresholdsCards.kt\ncom/heytap/sports/record/details/cards/ComposableSingletons$LactateThresholdsCardsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,364:1\n154#2:365\n154#2:366\n154#2:367\n154#2:368\n154#2:369\n164#2:370\n154#2:371\n154#2:372\n154#2:373\n154#2:374\n154#2:375\n154#2:376\n154#2:377\n154#2:378\n*S KotlinDebug\n*F\n+ 1 LactateThresholdsCards.kt\ncom/heytap/sports/record/details/cards/ComposableSingletons$LactateThresholdsCardsKt\n*L\n281#1:365\n293#1:366\n264#1:367\n265#1:368\n269#1:369\n271#1:370\n297#1:371\n298#1:372\n308#1:373\n309#1:374\n313#1:375\n314#1:376\n315#1:377\n316#1:378\n*E\n"})
/* loaded from: classes7.dex */
public final class tn3 {

    @NotNull
    public static final tn3 a = new tn3();

    @NotNull
    public static Function4<Integer, Dp, Composer, Integer, Unit> b = ComposableLambdaKt.composableLambdaInstance(-2143777633, false, new Function4() { // from class: com.oplus.aiunit.vision.qn3
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return tn3.g(((Integer) obj).intValue(), (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
        }
    });

    @NotNull
    public static Function4<Integer, Dp, Composer, Integer, Unit> c = ComposableLambdaKt.composableLambdaInstance(1903342622, false, new Function4() { // from class: com.oplus.aiunit.vision.rn3
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return tn3.e(((Integer) obj).intValue(), (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
        }
    });

    @NotNull
    public static Function3<ColumnScope, Composer, Integer, Unit> d = ComposableLambdaKt.composableLambdaInstance(218439747, false, new Function3() { // from class: com.oplus.aiunit.vision.sn3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return tn3.f((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit e(int i, Dp dp, Composer composer, int i2) {
        int i3;
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composer.changed(dp.m4384unboximpl()) ? 32 : 16;
        }
        if ((i3 & 147) == 146 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1903342622, i3, -1, "com.heytap.sports.record.details.cards.ComposableSingletons$LactateThresholdsCardsKt.lambda$1903342622.<anonymous> (LactateThresholdsCards.kt:285)");
            }
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composer, i3 & 14), PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m4370constructorimpl(16), 0.0f, 2, null), 0.0f, dp.m4384unboximpl(), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_instruction_content, composer, 0), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getW400(), wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 0, 130960);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0179  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit f(ColumnScope LayoutCardRoot, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(218439747, i, -1, "com.heytap.sports.record.details.cards.ComposableSingletons$LactateThresholdsCardsKt.lambda$218439747.<anonymous> (LactateThresholdsCards.kt:256)");
            }
            String strStringResource = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_advanced_run_lactate_instruct_page_title, composer, 0);
            FontWeight w400 = FontWeight.INSTANCE.getW400();
            long sp = TextUnitKt.getSp(14);
            FontFamily fontFamilyE = wyk.e(0, 1, null);
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_instruction_title, composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            float f2 = 12;
            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m556paddingVpY3zN4$default(PaddingKt.m556paddingVpY3zN4$default(companion, Dp.m4370constructorimpl(f), 0.0f, 2, null), 0.0f, Dp.m4370constructorimpl(f2), 1, null), jColorResource, sp, (FontStyle) null, w400, fontFamilyE, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199728, 0, 130960);
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m556paddingVpY3zN4$default(companion, Dp.m4370constructorimpl(f), 0.0f, 2, null), 0.0f, 1, null), Dp.m4370constructorimpl((float) 0.33d)), ColorKt.Color(C.BUFFER_FLAG_FIRST_SAMPLE), null, 2, null), composer, 6);
            Function4<Integer, Dp, Composer, Integer, Unit> function4 = b;
            Function4<Integer, Dp, Composer, Integer, Unit> function42 = c;
            function4.invoke(Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_run_lactate_instruct_title1), Dp.m4368boximpl(Dp.m4370constructorimpl(f2)), composer, 432);
            float f3 = 8;
            function42.invoke(Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_run_lactate_instruct_content1), Dp.m4368boximpl(Dp.m4370constructorimpl(f3)), composer, 432);
            Locale locale = eq3.d(composer, 0).getConfiguration().getLocales().get(0);
            if (locale != null) {
                String language = locale.getLanguage();
                Locale locale2 = Locale.CHINA;
                if (Intrinsics.areEqual(language, locale2.getLanguage()) && Intrinsics.areEqual(locale.getCountry(), locale2.getCountry())) {
                    composer.startReplaceGroup(665378283);
                    ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.sports.R$drawable.sports_lactate_thresholds_instruction_chart, composer, 0), (String) null, SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(companion, Dp.m4370constructorimpl(f), 0.0f, 2, null), 0.0f, Dp.m4370constructorimpl(20), 0.0f, Dp.m4370constructorimpl(f3), 5, null), 0.0f, 1, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 432, 120);
                } else {
                    composer.startReplaceGroup(652529279);
                }
                composer.endReplaceGroup();
                function4.invoke(Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_run_lactate_instruct_title2), Dp.m4368boximpl(Dp.m4370constructorimpl(f2)), composer, 432);
                function42.invoke(Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_run_lactate_instruct_content2), Dp.m4368boximpl(Dp.m4370constructorimpl(f3)), composer, 432);
                function4.invoke(Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_run_lactate_instruct_title4), Dp.m4368boximpl(Dp.m4370constructorimpl(f2)), composer, 432);
                function42.invoke(Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_run_lactate_instruct_content4), Dp.m4368boximpl(Dp.m4370constructorimpl(f3)), composer, 432);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit g(int i, Dp dp, Composer composer, int i2) {
        int i3;
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composer.changed(dp.m4384unboximpl()) ? 32 : 16;
        }
        if ((i3 & 147) == 146 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2143777633, i3, -1, "com.heytap.sports.record.details.cards.ComposableSingletons$LactateThresholdsCardsKt.lambda$-2143777633.<anonymous> (LactateThresholdsCards.kt:274)");
            }
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composer, i3 & 14), PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m4370constructorimpl(16), 0.0f, 2, null), 0.0f, dp.m4384unboximpl(), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_instruction_title, composer, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 0, 130992);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function3<ColumnScope, Composer, Integer, Unit> d() {
        return d;
    }
}
