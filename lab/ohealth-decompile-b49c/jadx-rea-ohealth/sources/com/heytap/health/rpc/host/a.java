package com.heytap.health.rpc.host;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.rpc.host.RpcMsgAPI;
import com.oplus.aiunit.vision.oya;
import com.oplus.aiunit.vision.qjc;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0015\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/rpc/host/a;", "Lcom/oplus/aiunit/vision/oya;", "<init>", "()V", "Lcom/heytap/health/rpc/host/a$a;", "callbackMsg", "", "g", "(Lcom/heytap/health/rpc/host/a$a;)V", "", "appId", "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "onMsgReceived", "(ILcom/heytap/health/rpc/RpcMsg;)V", "msgId", "", "isSuccess", "e", "(IZ)V", "Landroid/os/Handler;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/os/Handler;", "mHandler", "Ljava/util/LinkedList;", "b", "Ljava/util/LinkedList;", "waitingList", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCallbackMsgProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallbackMsgProcessor.kt\ncom/heytap/health/rpc/host/CallbackMsgProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
/* loaded from: classes11.dex */
public final class a implements oya {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Handler mHandler;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LinkedList<C0373a> waitingList = new LinkedList<>();

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0019\u0010\u001dR$\u0010$\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/heytap/health/rpc/host/a$a;", "", "Lcom/heytap/health/rpc/host/a$b;", "msgTag", "Lcom/oplus/aiunit/vision/qjc;", "sendCallback", "Lcom/heytap/health/rpc/host/RpcMsgAPI$b;", "respMsgCallback", "", "respMsgTimeout", "<init>", "(Lcom/heytap/health/rpc/host/a$b;Lcom/oplus/aiunit/vision/qjc;Lcom/heytap/health/rpc/host/RpcMsgAPI$b;Ljava/lang/Integer;)V", "appId", "Lcom/heytap/health/rpc/RpcMsg;", "respMsg", "", "f", "(ILcom/heytap/health/rpc/RpcMsg;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/rpc/host/a$b;", "()Lcom/heytap/health/rpc/host/a$b;", "b", "Lcom/oplus/aiunit/vision/qjc;", "d", "()Lcom/oplus/aiunit/vision/qjc;", "c", "Lcom/heytap/health/rpc/host/RpcMsgAPI$b;", "()Lcom/heytap/health/rpc/host/RpcMsgAPI$b;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Ljava/lang/Runnable;", "e", "Ljava/lang/Runnable;", "()Ljava/lang/Runnable;", "g", "(Ljava/lang/Runnable;)V", "waitRespTimeoutRunnable", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.rpc.host.a$a, reason: collision with other inner class name */
    public static final class C0373a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final MsgTag msgTag;

        /* renamed from: b, reason: from kotlin metadata */
        @Nullable
        public final qjc sendCallback;

        /* renamed from: c, reason: from kotlin metadata */
        @Nullable
        public final RpcMsgAPI.b respMsgCallback;

        /* renamed from: d, reason: from kotlin metadata */
        @Nullable
        public final Integer respMsgTimeout;

        /* renamed from: e, reason: from kotlin metadata */
        @Nullable
        public Runnable waitRespTimeoutRunnable;

        public C0373a(@NotNull MsgTag msgTag, @Nullable qjc qjcVar, @Nullable RpcMsgAPI.b bVar, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(msgTag, "msgTag");
            this.msgTag = msgTag;
            this.sendCallback = qjcVar;
            this.respMsgCallback = bVar;
            this.respMsgTimeout = num;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MsgTag getMsgTag() {
            return this.msgTag;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final RpcMsgAPI.b getRespMsgCallback() {
            return this.respMsgCallback;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final Integer getRespMsgTimeout() {
            return this.respMsgTimeout;
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final qjc getSendCallback() {
            return this.sendCallback;
        }

        @Nullable
        /* renamed from: e, reason: from getter */
        public final Runnable getWaitRespTimeoutRunnable() {
            return this.waitRespTimeoutRunnable;
        }

        public final boolean f(int appId, @NotNull RpcMsg respMsg) {
            Intrinsics.checkNotNullParameter(respMsg, "respMsg");
            return this.msgTag.getAppId() == appId && this.msgTag.getMsgId() == respMsg.getMsgId();
        }

        public final void g(@Nullable Runnable runnable) {
            this.waitRespTimeoutRunnable = runnable;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/rpc/host/a$b;", "", "", "appId", "msgId", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.rpc.host.a$b, reason: from toString */
    public static final /* data */ class MsgTag {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int appId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int msgId;

        public MsgTag(int i, int i2) {
            this.appId = i;
            this.msgId = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getAppId() {
            return this.appId;
        }

        /* renamed from: b, reason: from getter */
        public final int getMsgId() {
            return this.msgId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MsgTag)) {
                return false;
            }
            MsgTag msgTag = (MsgTag) other;
            return this.appId == msgTag.appId && this.msgId == msgTag.msgId;
        }

        public int hashCode() {
            return (Integer.hashCode(this.appId) * 31) + Integer.hashCode(this.msgId);
        }

        @NotNull
        public String toString() {
            return "MsgTag(appId=" + this.appId + ", msgId=" + this.msgId + ")";
        }
    }

    public a() {
        HandlerThread handlerThread = new HandlerThread("CallbackMsgProcessor");
        handlerThread.start();
        this.mHandler = new Handler(handlerThread.getLooper());
    }

    public static final void f(a aVar, int i, boolean z) {
        Iterator<C0373a> it = aVar.waitingList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0373a next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C0373a c0373a = next;
            if (c0373a.getMsgTag().getMsgId() == i) {
                qjc sendCallback = c0373a.getSendCallback();
                if (sendCallback != null) {
                    sendCallback.b(i, z);
                }
                if (c0373a.getRespMsgCallback() == null || !z) {
                    it.remove();
                    Runnable waitRespTimeoutRunnable = c0373a.getWaitRespTimeoutRunnable();
                    if (waitRespTimeoutRunnable != null) {
                        aVar.mHandler.removeCallbacks(waitRespTimeoutRunnable);
                    }
                    RpcMsgAPI.b respMsgCallback = c0373a.getRespMsgCallback();
                    if (respMsgCallback != null) {
                        respMsgCallback.a(RespMsgResult.INSTANCE.a());
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public static final void h(a aVar, C0373a c0373a) {
        aVar.waitingList.add(c0373a);
    }

    public static final void i(a aVar, C0373a c0373a) {
        aVar.waitingList.remove(c0373a);
        c0373a.getRespMsgCallback().a(RespMsgResult.INSTANCE.c());
    }

    public static final void j(a aVar, int i, RpcMsg rpcMsg) {
        Iterator<C0373a> it = aVar.waitingList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0373a next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C0373a c0373a = next;
            if (c0373a.f(i, rpcMsg)) {
                it.remove();
                Runnable waitRespTimeoutRunnable = c0373a.getWaitRespTimeoutRunnable();
                if (waitRespTimeoutRunnable != null) {
                    aVar.mHandler.removeCallbacks(waitRespTimeoutRunnable);
                }
                RpcMsgAPI.b respMsgCallback = c0373a.getRespMsgCallback();
                if (respMsgCallback != null) {
                    respMsgCallback.a(RespMsgResult.INSTANCE.b(rpcMsg));
                    return;
                }
                return;
            }
        }
    }

    public final void e(final int msgId, final boolean isSuccess) {
        this.mHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.kp2
            @Override // java.lang.Runnable
            public final void run() {
                com.heytap.health.rpc.host.a.f(this.i, msgId, isSuccess);
            }
        });
    }

    public final void g(@NotNull final C0373a callbackMsg) {
        Intrinsics.checkNotNullParameter(callbackMsg, "callbackMsg");
        this.mHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.mp2
            @Override // java.lang.Runnable
            public final void run() {
                com.heytap.health.rpc.host.a.h(this.i, callbackMsg);
            }
        });
        if (callbackMsg.getRespMsgCallback() == null || callbackMsg.getRespMsgTimeout() == null) {
            return;
        }
        callbackMsg.g(new Runnable() { // from class: com.oplus.aiunit.vision.np2
            @Override // java.lang.Runnable
            public final void run() {
                com.heytap.health.rpc.host.a.i(this.i, callbackMsg);
            }
        });
        Handler handler = this.mHandler;
        Runnable waitRespTimeoutRunnable = callbackMsg.getWaitRespTimeoutRunnable();
        Intrinsics.checkNotNull(waitRespTimeoutRunnable);
        handler.postDelayed(waitRespTimeoutRunnable, callbackMsg.getRespMsgTimeout().intValue());
    }

    @Override // com.oplus.aiunit.vision.oya
    public void onMsgReceived(final int appId, @NotNull final RpcMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getIsRespMsg()) {
            this.mHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.lp2
                @Override // java.lang.Runnable
                public final void run() {
                    com.heytap.health.rpc.host.a.j(this.i, appId, msg);
                }
            });
        }
    }
}
