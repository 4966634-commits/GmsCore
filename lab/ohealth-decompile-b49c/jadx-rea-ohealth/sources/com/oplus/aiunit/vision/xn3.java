package com.oplus.aiunit.vision;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.heytap.sports.move.moving.PhoneSportTrackMapViewKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class xn3 {

    @NotNull
    public static final xn3 a = new xn3();

    @NotNull
    public static Function3<Modifier, Composer, Integer, Unit> b = ComposableLambdaKt.composableLambdaInstance(-400638123, false, new Function3() { // from class: com.oplus.aiunit.vision.wn3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return xn3.c((Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit c(Modifier modifier, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if ((i & 6) == 0) {
            i |= composer.changed(modifier) ? 4 : 2;
        }
        if ((i & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-400638123, i, -1, "com.heytap.sports.move.moving.ComposableSingletons$PhoneSportRealtimeUiHostKt.lambda$-400638123.<anonymous> (PhoneSportRealtimeUiHost.kt:64)");
            }
            PhoneSportTrackMapViewKt.i(modifier, composer, i & 14, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function3<Modifier, Composer, Integer, Unit> b() {
        return b;
    }
}
