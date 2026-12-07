package com.airbnb.lottie.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import com.oplus.aiunit.vision.x3b;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Stable
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u00020\u0004H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R/\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\nR/\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001a\u0010\u000eR\u001b\u0010\u001f\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010\"\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\u0010\u0010 R\u001b\u0010$\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 R\u001b\u0010&\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b\u0014\u0010 \u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lcom/airbnb/lottie/compose/LottieCompositionResultImpl;", "Lcom/airbnb/lottie/compose/LottieCompositionResult;", "<init>", "()V", "Lcom/oplus/aiunit/vision/x3b;", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composition", "", "f", "(Lcom/oplus/aiunit/vision/x3b;)V", "", StravaActivity.ERROR, "g", "(Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/CompletableDeferred;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlinx/coroutines/CompletableDeferred;", "compositionDeferred", "<set-?>", "j", "Landroidx/compose/runtime/MutableState;", "getValue", "()Lcom/oplus/aiunit/vision/x3b;", CmcdData.STREAM_TYPE_LIVE, "value", "k", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/Throwable;", "", "Landroidx/compose/runtime/State;", "isLoading", "()Z", CmcdData.OBJECT_TYPE_MANIFEST, "isComplete", "n", "isFailure", "o", "isSuccess", "lottie-compose_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class LottieCompositionResultImpl implements LottieCompositionResult {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CompletableDeferred<x3b> compositionDeferred = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableState value = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableState error = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final State isLoading = SnapshotStateKt.derivedStateOf(new Function0<Boolean>() { // from class: com.airbnb.lottie.compose.LottieCompositionResultImpl$isLoading$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.getValue() == null && this.this$0.h() == null);
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final State isComplete = SnapshotStateKt.derivedStateOf(new Function0<Boolean>() { // from class: com.airbnb.lottie.compose.LottieCompositionResultImpl$isComplete$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf((this.this$0.getValue() == null && this.this$0.h() == null) ? false : true);
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final State isFailure = SnapshotStateKt.derivedStateOf(new Function0<Boolean>() { // from class: com.airbnb.lottie.compose.LottieCompositionResultImpl$isFailure$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.h() != null);
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final State isSuccess = SnapshotStateKt.derivedStateOf(new Function0<Boolean>() { // from class: com.airbnb.lottie.compose.LottieCompositionResultImpl$isSuccess$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.getValue() != null);
        }
    });

    @Override // com.airbnb.lottie.compose.LottieCompositionResult
    @Nullable
    public Object await(@NotNull Continuation<? super x3b> continuation) {
        return this.compositionDeferred.await(continuation);
    }

    public final synchronized void f(@NotNull x3b composition) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        if (i()) {
            return;
        }
        l(composition);
        this.compositionDeferred.complete(composition);
    }

    public final synchronized void g(@NotNull Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (i()) {
            return;
        }
        k(error);
        this.compositionDeferred.completeExceptionally(error);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public Throwable h() {
        return (Throwable) this.error.getValue();
    }

    public boolean i() {
        return ((Boolean) this.isComplete.getValue()).booleanValue();
    }

    public boolean j() {
        return ((Boolean) this.isSuccess.getValue()).booleanValue();
    }

    public final void k(Throwable th) {
        this.error.setValue(th);
    }

    public final void l(x3b x3bVar) {
        this.value.setValue(x3bVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.runtime.State
    @Nullable
    public x3b getValue() {
        return (x3b) this.value.getValue();
    }
}
