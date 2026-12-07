package com.oplus.aiunit.vision;

import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.call.CallException;
import com.oplus.aiunit.vision.h2h;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J@\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0004\b\f\u0010\rJE\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u0011\u0010\u0012J=\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u0013\u0010\u0014J?\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/eo2;", "", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "request", "Lcom/oplus/aiunit/vision/h2h;", "rspType", "", "timeOut", "", "retry", "g", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/h2h;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/a5c;", "rspCallback", "", "d", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/a5c;Lcom/oplus/aiunit/vision/h2h;JI)V", "f", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/a5c;Lcom/oplus/aiunit/vision/h2h;JI)V", "b", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/h2h;JI)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface eo2 {
    static /* synthetic */ void a(eo2 eo2Var, MessageEvent messageEvent, a5c a5cVar, h2h h2hVar, long j, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMessageWithCallback");
        }
        if ((i2 & 4) != 0) {
            h2hVar = h2h.c.a;
        }
        h2h h2hVar2 = h2hVar;
        if ((i2 & 8) != 0) {
            j = 5000;
        }
        long j2 = j;
        if ((i2 & 16) != 0) {
            i = 0;
        }
        eo2Var.f(messageEvent, a5cVar, h2hVar2, j2, i);
    }

    static /* synthetic */ void c(eo2 eo2Var, String str, MessageEvent messageEvent, a5c a5cVar, h2h h2hVar, long j, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMessageWithCallback");
        }
        if ((i2 & 8) != 0) {
            h2hVar = h2h.c.a;
        }
        h2h h2hVar2 = h2hVar;
        if ((i2 & 16) != 0) {
            j = 5000;
        }
        eo2Var.d(str, messageEvent, a5cVar, h2hVar2, j, (i2 & 32) != 0 ? 0 : i);
    }

    static /* synthetic */ Object e(eo2 eo2Var, String str, MessageEvent messageEvent, h2h h2hVar, long j, int i, Continuation continuation, int i2, Object obj) throws CallException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMessageWithCoroutine");
        }
        if ((i2 & 4) != 0) {
            h2hVar = h2h.c.a;
        }
        h2h h2hVar2 = h2hVar;
        if ((i2 & 8) != 0) {
            j = 5000;
        }
        long j2 = j;
        if ((i2 & 16) != 0) {
            i = 0;
        }
        return eo2Var.g(str, messageEvent, h2hVar2, j2, i, continuation);
    }

    @Nullable
    MessageEvent b(@NotNull String mac, @NotNull MessageEvent request, @NotNull h2h rspType, long timeOut, int retry) throws CallException;

    void d(@NotNull String mac, @NotNull MessageEvent request, @NotNull a5c rspCallback, @NotNull h2h rspType, long timeOut, int retry);

    @Deprecated(message = "please use mac function")
    void f(@NotNull MessageEvent request, @NotNull a5c rspCallback, @NotNull h2h rspType, long timeOut, int retry);

    @Nullable
    Object g(@NotNull String str, @NotNull MessageEvent messageEvent, @NotNull h2h h2hVar, long j, int i, @NotNull Continuation<? super MessageEvent> continuation) throws CallException;
}
