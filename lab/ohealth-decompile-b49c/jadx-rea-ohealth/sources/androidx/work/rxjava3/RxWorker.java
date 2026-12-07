package androidx.work.rxjava3;

import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.work.Data;
import androidx.work.ForegroundInfo;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.utils.SynchronousExecutor;
import androidx.work.rxjava3.RxWorker;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.sk3;
import io.reactivex.rxjava3.disposables.a;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public abstract class RxWorker extends ListenableWorker {
    static final Executor INSTANT_EXECUTOR = new SynchronousExecutor();

    public RxWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static /* synthetic */ Object b(RxWorker rxWorker, lki lkiVar, final CallbackToFutureAdapter.Completer completer) {
        lkiVar.y(rxWorker.getBackgroundScheduler()).t(mqh.c(rxWorker.getTaskExecutor().getSerialTaskExecutor(), true, true)).a(new eli<T>() { // from class: androidx.work.rxjava3.RxWorker.1
            @Override // com.oplus.aiunit.vision.eli
            public void onError(Throwable th) {
                completer.setException(th);
            }

            @Override // com.oplus.aiunit.vision.eli
            public void onSubscribe(final a aVar) {
                CallbackToFutureAdapter.Completer completer2 = completer;
                Objects.requireNonNull(aVar);
                completer2.addCancellationListener(new Runnable() { // from class: com.oplus.aiunit.vision.xfh
                    @Override // java.lang.Runnable
                    public final void run() {
                        aVar.dispose();
                    }
                }, RxWorker.INSTANT_EXECUTOR);
            }

            @Override // com.oplus.aiunit.vision.eli
            public void onSuccess(T t) {
                completer.set(t);
            }
        });
        return "converted single to future";
    }

    private <T> dwa<T> convert(final lki<T> lkiVar) {
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: com.oplus.aiunit.vision.wfh
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return RxWorker.b(this.a, lkiVar, completer);
            }
        });
    }

    @NonNull
    @MainThread
    public abstract lki<ListenableWorker.Result> createWork();

    @NonNull
    public fqh getBackgroundScheduler() {
        return mqh.c(getBackgroundExecutor(), true, true);
    }

    @NonNull
    public lki<ForegroundInfo> getForegroundInfo() {
        return lki.m(new IllegalStateException("Expedited WorkRequests require a RxWorker to provide an implementation for `getForegroundInfo()`"));
    }

    @Override // androidx.work.ListenableWorker
    @NonNull
    public dwa<ForegroundInfo> getForegroundInfoAsync() {
        return convert(getForegroundInfo());
    }

    @NonNull
    public final sk3 setCompletableProgress(@NonNull Data data) {
        return sk3.g(setProgressAsync(data));
    }

    @NonNull
    public final sk3 setForeground(@NonNull ForegroundInfo foregroundInfo) {
        return sk3.g(setForegroundAsync(foregroundInfo));
    }

    @Override // androidx.work.ListenableWorker
    @NonNull
    public final dwa<ListenableWorker.Result> startWork() {
        return convert(createWork());
    }
}
