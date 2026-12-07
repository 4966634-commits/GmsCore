package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sleep.formula.formula.DeviceMsgBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\fJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\fJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\fJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\fJ\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/gkj;", "", "<init>", "()V", "Lcom/heytap/health/sleep/formula/formula/DeviceMsgBean;", "deviceMsgBean", "", "hasOsaData", "", "d", "(Lcom/heytap/health/sleep/formula/formula/DeviceMsgBean;Z)V", "e", "(Lcom/heytap/health/sleep/formula/formula/DeviceMsgBean;)V", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class gkj {
    public final void a(@NotNull DeviceMsgBean deviceMsgBean) {
        Intrinsics.checkNotNullParameter(deviceMsgBean, "deviceMsgBean");
        deviceMsgBean.deviceType = 2;
        deviceMsgBean.generation = 1;
    }

    public final void b(@NotNull DeviceMsgBean deviceMsgBean) {
        Intrinsics.checkNotNullParameter(deviceMsgBean, "deviceMsgBean");
        deviceMsgBean.deviceType = 2;
        deviceMsgBean.generation = 2;
    }

    public final void c(@NotNull DeviceMsgBean deviceMsgBean) {
        Intrinsics.checkNotNullParameter(deviceMsgBean, "deviceMsgBean");
        deviceMsgBean.deviceType = 3;
        deviceMsgBean.generation = 1;
    }

    public final void d(@NotNull DeviceMsgBean deviceMsgBean, boolean hasOsaData) {
        Intrinsics.checkNotNullParameter(deviceMsgBean, "deviceMsgBean");
        deviceMsgBean.deviceType = 6;
        deviceMsgBean.generation = hasOsaData ? 2 : 1;
    }

    public final void e(@NotNull DeviceMsgBean deviceMsgBean) {
        Intrinsics.checkNotNullParameter(deviceMsgBean, "deviceMsgBean");
        deviceMsgBean.deviceType = 1;
        deviceMsgBean.generation = 1;
    }

    public final void f(@NotNull DeviceMsgBean deviceMsgBean) {
        Intrinsics.checkNotNullParameter(deviceMsgBean, "deviceMsgBean");
        deviceMsgBean.deviceType = 1;
        deviceMsgBean.generation = 2;
    }

    public final void g(@NotNull DeviceMsgBean deviceMsgBean) {
        Intrinsics.checkNotNullParameter(deviceMsgBean, "deviceMsgBean");
        deviceMsgBean.deviceType = 1;
        deviceMsgBean.generation = 3;
    }

    public final void h(@NotNull DeviceMsgBean deviceMsgBean) {
        Intrinsics.checkNotNullParameter(deviceMsgBean, "deviceMsgBean");
        deviceMsgBean.deviceType = 1;
        deviceMsgBean.generation = 4;
    }

    public final void i(@NotNull DeviceMsgBean deviceMsgBean) {
        Intrinsics.checkNotNullParameter(deviceMsgBean, "deviceMsgBean");
        deviceMsgBean.deviceType = 4;
        deviceMsgBean.generation = 1;
    }

    public final void j(@NotNull DeviceMsgBean deviceMsgBean) {
        Intrinsics.checkNotNullParameter(deviceMsgBean, "deviceMsgBean");
        deviceMsgBean.deviceType = 5;
        deviceMsgBean.generation = 1;
    }
}
