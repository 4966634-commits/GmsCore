package com.heytap.health.connect.rawapi.impl.listener;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.CallSuper;
import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.IHMessageListener;
import com.heytap.health.connect.rawapi.IHeytap;
import com.heytap.health.connect.rawapi.impl.listener.LM0Heytap;
import com.heytap.health.connect.rawapi.impl.listener.LM3Message;
import com.heytap.health.connect.rawapi.util.LockedHashSet;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.s4c;
import com.oplus.aiunit.vision.y1;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.PrintWriter;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0017¢\u0006\u0004\b\r\u0010\u0003J3\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0015R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/heytap/health/connect/rawapi/impl/listener/LM3Message;", "Lcom/heytap/health/connect/rawapi/impl/listener/LM2Node;", "<init>", "()V", "Ljava/io/PrintWriter;", "writer", "", "", "param", "", "dumpWithParam", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_MANIFEST, "n", "", CmcdConfiguration.KEY_SESSION_ID, CmcdConfiguration.KEY_CONTENT_ID, "arouterPath", "Lcom/oplus/aiunit/vision/s4c$a;", "listener", "G0", "(IILjava/lang/String;Lcom/oplus/aiunit/vision/s4c$a;)V", "L0", "Lcom/heytap/health/connect/rawapi/util/LockedHashSet;", "Lcom/heytap/health/connect/rawapi/impl/listener/LM3Message$a;", "u", "Lcom/heytap/health/connect/rawapi/util/LockedHashSet;", "mMessageCallbackHolder", "Lcom/heytap/health/connect/rawapi/IHMessageListener;", "v", "Lcom/heytap/health/connect/rawapi/IHMessageListener;", "mMessageCallback", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLM3Message.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LM3Message.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM3Message\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,139:1\n1869#2,2:140\n*S KotlinDebug\n*F\n+ 1 LM3Message.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM3Message\n*L\n23#1:140,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class LM3Message extends LM2Node {

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final LockedHashSet<MessageListenerWrapper> mMessageCallbackHolder = new LockedHashSet<>();

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final IHMessageListener mMessageCallback = new LM3Message$mMessageCallback$1(this);

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/heytap/health/connect/rawapi/impl/listener/LM3Message$a;", "", "", CmcdConfiguration.KEY_SESSION_ID, CmcdConfiguration.KEY_CONTENT_ID, "", "arouterPath", "Lcom/oplus/aiunit/vision/s4c$a;", "listener", "<init>", "(IILjava/lang/String;Lcom/oplus/aiunit/vision/s4c$a;)V", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "c", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", "Landroid/content/Context;", "context", IDeviceEvent.FLAG_MAC, "", "d", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getSid", "b", "getCid", "Ljava/lang/String;", "getArouterPath", "Lcom/oplus/aiunit/vision/s4c$a;", "getListener", "()Lcom/oplus/aiunit/vision/s4c$a;", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.connect.rawapi.impl.listener.LM3Message$a, reason: from toString */
    public static final /* data */ class MessageListenerWrapper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int sid;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int cid;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String arouterPath;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final s4c.a listener;

        public MessageListenerWrapper(int i, int i2, @Nullable String str, @Nullable s4c.a aVar) {
            this.sid = i;
            this.cid = i2;
            this.arouterPath = str;
            this.listener = aVar;
        }

        public static final Unit e(MessageListenerWrapper messageListenerWrapper, String str, MessageEvent messageEvent) {
            messageListenerWrapper.listener.onMessageReceived(str, messageEvent);
            return Unit.INSTANCE;
        }

        public static final Unit f(Context context, MessageListenerWrapper messageListenerWrapper, String str, MessageEvent messageEvent) {
            y1.a.b(context, messageListenerWrapper.arouterPath, str, messageEvent);
            return Unit.INSTANCE;
        }

        public final boolean c(@NotNull MessageEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            int i = this.sid;
            if (i == -1 && this.cid == -1) {
                return true;
            }
            if (i == event.getServiceId() && this.cid == -1) {
                return true;
            }
            return this.sid == event.getServiceId() && this.cid == event.getCommandId();
        }

        public final void d(@NotNull final Context context, @NotNull final String mac, @NotNull final MessageEvent event) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(event, "event");
            s4c.a aVar = this.listener;
            if (aVar != null) {
                LM0Heytap.Companion companion = LM0Heytap.INSTANCE;
                LM0Heytap.q("onMessageReceived", aVar, new Function0() { // from class: com.oplus.aiunit.vision.moa
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LM3Message.MessageListenerWrapper.e(this.i, mac, event);
                    }
                });
            }
            LM0Heytap.Companion companion2 = LM0Heytap.INSTANCE;
            LM0Heytap.q("onMessageReceivedARoute", this.arouterPath, new Function0() { // from class: com.oplus.aiunit.vision.noa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LM3Message.MessageListenerWrapper.f(context, this, mac, event);
                }
            });
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessageListenerWrapper)) {
                return false;
            }
            MessageListenerWrapper messageListenerWrapper = (MessageListenerWrapper) other;
            return this.sid == messageListenerWrapper.sid && this.cid == messageListenerWrapper.cid && Intrinsics.areEqual(this.arouterPath, messageListenerWrapper.arouterPath) && Intrinsics.areEqual(this.listener, messageListenerWrapper.listener);
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.sid) * 31) + Integer.hashCode(this.cid)) * 31;
            String str = this.arouterPath;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            s4c.a aVar = this.listener;
            return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MessageListenerWrapper(sid=" + this.sid + ", cid=" + this.cid + ", arouterPath=" + this.arouterPath + ", listener=" + this.listener + ")";
        }
    }

    public static final void H0(final LM3Message lM3Message) {
        lM3Message.k("addMessageListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.joa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LM3Message.I0(this.i, (IHeytap) obj);
            }
        });
    }

    public static final Unit I0(LM3Message lM3Message, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.addMessageListener(lM3Message.mMessageCallback);
        return Unit.INSTANCE;
    }

    public static final void J0(final LM3Message lM3Message) {
        try {
            lM3Message.mMessageCallbackHolder.readLock();
            if (lM3Message.mMessageCallbackHolder.isEmpty()) {
                r6p.d("ListenerManager", "onConnect: mMessageCallbackHolder is empty");
            } else {
                lM3Message.l("addMessageListener0", true, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.loa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LM3Message.K0(this.i, (IHeytap) obj);
                    }
                });
            }
        } finally {
            lM3Message.mMessageCallbackHolder.readUnLock();
        }
    }

    public static final Unit K0(LM3Message lM3Message, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.addMessageListener(lM3Message.mMessageCallback);
        return Unit.INSTANCE;
    }

    public static final void M0(final LM3Message lM3Message) {
        lM3Message.k("removeMessageListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.ioa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LM3Message.N0(this.i, (IHeytap) obj);
            }
        });
    }

    public static final Unit N0(LM3Message lM3Message, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.removeMessageListener(lM3Message.mMessageCallback);
        return Unit.INSTANCE;
    }

    @SuppressLint({"Range"})
    public final void G0(int sid, int cid, @Nullable String arouterPath, @Nullable s4c.a listener) {
        if (arouterPath == null && listener == null) {
            return;
        }
        try {
            this.mMessageCallbackHolder.writeLock();
            this.mMessageCallbackHolder.add(new MessageListenerWrapper(sid, cid, arouterPath, listener));
            this.mMessageCallbackHolder.writeUnLock();
            getMClientExecutor().g(new Runnable() { // from class: com.oplus.aiunit.vision.hoa
                @Override // java.lang.Runnable
                public final void run() {
                    LM3Message.H0(this.i);
                }
            });
        } catch (Throwable th) {
            this.mMessageCallbackHolder.writeUnLock();
            throw th;
        }
    }

    public final void L0(int sid, int cid, @Nullable String arouterPath, @Nullable s4c.a listener) {
        if (arouterPath == null && listener == null) {
            return;
        }
        try {
            this.mMessageCallbackHolder.writeLock();
            this.mMessageCallbackHolder.remove(new MessageListenerWrapper(sid, cid, arouterPath, listener));
            if (this.mMessageCallbackHolder.isEmpty()) {
                getMClientExecutor().g(new Runnable() { // from class: com.oplus.aiunit.vision.goa
                    @Override // java.lang.Runnable
                    public final void run() {
                        LM3Message.M0(this.i);
                    }
                });
            }
        } finally {
            this.mMessageCallbackHolder.writeUnLock();
        }
    }

    @Override // com.heytap.health.connect.rawapi.impl.listener.LM2Node, com.heytap.health.connect.rawapi.impl.listener.LM1RunMode, com.heytap.health.connect.rawapi.impl.listener.LM0Heytap, com.oplus.health.apiprovider.ClientManager.b
    public void dumpWithParam(@NotNull PrintWriter writer, @Nullable String[] param) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        super.dumpWithParam(writer, param);
        try {
            this.mMessageCallbackHolder.readLock();
            writer.println("mMessageCallbackHolder: " + this.mMessageCallbackHolder.size());
            Iterator<MessageListenerWrapper> it = this.mMessageCallbackHolder.iterator();
            while (it.hasNext()) {
                writer.append("    ").println(it.next());
            }
        } finally {
            this.mMessageCallbackHolder.readUnLock();
        }
    }

    @Override // com.heytap.health.connect.rawapi.impl.listener.LM2Node, com.heytap.health.connect.rawapi.impl.listener.LM1RunMode, com.heytap.health.connect.rawapi.impl.listener.LM0Heytap
    @CallSuper
    public void m() {
        super.m();
        getMClientExecutor().g(new Runnable() { // from class: com.oplus.aiunit.vision.koa
            @Override // java.lang.Runnable
            public final void run() {
                LM3Message.J0(this.i);
            }
        });
    }

    @Override // com.heytap.health.connect.rawapi.impl.listener.LM2Node, com.heytap.health.connect.rawapi.impl.listener.LM0Heytap
    @CallSuper
    public void n() {
        super.n();
    }
}
