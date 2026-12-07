package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.operation.ecg.ECGService;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/sq6;", "", "<init>", "()V", "", "b", "()Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class sq6 {

    @NotNull
    public static final sq6 a = new sq6();

    public final boolean a() {
        if (lo4.managerApi.h() != null) {
            f2b.o("EcgDeviceSupportHelper", "hasBindDevice has connect");
            return true;
        }
        List<UserDeviceInfo> listQ4 = ECGService.q4();
        boolean z = listQ4 == null || listQ4.isEmpty();
        f2b.o("EcgDeviceSupportHelper", "hasBindDevice no connect but bind");
        return !z;
    }

    public final boolean b() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        return rq6.b(userDeviceInfoH != null ? userDeviceInfoH.getModel() : null).O();
    }
}
