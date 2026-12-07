package com.heytap.sports.netresources;

import android.content.Context;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.Constraints;
import androidx.work.ExistingWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.download.resource.DownloadConfig;
import com.heytap.health.base.download.resource.ResourceBean;
import com.heytap.health.sport.netresouces.INetResourcesDownloadService;
import com.oplus.aiunit.vision.ak6;
import com.oplus.aiunit.vision.bk6;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gk6;
import com.oplus.aiunit.vision.hnh;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sports/net/resources/download/service")
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0002\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/heytap/sports/netresources/NetResourcesDownloadService;", "Lcom/heytap/health/sport/netresouces/INetResourcesDownloadService;", "<init>", "()V", "", "Z0", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "FatMaxFlameAnimWork", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class NetResourcesDownloadService implements INetResourcesDownloadService {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int k = 8;
    public static volatile boolean l;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Context context;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u000e2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/heytap/sports/netresources/NetResourcesDownloadService$FatMaxFlameAnimWork;", "Landroidx/work/Worker;", "Lcom/oplus/aiunit/vision/bk6;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$Result;", "doWork", "()Landroidx/work/ListenableWorker$Result;", "", "progress", "", "k4", "(F)V", "", "Lcom/heytap/health/base/download/resource/ResourceBean;", "resourceBeanList", "", "isActionValid", "f5", "(Ljava/util/List;Z)V", "", "errorMessage", "onFail", "(Ljava/lang/String;)V", "A7", "()V", "onStopped", "Lcom/heytap/health/base/download/resource/DownloadConfig;", "K7", "()Lcom/heytap/health/base/download/resource/DownloadConfig;", "resourceBean", "T4", "(Lcom/heytap/health/base/download/resource/ResourceBean;)Z", "Ljava/util/concurrent/CountDownLatch;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/concurrent/CountDownLatch;", "completion", "j", "Landroidx/work/ListenableWorker$Result;", "callbackResult", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FatMaxFlameAnimWork extends Worker implements bk6 {

        /* renamed from: i, reason: from kotlin metadata */
        @Nullable
        public CountDownLatch completion;

        /* renamed from: j, reason: from kotlin metadata */
        @Nullable
        public volatile ListenableWorker.Result callbackResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FatMaxFlameAnimWork(@NotNull Context context, @NotNull WorkerParameters workerParams) {
            super(context, workerParams);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        }

        @Override // com.oplus.aiunit.vision.bk6
        public void A7() {
            this.callbackResult = ListenableWorker.Result.retry();
            NetResourcesDownloadService.INSTANCE.d();
            CountDownLatch countDownLatch = this.completion;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }

        @Override // com.oplus.aiunit.vision.bk6
        @NotNull
        public DownloadConfig K7() {
            return new DownloadConfig(false, "sports_record_fat_max_flame_anim", "");
        }

        @Override // com.oplus.aiunit.vision.bk6
        public boolean T4(@NotNull ResourceBean resourceBean) {
            String strT;
            Intrinsics.checkNotNullParameter(resourceBean, "resourceBean");
            Companion companion = NetResourcesDownloadService.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            if (!companion.c(applicationContext) || (strT = hnh.m("sport_fat_max_flame_anim_sp").t("ResPackageMd5")) == null || strT.length() == 0 || TextUtils.isEmpty(resourceBean.getResPackageMd5())) {
                return true;
            }
            return !Intrinsics.areEqual(strT, resourceBean.getResPackageMd5());
        }

        @Override // androidx.work.Worker
        @NotNull
        public ListenableWorker.Result doWork() {
            f2b.c("NetResDownloadService", "do download fat max flame anim resource");
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.completion = countDownLatch;
            HashMap map = new HashMap();
            map.put("os", 1);
            map.put("deviceType", 0);
            map.put("firmwareId", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
            map.put("firmwareVersion", "OW20W3_11.A.43_0430_202108152021");
            map.put("materialType", "sports_record_fat_max_flame_anim");
            INetResourcesDownloadService.Companion companion = INetResourcesDownloadService.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            try {
                gk6.g().f(this, new ak6(companion.a(applicationContext), "temp.zip", map));
                while (!countDownLatch.await(1L, TimeUnit.SECONDS)) {
                    try {
                        if (isStopped()) {
                            NetResourcesDownloadService.INSTANCE.d();
                            ListenableWorker.Result resultRetry = ListenableWorker.Result.retry();
                            Intrinsics.checkNotNullExpressionValue(resultRetry, "retry(...)");
                            return resultRetry;
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        NetResourcesDownloadService.INSTANCE.d();
                        ListenableWorker.Result resultRetry2 = ListenableWorker.Result.retry();
                        Intrinsics.checkNotNullExpressionValue(resultRetry2, "retry(...)");
                        return resultRetry2;
                    }
                }
                ListenableWorker.Result result = this.callbackResult;
                if (result != null) {
                    return result;
                }
                ListenableWorker.Result resultRetry3 = ListenableWorker.Result.retry();
                Intrinsics.checkNotNullExpressionValue(resultRetry3, "retry(...)");
                return resultRetry3;
            } catch (Throwable th) {
                NetResourcesDownloadService.INSTANCE.d();
                f2b.h("NetResDownloadService", "start fat max flame anim download failed", th);
                ListenableWorker.Result resultRetry4 = ListenableWorker.Result.retry();
                Intrinsics.checkNotNullExpressionValue(resultRetry4, "retry(...)");
                return resultRetry4;
            }
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void f5(@Nullable List<? extends ResourceBean> resourceBeanList, boolean isActionValid) {
            String resPackageMd5;
            try {
                Companion companion = NetResourcesDownloadService.INSTANCE;
                Context applicationContext = getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                if (!companion.c(applicationContext)) {
                    f2b.v("NetResDownloadService", "download callback succeeded without flame anim resource");
                    this.callbackResult = ListenableWorker.Result.retry();
                    companion.d();
                    CountDownLatch countDownLatch = this.completion;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
                List<? extends ResourceBean> list = resourceBeanList;
                if (list == null || list.isEmpty()) {
                    resPackageMd5 = null;
                } else {
                    resPackageMd5 = resourceBeanList.get(0).getResPackageMd5();
                    if (!TextUtils.isEmpty(resPackageMd5)) {
                        hnh.m("sport_fat_max_flame_anim_sp").B("ResPackageMd5", resPackageMd5);
                    }
                }
                this.callbackResult = ListenableWorker.Result.success();
                f2b.c("NetResDownloadService", "do download fat max flame anim:onSuccess() " + resPackageMd5);
                companion.d();
                CountDownLatch countDownLatch2 = this.completion;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
            } catch (Throwable th) {
                try {
                    f2b.h("NetResDownloadService", "persist fat max flame anim state failed", th);
                    this.callbackResult = ListenableWorker.Result.retry();
                } finally {
                    NetResourcesDownloadService.INSTANCE.d();
                    CountDownLatch countDownLatch3 = this.completion;
                    if (countDownLatch3 != null) {
                        countDownLatch3.countDown();
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void k4(float progress) {
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void onFail(@Nullable String errorMessage) {
            this.callbackResult = ListenableWorker.Result.retry();
            NetResourcesDownloadService.INSTANCE.d();
            CountDownLatch countDownLatch = this.completion;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            f2b.c("NetResDownloadService", "do download fat max flame anim:onFail(err):" + errorMessage);
        }

        @Override // androidx.work.ListenableWorker
        public void onStopped() {
            NetResourcesDownloadService.INSTANCE.d();
            CountDownLatch countDownLatch = this.completion;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            super.onStopped();
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0016\u0010\u0012\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/netresources/NetResourcesDownloadService$a;", "", "<init>", "()V", "", "d", "Landroid/content/Context;", "context", "", "c", "(Landroid/content/Context;)Z", "", "TAG", "Ljava/lang/String;", "SP_NAME", "SP_KEY_MD5", "TEMP_ZIP", "UNIQUE_WORK_NAME", "fatMaxFlameTaskBuild", "Z", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.netresources.NetResourcesDownloadService$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean c(Context context) {
            String[] list;
            File file = new File(INetResourcesDownloadService.INSTANCE.a(context));
            f2b.c("NetResDownloadService", "checkFatMaxAnimResourceExists:" + file.getPath());
            if (file.exists() && (list = file.list()) != null) {
                if (!(list.length == 0)) {
                    String string = Arrays.toString(list);
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    f2b.c("NetResDownloadService", "checkFatMaxAnimResourceExists:" + string);
                    return true;
                }
            }
            return false;
        }

        public final void d() {
            NetResourcesDownloadService.l = false;
        }

        public Companion() {
        }
    }

    @Override // com.heytap.health.sport.netresouces.INetResourcesDownloadService
    public void Z0() {
        Context context = this.context;
        if (context == null) {
            return;
        }
        synchronized (NetResourcesDownloadService.class) {
            if (l) {
                return;
            }
            l = true;
            try {
                WorkManager.INSTANCE.getInstance(context).enqueueUniqueWork("sport_fat_max_flame_anim", ExistingWorkPolicy.KEEP, new OneTimeWorkRequest.Builder((Class<? extends ListenableWorker>) FatMaxFlameAnimWork.class).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).setRequiresStorageNotLow(true).build()).build());
            } catch (Throwable th) {
                l = false;
                f2b.h("NetResDownloadService", "enqueue fat max flame anim download failed", th);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context.getApplicationContext();
    }
}
