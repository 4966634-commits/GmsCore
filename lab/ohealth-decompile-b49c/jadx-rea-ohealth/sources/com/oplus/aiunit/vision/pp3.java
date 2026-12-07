package com.oplus.aiunit.vision;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class pp3 {

    @NotNull
    public static final pp3 a = new pp3();

    @NotNull
    public static Function2<Composer, Integer, Unit> b = ComposableLambdaKt.composableLambdaInstance(-1374611468, false, new Function2() { // from class: com.oplus.aiunit.vision.np3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return pp3.f((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    public static Function3<LazyItemScope, Composer, Integer, Unit> c = ComposableLambdaKt.composableLambdaInstance(722789163, false, new Function3() { // from class: com.oplus.aiunit.vision.op3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return pp3.e((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit e(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(722789163, i, -1, "com.heytap.health.sunshine.ui.detail.ComposableSingletons$VitaminDescriptionActivityKt.lambda$722789163.<anonymous> (VitaminDescriptionActivity.kt:62)");
            }
            pno.e(com.heytap.health.sunshine.R$string.health_sunshine_vitamin_d_intro, 0, composer, 0, 2);
            pno.j(com.heytap.health.sunshine.R$string.health_sunshine_vitamin_d_role_title, composer, 0);
            pno.e(com.heytap.health.sunshine.R$string.health_sunshine_vitamin_d_calcium_desc, 4, composer, 48, 0);
            pno.e(com.heytap.health.sunshine.R$string.health_sunshine_vitamin_d_immune_desc, 4, composer, 48, 0);
            pno.e(com.heytap.health.sunshine.R$string.health_sunshine_vitamin_d_mood_desc, 4, composer, 48, 0);
            pno.j(com.heytap.health.sunshine.R$string.health_sunshine_vitamin_d_supplement_title, composer, 0);
            pno.e(com.heytap.health.sunshine.R$string.health_sunshine_vitamin_d_sun_desc, 4, composer, 48, 0);
            pno.e(com.heytap.health.sunshine.R$string.health_sunshine_vitamin_d_food_desc, 4, composer, 48, 0);
            pno.e(com.heytap.health.sunshine.R$string.health_sunshine_vitamin_d_pill_desc, 4, composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit f(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1374611468, i, -1, "com.heytap.health.sunshine.ui.detail.ComposableSingletons$VitaminDescriptionActivityKt.lambda$-1374611468.<anonymous> (VitaminDescriptionActivity.kt:39)");
            }
            pno.g(composer, 0);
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
