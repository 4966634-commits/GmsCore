package kotlinx.coroutines.guava;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.common.util.concurrent.f;
import com.google.common.util.concurrent.h;
import com.oplus.aiunit.vision.a0o;
import com.oplus.aiunit.vision.ba8;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.gfa;
import com.oplus.aiunit.vision.hfa;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.ChildHandle;
import kotlinx.coroutines.ChildJob;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.guava.ListenableFutureKt;
import kotlinx.coroutines.selects.SelectClause0;
import kotlinx.coroutines.selects.SelectClause1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\u001aZ\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0015\u0010\u0016\u001a \u0010\u0017\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0086@¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/CoroutineStart;", TtmlNode.START, "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lcom/oplus/aiunit/vision/dwa;", "future", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;)Lcom/oplus/aiunit/vision/dwa;", "Lkotlinx/coroutines/Deferred;", "asDeferred", "(Lcom/oplus/aiunit/vision/dwa;)Lkotlinx/coroutines/Deferred;", "Ljava/util/concurrent/ExecutionException;", "", "nonNullCause", "(Ljava/util/concurrent/ExecutionException;)Ljava/lang/Throwable;", "asListenableFuture", "(Lkotlinx/coroutines/Deferred;)Lcom/oplus/aiunit/vision/dwa;", "await", "(Lcom/oplus/aiunit/vision/dwa;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-guava"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListenableFuture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListenableFuture.kt\nkotlinx/coroutines/guava/ListenableFutureKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,506:1\n1#2:507\n351#3,11:508\n*S KotlinDebug\n*F\n+ 1 ListenableFuture.kt\nkotlinx/coroutines/guava/ListenableFutureKt\n*L\n239#1:508,11\n*E\n"})
/* loaded from: classes12.dex */
public final class ListenableFutureKt {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> Deferred<T> asDeferred(@NotNull final dwa<T> dwaVar) {
        Throwable thA;
        if ((dwaVar instanceof gfa) && (thA = hfa.a((gfa) dwaVar)) != null) {
            CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            completableDeferredCompletableDeferred$default.completeExceptionally(thA);
            return completableDeferredCompletableDeferred$default;
        }
        if (!dwaVar.isDone()) {
            final CompletableDeferred completableDeferredCompletableDeferred$default2 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            f.a(dwaVar, new ba8<T>() { // from class: kotlinx.coroutines.guava.ListenableFutureKt.asDeferred.4
                @Override // com.oplus.aiunit.vision.ba8
                public void onFailure(Throwable t) {
                    Object objM4889constructorimpl;
                    CompletableDeferred<T> completableDeferred = completableDeferredCompletableDeferred$default2;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(completableDeferred.completeExceptionally(t)));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl != null) {
                        CoroutineExceptionHandlerKt.handleCoroutineException(EmptyCoroutineContext.INSTANCE, thM4892exceptionOrNullimpl);
                    }
                }

                @Override // com.oplus.aiunit.vision.ba8
                public void onSuccess(T result) {
                    Object objM4889constructorimpl;
                    CompletableDeferred<T> completableDeferred = completableDeferredCompletableDeferred$default2;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(completableDeferred.complete(result)));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl != null) {
                        CoroutineExceptionHandlerKt.handleCoroutineException(EmptyCoroutineContext.INSTANCE, thM4892exceptionOrNullimpl);
                    }
                }
            }, h.a());
            completableDeferredCompletableDeferred$default2.invokeOnCompletion(new Function1() { // from class: com.oplus.aiunit.vision.fwa
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ListenableFutureKt.asDeferred$lambda$4(dwaVar, (Throwable) obj);
                }
            });
            return new Deferred<T>() { // from class: kotlinx.coroutines.guava.ListenableFutureKt.asDeferred.6
                @Override // kotlinx.coroutines.Job
                @InternalCoroutinesApi
                public ChildHandle attachChild(ChildJob child) {
                    return completableDeferredCompletableDeferred$default2.attachChild(child);
                }

                @Override // kotlinx.coroutines.Deferred
                public Object await(Continuation<? super T> continuation) {
                    return completableDeferredCompletableDeferred$default2.await(continuation);
                }

                @Override // kotlinx.coroutines.Job
                @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
                public /* synthetic */ void cancel() {
                    completableDeferredCompletableDeferred$default2.cancel();
                }

                @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
                public <R> R fold(R initial, Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
                    return (R) completableDeferredCompletableDeferred$default2.fold(initial, operation);
                }

                @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
                public <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
                    return (E) completableDeferredCompletableDeferred$default2.get(key);
                }

                @Override // kotlinx.coroutines.Job
                @InternalCoroutinesApi
                public CancellationException getCancellationException() {
                    return completableDeferredCompletableDeferred$default2.getCancellationException();
                }

                @Override // kotlinx.coroutines.Job
                public Sequence<Job> getChildren() {
                    return completableDeferredCompletableDeferred$default2.getChildren();
                }

                @Override // kotlinx.coroutines.Deferred
                @ExperimentalCoroutinesApi
                public T getCompleted() {
                    return completableDeferredCompletableDeferred$default2.getCompleted();
                }

                @Override // kotlinx.coroutines.Deferred
                @ExperimentalCoroutinesApi
                public Throwable getCompletionExceptionOrNull() {
                    return completableDeferredCompletableDeferred$default2.getCompletionExceptionOrNull();
                }

                @Override // kotlin.coroutines.CoroutineContext.Element
                public CoroutineContext.Key<?> getKey() {
                    return completableDeferredCompletableDeferred$default2.getKey();
                }

                @Override // kotlinx.coroutines.Deferred
                public SelectClause1<T> getOnAwait() {
                    return completableDeferredCompletableDeferred$default2.getOnAwait();
                }

                @Override // kotlinx.coroutines.Job
                public SelectClause0 getOnJoin() {
                    return completableDeferredCompletableDeferred$default2.getOnJoin();
                }

                @Override // kotlinx.coroutines.Job
                public Job getParent() {
                    return completableDeferredCompletableDeferred$default2.getParent();
                }

                @Override // kotlinx.coroutines.Job
                public DisposableHandle invokeOnCompletion(Function1<? super Throwable, Unit> handler) {
                    return completableDeferredCompletableDeferred$default2.invokeOnCompletion(handler);
                }

                @Override // kotlinx.coroutines.Job
                public boolean isActive() {
                    return completableDeferredCompletableDeferred$default2.isActive();
                }

                @Override // kotlinx.coroutines.Job
                public boolean isCancelled() {
                    return completableDeferredCompletableDeferred$default2.isCancelled();
                }

                @Override // kotlinx.coroutines.Job
                public boolean isCompleted() {
                    return completableDeferredCompletableDeferred$default2.isCompleted();
                }

                @Override // kotlinx.coroutines.Job
                public Object join(Continuation<? super Unit> continuation) {
                    return completableDeferredCompletableDeferred$default2.join(continuation);
                }

                @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
                public CoroutineContext minusKey(CoroutineContext.Key<?> key) {
                    return completableDeferredCompletableDeferred$default2.minusKey(key);
                }

                @Override // kotlin.coroutines.CoroutineContext
                public CoroutineContext plus(CoroutineContext context) {
                    return completableDeferredCompletableDeferred$default2.plus(context);
                }

                @Override // kotlinx.coroutines.Job
                public boolean start() {
                    return completableDeferredCompletableDeferred$default2.start();
                }

                @Override // kotlinx.coroutines.Job
                public void cancel(CancellationException cause) {
                    completableDeferredCompletableDeferred$default2.cancel(cause);
                }

                @Override // kotlinx.coroutines.Job
                @InternalCoroutinesApi
                public DisposableHandle invokeOnCompletion(boolean onCancelling, boolean invokeImmediately, Function1<? super Throwable, Unit> handler) {
                    return completableDeferredCompletableDeferred$default2.invokeOnCompletion(onCancelling, invokeImmediately, handler);
                }

                @Override // kotlinx.coroutines.Job
                @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
                public Job plus(Job other) {
                    return completableDeferredCompletableDeferred$default2.plus(other);
                }

                @Override // kotlinx.coroutines.Job
                @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
                public /* synthetic */ boolean cancel(Throwable cause) {
                    return completableDeferredCompletableDeferred$default2.cancel(cause);
                }
            };
        }
        try {
            return CompletableDeferredKt.CompletableDeferred(a0o.a(dwaVar));
        } catch (CancellationException e) {
            CompletableDeferred completableDeferredCompletableDeferred$default3 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            completableDeferredCompletableDeferred$default3.cancel(e);
            return completableDeferredCompletableDeferred$default3;
        } catch (ExecutionException e2) {
            CompletableDeferred completableDeferredCompletableDeferred$default4 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            completableDeferredCompletableDeferred$default4.completeExceptionally(nonNullCause(e2));
            return completableDeferredCompletableDeferred$default4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit asDeferred$lambda$4(dwa dwaVar, Throwable th) {
        dwaVar.cancel(false);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final <T> dwa<T> asListenableFuture(@NotNull final Deferred<? extends T> deferred) {
        final JobListenableFuture jobListenableFuture = new JobListenableFuture(deferred);
        deferred.invokeOnCompletion(new Function1() { // from class: kotlinx.coroutines.guava.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ListenableFutureKt.asListenableFuture$lambda$5(jobListenableFuture, deferred, (Throwable) obj);
            }
        });
        return jobListenableFuture;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit asListenableFuture$lambda$5(JobListenableFuture jobListenableFuture, Deferred deferred, Throwable th) {
        if (th == null) {
            jobListenableFuture.complete(deferred.getCompleted());
        } else {
            jobListenableFuture.completeExceptionallyOrCancel(th);
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public static final <T> Object await(@NotNull final dwa<T> dwaVar, @NotNull Continuation<? super T> continuation) {
        try {
            if (dwaVar.isDone()) {
                return a0o.a(dwaVar);
            }
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
            cancellableContinuationImpl.initCancellability();
            dwaVar.addListener(new ToContinuation(dwaVar, cancellableContinuationImpl), h.a());
            cancellableContinuationImpl.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: kotlinx.coroutines.guava.ListenableFutureKt$await$2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    invoke2(th);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th) {
                    dwaVar.cancel(false);
                }
            });
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return result;
        } catch (ExecutionException e) {
            throw nonNullCause(e);
        }
    }

    @NotNull
    public static final <T> dwa<T> future(@NotNull CoroutineScope coroutineScope, @NotNull CoroutineContext coroutineContext, @NotNull CoroutineStart coroutineStart, @NotNull Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2) {
        if (!coroutineStart.isLazy()) {
            ListenableFutureCoroutine listenableFutureCoroutine = new ListenableFutureCoroutine(CoroutineContextKt.newCoroutineContext(coroutineScope, coroutineContext));
            listenableFutureCoroutine.start(coroutineStart, listenableFutureCoroutine, function2);
            return listenableFutureCoroutine.future;
        }
        throw new IllegalArgumentException((coroutineStart + " start is not supported").toString());
    }

    public static /* synthetic */ dwa future$default(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return future(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable nonNullCause(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        Intrinsics.checkNotNull(cause);
        return cause;
    }
}
