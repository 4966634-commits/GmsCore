package androidx.work.multiprocess;

import android.content.Context;
import androidx.core.util.Consumer;
import androidx.work.Configuration;
import androidx.work.ListenableWorker;
import androidx.work.WorkerExceptionInfo;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkerWrapperKt;
import androidx.work.impl.utils.WorkerExceptionUtilsKt;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.oplus.aiunit.vision.dwa;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroidx/work/ListenableWorker$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "androidx.work.multiprocess.RemoteWorkerWrapperKt$executeRemoteWorker$future$1", f = "RemoteWorkerWrapper.kt", i = {}, l = {62, 64}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class RemoteWorkerWrapperKt$executeRemoteWorker$future$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ListenableWorker.Result>, Object> {
    final /* synthetic */ Configuration $configuration;
    final /* synthetic */ Context $context;
    final /* synthetic */ TaskExecutor $taskExecutor;
    final /* synthetic */ String $workerClassName;
    final /* synthetic */ WorkerParameters $workerParameters;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteWorkerWrapperKt$executeRemoteWorker$future$1(Configuration configuration, Context context, String str, WorkerParameters workerParameters, TaskExecutor taskExecutor, Continuation<? super RemoteWorkerWrapperKt$executeRemoteWorker$future$1> continuation) {
        super(2, continuation);
        this.$configuration = configuration;
        this.$context = context;
        this.$workerClassName = str;
        this.$workerParameters = workerParameters;
        this.$taskExecutor = taskExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1$lambda$0(Consumer consumer, String str, WorkerParameters workerParameters, Throwable th) {
        WorkerExceptionInfo workerExceptionInfo = new WorkerExceptionInfo(str, workerParameters, th);
        String TAG = ListenableWorkerImpl.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        WorkerExceptionUtilsKt.safeAccept(consumer, workerExceptionInfo, TAG);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RemoteWorkerWrapperKt$executeRemoteWorker$future$1(this.$configuration, this.$context, this.$workerClassName, this.$workerParameters, this.$taskExecutor, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        if (r7 == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        if (r7 == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        ListenableWorker.Result result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                ListenableWorker listenableWorkerCreateWorkerWithDefaultFallback = this.$configuration.getWorkerFactory().createWorkerWithDefaultFallback(this.$context, this.$workerClassName, this.$workerParameters);
                if (listenableWorkerCreateWorkerWithDefaultFallback instanceof RemoteListenableWorker) {
                    dwa<ListenableWorker.Result> dwaVarStartRemoteWork = ((RemoteListenableWorker) listenableWorkerCreateWorkerWithDefaultFallback).startRemoteWork();
                    Intrinsics.checkNotNullExpressionValue(dwaVarStartRemoteWork, "worker.startRemoteWork()");
                    this.label = 1;
                    obj = WorkerWrapperKt.awaitWithin(dwaVarStartRemoteWork, listenableWorkerCreateWorkerWithDefaultFallback, this);
                } else {
                    dwa<ListenableWorker.Result> dwaVarStartWork = listenableWorkerCreateWorkerWithDefaultFallback.startWork();
                    Intrinsics.checkNotNullExpressionValue(dwaVarStartWork, "worker.startWork()");
                    this.label = 2;
                    obj = WorkerWrapperKt.awaitWithin(dwaVarStartWork, listenableWorkerCreateWorkerWithDefaultFallback, this);
                }
                return coroutine_suspended;
            } catch (Throwable th) {
                final Consumer<WorkerExceptionInfo> workerInitializationExceptionHandler = this.$configuration.getWorkerInitializationExceptionHandler();
                if (workerInitializationExceptionHandler != null) {
                    TaskExecutor taskExecutor = this.$taskExecutor;
                    final String str = this.$workerClassName;
                    final WorkerParameters workerParameters = this.$workerParameters;
                    taskExecutor.executeOnTaskThread(new Runnable() { // from class: androidx.work.multiprocess.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            RemoteWorkerWrapperKt$executeRemoteWorker$future$1.invokeSuspend$lambda$1$lambda$0(workerInitializationExceptionHandler, str, workerParameters, th);
                        }
                    });
                }
                throw th;
            }
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            result = (ListenableWorker.Result) obj;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            result = (ListenableWorker.Result) obj;
        }
        Intrinsics.checkNotNullExpressionValue(result, "when (worker) {\n        …ated worker\n            }");
        return result;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ListenableWorker.Result> continuation) {
        return ((RemoteWorkerWrapperKt$executeRemoteWorker$future$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
