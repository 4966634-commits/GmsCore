package com.heytap.health.rpc.host;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteCallbackList;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.rpc.RpcMsg;
import com.oplus.aiunit.vision.e7h;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.qjc;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00170\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010&¨\u0006("}, d2 = {"Lcom/heytap/health/rpc/host/d;", "Lcom/oplus/aiunit/vision/qjc;", "<init>", "()V", "", "appId", "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "", CmcdData.OBJECT_TYPE_MANIFEST, "(ILcom/heytap/health/rpc/RpcMsg;)V", "f", "Lcom/heytap/health/rpc/host/RpcMsgListener;", "listener", "e", "(Lcom/heytap/health/rpc/host/RpcMsgListener;)V", CmcdData.STREAM_TYPE_LIVE, "msgId", "", "isSuccess", "b", "(IZ)V", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/rpc/d;", "j", "(I)Lcom/heytap/health/rpc/d;", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "threadNumber", "", "c", "Ljava/util/Map;", "apiMap", "Landroid/os/RemoteCallbackList;", "d", "Landroid/os/RemoteCallbackList;", "msgListeners", "Ljava/util/concurrent/ThreadPoolExecutor;", "Ljava/util/concurrent/ThreadPoolExecutor;", "msgExecutor", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class d implements qjc {

    @NotNull
    public static final d a = new d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicInteger threadNumber = new AtomicInteger(1);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Map<Integer, com.heytap.health.rpc.d> apiMap = new LinkedHashMap();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final RemoteCallbackList<RpcMsgListener> msgListeners = new RemoteCallbackList<>();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final ThreadPoolExecutor msgExecutor = new ThreadPoolExecutor(0, 2, 1, TimeUnit.MINUTES, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.oplus.aiunit.vision.o7h
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return com.heytap.health.rpc.host.d.k(runnable);
        }
    });

    static {
        e7h.a();
    }

    public static final void g(int i, RpcMsg rpcMsg) {
        try {
            int iBeginBroadcast = msgListeners.beginBroadcast();
            for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                try {
                    ((RpcMsgListener) msgListeners.getBroadcastItem(i2)).onMsgReceived(i, rpcMsg);
                } catch (Exception e) {
                    f2b.c("RpcMsgManager", "Msg callback exception=" + e);
                }
            }
        } finally {
            msgListeners.finishBroadcast();
        }
    }

    public static final void i(int i, boolean z) {
        try {
            int iBeginBroadcast = msgListeners.beginBroadcast();
            for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                try {
                    ((RpcMsgListener) msgListeners.getBroadcastItem(i2)).onMsgSendResult(i, z);
                } catch (Exception e) {
                    f2b.c("RpcMsgManager", "Msg callback exception=" + e);
                }
            }
        } finally {
            msgListeners.finishBroadcast();
        }
    }

    public static final Thread k(Runnable runnable) {
        return new Thread(runnable, "RpcMan@" + threadNumber.getAndIncrement());
    }

    @Override // com.oplus.aiunit.vision.qjc
    public void b(int msgId, boolean isSuccess) {
        h(msgId, isSuccess);
    }

    public final void e(@NotNull RpcMsgListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        msgListeners.register(listener);
    }

    public final void f(final int appId, @NotNull final RpcMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        f2b.c("RpcMsgManager", "server receive msg:" + msg);
        msgExecutor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.p7h
            @Override // java.lang.Runnable
            public final void run() {
                com.heytap.health.rpc.host.d.g(appId, msg);
            }
        });
    }

    public final void h(final int msgId, final boolean isSuccess) {
        msgExecutor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.q7h
            @Override // java.lang.Runnable
            public final void run() {
                com.heytap.health.rpc.host.d.i(msgId, isSuccess);
            }
        });
    }

    public final com.heytap.health.rpc.d j(int appId) {
        Intent intentB;
        Map<Integer, com.heytap.health.rpc.d> map = apiMap;
        com.heytap.health.rpc.d dVar = map.get(Integer.valueOf(appId));
        if (dVar != null || (intentB = c.INSTANCE.b(appId)) == null || intentB.getPackage() == null) {
            return dVar;
        }
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        com.heytap.health.rpc.d dVar2 = new com.heytap.health.rpc.d(contextA, intentB, 300000);
        map.put(Integer.valueOf(appId), dVar2);
        return dVar2;
    }

    public final void l(@NotNull RpcMsgListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        msgListeners.unregister(listener);
    }

    public final void m(int appId, @NotNull RpcMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        com.heytap.health.rpc.d dVarJ = j(appId);
        if (dVarJ != null) {
            dVarJ.d(msg, this);
        } else {
            f2b.c("RpcMsgManager", "send rpc msg fail, msgSender is null");
            b(msg.getMsgId(), false);
        }
    }
}
