package com.airbnb.lottie.compose;

import androidx.compose.runtime.Stable;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.oplus.aiunit.vision.r3b;
import com.oplus.aiunit.vision.w3b;
import com.oplus.aiunit.vision.x3b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Stable
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J=\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJo\u0010\u0016\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/airbnb/lottie/compose/LottieAnimatable;", "Lcom/airbnb/lottie/compose/LottieAnimationState;", "Lcom/oplus/aiunit/vision/x3b;", "composition", "", "progress", "", "iteration", "", "resetLastFrameNanos", "", "b", "(Lcom/oplus/aiunit/vision/x3b;FIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "iterations", RecordCombinedLineChart.KEY_SPEED, "Lcom/oplus/aiunit/vision/w3b;", "clipSpec", "initialProgress", "continueFromPreviousAnimate", "Lcom/airbnb/lottie/compose/LottieCancellationBehavior;", "cancellationBehavior", "ignoreSystemAnimationsDisabled", "d", "(Lcom/oplus/aiunit/vision/x3b;IIFLcom/oplus/aiunit/vision/w3b;FZLcom/airbnb/lottie/compose/LottieCancellationBehavior;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lottie-compose_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes9.dex */
public interface LottieAnimatable extends LottieAnimationState {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ Object a(LottieAnimatable lottieAnimatable, x3b x3bVar, int i, int i2, float f, w3b w3bVar, float f2, boolean z, LottieCancellationBehavior lottieCancellationBehavior, boolean z2, Continuation continuation, int i3, Object obj) {
            boolean z3;
            LottieAnimatable lottieAnimatable2;
            x3b x3bVar2;
            Continuation continuation2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animate");
            }
            if ((i3 & 2) != 0) {
                i = lottieAnimatable.c();
            }
            int i4 = i;
            int iA = (i3 & 4) != 0 ? lottieAnimatable.a() : i2;
            float speed = (i3 & 8) != 0 ? lottieAnimatable.getSpeed() : f;
            w3b w3bVarE = (i3 & 16) != 0 ? lottieAnimatable.e() : w3bVar;
            float fC = (i3 & 32) != 0 ? r3b.c(x3bVar, w3bVarE, speed) : f2;
            boolean z4 = (i3 & 64) != 0 ? false : z;
            LottieCancellationBehavior lottieCancellationBehavior2 = (i3 & 128) != 0 ? LottieCancellationBehavior.Immediately : lottieCancellationBehavior;
            if ((i3 & 256) != 0) {
                z3 = false;
                lottieAnimatable2 = lottieAnimatable;
                continuation2 = continuation;
                x3bVar2 = x3bVar;
            } else {
                z3 = z2;
                lottieAnimatable2 = lottieAnimatable;
                x3bVar2 = x3bVar;
                continuation2 = continuation;
            }
            return lottieAnimatable2.d(x3bVar2, i4, iA, speed, w3bVarE, fC, z4, lottieCancellationBehavior2, z3, continuation2);
        }

        public static /* synthetic */ Object b(LottieAnimatable lottieAnimatable, x3b x3bVar, float f, int i, boolean z, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: snapTo");
            }
            if ((i2 & 1) != 0) {
                x3bVar = lottieAnimatable.getComposition();
            }
            if ((i2 & 2) != 0) {
                f = lottieAnimatable.getProgress();
            }
            if ((i2 & 4) != 0) {
                i = lottieAnimatable.c();
            }
            if ((i2 & 8) != 0) {
                z = !(f == lottieAnimatable.getProgress());
            }
            return lottieAnimatable.b(x3bVar, f, i, z, continuation);
        }
    }

    @Nullable
    Object b(@Nullable x3b x3bVar, float f, int i, boolean z, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object d(@Nullable x3b x3bVar, int i, int i2, float f, @Nullable w3b w3bVar, float f2, boolean z, @NotNull LottieCancellationBehavior lottieCancellationBehavior, boolean z2, @NotNull Continuation<? super Unit> continuation);
}
