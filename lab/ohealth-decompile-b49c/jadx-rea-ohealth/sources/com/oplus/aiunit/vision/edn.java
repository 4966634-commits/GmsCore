package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.wearable.devicemanager.bean.SyncCommonProto;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/edn;", "Lcom/oplus/aiunit/vision/uv5;", "Lcom/oplus/aiunit/vision/cdn;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfo", "<init>", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class edn extends uv5 implements cdn {
    public edn(@Nullable UserDeviceInfo userDeviceInfo) {
        super(userDeviceInfo);
    }

    @Override // com.oplus.aiunit.vision.cdn
    @NotNull
    public SyncCommonProto.TimeInfo.Builder O3(@NotNull SyncCommonProto.TimeInfo.Builder builder) {
        return super.O3(builder);
    }

    @Override // com.oplus.aiunit.vision.ddn
    public boolean r1() {
        return super.r1();
    }

    @Override // com.oplus.aiunit.vision.cdn
    public boolean y3() {
        return super.y3();
    }
}
