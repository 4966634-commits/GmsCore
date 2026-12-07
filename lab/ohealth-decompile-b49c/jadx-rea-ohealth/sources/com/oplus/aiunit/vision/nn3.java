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
@SourceDebugExtension({"SMAP\nHeartRateInstructionCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateInstructionCompose.kt\ncom/heytap/sports/record/details/widget/ComposableSingletons$HeartRateInstructionComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,720:1\n154#2:721\n154#2:722\n154#2:723\n*S KotlinDebug\n*F\n+ 1 HeartRateInstructionCompose.kt\ncom/heytap/sports/record/details/widget/ComposableSingletons$HeartRateInstructionComposeKt\n*L\n58#1:721\n78#1:722\n88#1:723\n*E\n"})
/* loaded from: classes7.dex */
public final class nn3 {

    @NotNull
    public static final nn3 a = new nn3();

    @NotNull
    public static Function3<LazyItemScope, Composer, Integer, Unit> b = ComposableLambdaKt.composableLambdaInstance(2144922994, false, new Function3() { // from class: com.oplus.aiunit.vision.kn3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return nn3.h((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    @NotNull
    public static Function3<LazyItemScope, Composer, Integer, Unit> c = ComposableLambdaKt.composableLambdaInstance(1345684251, false, new Function3() { // from class: com.oplus.aiunit.vision.ln3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return nn3.g((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    @NotNull
    public static Function3<LazyItemScope, Composer, Integer, Unit> d = ComposableLambdaKt.composableLambdaInstance(-1516169157, false, new Function3() { // from class: com.oplus.aiunit.vision.mn3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return nn3.i((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit g(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1345684251, i, -1, "com.heytap.sports.record.details.widget.ComposableSingletons$HeartRateInstructionComposeKt.lambda$1345684251.<anonymous> (HeartRateInstructionCompose.kt:77)");
            }
            BoxKt.Box(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(34)), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit h(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2144922994, i, -1, "com.heytap.sports.record.details.widget.ComposableSingletons$HeartRateInstructionComposeKt.lambda$2144922994.<anonymous> (HeartRateInstructionCompose.kt:57)");
            }
            BoxKt.Box(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(38)), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit i(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1516169157, i, -1, "com.heytap.sports.record.details.widget.ComposableSingletons$HeartRateInstructionComposeKt.lambda$-1516169157.<anonymous> (HeartRateInstructionCompose.kt:87)");
            }
            BoxKt.Box(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(38)), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function3<LazyItemScope, Composer, Integer, Unit> d() {
        return d;
    }

    @NotNull
    public final Function3<LazyItemScope, Composer, Integer, Unit> e() {
        return c;
    }

    @NotNull
    public final Function3<LazyItemScope, Composer, Integer, Unit> f() {
        return b;
    }
}
