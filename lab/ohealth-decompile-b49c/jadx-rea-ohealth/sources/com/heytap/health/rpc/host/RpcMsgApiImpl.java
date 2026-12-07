package com.heytap.health.rpc.host;

import androidx.core.app.NotificationCompat;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.rpc.host.IRpcMsgApi;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/rpc/host/RpcMsgApiImpl;", "Lcom/heytap/health/rpc/host/IRpcMsgApi$Stub;", "<init>", "()V", "RPC_MSG_AIDL_API", "", "sendMsg", "", "appId", "", NotificationCompat.CATEGORY_MESSAGE, "Lcom/heytap/health/rpc/RpcMsg;", "addMsgListener", "listener", "Lcom/heytap/health/rpc/host/RpcMsgListener;", "removeMsgListener", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class RpcMsgApiImpl extends IRpcMsgApi.Stub {

    @NotNull
    public static final RpcMsgApiImpl INSTANCE = new RpcMsgApiImpl();

    @NotNull
    public static final String RPC_MSG_AIDL_API = "rpc_msg_aidl_api";

    private RpcMsgApiImpl() {
    }

    @Override // com.heytap.health.rpc.host.IRpcMsgApi
    public void addMsgListener(@Nullable RpcMsgListener listener) {
        if (listener == null) {
            return;
        }
        d.a.e(listener);
    }

    @Override // com.heytap.health.rpc.host.IRpcMsgApi
    public void removeMsgListener(@Nullable RpcMsgListener listener) {
        if (listener == null) {
            return;
        }
        d.a.l(listener);
    }

    @Override // com.heytap.health.rpc.host.IRpcMsgApi
    public void sendMsg(int appId, @Nullable RpcMsg msg) {
        if (msg == null) {
            return;
        }
        d.a.m(appId, msg);
    }
}
