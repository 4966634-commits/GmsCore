package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.record.TrackBean;
import com.oplus.nearx.track.internal.utils.Logger;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0002!$B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u0002H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&R\u0016\u0010*\u001a\u0004\u0018\u00010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010+¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/kvp;", "", "", "appId", "Lcom/oplus/aiunit/vision/nx9;", "trackUploadManager", "<init>", "(JLcom/oplus/aiunit/vision/nx9;)V", "", "messageId", "delayIntervalTime", "", "productId", "productIdVersion", "", "c", "(IJLjava/lang/String;I)V", "dataType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(I)V", "uploadIntervalTime", CmcdData.STREAMING_FORMAT_HLS, "(JI)V", "g", "f", "d", "()V", "Lcom/oplus/nearx/track/internal/record/TrackBean;", "trackBean", "e", "(Lcom/oplus/nearx/track/internal/record/TrackBean;)V", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/os/Message;)V", "delay", "b", "(Landroid/os/Message;J)V", "Ljava/lang/Object;", "mHandlerLock", "Landroid/os/Handler;", "Landroid/os/Handler;", "mHandler", "J", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class kvp {

    /* renamed from: a, reason: from kotlin metadata */
    public final Object mHandlerLock;

    /* renamed from: b, reason: from kotlin metadata */
    public final Handler mHandler;

    /* renamed from: c, reason: from kotlin metadata */
    public final long appId;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/kvp$a;", "Landroid/os/Handler;", "Landroid/os/Looper;", "looper", "Lcom/oplus/aiunit/vision/nx9;", "trackUploadManager", "<init>", "(Landroid/os/Looper;Lcom/oplus/aiunit/vision/nx9;)V", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/nx9;", "getTrackUploadManager", "()Lcom/oplus/aiunit/vision/nx9;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class a extends Handler {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final nx9 trackUploadManager;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Looper looper, @NotNull nx9 trackUploadManager) {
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
                Logger.b(upn.b(), "Worker", "appId[" + j + "] do upload messageId=[" + msg.what + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                int i2 = msg.what;
                if (i2 == 10) {
                    Object obj = msg.obj;
                    if (obj == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.internal.record.TrackBean");
                    }
                    this.trackUploadManager.a((TrackBean) obj);
                    return;
                }
                if (i2 == 400) {
                    this.trackUploadManager.flushAll();
                    return;
                }
                if (i2 == 1281) {
                    Object obj2 = msg.obj;
                    if (obj2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                    }
                    String str = (String) obj2;
                    int i3 = msg.arg2;
                    Logger.b(upn.b(), "Worker", "do delay notifyUpdate(" + str + Consistents.SPLIT_DOS + i3 + ')', null, null, 12, null);
                    TrackApi.INSTANCE.h(j).getRemoteConfigManager().u(str, i3);
                    return;
                }
                if (i2 == 50351) {
                    Object obj3 = msg.obj;
                    if (obj3 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                    }
                    String str2 = (String) obj3;
                    int i4 = msg.arg2;
                    Logger.b(upn.b(), "Worker", "do delay notifyUpdate(" + str2 + Consistents.SPLIT_DOS + i4 + ')', null, null, 12, null);
                    TrackApi.INSTANCE.h(j).getRemoteConfigManager().u(str2, i4);
                    return;
                }
                if (i2 == 100) {
                    this.trackUploadManager.f(UploadType.TIMING.getUploadType(), i);
                    return;
                }
                if (i2 == 101) {
                    this.trackUploadManager.f(UploadType.TIMING.getUploadType(), i);
                    return;
                }
                if (i2 == 110) {
                    this.trackUploadManager.f(UploadType.TIMING.getUploadType(), i);
                    return;
                }
                if (i2 == 111) {
                    this.trackUploadManager.f(UploadType.TIMING.getUploadType(), i);
                    return;
                }
                if (i2 == 300) {
                    this.trackUploadManager.f(UploadType.HASH.getUploadType(), i);
                    return;
                }
                if (i2 == 301) {
                    this.trackUploadManager.f(UploadType.HASH.getUploadType(), i);
                    return;
                }
                if (i2 == 310) {
                    this.trackUploadManager.f(UploadType.HASH.getUploadType(), i);
                    return;
                }
                if (i2 == 311) {
                    this.trackUploadManager.f(UploadType.HASH.getUploadType(), i);
                    return;
                }
                Logger.j(upn.b(), "Worker", "Unexpected message received by TrackData worker: " + msg, null, null, 12, null);
            } catch (RuntimeException e) {
                Logger.j(upn.b(), "Worker", "Worker throw an unhandled exception", e, null, 8, null);
            }
        }
    }

    public kvp(long j, @NotNull nx9 trackUploadManager) {
        Intrinsics.checkParameterIsNotNull(trackUploadManager, "trackUploadManager");
        this.appId = j;
        this.mHandlerLock = new Object();
        HandlerThread handlerThread = new HandlerThread("com.oplus.nearx.track.internal.upload.TrackUploadManager.Worker." + j, 5);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        Intrinsics.checkExpressionValueIsNotNull(looper, "thread.looper");
        this.mHandler = new a(looper, trackUploadManager);
    }

    public final void a(Message msg) {
        synchronized (this.mHandlerLock) {
            try {
                Handler handler = this.mHandler;
                if (handler == null) {
                    Logger.j(upn.b(), "Worker", "Dead worker dropping a message: " + msg.what, null, null, 12, null);
                } else {
                    int i = msg.what;
                    if (i == 10 || !handler.hasMessages(i)) {
                        Logger.b(upn.b(), "Worker", "appId=[" + this.appId + "] send immediately messageId=[" + msg.what + "]---current thread[" + Thread.currentThread() + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                        this.mHandler.sendMessage(msg);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Message msg, long delay) {
        synchronized (this.mHandlerLock) {
            try {
                Handler handler = this.mHandler;
                if (handler == null) {
                    Logger.j(upn.b(), "Worker", "Dead worker dropping a message: " + msg.what, null, null, 12, null);
                    Unit unit = Unit.INSTANCE;
                } else if (handler.hasMessages(msg.what)) {
                    Logger.j(upn.b(), "Worker", "appId=[" + this.appId + "] mHandler has Messages what: " + msg.what, null, null, 12, null);
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    Logger.b(upn.b(), "Worker", "appId=[" + this.appId + "] delay " + delay + "ms send messageId=[" + msg.what + "]---current thread[" + Thread.currentThread() + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                    this.mHandler.sendMessageDelayed(msg, delay);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(int messageId, long delayIntervalTime, @NotNull String productId, int productIdVersion) {
        Intrinsics.checkParameterIsNotNull(productId, "productId");
        Message m = Message.obtain();
        m.what = messageId;
        m.arg1 = (int) this.appId;
        m.arg2 = productIdVersion;
        m.obj = productId;
        Intrinsics.checkExpressionValueIsNotNull(m, "m");
        b(m, delayIntervalTime);
    }

    public final void d() {
        Message m = Message.obtain();
        m.what = 400;
        m.arg1 = (int) this.appId;
        Intrinsics.checkExpressionValueIsNotNull(m, "m");
        a(m);
    }

    public final void e(@NotNull TrackBean trackBean) {
        Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
        Message m = Message.obtain();
        m.what = 10;
        m.obj = trackBean;
        m.arg1 = (int) this.appId;
        Intrinsics.checkExpressionValueIsNotNull(m, "m");
        a(m);
    }

    public final void f(long uploadIntervalTime, int dataType) {
        Message m = Message.obtain();
        m.what = dataType == DataType.BIZ.getDataType() ? 301 : 311;
        m.arg1 = (int) this.appId;
        m.arg2 = dataType;
        Intrinsics.checkExpressionValueIsNotNull(m, "m");
        b(m, uploadIntervalTime);
    }

    public final void g(int dataType) {
        Message m = Message.obtain();
        m.what = dataType == DataType.BIZ.getDataType() ? 300 : 310;
        m.arg1 = (int) this.appId;
        m.arg2 = dataType;
        Intrinsics.checkExpressionValueIsNotNull(m, "m");
        a(m);
    }

    public final void h(long uploadIntervalTime, int dataType) {
        Message m = Message.obtain();
        m.what = dataType == DataType.BIZ.getDataType() ? 101 : 111;
        m.arg1 = (int) this.appId;
        m.arg2 = dataType;
        Intrinsics.checkExpressionValueIsNotNull(m, "m");
        b(m, uploadIntervalTime);
    }

    public final void i(int dataType) {
        Message m = Message.obtain();
        m.what = dataType == DataType.BIZ.getDataType() ? 100 : 110;
        m.arg1 = (int) this.appId;
        m.arg2 = dataType;
        Intrinsics.checkExpressionValueIsNotNull(m, "m");
        a(m);
    }
}
