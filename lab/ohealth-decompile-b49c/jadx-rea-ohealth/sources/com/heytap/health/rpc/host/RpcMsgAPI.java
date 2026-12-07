package com.heytap.health.rpc.host;

import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.annotation.ProcessName;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.rpc.host.IRpcMsgApi;
import com.heytap.health.rpc.host.RpcMsgAPI;
import com.heytap.health.rpc.host.RpcMsgListener;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ljc;
import com.oplus.aiunit.vision.n7h;
import com.oplus.aiunit.vision.oya;
import com.oplus.aiunit.vision.qjc;
import com.oplus.health.apiprovider.ClientManager;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\b\u0006*\u0002<@\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002'DB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\u0003R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/heytap/health/rpc/host/RpcMsgAPI;", "", "<init>", "()V", "", "appId", "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "", "x", "(ILcom/heytap/health/rpc/RpcMsg;)V", "Lcom/heytap/health/rpc/host/RpcMsgAPI$a;", "callback", "timeout", "y", "(ILcom/heytap/health/rpc/RpcMsg;Lcom/heytap/health/rpc/host/RpcMsgAPI$a;I)V", "Lcom/oplus/aiunit/vision/oya;", "listener", "Lcom/oplus/aiunit/vision/ljc;", "filter", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/oya;Lcom/oplus/aiunit/vision/ljc;)V", "k", "(Lcom/oplus/aiunit/vision/oya;)V", "w", "u", "(Lcom/heytap/health/rpc/RpcMsg;)V", "Lcom/oplus/aiunit/vision/qjc;", "sendCallback", "Lcom/heytap/health/rpc/host/RpcMsgAPI$b;", "respMsgCallback", "v", "(Lcom/heytap/health/rpc/RpcMsg;Lcom/oplus/aiunit/vision/qjc;Lcom/heytap/health/rpc/host/RpcMsgAPI$b;)V", "Lcom/heytap/health/rpc/host/IRpcMsgApi;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/heytap/health/rpc/host/IRpcMsgApi;", "n", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/concurrent/atomic/AtomicInteger;", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "threadNumber", "", "c", "Z", "isRemoteMsgListenerAdded", "Ljava/util/concurrent/ThreadPoolExecutor;", "d", "Ljava/util/concurrent/ThreadPoolExecutor;", "executor", "Lcom/oplus/aiunit/vision/n7h;", "e", "Lcom/oplus/aiunit/vision/n7h;", "msgDispatcher", "Lcom/heytap/health/rpc/host/a;", "f", "Lkotlin/Lazy;", "r", "()Lcom/heytap/health/rpc/host/a;", "callbackProcessor", "com/heytap/health/rpc/host/RpcMsgAPI$c", "g", "Lcom/heytap/health/rpc/host/RpcMsgAPI$c;", "serviceStatusListener", "com/heytap/health/rpc/host/RpcMsgAPI$remoteMsgListener$1", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/rpc/host/RpcMsgAPI$remoteMsgListener$1;", "remoteMsgListener", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class RpcMsgAPI {

    @NotNull
    public static final RpcMsgAPI a = new RpcMsgAPI();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicInteger threadNumber = new AtomicInteger(1);

    /* renamed from: c, reason: from kotlin metadata */
    public static boolean isRemoteMsgListenerAdded;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static ThreadPoolExecutor executor;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static n7h msgDispatcher;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Lazy callbackProcessor;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final c serviceStatusListener;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static RpcMsgAPI$remoteMsgListener$1 remoteMsgListener;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/heytap/health/rpc/host/RpcMsgAPI$a;", "Lcom/oplus/aiunit/vision/qjc;", "Lcom/heytap/health/rpc/host/RpcMsgAPI$b;", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a extends qjc, b {
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/rpc/host/RpcMsgAPI$b;", "", "Lcom/heytap/health/rpc/host/b;", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/rpc/host/b;)V", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        default void a(@NotNull RespMsgResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ'\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/heytap/health/rpc/host/RpcMsgAPI$c", "Lcom/oplus/health/apiprovider/ClientManager$d;", "", "name", "Lcom/heytap/health/annotation/ProcessName;", "processName", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/heytap/health/annotation/ProcessName;)V", "d", "", "diedService", "c", "(Ljava/util/List;Lcom/heytap/health/annotation/ProcessName;)V", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements ClientManager.d {
        @Override // com.oplus.health.apiprovider.ClientManager.d
        public void a(String name, ProcessName processName) {
        }

        @Override // com.oplus.health.apiprovider.ClientManager.d
        public void c(List<String> diedService, ProcessName processName) {
            Intrinsics.checkNotNullParameter(diedService, "diedService");
            if (diedService.contains(RpcMsgApiImpl.RPC_MSG_AIDL_API)) {
                synchronized (RpcMsgAPI.remoteMsgListener) {
                    RpcMsgAPI.isRemoteMsgListenerAdded = false;
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        @Override // com.oplus.health.apiprovider.ClientManager.d
        public void d(String name, ProcessName processName) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.heytap.health.rpc.host.RpcMsgAPI$remoteMsgListener$1] */
    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 3, 1L, TimeUnit.MINUTES, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.oplus.aiunit.vision.f7h
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return RpcMsgAPI.q(runnable);
            }
        });
        executor = threadPoolExecutor;
        msgDispatcher = new n7h(threadPoolExecutor);
        callbackProcessor = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.g7h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RpcMsgAPI.p();
            }
        });
        c cVar = new c();
        serviceStatusListener = cVar;
        remoteMsgListener = new RpcMsgListener.Stub() { // from class: com.heytap.health.rpc.host.RpcMsgAPI$remoteMsgListener$1
            @Override // com.heytap.health.rpc.host.RpcMsgListener
            public void onMsgReceived(int appId, RpcMsg msg) {
                f2b.c("RpcLog", "On rpc msg received=" + msg);
                if (msg != null) {
                    RpcMsgAPI.msgDispatcher.d(appId, msg);
                }
            }

            @Override // com.heytap.health.rpc.host.RpcMsgListener
            public void onMsgSendResult(int msgId, boolean isSuccess) {
                f2b.c("RpcLog", "onMsgSendResult, msgId=" + msgId + " isSuccess=" + isSuccess);
                RpcMsgAPI.a.r().e(msgId, isSuccess);
            }
        };
        ClientManager.getInstance().addServiceStatusListener(cVar);
    }

    public static final void A(int i, RpcMsg rpcMsg) {
        RpcMsgAPI rpcMsgAPI = a;
        rpcMsgAPI.m();
        IRpcMsgApi iRpcMsgApiS = rpcMsgAPI.s();
        if (iRpcMsgApiS == null) {
            rpcMsgAPI.u(rpcMsg);
            return;
        }
        try {
            iRpcMsgApiS.sendMsg(i, rpcMsg);
        } catch (Exception e) {
            f2b.g("RpcLog-MsgAPI", "Send msg exception, e=" + e);
        }
    }

    public static final void B(int i, RpcMsg rpcMsg, a aVar, int i2) {
        RpcMsgAPI rpcMsgAPI = a;
        IRpcMsgApi iRpcMsgApiS = rpcMsgAPI.s();
        if (iRpcMsgApiS != null) {
            new e(iRpcMsgApiS, i, rpcMsg, rpcMsgAPI.r()).a(aVar, i2);
        } else {
            rpcMsgAPI.v(rpcMsg, aVar, aVar);
        }
    }

    public static final void o() {
        a.m();
    }

    public static final com.heytap.health.rpc.host.a p() {
        com.heytap.health.rpc.host.a aVar = new com.heytap.health.rpc.host.a();
        a.k(aVar);
        return aVar;
    }

    public static final Thread q(Runnable runnable) {
        return new Thread(runnable, "RpcAPI@" + threadNumber.getAndIncrement());
    }

    public static final IRpcMsgApi t(IBinder iBinder) {
        return IRpcMsgApi.Stub.asInterface(iBinder);
    }

    public static /* synthetic */ void z(RpcMsgAPI rpcMsgAPI, int i, RpcMsg rpcMsg, a aVar, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i2 = 5000;
        }
        rpcMsgAPI.y(i, rpcMsg, aVar, i2);
    }

    public final void k(@NotNull oya listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        n7h.c(msgDispatcher, listener, null, 2, null);
        n();
    }

    public final void l(@NotNull oya listener, @NotNull ljc filter) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(filter, "filter");
        msgDispatcher.b(listener, filter);
        n();
    }

    public final void m() {
        boolean z;
        synchronized (remoteMsgListener) {
            try {
                if (isRemoteMsgListenerAdded) {
                    return;
                }
                IRpcMsgApi iRpcMsgApiS = a.s();
                if (iRpcMsgApiS != null) {
                    iRpcMsgApiS.addMsgListener(remoteMsgListener);
                    z = true;
                } else {
                    z = false;
                }
                isRemoteMsgListenerAdded = z;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n() {
        executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.h7h
            @Override // java.lang.Runnable
            public final void run() {
                RpcMsgAPI.o();
            }
        });
    }

    public final com.heytap.health.rpc.host.a r() {
        return (com.heytap.health.rpc.host.a) callbackProcessor.getValue();
    }

    public final IRpcMsgApi s() {
        return (IRpcMsgApi) ClientManager.getInstance().getBuildService(RpcMsgApiImpl.RPC_MSG_AIDL_API, new ClientManager.a() { // from class: com.oplus.aiunit.vision.k7h
            @Override // com.oplus.health.apiprovider.ClientManager.a
            public final Object a(IBinder iBinder) {
                return RpcMsgAPI.t(iBinder);
            }
        });
    }

    public final void u(RpcMsg msg) {
        f2b.g("RpcLog-MsgAPI", "API from api provider is null， send msg fail msg=" + msg);
    }

    public final void v(RpcMsg msg, qjc sendCallback, b respMsgCallback) {
        if (sendCallback != null) {
            sendCallback.b(msg.getMsgId(), false);
        }
        if (respMsgCallback != null) {
            respMsgCallback.a(RespMsgResult.INSTANCE.a());
        }
    }

    public final void w(@NotNull oya listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        msgDispatcher.f(listener);
    }

    public final void x(final int appId, @NotNull final RpcMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.i7h
            @Override // java.lang.Runnable
            public final void run() {
                RpcMsgAPI.A(appId, msg);
            }
        });
    }

    public final void y(final int appId, @NotNull final RpcMsg msg, @NotNull final a callback, final int timeout) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.j7h
            @Override // java.lang.Runnable
            public final void run() {
                RpcMsgAPI.B(appId, msg, callback, timeout);
            }
        });
    }
}
