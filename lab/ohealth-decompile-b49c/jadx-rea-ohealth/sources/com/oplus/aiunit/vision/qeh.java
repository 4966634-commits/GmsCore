package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a$\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\u001a$\u0010\u0005\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0082@¢\u0006\u0004\b\u0005\u0010\u0004\u001a$\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/udd;", "c", "(Lcom/oplus/aiunit/vision/udd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "b", "databaseengine_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRxExtend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxExtend.kt\ncom/heytap/databaseengine/api/RxExtendKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,85:1\n351#2,11:86\n*S KotlinDebug\n*F\n+ 1 RxExtend.kt\ncom/heytap/databaseengine/api/RxExtendKt\n*L\n27#1:86,11\n*E\n"})
/* loaded from: classes8.dex */
public final class qeh {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"com/oplus/aiunit/vision/qeh$a", "Lcom/oplus/aiunit/vision/bed;", "Lio/reactivex/rxjava3/disposables/a;", "d", "", "onSubscribe", "(Lio/reactivex/rxjava3/disposables/a;)V", "t", "onNext", "(Ljava/lang/Object;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "onComplete", "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lio/reactivex/rxjava3/disposables/a;", "subscription", "j", "Ljava/lang/Object;", "value", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements bed<T> {

        /* renamed from: i, reason: from kotlin metadata */
        public io.reactivex.rxjava3.disposables.a subscription;

        /* renamed from: j, reason: from kotlin metadata */
        public T value;
        public final /* synthetic */ CancellableContinuation<T> k;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.qeh$a$a, reason: collision with other inner class name */
        public static final class C0554a implements Function1<Throwable, Unit> {
            public final /* synthetic */ io.reactivex.rxjava3.disposables.a i;

            public C0554a(io.reactivex.rxjava3.disposables.a aVar) {
                this.i = aVar;
            }

            public final void a(Throwable th) {
                this.i.dispose();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                a(th);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuation<? super T> cancellableContinuation) {
            this.k = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            T t = this.value;
            if (t != null) {
                CancellableContinuation<T> cancellableContinuation = this.k;
                if (cancellableContinuation.isActive()) {
                    cancellableContinuation.resumeWith(Result.m4889constructorimpl(t));
                }
            }
            io.reactivex.rxjava3.disposables.a aVar = this.subscription;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subscription");
                aVar = null;
            }
            aVar.dispose();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            CancellableContinuation<T> cancellableContinuation = this.k;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(e)));
            io.reactivex.rxjava3.disposables.a aVar = this.subscription;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subscription");
                aVar = null;
            }
            aVar.dispose();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            Intrinsics.checkNotNullParameter(t, "t");
            this.value = t;
            onComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a d) {
            Intrinsics.checkNotNullParameter(d, "d");
            this.subscription = d;
            this.k.invokeOnCancellation(new C0554a(d));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"com/oplus/aiunit/vision/qeh$b", "Lcom/oplus/aiunit/vision/bed;", "Lio/reactivex/rxjava3/disposables/a;", "d", "", "onSubscribe", "(Lio/reactivex/rxjava3/disposables/a;)V", "t", "onNext", "(Ljava/lang/Object;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "onComplete", "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lio/reactivex/rxjava3/disposables/a;", "subscription", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements bed<T> {

        /* renamed from: i, reason: from kotlin metadata */
        public io.reactivex.rxjava3.disposables.a subscription;
        public final /* synthetic */ Continuation<Boolean> j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Continuation<? super Boolean> continuation) {
            this.j = continuation;
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            io.reactivex.rxjava3.disposables.a aVar = this.subscription;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subscription");
                aVar = null;
            }
            aVar.dispose();
            Continuation<Boolean> continuation = this.j;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            io.reactivex.rxjava3.disposables.a aVar = this.subscription;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subscription");
                aVar = null;
            }
            aVar.dispose();
            Continuation<Boolean> continuation = this.j;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            Intrinsics.checkNotNullParameter(t, "t");
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a d) {
            Intrinsics.checkNotNullParameter(d, "d");
            this.subscription = d;
        }
    }

    public static final <T> Object a(udd<T> uddVar, Continuation<? super T> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        uddVar.subscribe(new a(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Nullable
    public static final <T> Object b(@NotNull udd<T> uddVar, @NotNull Continuation<? super Boolean> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        uddVar.subscribe(new b(safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Nullable
    public static final <T> Object c(@NotNull udd<T> uddVar, @NotNull Continuation<? super T> continuation) {
        return a(uddVar, continuation);
    }
}
