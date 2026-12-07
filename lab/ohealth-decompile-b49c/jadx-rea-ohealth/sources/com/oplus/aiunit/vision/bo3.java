package com.oplus.aiunit.vision;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.unit.Dp;
import com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuicklyCheckupTargetCardComposeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckCardList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckCardList.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetail/ComposableSingletons$QuicklyCheckCardListKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,168:1\n154#2:169\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckCardList.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetail/ComposableSingletons$QuicklyCheckCardListKt\n*L\n73#1:169\n*E\n"})
/* loaded from: classes8.dex */
public final class bo3 {

    @NotNull
    public static final bo3 a = new bo3();

    @NotNull
    public static Function2<Composer, Integer, Unit> b = ComposableLambdaKt.composableLambdaInstance(2028301432, false, new Function2() { // from class: com.oplus.aiunit.vision.yn3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return bo3.i((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    public static Function2<Composer, Integer, Unit> c = ComposableLambdaKt.composableLambdaInstance(1913173537, false, new Function2() { // from class: com.oplus.aiunit.vision.zn3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return bo3.h((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    public static Function2<Composer, Integer, Unit> d = ComposableLambdaKt.composableLambdaInstance(1228943232, false, new Function2() { // from class: com.oplus.aiunit.vision.ao3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return bo3.g((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit g(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1228943232, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.ComposableSingletons$QuicklyCheckCardListKt.lambda$1228943232.<anonymous> (QuicklyCheckCardList.kt:137)");
            }
            QuicklyCheckupTargetCardComposeKt.A(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit h(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1913173537, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.ComposableSingletons$QuicklyCheckCardListKt.lambda$1913173537.<anonymous> (QuicklyCheckCardList.kt:72)");
            }
            yff.b(com.heytap.health.cardiovascular.R$string.health_cardiovascular_records_label_target, Dp.m4370constructorimpl(12), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit i(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2028301432, i, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.ComposableSingletons$QuicklyCheckCardListKt.lambda$2028301432.<anonymous> (QuicklyCheckCardList.kt:38)");
            }
            yff.b(com.heytap.health.cardiovascular.R$string.health_cardiovascular_records_label_risk, 0.0f, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<Composer, Integer, Unit> d() {
        return d;
    }

    @NotNull
    public final Function2<Composer, Integer, Unit> e() {
        return c;
    }

    @NotNull
    public final Function2<Composer, Integer, Unit> f() {
        return b;
    }
}
