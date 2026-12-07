package com.health.database.depend.work;

import android.content.Context;
import android.content.Intent;
import androidx.media3.session.MediaSessionService;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.api.ISportHealthDataAPI;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.option.DataSyncOption;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.jf8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/health/database/depend/work/UploadWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", Constants.EXTRA_PARAMS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$Result;", "doWork", "()Landroidx/work/ListenableWorker$Result;", "", "b", "()Z", "", "c", "()V", "depend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class UploadWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadWorker(@NotNull Context context, @NotNull WorkerParameters params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public final boolean b() {
        return Math.abs(System.currentTimeMillis() - h55.r(System.currentTimeMillis())) < MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS || Math.abs(System.currentTimeMillis() - h55.l(System.currentTimeMillis())) < MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS;
    }

    public final void c() {
        f2b.o("UploadWorker", "sendDbSyncAllBc");
        Intent intent = new Intent("ACTION_DB_SYNC_ALL");
        intent.setPackage(jf8.a().getPackageName());
        jf8.a().sendBroadcast(intent);
    }

    @Override // androidx.work.Worker
    @NotNull
    public ListenableWorker.Result doWork() {
        if (b()) {
            f2b.o("UploadWorker", "less 10 minutes near midnight");
            ListenableWorker.Result resultFailure = ListenableWorker.Result.failure();
            Intrinsics.checkNotNullExpressionValue(resultFailure, "failure(...)");
            return resultFailure;
        }
        ISportHealthDataAPI sportHealthDataAPI = SportHealthDataAPI.getInstance();
        DataSyncOption dataSyncOption = new DataSyncOption(0, 0, 0, 0, null, null, 0L, 127, null);
        dataSyncOption.setSyncAction(0);
        dataSyncOption.setSyncDataType(1000);
        sportHealthDataAPI.synCloud(dataSyncOption).c();
        f2b.o("UploadWorker", "upload data finish");
        c();
        ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
        Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
        return resultSuccess;
    }
}
