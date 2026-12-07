package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.common.collect.HashMultimap;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0005*\u0001)\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0013R'\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\"R#\u0010(\u001a\n %*\u0004\u0018\u00010$0$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/io2;", "Lcom/oplus/aiunit/vision/aun;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "Lcom/oplus/aiunit/vision/ao2;", NotificationCompat.CATEGORY_CALL, "g", "(Lcom/oplus/aiunit/vision/ao2;)V", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAM_TYPE_LIVE, "Lcom/google/common/collect/HashMultimap;", "Lcom/oplus/aiunit/vision/j5c;", "j", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/google/common/collect/HashMultimap;", "mWaitingCall", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;", "k", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;", "mReadLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;", "mWriteLock", "Landroid/os/Looper;", "kotlin.jvm.PlatformType", CmcdData.STREAMING_FORMAT_HLS, "()Landroid/os/Looper;", "mLooper", "com/oplus/aiunit/vision/io2$a", "n", "Lcom/oplus/aiunit/vision/io2$a;", "mTimeOutHandler", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCallCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallCache.kt\ncom/heytap/health/connect/rawapi/call/CallCache\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n1869#2,2:165\n*S KotlinDebug\n*F\n+ 1 CallCache.kt\ncom/heytap/health/connect/rawapi/call/CallCache\n*L\n51#1:165,2\n*E\n"})
/* loaded from: classes8.dex */
public final class io2 implements aun {

    @NotNull
    public static final io2 i;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mWaitingCall;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final ReentrantReadWriteLock.ReadLock mReadLock;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final ReentrantReadWriteLock.WriteLock mWriteLock;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mLooper;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final a mTimeOutHandler;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/io2$a", "Landroid/os/Handler;", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)V", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        @SuppressLint({"MissingPermission"})
        public void handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == 1) {
                Object obj = msg.obj;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.heytap.health.connect.rawapi.call.Call");
                ao2 ao2Var = (ao2) obj;
                if (ao2Var.getMRetryOpt().getMRemainRetry() <= 0) {
                    try {
                        io2.mReadLock.lock();
                        if (!io2.i.i().remove(ao2Var.getMRspIdentify(), ao2Var)) {
                            r6p.b("CallCache", "time out not remove " + ao2Var.D());
                            return;
                        }
                        r6p.k("CallCache", "time out remove " + ao2Var.D());
                        ao2Var.C();
                        return;
                    } finally {
                        io2.mReadLock.unlock();
                    }
                }
                r6p.d("CallCache", "handleMessage: retry " + ao2Var.getMRetryOpt().getMRemainRetry() + " " + ao2Var.D());
                RetryOpt mRetryOpt = ao2Var.getMRetryOpt();
                mRetryOpt.c(mRetryOpt.getMRemainRetry() + (-1));
                Message messageObtainMessage = obtainMessage(1, ao2Var);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                sendMessageDelayed(messageObtainMessage, ao2Var.getMTimeOut());
                io2 io2Var = io2.i;
                if (io2Var.d(ao2Var)) {
                    return;
                }
                io2Var.l(ao2Var);
            }
        }
    }

    static {
        io2 io2Var = new io2();
        i = io2Var;
        mWaitingCall = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.go2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return io2.k();
            }
        });
        mLooper = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ho2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return io2.j();
            }
        });
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        Intrinsics.checkNotNullExpressionValue(lock, "readLock(...)");
        mReadLock = lock;
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        mWriteLock = writeLock;
        mTimeOutHandler = new a(io2Var.h());
    }

    public static final Looper j() {
        HandlerThread handlerThread = new HandlerThread("call-tout");
        handlerThread.start();
        return handlerThread.getLooper();
    }

    public static final HashMultimap k() {
        return HashMultimap.create();
    }

    @Override // com.oplus.aiunit.vision.aun
    public boolean d(@NotNull ao2 ao2Var) {
        return super.d(ao2Var);
    }

    public final void g(@NotNull ao2 call) {
        Intrinsics.checkNotNullParameter(call, "call");
        try {
            ReentrantReadWriteLock.WriteLock writeLock = mWriteLock;
            writeLock.lock();
            i().put(call.getMRspIdentify(), call);
            writeLock.unlock();
            if (call.getMTimeOut() > 0) {
                a aVar = mTimeOutHandler;
                Message messageObtainMessage = aVar.obtainMessage(1, call);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                aVar.sendMessageDelayed(messageObtainMessage, call.getMTimeOut());
            }
            r6p.d("CallCache", "send " + call.D());
            if (d(call)) {
                return;
            }
            l(call);
        } catch (Throwable th) {
            mWriteLock.unlock();
            throw th;
        }
    }

    public final Looper h() {
        return (Looper) mLooper.getValue();
    }

    public final HashMultimap<j5c, ao2> i() {
        Object value = mWaitingCall.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (HashMultimap) value;
    }

    @Override // com.oplus.aiunit.vision.aun
    public void init() {
        super.init();
    }

    public final void l(ao2 call) {
        r6p.k("CallCache", "send error: " + call.D());
        mTimeOutHandler.removeMessages(1, call);
        call.y();
        try {
            ReentrantReadWriteLock.WriteLock writeLock = mWriteLock;
            writeLock.lock();
            i().remove(call.getMRspIdentify(), call);
            writeLock.unlock();
        } catch (Throwable th) {
            mWriteLock.unlock();
            throw th;
        }
    }

    public final void m(@NotNull ao2 call) {
        Intrinsics.checkNotNullParameter(call, "call");
        mTimeOutHandler.removeMessages(1, call);
    }

    @Override // com.oplus.aiunit.vision.s4c.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        r6p.d("CallCache", "onMessageReceived: " + event);
        j5c j5cVarB = k5c.b(event, mac);
        try {
            mWriteLock.lock();
            if (i().containsKey(j5cVarB)) {
                Set<ao2> set = i().get((Object) j5cVarB);
                r6p.d("CallCache", "resume: " + j5cVarB + " " + set.size());
                Intrinsics.checkNotNull(set);
                for (ao2 ao2Var : set) {
                    ao2Var.z(mac, event);
                    mTimeOutHandler.removeMessages(1, ao2Var);
                }
                i().removeAll((Object) j5cVarB);
            }
        } finally {
            mWriteLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.huc.a
    public void onPeerConnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
    }

    @Override // com.oplus.aiunit.vision.huc.a
    public void onPeerDisconnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        r6p.d("CallCache", "onPeerDisconnected: in " + i().size());
        try {
            mWriteLock.lock();
            Iterator it = i().values().iterator();
            while (it.hasNext()) {
                ao2 ao2Var = (ao2) it.next();
                if (TextUtils.equals(node.getNodeId(), ao2Var.getMac())) {
                    r6p.d("CallCache", "resumeDisconnect: " + ao2Var.D());
                    mTimeOutHandler.removeMessages(1, ao2Var);
                    ao2Var.u();
                    it.remove();
                }
            }
            mWriteLock.unlock();
            r6p.d("CallCache", "onPeerDisconnected: after " + i().size());
        } catch (Throwable th) {
            mWriteLock.unlock();
            throw th;
        }
    }
}
