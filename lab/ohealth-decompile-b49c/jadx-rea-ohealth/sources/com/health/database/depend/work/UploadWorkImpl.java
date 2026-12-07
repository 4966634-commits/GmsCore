package com.health.database.depend.work;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.Constraints;
import androidx.work.ExistingWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import com.health.database.depend.IUploadWork;
import com.health.database.depend.work.UploadWorkImpl;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003¨\u0006\t"}, d2 = {"Lcom/health/database/depend/work/UploadWorkImpl;", "Lcom/health/database/depend/IUploadWork$Stub;", "<init>", "()V", "", "work", NotificationCompat.CATEGORY_CALL, "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "depend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUploadWorkImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UploadWorkImpl.kt\ncom/health/database/depend/work/UploadWorkImpl\n+ 2 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequestKt\n*L\n1#1,104:1\n105#2:105\n*S KotlinDebug\n*F\n+ 1 UploadWorkImpl.kt\ncom/health/database/depend/work/UploadWorkImpl\n*L\n54#1:105\n*E\n"})
/* loaded from: classes9.dex */
public final class UploadWorkImpl extends IUploadWork.Stub {

    @NotNull
    public static final String API_PATH_UPLOAD_DATA = "upload_data_provider_path";

    @NotNull
    private static final String TAG = "UploadWorkImpl";

    @NotNull
    private static final String WORKER_TAG = "UPLOAD_DB_DATA";

    private final void work() {
        Context contextA = jf8.a();
        Constraints constraintsBuild = new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build();
        final int iRandom = RangesKt.random(new IntRange(1, 60), Random.INSTANCE);
        OneTimeWorkRequest oneTimeWorkRequestBuild = new OneTimeWorkRequest.Builder((Class<? extends ListenableWorker>) UploadWorker.class).setConstraints(constraintsBuild).setInitialDelay(iRandom, TimeUnit.MINUTES).build();
        WorkManager.Companion companion = WorkManager.INSTANCE;
        Intrinsics.checkNotNull(contextA);
        final dwa<List<WorkInfo>> workInfosForUniqueWork = companion.getInstance(contextA).getWorkInfosForUniqueWork(WORKER_TAG);
        f2b.o(TAG, "worker start ");
        workInfosForUniqueWork.addListener(new Runnable() { // from class: com.oplus.aiunit.vision.l3o
            @Override // java.lang.Runnable
            public final void run() {
                UploadWorkImpl.work$lambda$0(workInfosForUniqueWork, iRandom);
            }
        }, ContextCompat.getMainExecutor(contextA));
        companion.getInstance(contextA).enqueueUniqueWork(WORKER_TAG, ExistingWorkPolicy.KEEP, oneTimeWorkRequestBuild);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void work$lambda$0(dwa dwaVar, int i) {
        if (((List) dwaVar.get()).isEmpty()) {
            return;
        }
        WorkInfo.State state = ((WorkInfo) ((List) dwaVar.get()).get(0)).getState();
        f2b.o(TAG, "last worker state:" + state);
        if (state.compareTo(WorkInfo.State.SUCCEEDED) >= 0) {
            f2b.o(TAG, "enqueue work with delay minutes:" + i);
        }
    }

    @Override // com.health.database.depend.IUploadWork
    public void call() {
        work();
    }
}
