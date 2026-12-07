package com.heytap.health.insight.service;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.Constraints;
import androidx.work.ExistingWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.insight.service.InsightQueryService;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import insight.IInsightQueryService;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0002\u000e\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/insight/service/InsightQueryService;", "Linsight/IInsightQueryService$Stub;", "<init>", "()V", "", "delay", "", "doQuery", "(J)V", "", "needDelay", "query", "(Z)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, InsightQueryService.WORKER_ID, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInsightQueryService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsightQueryService.kt\ncom/heytap/health/insight/service/InsightQueryService\n+ 2 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequestKt\n*L\n1#1,81:1\n105#2:82\n*S KotlinDebug\n*F\n+ 1 InsightQueryService.kt\ncom/heytap/health/insight/service/InsightQueryService\n*L\n50#1:82\n*E\n"})
/* loaded from: classes10.dex */
public final class InsightQueryService extends IInsightQueryService.Stub {
    private static final long QUERY_DELAY = 10;

    @NotNull
    private static final String TAG = "InsightService";

    @NotNull
    private static final String WORKER_ID = "InsightQueryWorker";
    public static final int $stable = 8;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/heytap/health/insight/service/InsightQueryService$InsightQueryWorker;", "Landroidx/work/Worker;", "context", "Landroid/content/Context;", Constants.EXTRA_PARAMS, "Landroidx/work/WorkerParameters;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InsightQueryWorker extends Worker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InsightQueryWorker(@NotNull Context context, @NotNull WorkerParameters params) {
            super(context, params);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // androidx.work.Worker
        @NotNull
        public ListenableWorker.Result doWork() {
            f2b.o(InsightQueryService.TAG, "QueryInsightWorker doWork");
            InsightDevSync.a.B();
            ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
            Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
            return resultSuccess;
        }
    }

    private final void doQuery(long delay) {
        f2b.o(TAG, "doQuery:" + Thread.currentThread().getName());
        Context contextA = jf8.a();
        Intrinsics.checkNotNull(contextA);
        if (c0f.h(contextA) && c0f.c(contextA)) {
            f2b.o(TAG, "is transport, mainProcess exist, do nothing");
            return;
        }
        Context contextA2 = jf8.a();
        OneTimeWorkRequest oneTimeWorkRequestBuild = new OneTimeWorkRequest.Builder((Class<? extends ListenableWorker>) InsightQueryWorker.class).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).setInitialDelay(delay, TimeUnit.MINUTES).build();
        WorkManager.Companion companion = WorkManager.INSTANCE;
        Intrinsics.checkNotNull(contextA2);
        final dwa<List<WorkInfo>> workInfosForUniqueWork = companion.getInstance(contextA2).getWorkInfosForUniqueWork(WORKER_ID);
        workInfosForUniqueWork.addListener(new Runnable() { // from class: com.oplus.aiunit.vision.iba
            @Override // java.lang.Runnable
            public final void run() {
                InsightQueryService.doQuery$lambda$0(workInfosForUniqueWork);
            }
        }, ContextCompat.getMainExecutor(contextA2));
        companion.getInstance(contextA2).enqueueUniqueWork(WORKER_ID, ExistingWorkPolicy.KEEP, oneTimeWorkRequestBuild);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doQuery$lambda$0(dwa dwaVar) {
        if (((List) dwaVar.get()).isEmpty()) {
            f2b.o(TAG, "doQuery query result is null");
            return;
        }
        f2b.o(TAG, "worker execute result:" + ((WorkInfo) ((List) dwaVar.get()).get(0)).getState());
    }

    @Override // insight.IInsightQueryService
    public void query(boolean needDelay) {
        f2b.o(TAG, "query needDelay:" + needDelay);
        doQuery(needDelay ? QUERY_DELAY : 0L);
    }
}
