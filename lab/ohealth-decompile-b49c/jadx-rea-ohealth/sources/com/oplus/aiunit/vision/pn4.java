package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.oplus.aiunit.vision.kq4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001JH\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH¦@¢\u0006\u0004\b\u000e\u0010\u000fJ@\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u0015\u0010\u0016JE\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u0017\u0010\u0018JG\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/pn4;", "", "Lcom/oplus/aiunit/vision/tq5;", "role", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "request", "Lcom/oplus/aiunit/vision/kq4;", "rspType", "", "timeOut", "", "retry", "d", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/kp4;", "rspCallback", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kp4;Lcom/oplus/aiunit/vision/kq4;JI)V", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kp4;Lcom/oplus/aiunit/vision/kq4;JI)V", "e", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JI)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface pn4 {
    static /* synthetic */ void j(pn4 pn4Var, tq5 tq5Var, String str, MessageEvent messageEvent, kp4 kp4Var, kq4 kq4Var, long j, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMessageWithCallback");
        }
        if ((i2 & 16) != 0) {
            kq4Var = kq4.c.a;
        }
        pn4Var.i(tq5Var, str, messageEvent, kp4Var, kq4Var, (i2 & 32) != 0 ? 5000L : j, (i2 & 64) != 0 ? 0 : i);
    }

    @Nullable
    Object d(@NotNull tq5 tq5Var, @NotNull String str, @NotNull MessageEvent messageEvent, @NotNull kq4 kq4Var, long j, int i, @NotNull Continuation<? super MessageEvent> continuation) throws DMCallException;

    @Nullable
    MessageEvent e(@NotNull tq5 role, @NotNull String mac, @NotNull MessageEvent request, @NotNull kq4 rspType, long timeOut, int retry) throws DMCallException;

    void i(@NotNull tq5 role, @NotNull String mac, @NotNull MessageEvent request, @NotNull kp4 rspCallback, @NotNull kq4 rspType, long timeOut, int retry);

    @Deprecated(message = "please use mac function")
    @Nullable
    Object k(@NotNull tq5 tq5Var, @NotNull MessageEvent messageEvent, @NotNull kq4 kq4Var, long j, int i, @NotNull Continuation<? super MessageEvent> continuation) throws DMCallException;

    @Deprecated(message = "please use mac function")
    void l(@NotNull tq5 role, @NotNull MessageEvent request, @NotNull kp4 rspCallback, @NotNull kq4 rspType, long timeOut, int retry);
}
