package com.oplus.aiunit.vision;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\r\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/b0n;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lcom/oplus/aiunit/vision/ocd;", "", "Lkotlin/jvm/internal/EnhancedNullability;", "b", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/oplus/aiunit/vision/ocd;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class b0n {

    @NotNull
    public static final b0n a = new b0n();

    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"com/oplus/aiunit/vision/b0n$a", "Lcom/oplus/aiunit/vision/bk6;", "", "progress", "", "k4", "(F)V", "", "Lcom/heytap/health/base/download/resource/ResourceBean;", "resourceBeanList", "", "isActionValid", "f5", "(Ljava/util/List;Z)V", "", "errorMessage", "onFail", "(Ljava/lang/String;)V", "resourceBean", "T4", "(Lcom/heytap/health/base/download/resource/ResourceBean;)Z", "Lcom/heytap/health/base/download/resource/DownloadConfig;", "K7", "()Lcom/heytap/health/base/download/resource/DownloadConfig;", "A7", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements bk6 {
        public final /* synthetic */ add<Boolean> i;
        public final /* synthetic */ String j;
        public final /* synthetic */ String k;

        public a(add<Boolean> addVar, String str, String str2) {
            this.i = addVar;
            this.j = str;
            this.k = str2;
        }

        @Override // com.oplus.aiunit.vision.bk6
        public void A7() {
        }

        @Override // com.oplus.aiunit.vision.bk6
        public DownloadConfig K7() {
            return new DownloadConfig(false, this.j + this.k, "");
        }

        @Override // com.oplus.aiunit.vision.bk6
        public boolean T4(ResourceBean resourceBean) {
            Intrinsics.checkNotNullParameter(resourceBean, "resourceBean");
            hnp.a("TemplateSampleDownloadUtil", "shouldUpdate resourceBean " + resourceBean);
            return !TextUtils.equals(resourceBean.getResPackageMd5(), dse.b(this.j, this.k, ""));
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void f5(List<? extends ResourceBean> resourceBeanList, boolean isActionValid) {
            hnp.a("TemplateSampleDownloadUtil", "onSuccess resourceBeanList " + resourceBeanList + " isActionValid " + isActionValid);
            if (resourceBeanList != null) {
                dse.d(this.j, resourceBeanList.get(0).getResPackageMd5(), this.k);
            }
            this.i.onNext(Boolean.valueOf(isActionValid));
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void k4(float progress) {
            hnp.a("TemplateSampleDownloadUtil", "downloadResource progress " + progress);
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void onFail(String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            hnp.a("TemplateSampleDownloadUtil", "onFail errorMessage " + errorMessage);
            if (this.i.isDisposed()) {
                return;
            }
            this.i.onError(new Throwable("onFail downloadResource " + errorMessage));
        }
    }

    public static final void c(Proto.DeviceInfo deviceInfo, add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        String deviceMac = deviceInfo.getDeviceMac();
        String strB5 = tkp.a(deviceMac).B5();
        Intrinsics.checkNotNullExpressionValue(strB5, "getDeviceDirRoot(...)");
        HashMap<String, Object> mapB = rop.b(deviceInfo, "template_default_demo");
        String strH = new ufl(strB5).H();
        Intrinsics.checkNotNullExpressionValue(strH, "getTemplateSampleDirPath(...)");
        gk6.g().f(new a(emitter, deviceMac, "template_default_demo"), new ak6(strH, "temp.zip", true, mapB));
    }

    @NotNull
    public final ocd<Boolean> b(@NotNull final Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        ocd<Boolean> ocdVarQ = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.a0n
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                b0n.c(deviceInfo, addVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVarQ, "create(...)");
        return ocdVarQ;
    }
}
