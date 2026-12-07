package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J:\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J2\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u0018\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJB\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096A¢\u0006\u0004\b\u001e\u0010\u001fJ:\u0010 \u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0097A¢\u0006\u0004\b \u0010!JH\u0010\"\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\"\u0010#J@\u0010$\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0097\u0001¢\u0006\u0004\b$\u0010%JB\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/on4;", "Lcom/oplus/aiunit/vision/nn4;", "Lcom/oplus/aiunit/vision/pn4;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "request", "Lcom/oplus/aiunit/vision/kq4;", "rspType", "", "timeOut", "", "retry", TtmlNode.TAG_P, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/kp4;", "rspCallback", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kp4;Lcom/oplus/aiunit/vision/kq4;JI)V", "n", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kp4;Lcom/oplus/aiunit/vision/kq4;JI)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JI)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/tq5;", "role", "d", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kp4;Lcom/oplus/aiunit/vision/kq4;JI)V", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kp4;Lcom/oplus/aiunit/vision/kq4;JI)V", "e", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JI)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class on4 implements nn4, pn4 {
    public final /* synthetic */ pn4 a = lo4.deviceMultiple.callApi;

    @Override // com.oplus.aiunit.vision.nn4
    @Nullable
    public MessageEvent a(@NotNull String mac, @NotNull MessageEvent request, @NotNull kq4 rspType, long timeOut, int retry) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rspType, "rspType");
        return e(tq5.c.b.d, mac, request, rspType, timeOut, retry);
    }

    @Override // com.oplus.aiunit.vision.pn4
    @Nullable
    public Object d(@NotNull tq5 tq5Var, @NotNull String str, @NotNull MessageEvent messageEvent, @NotNull kq4 kq4Var, long j, int i, @NotNull Continuation<? super MessageEvent> continuation) {
        return this.a.d(tq5Var, str, messageEvent, kq4Var, j, i, continuation);
    }

    @Override // com.oplus.aiunit.vision.pn4
    @Nullable
    public MessageEvent e(@NotNull tq5 role, @NotNull String mac, @NotNull MessageEvent request, @NotNull kq4 rspType, long timeOut, int retry) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rspType, "rspType");
        return this.a.e(role, mac, request, rspType, timeOut, retry);
    }

    @Override // com.oplus.aiunit.vision.nn4
    @Nullable
    public Object g(@NotNull MessageEvent messageEvent, @NotNull kq4 kq4Var, long j, int i, @NotNull Continuation<? super MessageEvent> continuation) {
        return k(tq5.c.b.d, messageEvent, kq4Var, j, i, continuation);
    }

    @Override // com.oplus.aiunit.vision.nn4
    public void h(@NotNull String mac, @NotNull MessageEvent request, @NotNull kp4 rspCallback, @NotNull kq4 rspType, long timeOut, int retry) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rspCallback, "rspCallback");
        Intrinsics.checkNotNullParameter(rspType, "rspType");
        i(tq5.c.b.d, mac, request, rspCallback, rspType, timeOut, retry);
    }

    @Override // com.oplus.aiunit.vision.pn4
    public void i(@NotNull tq5 role, @NotNull String mac, @NotNull MessageEvent request, @NotNull kp4 rspCallback, @NotNull kq4 rspType, long timeOut, int retry) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rspCallback, "rspCallback");
        Intrinsics.checkNotNullParameter(rspType, "rspType");
        this.a.i(role, mac, request, rspCallback, rspType, timeOut, retry);
    }

    @Override // com.oplus.aiunit.vision.pn4
    @Deprecated(message = "please use mac function")
    @Nullable
    public Object k(@NotNull tq5 tq5Var, @NotNull MessageEvent messageEvent, @NotNull kq4 kq4Var, long j, int i, @NotNull Continuation<? super MessageEvent> continuation) {
        return this.a.k(tq5Var, messageEvent, kq4Var, j, i, continuation);
    }

    @Override // com.oplus.aiunit.vision.pn4
    @Deprecated(message = "please use mac function")
    public void l(@NotNull tq5 role, @NotNull MessageEvent request, @NotNull kp4 rspCallback, @NotNull kq4 rspType, long timeOut, int retry) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rspCallback, "rspCallback");
        Intrinsics.checkNotNullParameter(rspType, "rspType");
        this.a.l(role, request, rspCallback, rspType, timeOut, retry);
    }

    @Override // com.oplus.aiunit.vision.nn4
    public void n(@NotNull MessageEvent request, @NotNull kp4 rspCallback, @NotNull kq4 rspType, long timeOut, int retry) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rspCallback, "rspCallback");
        Intrinsics.checkNotNullParameter(rspType, "rspType");
        l(tq5.c.b.d, request, rspCallback, rspType, timeOut, retry);
    }

    @Override // com.oplus.aiunit.vision.nn4
    @Nullable
    public Object p(@NotNull String str, @NotNull MessageEvent messageEvent, @NotNull kq4 kq4Var, long j, int i, @NotNull Continuation<? super MessageEvent> continuation) {
        return d(tq5.c.b.d, str, messageEvent, kq4Var, j, i, continuation);
    }
}
