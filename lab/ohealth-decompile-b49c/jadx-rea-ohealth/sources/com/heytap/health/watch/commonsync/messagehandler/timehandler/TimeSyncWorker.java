package com.heytap.health.watch.commonsync.messagehandler.timehandler;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.sdn;
import com.oplus.aiunit.vision.tdn;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/heytap/health/watch/commonsync/messagehandler/timehandler/TimeSyncWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$Result;", "doWork", "()Landroidx/work/ListenableWorker$Result;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TimeSyncWorker extends Worker {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/watch/commonsync/messagehandler/timehandler/TimeSyncWorker$a;", "", "<init>", "()V", "", "hasDevices", "", "b", "(Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "TAG", "Ljava/lang/String;", "", "INTERVAL_2H", "J", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.commonsync.messagehandler.timehandler.TimeSyncWorker$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            WorkManager.Companion companion = WorkManager.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            companion.getInstance(contextA).cancelAllWorkByTag("TimeHandlerWorker");
            PeriodicWorkRequest periodicWorkRequestBuild = new PeriodicWorkRequest.Builder((Class<? extends ListenableWorker>) TimeSyncWorker.class, 120L, TimeUnit.MINUTES).build();
            Context contextA2 = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA2, "getAppContext(...)");
            companion.getInstance(contextA2).enqueueUniquePeriodicWork("TimeHandlerWorker", ExistingPeriodicWorkPolicy.KEEP, periodicWorkRequestBuild);
            f2b.o("TimeHandlerWorker", "[startTimeInterval] --> WorkManager startTimeInterval finish");
        }

        public final void b(boolean hasDevices) {
            f2b.o("TimeHandlerWorker", "startTimeInterval: " + hasDevices);
            if (hasDevices) {
                a();
                return;
            }
            WorkManager.Companion companion = WorkManager.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            companion.getInstance(contextA).cancelAllWorkByTag("TimeHandlerWorker");
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeSyncWorker(@NotNull Context context, @NotNull WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
    }

    @Override // androidx.work.Worker
    @NotNull
    public ListenableWorker.Result doWork() {
        sdn sdnVarA = tdn.a();
        if (sdnVarA != null) {
            sdnVarA.h();
        }
        ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
        Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
        return resultSuccess;
    }
}
