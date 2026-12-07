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
public final class fp3 {

    @NotNull
    public static final fp3 a = new fp3();

    @NotNull
    public static Function2<Composer, Integer, Unit> b = ComposableLambdaKt.composableLambdaInstance(-761980863, false, new Function2() { // from class: com.oplus.aiunit.vision.dp3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return fp3.f((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    public static Function3<LazyItemScope, Composer, Integer, Unit> c = ComposableLambdaKt.composableLambdaInstance(854494878, false, new Function3() { // from class: com.oplus.aiunit.vision.ep3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return fp3.e((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
                ComposerKt.traceEventStart(854494878, i, -1, "com.heytap.health.sunshine.ui.detail.ComposableSingletons$SunshineDescriptionActivityKt.lambda$854494878.<anonymous> (SunshineDescriptionActivity.kt:50)");
            }
            pul.e(com.heytap.health.sunshine.R$string.health_sunshine_description_intro, 0, composer, 48, 0);
            pul.j(com.heytap.health.sunshine.R$string.health_sunshine_description_benefit_title, composer, 0);
            pul.e(com.heytap.health.sunshine.R$string.health_sunshine_description_benefit_content, 8, composer, 48, 0);
            pul.j(com.heytap.health.sunshine.R$string.health_sunshine_description_duration_title, composer, 0);
            pul.e(com.heytap.health.sunshine.R$string.health_sunshine_description_duration_content, 8, composer, 48, 0);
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
                ComposerKt.traceEventStart(-761980863, i, -1, "com.heytap.health.sunshine.ui.detail.ComposableSingletons$SunshineDescriptionActivityKt.lambda$-761980863.<anonymous> (SunshineDescriptionActivity.kt:30)");
            }
            pul.g(composer, 0);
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
