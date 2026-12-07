package com.heytap.health.rpc.host;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.rpc.host.RpcMsgAPI;
import com.heytap.health.rpc.host.a;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u00142\u00020\u0001:\u0001\u0010B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u000f2\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/heytap/health/rpc/host/e;", "", "Lcom/heytap/health/rpc/host/IRpcMsgApi;", "api", "", "appId", "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "Lcom/heytap/health/rpc/host/a;", "processor", "<init>", "(Lcom/heytap/health/rpc/host/IRpcMsgApi;ILcom/heytap/health/rpc/RpcMsg;Lcom/heytap/health/rpc/host/a;)V", "Lcom/heytap/health/rpc/host/RpcMsgAPI$a;", "callback", "timeout", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/rpc/host/RpcMsgAPI$a;I)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "b", "(Ljava/lang/Exception;)V", "Lcom/heytap/health/rpc/host/IRpcMsgApi;", "I", "getAppId", "()I", "c", "Lcom/heytap/health/rpc/RpcMsg;", "getMsg", "()Lcom/heytap/health/rpc/RpcMsg;", "d", "Lcom/heytap/health/rpc/host/a;", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final IRpcMsgApi api;

    /* renamed from: b, reason: from kotlin metadata */
    public final int appId;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final RpcMsg msg;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final a processor;

    public e(@NotNull IRpcMsgApi api, int i, @NotNull RpcMsg msg, @NotNull a processor) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.api = api;
        this.appId = i;
        this.msg = msg;
        this.processor = processor;
    }

    public final void a(@NotNull RpcMsgAPI.a callback, int timeout) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.processor.g(new a.C0373a(new a.MsgTag(this.appId, this.msg.getMsgId()), callback, callback, Integer.valueOf(timeout)));
        try {
            this.api.sendMsg(this.appId, this.msg);
        } catch (Exception e) {
            b(e);
            this.processor.e(this.msg.getMsgId(), false);
        }
    }

    public final void b(Exception e) {
        f2b.g("RpcLog-RpcRequest", "Send msg exception, e=" + e);
    }
}
