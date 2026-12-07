package com.airbnb.lottie.compose;

import androidx.compose.animation.core.InfiniteAnimationPolicyKt;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.oplus.aiunit.vision.w3b;
import com.oplus.aiunit.vision.x3b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Stable
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J_\u0010\u001e\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fR+\u0010#\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R+\u0010\u0011\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R+\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010\"\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R/\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010 \u001a\u0004\u0018\u00010\u00178V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010\"\u001a\u0004\b5\u00106\"\u0004\b7\u00108R+\u0010\u0016\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010\"\u001a\u0004\b:\u0010)\"\u0004\b;\u0010+R/\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010 \u001a\u0004\u0018\u00010\r8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010\"\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R+\u0010F\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010\"\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001b\u0010I\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010G\u001a\u0004\bH\u0010)R\u001b\u0010J\u001a\u00020\u00068VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bH\u0010G\u001a\u0004\bJ\u0010$R\u0014\u0010M\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010LR\u0014\u0010P\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010O\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006Q"}, d2 = {"Lcom/airbnb/lottie/compose/LottieAnimatableImpl;", "Lcom/airbnb/lottie/compose/LottieAnimatable;", "<init>", "()V", "", "iterations", "", "q", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "frameNanos", "t", "(IJ)Z", "Lcom/oplus/aiunit/vision/x3b;", "composition", "", "progress", "iteration", "resetLastFrameNanos", "", "b", "(Lcom/oplus/aiunit/vision/x3b;FIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", RecordCombinedLineChart.KEY_SPEED, "Lcom/oplus/aiunit/vision/w3b;", "clipSpec", "initialProgress", "continueFromPreviousAnimate", "Lcom/airbnb/lottie/compose/LottieCancellationBehavior;", "cancellationBehavior", "ignoreSystemAnimationsDisabled", "d", "(Lcom/oplus/aiunit/vision/x3b;IIFLcom/oplus/aiunit/vision/w3b;FZLcom/airbnb/lottie/compose/LottieCancellationBehavior;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<set-?>", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/compose/runtime/MutableState;", "isPlaying", "()Z", "z", "(Z)V", "j", "getProgress", "()F", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(F)V", "k", "c", "()I", "w", "(I)V", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "x", CmcdData.OBJECT_TYPE_MANIFEST, "e", "()Lcom/oplus/aiunit/vision/w3b;", "u", "(Lcom/oplus/aiunit/vision/w3b;)V", "n", "getSpeed", "B", "o", "getComposition", "()Lcom/oplus/aiunit/vision/x3b;", "v", "(Lcom/oplus/aiunit/vision/x3b;)V", TtmlNode.TAG_P, CmcdData.STREAMING_FORMAT_SS, "()J", "y", "(J)V", "lastFrameNanos", "Landroidx/compose/runtime/State;", "r", "endProgress", "isAtEnd", "Landroidx/compose/foundation/MutatorMutex;", "Landroidx/compose/foundation/MutatorMutex;", "mutex", "getValue", "()Ljava/lang/Float;", "value", "lottie-compose_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class LottieAnimatableImpl implements LottieAnimatable {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableState isPlaying = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableState progress = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableState iteration = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(1, null, 2, null);

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableState iterations = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(1, null, 2, null);

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableState clipSpec = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableState speed = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), null, 2, null);

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableState composition = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableState lastFrameNanos = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Long.MIN_VALUE, null, 2, null);

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final State endProgress = SnapshotStateKt.derivedStateOf(new Function0<Float>() { // from class: com.airbnb.lottie.compose.LottieAnimatableImpl$endProgress$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            x3b composition = this.this$0.getComposition();
            float fA = 0.0f;
            if (composition != null) {
                if (this.this$0.getSpeed() < 0.0f) {
                    w3b w3bVarE = this.this$0.e();
                    if (w3bVarE != null) {
                        fA = w3bVarE.b(composition);
                    }
                } else {
                    w3b w3bVarE2 = this.this$0.e();
                    fA = w3bVarE2 == null ? 1.0f : w3bVarE2.a(composition);
                }
            }
            return Float.valueOf(fA);
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final State isAtEnd = SnapshotStateKt.derivedStateOf(new Function0<Boolean>() { // from class: com.airbnb.lottie.compose.LottieAnimatableImpl$isAtEnd$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.c() == this.this$0.a() && this.this$0.getProgress() == this.this$0.r());
        }
    });

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final MutatorMutex mutex = new MutatorMutex();

    /* JADX INFO: Access modifiers changed from: private */
    public void A(float f) {
        this.progress.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(float f) {
        this.speed.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(x3b x3bVar) {
        this.composition.setValue(x3bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.compose.LottieAnimationState
    public int a() {
        return ((Number) this.iterations.getValue()).intValue();
    }

    @Override // com.airbnb.lottie.compose.LottieAnimatable
    @Nullable
    public Object b(@Nullable x3b x3bVar, float f, int i, boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object objMutate$default = MutatorMutex.mutate$default(this.mutex, null, new LottieAnimatableImpl$snapTo$2(this, x3bVar, f, i, z, null), continuation, 1, null);
        return objMutate$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMutate$default : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.compose.LottieAnimationState
    public int c() {
        return ((Number) this.iteration.getValue()).intValue();
    }

    @Override // com.airbnb.lottie.compose.LottieAnimatable
    @Nullable
    public Object d(@Nullable x3b x3bVar, int i, int i2, float f, @Nullable w3b w3bVar, float f2, boolean z, @NotNull LottieCancellationBehavior lottieCancellationBehavior, boolean z2, @NotNull Continuation<? super Unit> continuation) {
        Object objMutate$default = MutatorMutex.mutate$default(this.mutex, null, new LottieAnimatableImpl$animate$2(this, i, i2, f, w3bVar, x3bVar, f2, z, lottieCancellationBehavior, null), continuation, 1, null);
        return objMutate$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMutate$default : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.compose.LottieAnimationState
    @Nullable
    public w3b e() {
        return (w3b) this.clipSpec.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.compose.LottieAnimationState
    @Nullable
    public x3b getComposition() {
        return (x3b) this.composition.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.compose.LottieAnimationState
    public float getProgress() {
        return ((Number) this.progress.getValue()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.compose.LottieAnimationState
    public float getSpeed() {
        return ((Number) this.speed.getValue()).floatValue();
    }

    public final Object q(final int i, Continuation<? super Boolean> continuation) {
        return i == Integer.MAX_VALUE ? InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos(new Function1<Long, Boolean>() { // from class: com.airbnb.lottie.compose.LottieAnimatableImpl$doFrame$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                return invoke(l.longValue());
            }

            @NotNull
            public final Boolean invoke(long j) {
                return Boolean.valueOf(this.this$0.t(i, j));
            }
        }, continuation) : MonotonicFrameClockKt.withFrameNanos(new Function1<Long, Boolean>() { // from class: com.airbnb.lottie.compose.LottieAnimatableImpl$doFrame$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                return invoke(l.longValue());
            }

            @NotNull
            public final Boolean invoke(long j) {
                return Boolean.valueOf(this.this$0.t(i, j));
            }
        }, continuation);
    }

    public final float r() {
        return ((Number) this.endProgress.getValue()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long s() {
        return ((Number) this.lastFrameNanos.getValue()).longValue();
    }

    public final boolean t(int iterations, long frameNanos) {
        x3b composition = getComposition();
        if (composition == null) {
            return true;
        }
        long jS = s() == Long.MIN_VALUE ? 0L : frameNanos - s();
        y(frameNanos);
        w3b w3bVarE = e();
        float fB = w3bVarE == null ? 0.0f : w3bVarE.b(composition);
        w3b w3bVarE2 = e();
        float fA = w3bVarE2 == null ? 1.0f : w3bVarE2.a(composition);
        float fD = ((jS / 1000000) / composition.d()) * getSpeed();
        float progress = getSpeed() < 0.0f ? fB - (getProgress() + fD) : (getProgress() + fD) - fA;
        if (progress < 0.0f) {
            A(RangesKt.coerceIn(getProgress(), fB, fA) + fD);
        } else {
            float f = fA - fB;
            int i = (int) (progress / f);
            int i2 = i + 1;
            if (c() + i2 > iterations) {
                A(r());
                w(iterations);
                return false;
            }
            w(c() + i2);
            float f2 = progress - (i * f);
            A(getSpeed() < 0.0f ? fA - f2 : fB + f2);
        }
        return true;
    }

    public final void u(w3b w3bVar) {
        this.clipSpec.setValue(w3bVar);
    }

    public final void w(int i) {
        this.iteration.setValue(Integer.valueOf(i));
    }

    public final void x(int i) {
        this.iterations.setValue(Integer.valueOf(i));
    }

    public final void y(long j) {
        this.lastFrameNanos.setValue(Long.valueOf(j));
    }

    public final void z(boolean z) {
        this.isPlaying.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.State
    @NotNull
    public Float getValue() {
        return Float.valueOf(getProgress());
    }
}
