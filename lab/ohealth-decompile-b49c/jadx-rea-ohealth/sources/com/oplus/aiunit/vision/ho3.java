package com.oplus.aiunit.vision;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.heytap.sports.home.SportsHomeViewModel;
import com.heytap.sports.home.compose.SportsRunComposeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ho3 {

    @NotNull
    public static final ho3 a = new ho3();

    @NotNull
    public static Function3<SportsHomeViewModel, Composer, Integer, Unit> b = ComposableLambdaKt.composableLambdaInstance(-1234679651, false, new Function3() { // from class: com.oplus.aiunit.vision.go3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ho3.c((SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit c(SportsHomeViewModel it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1234679651, i, -1, "com.heytap.sports.home.frag.ComposableSingletons$RunningFragmentKt.lambda$-1234679651.<anonymous> (RunningFragment.kt:151)");
        }
        SportsRunComposeKt.w(it.S(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function3<SportsHomeViewModel, Composer, Integer, Unit> b() {
        return b;
    }
}
