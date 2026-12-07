package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.rpc.RpcMsg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/n7h;", "", "Ljava/util/concurrent/ThreadPoolExecutor;", "executor", "<init>", "(Ljava/util/concurrent/ThreadPoolExecutor;)V", "", "appId", "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "", "d", "(ILcom/heytap/health/rpc/RpcMsg;)V", "Lcom/oplus/aiunit/vision/oya;", "msgListener", "Lcom/oplus/aiunit/vision/ljc;", "filter", "b", "(Lcom/oplus/aiunit/vision/oya;Lcom/oplus/aiunit/vision/ljc;)V", "listener", "f", "(Lcom/oplus/aiunit/vision/oya;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/concurrent/ThreadPoolExecutor;", "Ljava/util/ArrayList;", "Lcom/oplus/aiunit/vision/n7h$a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "listenerList", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class n7h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ThreadPoolExecutor executor;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<MsgListenerWrapper> listenerList;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/n7h$a;", "", "Lcom/oplus/aiunit/vision/oya;", "listener", "Lcom/oplus/aiunit/vision/ljc;", "filter", "<init>", "(Lcom/oplus/aiunit/vision/oya;Lcom/oplus/aiunit/vision/ljc;)V", "", "appId", "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "", "b", "(ILcom/heytap/health/rpc/RpcMsg;)Z", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/oya;", "()Lcom/oplus/aiunit/vision/oya;", "Lcom/oplus/aiunit/vision/ljc;", "getFilter", "()Lcom/oplus/aiunit/vision/ljc;", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.n7h$a, reason: from toString */
    public static final /* data */ class MsgListenerWrapper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final oya listener;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final ljc filter;

        public MsgListenerWrapper(@NotNull oya listener, @Nullable ljc ljcVar) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.listener = listener;
            this.filter = ljcVar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final oya getListener() {
            return this.listener;
        }

        public final boolean b(int appId, @NotNull RpcMsg msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            ljc ljcVar = this.filter;
            if (ljcVar == null) {
                return true;
            }
            return ljcVar.getAndroidx.media3.exoplayer.upstream.CmcdConfiguration.KEY_CONTENT_ID java.lang.String() != -1 ? appId == this.filter.getAppId() && msg.getSid() == this.filter.getAndroidx.media3.exoplayer.upstream.CmcdConfiguration.KEY_SESSION_ID java.lang.String() && msg.getCid() == this.filter.getAndroidx.media3.exoplayer.upstream.CmcdConfiguration.KEY_CONTENT_ID java.lang.String() : this.filter.getAndroidx.media3.exoplayer.upstream.CmcdConfiguration.KEY_SESSION_ID java.lang.String() != -1 ? appId == this.filter.getAppId() && msg.getSid() == this.filter.getAndroidx.media3.exoplayer.upstream.CmcdConfiguration.KEY_SESSION_ID java.lang.String() : appId == this.filter.getAppId();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MsgListenerWrapper)) {
                return false;
            }
            MsgListenerWrapper msgListenerWrapper = (MsgListenerWrapper) other;
            return Intrinsics.areEqual(this.listener, msgListenerWrapper.listener) && Intrinsics.areEqual(this.filter, msgListenerWrapper.filter);
        }

        public int hashCode() {
            int iHashCode = this.listener.hashCode() * 31;
            ljc ljcVar = this.filter;
            return iHashCode + (ljcVar == null ? 0 : ljcVar.hashCode());
        }

        @NotNull
        public String toString() {
            return "MsgListenerWrapper(listener=" + this.listener + ", filter=" + this.filter + ")";
        }
    }

    public n7h(@NotNull ThreadPoolExecutor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.executor = executor;
        this.listenerList = new ArrayList<>();
    }

    public static /* synthetic */ void c(n7h n7hVar, oya oyaVar, ljc ljcVar, int i, Object obj) {
        if ((i & 2) != 0) {
            ljcVar = null;
        }
        n7hVar.b(oyaVar, ljcVar);
    }

    public static final void e(n7h n7hVar, int i, RpcMsg rpcMsg) {
        ArrayList<MsgListenerWrapper> arrayList = new ArrayList();
        synchronized (n7hVar.listenerList) {
            arrayList.addAll(n7hVar.listenerList);
        }
        for (MsgListenerWrapper msgListenerWrapper : arrayList) {
            if (msgListenerWrapper.b(i, rpcMsg)) {
                msgListenerWrapper.getListener().onMsgReceived(i, rpcMsg);
            }
        }
    }

    public final void b(@NotNull oya msgListener, @Nullable ljc filter) {
        Intrinsics.checkNotNullParameter(msgListener, "msgListener");
        synchronized (this.listenerList) {
            this.listenerList.add(new MsgListenerWrapper(msgListener, filter));
        }
    }

    public final void d(final int appId, @NotNull final RpcMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.m7h
            @Override // java.lang.Runnable
            public final void run() {
                n7h.e(this.i, appId, msg);
            }
        });
    }

    public final void f(@NotNull oya listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.listenerList) {
            try {
                Iterator<MsgListenerWrapper> it = this.listenerList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getListener(), listener)) {
                        it.remove();
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
