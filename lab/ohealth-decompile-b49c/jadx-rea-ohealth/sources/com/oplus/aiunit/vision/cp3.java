package com.oplus.aiunit.vision;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStressDetailDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressDetailDescriptionActivity.kt\ncom/heytap/health/hrv/ui/detail/ComposableSingletons$StressDetailDescriptionActivityKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,122:1\n154#2:123\n154#2:124\n154#2:125\n*S KotlinDebug\n*F\n+ 1 StressDetailDescriptionActivity.kt\ncom/heytap/health/hrv/ui/detail/ComposableSingletons$StressDetailDescriptionActivityKt\n*L\n77#1:123\n115#1:124\n118#1:125\n*E\n"})
/* loaded from: classes10.dex */
public final class cp3 {

    @NotNull
    public static final cp3 a = new cp3();

    @NotNull
    public static Function2<Composer, Integer, Unit> b = ComposableLambdaKt.composableLambdaInstance(-49139913, false, new Function2() { // from class: com.oplus.aiunit.vision.ap3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return cp3.e((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    public static Function3<LazyItemScope, Composer, Integer, Unit> c = ComposableLambdaKt.composableLambdaInstance(-602147225, false, new Function3() { // from class: com.oplus.aiunit.vision.bp3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return cp3.f((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit e(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-49139913, i, -1, "com.heytap.health.hrv.ui.detail.ComposableSingletons$StressDetailDescriptionActivityKt.lambda$-49139913.<anonymous> (StressDetailDescriptionActivity.kt:52)");
            }
            jll.c(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit f(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-602147225, i, -1, "com.heytap.health.hrv.ui.detail.ComposableSingletons$StressDetailDescriptionActivityKt.lambda$-602147225.<anonymous> (StressDetailDescriptionActivity.kt:75)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 8;
            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.hrv.R$drawable.health_hrv_stress_description_icon, composer, 0), "", PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 5, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 432, 120);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_what_is_stress_description_v2, composer, 0);
            ho5.n(com.heytap.health.hrv.R$string.health_hrv_description_what_is_hrv, composer, 0);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_description_hrv_des, composer, 0);
            int i2 = com.heytap.health.hrv.R$string.health_hrv_description_hrv_what_example;
            ho5.f(i2, composer, 0);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_description_hrv_what_example_des, composer, 0);
            ho5.n(com.heytap.health.hrv.R$string.health_hrv_description_hrv_combina_heart_rate, composer, 0);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_description_hrv_combina_heart_rate_des, composer, 0);
            ho5.n(com.heytap.health.hrv.R$string.health_hrv_description_hrv_sport, composer, 0);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_description_hrv_sport_des, composer, 0);
            ho5.n(com.heytap.health.hrv.R$string.health_hrv_description_hrv_happy_with_low, composer, 0);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_description_hrv_happy_with_low_des1, composer, 0);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_description_hrv_happy_with_low_des2, composer, 0);
            ho5.f(i2, composer, 0);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_description_hrv_happy_example_des, composer, 0);
            ho5.n(com.heytap.health.hrv.R$string.health_hrv_four_level_description, composer, 0);
            ho5.j(com.heytap.health.hrv.R$string.health_hrv_level_excellent_description_v1, com.heytap.health.hrv.R$color.health_hrv_stress_excellent, composer, 0);
            ho5.j(com.heytap.health.hrv.R$string.health_hrv_level_good_description_v1, com.heytap.health.hrv.R$color.health_hrv_stress_good, composer, 0);
            ho5.j(com.heytap.health.hrv.R$string.health_hrv_level_normal_description_v1, com.heytap.health.hrv.R$color.health_hrv_stress_normal, composer, 0);
            ho5.j(com.heytap.health.hrv.R$string.health_hrv_level_over_description_v1, com.heytap.health.hrv.R$color.health_hrv_stress_over, composer, 0);
            ho5.n(com.heytap.health.hrv.R$string.health_hrv_special_explanation, composer, 0);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_special_explanation_description1, composer, 0);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_special_explanation_description2, composer, 0);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_special_explanation_description3, composer, 0);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_special_explanation_description4, composer, 0);
            float f2 = 16;
            SpacerKt.Spacer(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), composer, 6);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_bottom_description, composer, 0);
            SpacerKt.Spacer(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), composer, 6);
            ho5.f(com.heytap.health.hrv.R$string.health_hrv_support_device_v2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<Composer, Integer, Unit> c() {
        return b;
    }

    @NotNull
    public final Function3<LazyItemScope, Composer, Integer, Unit> d() {
        return c;
    }
}
