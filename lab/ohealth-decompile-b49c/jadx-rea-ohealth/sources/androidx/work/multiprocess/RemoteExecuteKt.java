package androidx.work.multiprocess;

import android.os.IBinder;
import android.os.IInterface;
import androidx.concurrent.futures.ListenableFutureKt;
import androidx.concurrent.futures.SuspendToFutureAdapter;
import androidx.exifinterface.media.ExifInterface;
import androidx.work.Logger;
import androidx.work.multiprocess.IWorkManagerImplCallback;
import com.oplus.aiunit.vision.dwa;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aC\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a0\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0080@¢\u0006\u0004\b\t\u0010\u000b\u001a\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroid/os/IInterface;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/util/concurrent/Executor;", "executor", "Lcom/oplus/aiunit/vision/dwa;", "iInterface", "Landroidx/work/multiprocess/RemoteDispatcher;", "dispatcher", "", "execute", "(Ljava/util/concurrent/Executor;Lcom/oplus/aiunit/vision/dwa;Landroidx/work/multiprocess/RemoteDispatcher;)Lcom/oplus/aiunit/vision/dwa;", "(Landroid/os/IInterface;Landroidx/work/multiprocess/RemoteDispatcher;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/os/IBinder;", "Landroid/os/IBinder$DeathRecipient;", "recipient", "", "unlinkToDeathSafely", "(Landroid/os/IBinder;Landroid/os/IBinder$DeathRecipient;)V", "work-multiprocess_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteExecute.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteExecute.kt\nandroidx/work/multiprocess/RemoteExecuteKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
/* loaded from: classes9.dex */
public final class RemoteExecuteKt {

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/os/IInterface;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.work.multiprocess.RemoteExecuteKt$execute$1", f = "RemoteExecute.kt", i = {}, l = {43, 50}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.work.multiprocess.RemoteExecuteKt$execute$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ RemoteDispatcher<T> $dispatcher;
        final /* synthetic */ dwa<T> $iInterface;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(dwa<T> dwaVar, RemoteDispatcher<T> remoteDispatcher, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$iInterface = dwaVar;
            this.$dispatcher = remoteDispatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$iInterface, this.$dispatcher, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    dwa<T> dwaVar = this.$iInterface;
                    this.label = 1;
                    obj = ListenableFutureKt.await(dwaVar, this);
                    if (obj == coroutine_suspended) {
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                IInterface iInterface = (IInterface) obj;
                RemoteDispatcher<T> remoteDispatcher = this.$dispatcher;
                this.label = 2;
                Object objExecute = RemoteExecuteKt.execute(iInterface, (RemoteDispatcher<IInterface>) remoteDispatcher, (Continuation<? super byte[]>) this);
                return objExecute == coroutine_suspended ? coroutine_suspended : objExecute;
            } catch (Throwable th) {
                if (!(th instanceof CancellationException)) {
                    Logger.get().error(ListenableWorkerImplClient.TAG, "Unable to bind to service", th);
                }
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.work.multiprocess.RemoteExecuteKt", f = "RemoteExecute.kt", i = {0, 0, 0, 0}, l = {61}, m = "execute", n = {"iInterface", "dispatcher", "deathRecipient", "binder"}, s = {"L$0", "L$1", "L$2", "L$3"})
    /* renamed from: androidx.work.multiprocess.RemoteExecuteKt$execute$2, reason: invalid class name */
    public static final class AnonymousClass2<T extends IInterface> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteExecuteKt.execute((IInterface) null, (RemoteDispatcher<IInterface>) null, this);
        }
    }

    @NotNull
    public static final <T extends IInterface> dwa<byte[]> execute(@NotNull Executor executor, @NotNull dwa<T> iInterface, @NotNull RemoteDispatcher<T> dispatcher) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(iInterface, "iInterface");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        return SuspendToFutureAdapter.INSTANCE.launchFuture(ExecutorsKt.from(executor).plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)), false, new AnonymousClass1(iInterface, dispatcher, null));
    }

    private static final void unlinkToDeathSafely(IBinder iBinder, IBinder.DeathRecipient deathRecipient) {
        try {
            iBinder.unlinkToDeath(deathRecipient, 0);
        } catch (NoSuchElementException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3 A[Catch: all -> 0x00af, TryCatch #2 {all -> 0x00af, blocks: (B:33:0x009f, B:35:0x00a3, B:38:0x00b1), top: B:47:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, android.os.IBinder$DeathRecipient, androidx.work.multiprocess.RemoteExecuteKt$execute$3$localRecipient$1] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T extends IInterface> Object execute(@NotNull T t, @NotNull RemoteDispatcher<T> remoteDispatcher, @NotNull Continuation<? super byte[]> continuation) {
        AnonymousClass2 anonymousClass2;
        Ref.ObjectRef objectRef;
        Throwable th;
        IBinder binder;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            int i = anonymousClass2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        }
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            IBinder iBinderAsBinder = t.asBinder();
            try {
                anonymousClass2.L$0 = t;
                anonymousClass2.L$1 = remoteDispatcher;
                anonymousClass2.L$2 = objectRef2;
                anonymousClass2.L$3 = iBinderAsBinder;
                anonymousClass2.label = 1;
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(anonymousClass2));
                ?? r5 = new IBinder.DeathRecipient() { // from class: androidx.work.multiprocess.RemoteExecuteKt$execute$3$localRecipient$1
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        Continuation<byte[]> continuation2 = safeContinuation;
                        Result.Companion companion = Result.INSTANCE;
                        continuation2.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new RuntimeException("Binder died"))));
                    }
                };
                objectRef2.element = r5;
                iBinderAsBinder.linkToDeath(r5, 0);
                remoteDispatcher.execute(t, new IWorkManagerImplCallback.Stub() { // from class: androidx.work.multiprocess.RemoteExecuteKt$execute$3$1
                    @Override // androidx.work.multiprocess.IWorkManagerImplCallback
                    public void onFailure(String error) {
                        Continuation<byte[]> continuation2 = safeContinuation;
                        Result.Companion companion = Result.INSTANCE;
                        continuation2.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new RuntimeException(error))));
                    }

                    @Override // androidx.work.multiprocess.IWorkManagerImplCallback
                    public void onSuccess(byte[] response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                        safeContinuation.resumeWith(Result.m4889constructorimpl(response));
                    }
                });
                Object orThrow = safeContinuation.getOrThrow();
                if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(anonymousClass2);
                }
                if (orThrow == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
                obj = orThrow;
                binder = iBinderAsBinder;
            } catch (Throwable th2) {
                objectRef = objectRef2;
                th = th2;
                binder = iBinderAsBinder;
                if (!(th instanceof CancellationException)) {
                    Logger.get().error(ListenableWorkerImplClient.TAG, "Unable to execute", th);
                }
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            binder = (IBinder) anonymousClass2.L$3;
            objectRef = (Ref.ObjectRef) anonymousClass2.L$2;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    if (!(th instanceof CancellationException)) {
                    }
                    throw th;
                } catch (Throwable th4) {
                    IBinder.DeathRecipient deathRecipient = (IBinder.DeathRecipient) objectRef.element;
                    if (deathRecipient != null) {
                        Intrinsics.checkNotNullExpressionValue(binder, "binder");
                        unlinkToDeathSafely(binder, deathRecipient);
                    }
                    throw th4;
                }
            }
        }
        byte[] bArr = (byte[]) obj;
        IBinder.DeathRecipient deathRecipient2 = (IBinder.DeathRecipient) objectRef.element;
        if (deathRecipient2 != null) {
            Intrinsics.checkNotNullExpressionValue(binder, "binder");
            unlinkToDeathSafely(binder, deathRecipient2);
        }
        return bArr;
    }
}
