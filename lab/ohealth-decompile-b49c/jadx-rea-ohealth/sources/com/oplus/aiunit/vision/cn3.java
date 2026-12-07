package com.oplus.aiunit.vision;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseIntensityHelpPageCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseIntensityHelpPageCompose.kt\ncom/heytap/sports/record/details/widget/ComposableSingletons$ExerciseIntensityHelpPageComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,161:1\n154#2:162\n*S KotlinDebug\n*F\n+ 1 ExerciseIntensityHelpPageCompose.kt\ncom/heytap/sports/record/details/widget/ComposableSingletons$ExerciseIntensityHelpPageComposeKt\n*L\n91#1:162\n*E\n"})
/* loaded from: classes7.dex */
public final class cn3 {

    @NotNull
    public static final cn3 a = new cn3();

    @NotNull
    public static Function3<LazyItemScope, Composer, Integer, Unit> b = ComposableLambdaKt.composableLambdaInstance(-1790158612, false, new Function3() { // from class: com.oplus.aiunit.vision.bn3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return cn3.c((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit c(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1790158612, i, -1, "com.heytap.sports.record.details.widget.ComposableSingletons$ExerciseIntensityHelpPageComposeKt.lambda$-1790158612.<anonymous> (ExerciseIntensityHelpPageCompose.kt:90)");
            }
            BoxKt.Box(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(34)), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function3<LazyItemScope, Composer, Integer, Unit> b() {
        return b;
    }
}
