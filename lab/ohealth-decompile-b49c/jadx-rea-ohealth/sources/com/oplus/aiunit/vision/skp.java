package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/skp;", "Lcom/heytap/health/devicemanager/deviceability/DeviceModel;", "Lcom/oplus/aiunit/vision/qkp;", "", "model", "<init>", "(Ljava/lang/String;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class skp extends DeviceModel implements qkp {
    public skp(@Nullable String str) {
        super(str);
    }

    @Override // com.oplus.aiunit.vision.qkp
    public void K2(@NotNull Context context, @NotNull Proto.DeviceInfo deviceInfo, @NotNull String str, long j, @Nullable WatchFaceHomeCard.Item item) {
        super.K2(context, deviceInfo, str, j, item);
    }

    @Override // com.oplus.aiunit.vision.qkp
    public float T5() {
        return super.T5();
    }

    @Override // com.oplus.aiunit.vision.qkp
    public boolean V1() {
        return super.V1();
    }

    @Override // com.oplus.aiunit.vision.qkp
    public int b4(@NotNull Proto.ScreenType screenType) {
        return super.b4(screenType);
    }

    @Override // com.oplus.aiunit.vision.qkp
    public boolean k0(@NotNull String str) {
        return super.k0(str);
    }

    @Override // com.oplus.aiunit.vision.qkp
    public boolean q5() {
        return super.q5();
    }

    @Override // com.oplus.aiunit.vision.qkp
    public boolean r0() {
        return super.r0();
    }
}
