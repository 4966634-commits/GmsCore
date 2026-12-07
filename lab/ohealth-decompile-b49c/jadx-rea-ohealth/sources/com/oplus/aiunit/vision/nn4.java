package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.oplus.aiunit.vision.kq4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J@\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0004\b\f\u0010\rJ8\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u0013\u0010\u0014J=\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/nn4;", "", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "request", "Lcom/oplus/aiunit/vision/kq4;", "rspType", "", "timeOut", "", "retry", TtmlNode.TAG_P, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/kp4;", "rspCallback", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kp4;Lcom/oplus/aiunit/vision/kq4;JI)V", "n", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kp4;Lcom/oplus/aiunit/vision/kq4;JI)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JI)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface nn4 {
    static /* synthetic */ Object b(nn4 nn4Var, String str, MessageEvent messageEvent, kq4 kq4Var, long j, int i, Continuation continuation, int i2, Object obj) throws DMCallException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMessageWithCoroutine");
        }
        if ((i2 & 4) != 0) {
            kq4Var = kq4.c.a;
        }
        kq4 kq4Var2 = kq4Var;
        if ((i2 & 8) != 0) {
            j = 5000;
        }
        long j2 = j;
        if ((i2 & 16) != 0) {
            i = 0;
        }
        return nn4Var.p(str, messageEvent, kq4Var2, j2, i, continuation);
    }

    static /* synthetic */ MessageEvent c(nn4 nn4Var, String str, MessageEvent messageEvent, kq4 kq4Var, long j, int i, int i2, Object obj) throws DMCallException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMessageWithThreadBlock");
        }
        if ((i2 & 4) != 0) {
            kq4Var = kq4.c.a;
        }
        kq4 kq4Var2 = kq4Var;
        if ((i2 & 8) != 0) {
            j = 5000;
        }
        long j2 = j;
        if ((i2 & 16) != 0) {
            i = 0;
        }
        return nn4Var.a(str, messageEvent, kq4Var2, j2, i);
    }

    static /* synthetic */ Object f(nn4 nn4Var, MessageEvent messageEvent, kq4 kq4Var, long j, int i, Continuation continuation, int i2, Object obj) throws DMCallException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMessageWithCoroutine");
        }
        if ((i2 & 2) != 0) {
            kq4Var = kq4.c.a;
        }
        kq4 kq4Var2 = kq4Var;
        if ((i2 & 4) != 0) {
            j = 5000;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return nn4Var.g(messageEvent, kq4Var2, j2, i, continuation);
    }

    static /* synthetic */ void m(nn4 nn4Var, String str, MessageEvent messageEvent, kp4 kp4Var, kq4 kq4Var, long j, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMessageWithCallback");
        }
        if ((i2 & 8) != 0) {
            kq4Var = kq4.c.a;
        }
        kq4 kq4Var2 = kq4Var;
        if ((i2 & 16) != 0) {
            j = 5000;
        }
        nn4Var.h(str, messageEvent, kp4Var, kq4Var2, j, (i2 & 32) != 0 ? 0 : i);
    }

    static /* synthetic */ void o(nn4 nn4Var, MessageEvent messageEvent, kp4 kp4Var, kq4 kq4Var, long j, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMessageWithCallback");
        }
        if ((i2 & 4) != 0) {
            kq4Var = kq4.c.a;
        }
        kq4 kq4Var2 = kq4Var;
        if ((i2 & 8) != 0) {
            j = 5000;
        }
        long j2 = j;
        if ((i2 & 16) != 0) {
            i = 0;
        }
        nn4Var.n(messageEvent, kp4Var, kq4Var2, j2, i);
    }

    @Nullable
    MessageEvent a(@NotNull String mac, @NotNull MessageEvent request, @NotNull kq4 rspType, long timeOut, int retry) throws DMCallException;

    @Deprecated(message = "please use mac function")
    @Nullable
    Object g(@NotNull MessageEvent messageEvent, @NotNull kq4 kq4Var, long j, int i, @NotNull Continuation<? super MessageEvent> continuation) throws DMCallException;

    void h(@NotNull String mac, @NotNull MessageEvent request, @NotNull kp4 rspCallback, @NotNull kq4 rspType, long timeOut, int retry);

    @Deprecated(message = "please use mac function")
    void n(@NotNull MessageEvent request, @NotNull kp4 rspCallback, @NotNull kq4 rspType, long timeOut, int retry);

    @Nullable
    Object p(@NotNull String str, @NotNull MessageEvent messageEvent, @NotNull kq4 kq4Var, long j, int i, @NotNull Continuation<? super MessageEvent> continuation) throws DMCallException;
}
