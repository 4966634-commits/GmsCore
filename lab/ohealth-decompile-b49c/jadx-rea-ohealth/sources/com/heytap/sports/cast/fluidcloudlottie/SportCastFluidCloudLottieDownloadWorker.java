package com.heytap.sports.cast.fluidcloudlottie;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.base.download.resource.DownloadConfig;
import com.heytap.health.base.download.resource.ResourceBean;
import com.oplus.aiunit.vision.ak6;
import com.oplus.aiunit.vision.bk6;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gk6;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.w0k;
import com.oplus.aiunit.vision.x0k;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001#B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u000e2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/heytap/sports/cast/fluidcloudlottie/SportCastFluidCloudLottieDownloadWorker;", "Landroidx/work/Worker;", "Lcom/oplus/aiunit/vision/bk6;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", Constants.EXTRA_PARAMS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$Result;", "doWork", "()Landroidx/work/ListenableWorker$Result;", "", "progress", "", "k4", "(F)V", "", "Lcom/heytap/health/base/download/resource/ResourceBean;", "resourceBeanList", "", "isActionValid", "f5", "(Ljava/util/List;Z)V", "", "errorMessage", "onFail", "(Ljava/lang/String;)V", "Lcom/heytap/health/base/download/resource/DownloadConfig;", "K7", "()Lcom/heytap/health/base/download/resource/DownloadConfig;", "resourceBean", "T4", "(Lcom/heytap/health/base/download/resource/ResourceBean;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastFluidCloudLottieResManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastFluidCloudLottieResManager.kt\ncom/heytap/sports/cast/fluidcloudlottie/SportCastFluidCloudLottieDownloadWorker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,199:1\n1#2:200\n*E\n"})
/* loaded from: classes7.dex */
public final class SportCastFluidCloudLottieDownloadWorker extends Worker implements bk6 {
    public static final int j = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportCastFluidCloudLottieDownloadWorker(@NotNull Context context, @NotNull WorkerParameters params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.oplus.aiunit.vision.bk6
    @NotNull
    public DownloadConfig K7() {
        return new DownloadConfig(false, "sport_cast_fc_lottie", "");
    }

    @Override // com.oplus.aiunit.vision.bk6
    public boolean T4(@NotNull ResourceBean resourceBean) {
        Intrinsics.checkNotNullParameter(resourceBean, "resourceBean");
        w0k w0kVar = w0k.a;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        LocalDate localDateA = w0kVar.a(true, localDateNow);
        if (localDateA != null) {
            x0k.a.d(localDateA);
        }
        return w0kVar.e(x0k.a.a(), hnh.m("sport_cast_fc_lottie_sp").t("ResPackageMd5"), resourceBean.getResPackageMd5());
    }

    @Override // androidx.work.Worker
    @NotNull
    public ListenableWorker.Result doWork() {
        f2b.c("SportCastFcLottieWorker", "start download fluid-cloud lottie resource");
        HashMap map = new HashMap();
        map.put("os", 1);
        map.put("deviceType", 0);
        map.put("firmwareId", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        map.put("firmwareVersion", "OW20W3_11.A.43_0430_202108152021");
        map.put("materialType", "sport_cast_fc_lottie");
        gk6.g().f(this, new ak6(x0k.a.h().getPath(), "sport_cast_fc_lottie.zip", map));
        ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
        Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
        return resultSuccess;
    }

    @Override // com.oplus.aiunit.vision.ik6
    public void f5(@Nullable List<? extends ResourceBean> resourceBeanList, boolean isActionValid) {
        String resPackageMd5;
        List<? extends ResourceBean> list = resourceBeanList;
        if (list == null || list.isEmpty()) {
            resPackageMd5 = null;
        } else {
            resPackageMd5 = resourceBeanList.get(0).getResPackageMd5();
            if (resPackageMd5 != null && resPackageMd5.length() != 0) {
                hnh.m("sport_cast_fc_lottie_sp").B("ResPackageMd5", resPackageMd5);
            }
        }
        x0k x0kVar = x0k.a;
        x0kVar.i(false);
        f2b.c("SportCastFcLottieWorker", "download fluid-cloud lottie onSuccess md5=" + resPackageMd5);
        if (x0kVar.a()) {
            x0kVar.e();
        }
    }

    @Override // com.oplus.aiunit.vision.ik6
    public void k4(float progress) {
    }

    @Override // com.oplus.aiunit.vision.ik6
    public void onFail(@NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        x0k.a.i(false);
        f2b.c("SportCastFcLottieWorker", "download fluid-cloud lottie onFail: " + errorMessage);
    }
}
