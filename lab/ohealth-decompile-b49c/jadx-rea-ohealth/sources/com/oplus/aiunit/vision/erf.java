package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.record.TrackBean;
import com.oplus.nearx.track.internal.utils.Logger;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0002\u0015\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/erf;", "", "", "appId", "Lcom/oplus/aiunit/vision/nx9;", "trackUploadManager", "<init>", "(JLcom/oplus/aiunit/vision/nx9;)V", "", "dataType", "", "c", "(I)V", "Lcom/oplus/nearx/track/internal/record/TrackBean;", "trackBean", "d", "(Lcom/oplus/nearx/track/internal/record/TrackBean;)V", "b", "()V", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/os/Message;)V", "Ljava/lang/Object;", "mHandlerLock", "Landroid/os/Handler;", "Landroid/os/Handler;", "mHandler", "J", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class erf {

    /* renamed from: a, reason: from kotlin metadata */
    public final Object mHandlerLock;

    /* renamed from: b, reason: from kotlin metadata */
    public final Handler mHandler;

    /* renamed from: c, reason: from kotlin metadata */
    public final long appId;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/erf$b;", "Landroid/os/Handler;", "Landroid/os/Looper;", "looper", "Lcom/oplus/aiunit/vision/nx9;", "trackUploadManager", "<init>", "(Landroid/os/Looper;Lcom/oplus/aiunit/vision/nx9;)V", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/nx9;", "getTrackUploadManager", "()Lcom/oplus/aiunit/vision/nx9;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class b extends Handler {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final nx9 trackUploadManager;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Looper looper, @NotNull nx9 trackUploadManager) {
            super(looper);
            Intrinsics.checkParameterIsNotNull(looper, "looper");
            Intrinsics.checkParameterIsNotNull(trackUploadManager, "trackUploadManager");
            this.trackUploadManager = trackUploadManager;
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            Intrinsics.checkParameterIsNotNull(msg, "msg");
            try {
                long j = msg.arg1;
                int i = msg.arg2;
                Logger.b(upn.b(), "RealtimeWorker", "appId[" + j + "] do upload messageId=[" + msg.what + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                int i2 = msg.what;
                if (i2 == 20) {
                    Object obj = msg.obj;
                    if (obj == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.internal.record.TrackBean");
                    }
                    this.trackUploadManager.a((TrackBean) obj);
                    return;
                }
                if (i2 == 200) {
                    this.trackUploadManager.f(UploadType.REALTIME.getUploadType(), i);
                    return;
                }
                if (i2 == 500) {
                    this.trackUploadManager.e();
                    return;
                }
                Logger.j(upn.b(), "RealtimeWorker", "Unexpected message received by TrackData worker: " + msg, null, null, 12, null);
            } catch (RuntimeException e) {
                Logger.j(upn.b(), "RealtimeWorker", "Worker throw an unhandled exception", e, null, 8, null);
            }
        }
    }

    public erf(long j, @NotNull nx9 trackUploadManager) {
        Intrinsics.checkParameterIsNotNull(trackUploadManager, "trackUploadManager");
        this.appId = j;
        this.mHandlerLock = new Object();
        HandlerThread handlerThread = new HandlerThread("com.oplus.nearx.track.internal.upload.TrackUploadManager.RealTimeWorker." + j, 10);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        Intrinsics.checkExpressionValueIsNotNull(looper, "thread.looper");
        this.mHandler = new b(looper, trackUploadManager);
    }

    public final void a(Message msg) {
        synchronized (this.mHandlerLock) {
            try {
                Handler handler = this.mHandler;
                if (handler == null) {
                    Logger.j(upn.b(), "RealtimeWorker", "Dead worker dropping a message: " + msg.what, null, null, 12, null);
                } else {
                    int i = msg.what;
                    if (i == 20 || !handler.hasMessages(i)) {
                        Logger.b(upn.b(), "RealtimeWorker", "appId=[" + this.appId + "] send immediately messageId=[" + msg.what + "]---current thread[" + Thread.currentThread() + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                        this.mHandler.sendMessage(msg);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        Message m = Message.obtain();
        m.what = 500;
        m.arg1 = (int) this.appId;
        Intrinsics.checkExpressionValueIsNotNull(m, "m");
        a(m);
    }

    public final void c(int dataType) {
        Message m = Message.obtain();
        m.what = 200;
        m.arg1 = (int) this.appId;
        m.arg2 = dataType;
        Intrinsics.checkExpressionValueIsNotNull(m, "m");
        a(m);
    }

    public final void d(@NotNull TrackBean trackBean) {
        Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
        Message m = Message.obtain();
        m.what = 20;
        m.obj = trackBean;
        m.arg1 = (int) this.appId;
        Intrinsics.checkExpressionValueIsNotNull(m, "m");
        a(m);
    }
}
