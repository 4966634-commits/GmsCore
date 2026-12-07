package com.oplus.aiunit.vision;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.material.DividerKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.RendererCapabilities;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualDetailActivityV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualDetailActivityV2.kt\ncom/heytap/health/menstrual_period/ui/old/ComposableSingletons$MenstrualDetailActivityV2Kt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,411:1\n164#2:412\n*S KotlinDebug\n*F\n+ 1 MenstrualDetailActivityV2.kt\ncom/heytap/health/menstrual_period/ui/old/ComposableSingletons$MenstrualDetailActivityV2Kt\n*L\n151#1:412\n*E\n"})
/* loaded from: classes10.dex */
public final class vn3 {

    @NotNull
    public static final vn3 a = new vn3();

    @NotNull
    public static Function3<AnimatedVisibilityScope, Composer, Integer, Unit> b = ComposableLambdaKt.composableLambdaInstance(276167041, false, new Function3() { // from class: com.oplus.aiunit.vision.un3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return vn3.c((AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit c(AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(276167041, i, -1, "com.heytap.health.menstrual_period.ui.old.ComposableSingletons$MenstrualDetailActivityV2Kt.lambda$276167041.<anonymous> (MenstrualDetailActivityV2.kt:149)");
        }
        DividerKt.m1316DivideroMI9zvI(null, ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_10alpha, composer, 0), Dp.m4370constructorimpl((float) 0.33d), 0.0f, composer, RendererCapabilities.DECODER_SUPPORT_MASK, 9);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function3<AnimatedVisibilityScope, Composer, Integer, Unit> b() {
        return b;
    }
}
