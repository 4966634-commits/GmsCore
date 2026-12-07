package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.call.CallException;
import com.oplus.aiunit.vision.hz6;
import com.oplus.aiunit.vision.s4c;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 :2\u00020\u0001:\u0001\u0012B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b*\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u00104\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b2\u0010)\u001a\u0004\b3\u0010$R\u0016\u00106\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00105R\u0017\u0010<\u001a\u0002078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010B\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001e\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010,R\u0018\u0010S\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001b\u0010U\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010T\u001a\u0004\bQ\u0010$¨\u0006V"}, d2 = {"Lcom/oplus/aiunit/vision/ao2;", "Lcom/oplus/aiunit/vision/s4c$b;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "mEvent", "Lcom/oplus/aiunit/vision/h2h;", "rspType", "", "mTimeOut", "", "retry", "<init>", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/h2h;JI)V", "", "success", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", NotificationCompat.CATEGORY_EVENT, "z", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "C", "()V", "u", "y", "k", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/a5c;", "cb", "j", "(Lcom/oplus/aiunit/vision/a5c;)V", CmcdData.STREAM_TYPE_LIVE, "()Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "D", "()Ljava/lang/String;", "Lcom/heytap/health/connect/rawapi/call/CallException;", "e", "v", "(Lcom/heytap/health/connect/rawapi/call/CallException;)V", "Ljava/lang/String;", "r", "b", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "n", "c", "J", "q", "()J", "d", "getTag", "tag", "Z", "mFinished", "Lcom/oplus/aiunit/vision/p3h;", "f", "Lcom/oplus/aiunit/vision/p3h;", "o", "()Lcom/oplus/aiunit/vision/p3h;", "mRetryOpt", "Lcom/oplus/aiunit/vision/j5c;", "g", "Lcom/oplus/aiunit/vision/j5c;", TtmlNode.TAG_P, "()Lcom/oplus/aiunit/vision/j5c;", "mRspIdentify", "", CmcdData.STREAMING_FORMAT_HLS, "Ljava/lang/Throwable;", "mCallStack", "Lkotlinx/coroutines/CancellableContinuation;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlinx/coroutines/CancellableContinuation;", "mCoroutine", "Lcom/oplus/aiunit/vision/a5c;", "mMessageCallback", "Ljava/util/concurrent/CountDownLatch;", "Ljava/util/concurrent/CountDownLatch;", "mThreadLock", "mResult", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/connect/rawapi/call/CallException;", "mException", "Lkotlin/Lazy;", "mDescribe", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCall.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Call.kt\ncom/heytap/health/connect/rawapi/call/Call\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,184:1\n351#2,11:185\n*S KotlinDebug\n*F\n+ 1 Call.kt\ncom/heytap/health/connect/rawapi/call/Call\n*L\n131#1:185,11\n*E\n"})
/* loaded from: classes8.dex */
public final class ao2 implements s4c.b {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy<ThreadPoolExecutor> p = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.tn2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ao2.t();
        }
    });

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String mac;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final MessageEvent mEvent;

    /* renamed from: c, reason: from kotlin metadata */
    public final long mTimeOut;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean mFinished;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final RetryOpt mRetryOpt;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final j5c mRspIdentify;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Throwable mCallStack;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public CancellableContinuation<? super MessageEvent> mCoroutine;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public a5c mMessageCallback;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public volatile CountDownLatch mThreadLock;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public volatile MessageEvent mResult;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public volatile CallException mException;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy mDescribe;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\u00020\u00048BX\u0083\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/ao2$a;", "", "<init>", "()V", "Ljava/util/concurrent/ThreadPoolExecutor;", "mExecutor$delegate", "Lkotlin/Lazy;", "b", "()Ljava/util/concurrent/ThreadPoolExecutor;", "getMExecutor$annotations", "mExecutor", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ao2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ThreadPoolExecutor b() {
            return (ThreadPoolExecutor) ao2.p.getValue();
        }

        public Companion() {
        }
    }

    public ao2(@NotNull String mac, @NotNull MessageEvent mEvent, @NotNull h2h rspType, long j, int i) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(mEvent, "mEvent");
        Intrinsics.checkNotNullParameter(rspType, "rspType");
        this.mac = mac;
        this.mEvent = mEvent;
        this.mTimeOut = j;
        this.tag = "MsgCall";
        this.mRetryOpt = new RetryOpt(i);
        this.mRspIdentify = k5c.a(mEvent, mac, rspType);
        this.mCallStack = new Throwable();
        this.mDescribe = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.un2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ao2.s(this.i);
            }
        });
    }

    public static final void A(ao2 ao2Var, MessageEvent messageEvent) {
        CancellableContinuation<? super MessageEvent> cancellableContinuation;
        CancellableContinuation<? super MessageEvent> cancellableContinuation2 = ao2Var.mCoroutine;
        if (cancellableContinuation2 == null || !cancellableContinuation2.isActive() || (cancellableContinuation = ao2Var.mCoroutine) == null) {
            return;
        }
        cancellableContinuation.resumeWith(Result.m4889constructorimpl(messageEvent));
    }

    public static final void B(ao2 ao2Var, String str, MessageEvent messageEvent) {
        try {
            a5c a5cVar = ao2Var.mMessageCallback;
            if (a5cVar != null) {
                a5cVar.a(str, messageEvent);
            }
        } catch (Exception e) {
            r6p.b(ao2Var.tag, "exe onSuccess: " + ao2Var.mMessageCallback + " failed e=" + e + "  call=" + ao2Var.D());
            ml0.n();
        }
    }

    public static final String s(ao2 ao2Var) {
        StringBuffer stringBuffer = new StringBuffer();
        if (ao2Var.mCoroutine != null) {
            stringBuffer.append("COR ");
        }
        if (ao2Var.mMessageCallback != null) {
            stringBuffer.append("CBK ");
        }
        if (ao2Var.mThreadLock != null) {
            stringBuffer.append("TLK ");
        }
        int length = ao2Var.mEvent.getData() == null ? -1 : ao2Var.mEvent.getData().length;
        return "Call(" + d7b.a(ao2Var.mac) + "@" + ao2Var.mEvent.getServiceId() + "#" + ao2Var.mEvent.getCommandId() + "^" + length + " => " + ao2Var.mRspIdentify + " tout=[" + ao2Var.mTimeOut + "*(1+" + ao2Var.mRetryOpt.getMMaxRetry() + ")] [" + ((Object) stringBuffer) + "] ";
    }

    public static final ThreadPoolExecutor t() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 2, 1L, TimeUnit.MINUTES, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public static final void w(ao2 ao2Var, CallException callException) {
        CancellableContinuation<? super MessageEvent> cancellableContinuation = ao2Var.mCoroutine;
        if (cancellableContinuation != null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(callException)));
        }
    }

    public static final void x(ao2 ao2Var, CallException callException) {
        try {
            a5c a5cVar = ao2Var.mMessageCallback;
            if (a5cVar != null) {
                a5cVar.b(callException);
            }
        } catch (Exception e) {
            r6p.b(ao2Var.tag, "exe onError: " + ao2Var.mMessageCallback + " failed e=" + e + "  call=" + ao2Var.D());
            ml0.n();
        }
    }

    public final void C() {
        CallException callException = new CallException(hz6.c.b, "exe timeout: " + D());
        callException.setStackTrace(this.mCallStack.getStackTrace());
        v(callException);
    }

    @NotNull
    public final String D() {
        return m() + " rst=" + this.mResult + ", ex=" + this.mException + ")";
    }

    @Override // com.oplus.aiunit.vision.s4c.b
    public void a(boolean success, int code) {
        if (success) {
            return;
        }
        r6p.k(this.tag, "onSendResult: failed " + code);
        io2.i.m(this);
        y();
    }

    public final void j(@NotNull a5c cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.mMessageCallback = cb;
        io2.i.g(this);
    }

    @Nullable
    public final Object k(@NotNull Continuation<? super MessageEvent> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        this.mCoroutine = cancellableContinuationImpl;
        io2.i.g(this);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Nullable
    public final MessageEvent l() throws InterruptedException, CallException {
        synchronized (this) {
            this.mResult = null;
            this.mException = null;
            this.mThreadLock = new CountDownLatch(1);
            Unit unit = Unit.INSTANCE;
        }
        io2.i.g(this);
        CountDownLatch countDownLatch = this.mThreadLock;
        Intrinsics.checkNotNull(countDownLatch);
        countDownLatch.await((this.mTimeOut + 1000) * (this.mRetryOpt.getMMaxRetry() + 1), TimeUnit.MILLISECONDS);
        if (this.mException == null) {
            return this.mResult;
        }
        CallException callException = this.mException;
        Intrinsics.checkNotNull(callException);
        throw callException;
    }

    public final String m() {
        return (String) this.mDescribe.getValue();
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final MessageEvent getMEvent() {
        return this.mEvent;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final RetryOpt getMRetryOpt() {
        return this.mRetryOpt;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final j5c getMRspIdentify() {
        return this.mRspIdentify;
    }

    /* renamed from: q, reason: from getter */
    public final long getMTimeOut() {
        return this.mTimeOut;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    public final void u() {
        CallException callException = new CallException(hz6.a.b, "exe deviceDisconnect: " + D());
        callException.setStackTrace(this.mCallStack.getStackTrace());
        v(callException);
    }

    public final void v(final CallException e) {
        synchronized (this) {
            if (this.mFinished) {
                return;
            }
            this.mFinished = true;
            Unit unit = Unit.INSTANCE;
            Companion companion = INSTANCE;
            companion.b().submit(new Runnable() { // from class: com.oplus.aiunit.vision.vn2
                @Override // java.lang.Runnable
                public final void run() {
                    ao2.w(this.i, e);
                }
            });
            companion.b().submit(new Runnable() { // from class: com.oplus.aiunit.vision.wn2
                @Override // java.lang.Runnable
                public final void run() {
                    ao2.x(this.i, e);
                }
            });
            this.mException = e;
            CountDownLatch countDownLatch = this.mThreadLock;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    public final void y() {
        CallException callException = new CallException(hz6.b.b, "send error: " + D());
        callException.setStackTrace(this.mCallStack.getStackTrace());
        v(callException);
    }

    public final void z(@NotNull final String mac, @NotNull final MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        synchronized (this) {
            if (this.mFinished) {
                return;
            }
            this.mFinished = true;
            Unit unit = Unit.INSTANCE;
            this.mResult = event;
            Companion companion = INSTANCE;
            companion.b().submit(new Runnable() { // from class: com.oplus.aiunit.vision.xn2
                @Override // java.lang.Runnable
                public final void run() {
                    ao2.A(this.i, event);
                }
            });
            companion.b().submit(new Runnable() { // from class: com.oplus.aiunit.vision.yn2
                @Override // java.lang.Runnable
                public final void run() {
                    ao2.B(this.i, mac, event);
                }
            });
            CountDownLatch countDownLatch = this.mThreadLock;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }
}
