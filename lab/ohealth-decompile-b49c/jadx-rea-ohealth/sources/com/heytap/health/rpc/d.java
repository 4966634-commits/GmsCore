package com.heytap.health.rpc;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.rpc.MsgInterface;
import com.heytap.health.rpc.a;
import com.oplus.aiunit.vision.qjc;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/health/rpc/d;", "", "Landroid/content/Context;", "appContext", "Landroid/content/Intent;", "remoteIntent", "", "releaseTime", "<init>", "(Landroid/content/Context;Landroid/content/Intent;I)V", "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "Lcom/oplus/aiunit/vision/qjc;", "sendMsgCallback", "", "d", "(Lcom/heytap/health/rpc/RpcMsg;Lcom/oplus/aiunit/vision/qjc;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "binderReleaseTime", "Ljava/util/concurrent/atomic/AtomicInteger;", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "threadNumber", "Ljava/util/concurrent/ThreadPoolExecutor;", "c", "Ljava/util/concurrent/ThreadPoolExecutor;", "msgExecutor", "Lcom/heytap/health/rpc/a;", "Lcom/heytap/health/rpc/MsgInterface;", "Lcom/heytap/health/rpc/a;", "binderHolder", "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRpcMsgSender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RpcMsgSender.kt\ncom/heytap/health/rpc/RpcMsgSender\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
/* loaded from: classes11.dex */
public final class d {

    /* renamed from: a, reason: from kotlin metadata */
    public final int binderReleaseTime;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger threadNumber;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ThreadPoolExecutor msgExecutor;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.health.rpc.a<MsgInterface> binderHolder;

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/rpc/d$a", "Lcom/heytap/health/rpc/a$c;", "Lcom/heytap/health/rpc/MsgInterface;", "Landroid/os/IBinder;", "binder", "b", "(Landroid/os/IBinder;)Lcom/heytap/health/rpc/MsgInterface;", "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements a.c<MsgInterface> {
        @Override // com.heytap.health.rpc.a.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MsgInterface a(IBinder binder) {
            MsgInterface msgInterfaceAsInterface = MsgInterface.Stub.asInterface(binder);
            Intrinsics.checkNotNullExpressionValue(msgInterfaceAsInterface, "asInterface(...)");
            return msgInterfaceAsInterface;
        }
    }

    public d(@NotNull Context appContext, @NotNull Intent remoteIntent, int i) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(remoteIntent, "remoteIntent");
        this.binderReleaseTime = i;
        this.threadNumber = new AtomicInteger(1);
        this.msgExecutor = new ThreadPoolExecutor(0, 3, 1L, TimeUnit.MINUTES, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.oplus.aiunit.vision.r7h
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return com.heytap.health.rpc.d.c(this.i, runnable);
            }
        });
        com.heytap.health.rpc.a<MsgInterface> aVar = new com.heytap.health.rpc.a<>(appContext, remoteIntent, new a(), 0, 0, 24, null);
        aVar.u(i);
        this.binderHolder = aVar;
    }

    public static final Thread c(d dVar, Runnable runnable) {
        return new Thread(runnable, "RpcSend@" + dVar.threadNumber.getAndIncrement());
    }

    public static final void e(d dVar, RpcMsg rpcMsg, qjc qjcVar) {
        boolean z = true;
        MsgInterface msgInterface = (MsgInterface) dVar.binderHolder.q(1);
        boolean z2 = false;
        if (msgInterface != null) {
            try {
                c.INSTANCE.a("MsgCall=" + rpcMsg);
                msgInterface.msgCall(rpcMsg);
            } catch (Exception unused) {
                z = false;
            }
            z2 = z;
        }
        if (qjcVar != null) {
            qjcVar.b(rpcMsg.getMsgId(), z2);
        }
    }

    public final void d(@NotNull final RpcMsg msg, @Nullable final qjc sendMsgCallback) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.msgExecutor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.s7h
            @Override // java.lang.Runnable
            public final void run() {
                com.heytap.health.rpc.d.e(this.i, msg, sendMsgCallback);
            }
        });
    }
}
