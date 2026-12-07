package com.oplus.aiunit.vision;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.compose.LottieAnimatable;
import com.airbnb.lottie.compose.LottieAnimatableImpl;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u0005*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u000e\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/airbnb/lottie/compose/LottieAnimatable;", "d", "(Landroidx/compose/runtime/Composer;I)Lcom/airbnb/lottie/compose/LottieAnimatable;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/airbnb/lottie/compose/LottieAnimatable;", "", "e", "(Lcom/airbnb/lottie/compose/LottieAnimatable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/x3b;", "composition", "Lcom/oplus/aiunit/vision/w3b;", "clipSpec", "", RecordCombinedLineChart.KEY_SPEED, "c", "(Lcom/oplus/aiunit/vision/x3b;Lcom/oplus/aiunit/vision/w3b;F)F", "lottie-compose_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class r3b {
    @NotNull
    public static final LottieAnimatable a() {
        return new LottieAnimatableImpl();
    }

    public static final float c(x3b x3bVar, w3b w3bVar, float f) {
        if (f < 0.0f && x3bVar == null) {
            return 1.0f;
        }
        if (x3bVar == null) {
            return 0.0f;
        }
        if (f < 0.0f) {
            if (w3bVar == null) {
                return 1.0f;
            }
            return w3bVar.a(x3bVar);
        }
        if (w3bVar == null) {
            return 0.0f;
        }
        return w3bVar.b(x3bVar);
    }

    @Composable
    @NotNull
    public static final LottieAnimatable d(@Nullable Composer composer, int i) {
        composer.startReplaceableGroup(-610207901);
        composer.startReplaceableGroup(-3687241);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = a();
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        LottieAnimatable lottieAnimatable = (LottieAnimatable) objRememberedValue;
        composer.endReplaceableGroup();
        return lottieAnimatable;
    }

    @Nullable
    public static final Object e(@NotNull LottieAnimatable lottieAnimatable, @NotNull Continuation<? super Unit> continuation) {
        Object objB = LottieAnimatable.a.b(lottieAnimatable, null, c(lottieAnimatable.getComposition(), lottieAnimatable.e(), lottieAnimatable.getSpeed()), 1, false, continuation, 9, null);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }
}
