package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.base.download.resource.DownloadConfig;
import com.heytap.health.base.download.resource.ResourceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\n\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/nio;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "loadAfterDownload", "Lcom/oplus/aiunit/vision/ocd;", "Lkotlin/jvm/internal/EnhancedNullability;", "b", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Z)Lcom/oplus/aiunit/vision/ocd;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class nio {

    @NotNull
    public static final nio a = new nio();

    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"com/oplus/aiunit/vision/nio$a", "Lcom/oplus/aiunit/vision/bk6;", "", "progress", "", "k4", "(F)V", "", "Lcom/heytap/health/base/download/resource/ResourceBean;", "resourceBeanList", "", "isActionValid", "f5", "(Ljava/util/List;Z)V", "", "errorMessage", "onFail", "(Ljava/lang/String;)V", "resourceBean", "T4", "(Lcom/heytap/health/base/download/resource/ResourceBean;)Z", "Lcom/heytap/health/base/download/resource/DownloadConfig;", "K7", "()Lcom/heytap/health/base/download/resource/DownloadConfig;", "A7", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements bk6 {
        public final /* synthetic */ boolean i;
        public final /* synthetic */ add<Boolean> j;
        public final /* synthetic */ String k;

        public a(boolean z, add<Boolean> addVar, String str) {
            this.i = z;
            this.j = addVar;
            this.k = str;
        }

        @Override // com.oplus.aiunit.vision.bk6
        public void A7() {
        }

        @Override // com.oplus.aiunit.vision.bk6
        public DownloadConfig K7() {
            return new DownloadConfig(false, this.k, "");
        }

        @Override // com.oplus.aiunit.vision.bk6
        public boolean T4(ResourceBean resourceBean) {
            Intrinsics.checkNotNullParameter(resourceBean, "resourceBean");
            hnp.a("VideoResDownloadUtil", "shouldUpdate resourceBean " + resourceBean);
            return !TextUtils.equals(resourceBean.getResPackageMd5(), dse.c(this.k, ""));
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void f5(List<? extends ResourceBean> resourceBeanList, boolean isActionValid) {
            hnp.a("VideoResDownloadUtil", "onSuccess resourceBeanList " + resourceBeanList + " isActionValid " + isActionValid);
            if (resourceBeanList != null) {
                String str = this.k;
                if (!resourceBeanList.isEmpty()) {
                    dse.e(resourceBeanList.get(0).getResPackageMd5(), str);
                }
            }
            if (this.i) {
                xio xioVar = xio.a;
                Context contextA = jf8.a();
                Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                String SO_DIR = trj.a;
                Intrinsics.checkNotNullExpressionValue(SO_DIR, "SO_DIR");
                xioVar.d(contextA, SO_DIR);
            }
            this.j.onNext(Boolean.valueOf(isActionValid));
            this.j.onComplete();
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void k4(float progress) {
            hnp.a("VideoResDownloadUtil", "downloadResource progress " + progress);
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void onFail(String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            hnp.a("VideoResDownloadUtil", "onFail errorMessage " + errorMessage);
            if (this.j.isDisposed()) {
                return;
            }
            this.j.onError(new Throwable("onFail downloadResource " + errorMessage));
        }
    }

    public static final void c(Proto.DeviceInfo deviceInfo, boolean z, add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        String str = trj.a() ? "resource_own_video_so_v8" : "resource_own_video_so_v7";
        HashMap<String, Object> mapB = rop.b(deviceInfo, str);
        Intrinsics.checkNotNull(mapB);
        mapB.put("deviceType", "0");
        gk6.g().f(new a(z, emitter, str), new ak6(trj.a, "own_video_so.zip", true, mapB));
    }

    @NotNull
    public final ocd<Boolean> b(@NotNull final Proto.DeviceInfo deviceInfo, final boolean loadAfterDownload) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        ocd<Boolean> ocdVarQ = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.mio
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                nio.c(deviceInfo, loadAfterDownload, addVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVarQ, "create(...)");
        return ocdVarQ;
    }
}
