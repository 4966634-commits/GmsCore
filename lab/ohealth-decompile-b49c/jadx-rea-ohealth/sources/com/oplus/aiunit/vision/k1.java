package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Trace;
import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.CervicalMucusRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.data.AIConfig;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.r1;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0007*\u0001V\b&\u0018\u0000 Y*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005:\u0002Z[B+\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(J\r\u0010*\u001a\u00020)¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0010¢\u0006\u0004\b,\u0010\u0014J\r\u0010-\u001a\u00020&¢\u0006\u0004\b-\u0010(J#\u00101\u001a\u0004\u0018\u00018\u0002\"\u0004\b\u0002\u0010.2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00020/¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0010H\u0016¢\u0006\u0004\b3\u0010\u0014J\r\u00104\u001a\u00020\u0010¢\u0006\u0004\b4\u0010\u0014J\r\u00105\u001a\u00020\u0010¢\u0006\u0004\b5\u0010\u0014J\r\u00106\u001a\u00020\u0010¢\u0006\u0004\b6\u0010\u0014J\r\u00107\u001a\u00020\u0010¢\u0006\u0004\b7\u0010\u0014J\u0017\u0010:\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0010H\u0016¢\u0006\u0004\b<\u0010\u0014J\r\u0010=\u001a\u00020&¢\u0006\u0004\b=\u0010(J\r\u0010>\u001a\u00020&¢\u0006\u0004\b>\u0010(J\r\u0010?\u001a\u00020)¢\u0006\u0004\b?\u0010+R&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\t\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u000b\u001a\u00020\n8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000b\u0010C\u001a\u0004\bD\u0010\u001eR\u001a\u0010E\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\"\u0010I\u001a\u00020\u000e8D@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bI\u0010\u0016\"\u0004\bK\u0010\u0012R\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010QR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00170S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR \u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006\\"}, d2 = {"Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/i78;", "I", "Lcom/oplus/aiunit/vision/j78;", UserInfo.SEX_OTHER, "", "Landroid/content/Context;", HttpHeaders.CTX, "Lcom/oplus/aiunit/core/base/FrameDetector;", "detector", "", "TAG", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/core/base/FrameDetector;Ljava/lang/String;)V", "", "isSync", "", "initState", "(Z)V", "resetState", "()V", "checkSupported", "()Z", "Lcom/oplus/aiunit/vision/h1;", "callback", "add", "(Lcom/oplus/aiunit/vision/h1;)V", "remove", "(Lcom/oplus/aiunit/vision/h1;)Z", "getUnitName", "()Ljava/lang/String;", "getDetectName", "Lcom/oplus/aiunit/vision/yo5;", "query", "()Lcom/oplus/aiunit/vision/yo5;", "Lcom/oplus/aiunit/core/data/a;", "getDetectData", "()Lcom/oplus/aiunit/core/data/a;", "", "getRunningType", "()I", "Landroid/os/Bundle;", "getRunningInfo", "()Landroid/os/Bundle;", "initSync", TtmlNode.START, "R", "Lcom/oplus/aiunit/vision/k1$a;", Constants.EXTRA_INTENT_ACTION, "runAction", "(Lcom/oplus/aiunit/vision/k1$a;)Ljava/lang/Object;", "stop", "stopAsync", CervicalMucusRecord.Appearance.CLEAR, "stopAndClear", "destroy", "", "pool", "setSharedMemoryPool", "([I)V", "removeUnitCache", "getProtocol", "getApi", "getExtras", "Lcom/oplus/aiunit/core/base/FrameDetector;", "getDetector", "()Lcom/oplus/aiunit/core/base/FrameDetector;", "Ljava/lang/String;", "getTAG", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "isSupported", "Z", "setSupported", "Ljava/util/concurrent/CountDownLatch;", "initLatch", "Ljava/util/concurrent/CountDownLatch;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isConnected", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isStarted", "Ljava/util/concurrent/CopyOnWriteArrayList;", "callbackList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "com/oplus/aiunit/vision/k1$c", "aiCallback", "Lcom/oplus/aiunit/vision/k1$c;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIConnector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIConnector.kt\ncom/oplus/aiunit/core/AIConnector\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,350:1\n17#2,6:351\n*S KotlinDebug\n*F\n+ 1 AIConnector.kt\ncom/oplus/aiunit/core/AIConnector\n*L\n191#1:351,6\n*E\n"})
/* loaded from: classes7.dex */
public abstract class k1<I extends i78, O extends j78> {
    private static final long AWAIT_TIME_MAX = 3;

    @NotNull
    private final String TAG;

    @NotNull
    private final c aiCallback;

    @NotNull
    private final CopyOnWriteArrayList<h1> callbackList;

    @NotNull
    private final Context context;

    @NotNull
    private final FrameDetector<I, O> detector;

    @NotNull
    private CountDownLatch initLatch;

    @NotNull
    private final AtomicBoolean isConnected;

    @NotNull
    private final AtomicBoolean isStarted;
    private volatile boolean isSupported;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002J\u000f\u0010\u0003\u001a\u00028\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00018\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/k1$a;", "R", "", "run", "()Ljava/lang/Object;", "Lcom/oplus/aiunit/core/protocol/common/ErrorCode;", "code", "", NotificationCompat.CATEGORY_MESSAGE, "failure", "(Lcom/oplus/aiunit/core/protocol/common/ErrorCode;Ljava/lang/String;)Ljava/lang/Object;", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface a<R> {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.k1$a$a, reason: collision with other inner class name */
        public static final class C0535a {
            @Nullable
            public static <R> R a(@NotNull a<R> aVar, @NotNull ErrorCode code, @NotNull String msg) {
                Intrinsics.checkNotNullParameter(code, "code");
                Intrinsics.checkNotNullParameter(msg, "msg");
                return null;
            }
        }

        @Nullable
        R failure(@NotNull ErrorCode code, @NotNull String msg);

        R run();
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0011\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"com/oplus/aiunit/vision/k1$c", "Lcom/oplus/aiunit/vision/h1;", "", "b", "()V", "", NotificationCompat.CATEGORY_ERROR, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "onServiceDisconnect", "onStart", "Lcom/oplus/aiunit/core/data/AIConfig;", DBTableConstants.BreathRateTable.CONFIG, "e", "(Lcom/oplus/aiunit/core/data/AIConfig;)V", "", NotificationCompat.CATEGORY_MESSAGE, "f", "(Lcom/oplus/aiunit/core/data/AIConfig;ILjava/lang/String;)V", "detectName", "c", "(Ljava/lang/String;ILjava/lang/String;)V", CmcdData.STREAMING_FORMAT_HLS, "d", "(Ljava/lang/String;)V", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAIConnector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIConnector.kt\ncom/oplus/aiunit/core/AIConnector$aiCallback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,350:1\n1855#2,2:351\n1855#2,2:353\n1855#2,2:355\n1855#2,2:357\n1855#2,2:359\n1855#2,2:361\n1855#2,2:363\n1855#2,2:365\n1855#2,2:367\n*S KotlinDebug\n*F\n+ 1 AIConnector.kt\ncom/oplus/aiunit/core/AIConnector$aiCallback$1\n*L\n67#1:351,2\n77#1:353,2\n88#1:355,2\n94#1:357,2\n100#1:359,2\n105#1:361,2\n111#1:363,2\n116#1:365,2\n122#1:367,2\n*E\n"})
    public static final class c implements h1 {
        public final /* synthetic */ k1<I, O> a;

        public c(k1<I, O> k1Var) {
            this.a = k1Var;
        }

        @Override // com.oplus.aiunit.vision.h1, com.oplus.aiunit.vision.jx3
        public void a(int err) {
            o1.n(this.a.getTAG(), "onServiceConnectFailed: " + err);
            ((k1) this.a).isConnected.set(false);
            ((k1) this.a).isStarted.set(false);
            CountDownLatch countDownLatch = ((k1) this.a).initLatch;
            k1<I, O> k1Var = this.a;
            synchronized (countDownLatch) {
                ((k1) k1Var).initLatch.countDown();
                Unit unit = Unit.INSTANCE;
            }
            Iterator it = ((k1) this.a).callbackList.iterator();
            while (it.hasNext()) {
                ((h1) it.next()).a(err);
            }
        }

        @Override // com.oplus.aiunit.vision.h1, com.oplus.aiunit.vision.jx3
        public void b() {
            o1.f(this.a.getTAG(), "onServiceConnect");
            ((k1) this.a).isConnected.set(true);
            CountDownLatch countDownLatch = ((k1) this.a).initLatch;
            k1<I, O> k1Var = this.a;
            synchronized (countDownLatch) {
                ((k1) k1Var).initLatch.countDown();
                Unit unit = Unit.INSTANCE;
            }
            Iterator it = ((k1) this.a).callbackList.iterator();
            while (it.hasNext()) {
                ((h1) it.next()).b();
            }
        }

        @Override // com.oplus.aiunit.vision.cp5
        public void c(@NotNull String detectName, int err, @Nullable String msg) {
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            o1.c(this.a.getTAG(), "onAllFail: detectName = " + detectName + ", err = " + err + ", msg = " + msg);
            ((k1) this.a).isStarted.set(false);
            Iterator it = ((k1) this.a).callbackList.iterator();
            while (it.hasNext()) {
                ((h1) it.next()).c(detectName, err, msg);
            }
        }

        @Override // com.oplus.aiunit.vision.cp5
        public void d(@NotNull String detectName) {
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            o1.n(this.a.getTAG(), "onAllDestroy: detectName = " + detectName);
            ((k1) this.a).isStarted.set(false);
            Iterator it = ((k1) this.a).callbackList.iterator();
            while (it.hasNext()) {
                ((h1) it.next()).d(detectName);
            }
        }

        @Override // com.oplus.aiunit.vision.cp5
        public void e(@NotNull AIConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            o1.a(this.a.getTAG(), "onStart: config = " + config);
            ((k1) this.a).isStarted.set(true);
            Iterator it = ((k1) this.a).callbackList.iterator();
            while (it.hasNext()) {
                ((h1) it.next()).e(config);
            }
        }

        @Override // com.oplus.aiunit.vision.cp5
        public void f(@NotNull AIConfig config, int err, @Nullable String msg) {
            Intrinsics.checkNotNullParameter(config, "config");
            o1.c(this.a.getTAG(), "onOneFail: config = " + config + ", err = " + err + ", msg = " + msg);
            Iterator it = ((k1) this.a).callbackList.iterator();
            while (it.hasNext()) {
                ((h1) it.next()).f(config, err, msg);
            }
        }

        @Override // com.oplus.aiunit.vision.cp5
        public void h(@NotNull AIConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            o1.n(this.a.getTAG(), "onOneDestroy: config = " + config);
            Iterator it = ((k1) this.a).callbackList.iterator();
            while (it.hasNext()) {
                ((h1) it.next()).h(config);
            }
        }

        @Override // com.oplus.aiunit.vision.jx3
        public void onServiceDisconnect() {
            super.onServiceDisconnect();
            o1.f(this.a.getTAG(), "onServiceDisconnect");
            ((k1) this.a).isConnected.set(false);
            ((k1) this.a).isStarted.set(false);
            CountDownLatch countDownLatch = ((k1) this.a).initLatch;
            k1<I, O> k1Var = this.a;
            synchronized (countDownLatch) {
                ((k1) k1Var).initLatch.countDown();
                Unit unit = Unit.INSTANCE;
            }
            Iterator it = ((k1) this.a).callbackList.iterator();
            while (it.hasNext()) {
                ((h1) it.next()).onServiceDisconnect();
            }
        }

        @Override // com.oplus.aiunit.vision.cp5
        public void onStart() {
            o1.a(this.a.getTAG(), "onStart");
            ((k1) this.a).isStarted.set(true);
            Iterator it = ((k1) this.a).callbackList.iterator();
            while (it.hasNext()) {
                ((h1) it.next()).onStart();
            }
        }
    }

    public k1(@NotNull Context ctx, @NotNull FrameDetector<I, O> detector, @NotNull String TAG) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(detector, "detector");
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        this.detector = detector;
        this.TAG = TAG;
        Context applicationContext = ctx.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
        this.initLatch = new CountDownLatch(1);
        this.isConnected = new AtomicBoolean(false);
        this.isStarted = new AtomicBoolean(false);
        this.callbackList = new CopyOnWriteArrayList<>();
        this.aiCallback = new c(this);
        new Thread(new Runnable() { // from class: com.oplus.aiunit.vision.j1
            @Override // java.lang.Runnable
            public final void run() {
                k1._init_$lambda$0(this.i);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(k1 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.initState(false);
    }

    private final synchronized void initState(boolean isSync) {
        try {
            if (Trace.isEnabled()) {
                Trace.beginSection("AIConnector(" + this.TAG + ")#initState isSync=" + isSync);
            }
            if (!this.isConnected.get() || !r1.INSTANCE.i()) {
                synchronized (this.initLatch) {
                    try {
                        if (this.initLatch.getCount() <= 0) {
                            this.initLatch = new CountDownLatch(1);
                        }
                        Unit unit = Unit.INSTANCE;
                    } finally {
                    }
                }
                r1.INSTANCE.g(this.context, this.aiCallback, o1.a.e());
                if (isSync && !Intrinsics.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
                    try {
                        this.initLatch.await(3L, TimeUnit.SECONDS);
                    } catch (Exception e) {
                        this.isConnected.set(r1.INSTANCE.i());
                        o1.n(this.TAG, "initState connect wait exception. " + e.getMessage());
                    }
                }
            }
            o1.a(this.TAG, "initState: isConnected = " + this.isConnected);
            if (Trace.isEnabled()) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (Trace.isEnabled()) {
                Trace.endSection();
            }
            throw th;
        }
    }

    private final void resetState() {
        this.isStarted.set(false);
        this.isConnected.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopAsync$lambda$5(k1 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.stop();
    }

    public final void add(@NotNull h1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.callbackList.contains(this.aiCallback)) {
            return;
        }
        this.callbackList.add(callback);
    }

    public boolean checkSupported() {
        r1.Companion aVar = r1.INSTANCE;
        Context context = this.context;
        String name = this.detector.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.isSupported = aVar.j(context, name, getExtras());
        return isSupported();
    }

    public final synchronized void clear() {
        this.callbackList.clear();
        this.detector.removeUnit();
        r1.INSTANCE.n(this.aiCallback);
        boolean zRemoveCallback = this.detector.removeCallback(this.aiCallback);
        o1.f(this.TAG, "clear removeInner " + zRemoveCallback);
        resetState();
    }

    public final synchronized void destroy() {
        o1.f(this.TAG, "destroy: " + this.detector.getName() + ", isStarted = " + this.isStarted + ", isConnected = " + this.isConnected);
        stopAndClear();
    }

    public final int getApi() {
        return this.detector.getApiLevel();
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final com.oplus.aiunit.core.data.a getDetectData() {
        com.oplus.aiunit.core.data.a detectData = this.detector.getDetectData();
        Intrinsics.checkNotNullExpressionValue(detectData, "getDetectData(...)");
        return detectData;
    }

    @NotNull
    public final String getDetectName() {
        String name = this.detector.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @NotNull
    public final FrameDetector<I, O> getDetector() {
        return this.detector;
    }

    @NotNull
    public final Bundle getExtras() {
        Bundle extras = this.detector.getExtras();
        Intrinsics.checkNotNullExpressionValue(extras, "getExtras(...)");
        return extras;
    }

    public final int getProtocol() {
        return this.detector.getProtocol();
    }

    @NotNull
    public final Bundle getRunningInfo() {
        Bundle unstableRunningInfo = this.detector.getUnstableRunningInfo();
        Intrinsics.checkNotNullExpressionValue(unstableRunningInfo, "getUnstableRunningInfo(...)");
        return unstableRunningInfo;
    }

    public final int getRunningType() {
        return this.detector.getUnstableRunningType();
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @Deprecated(message = "No longer use", replaceWith = @ReplaceWith(expression = "getDetectName", imports = {}))
    @NotNull
    public final String getUnitName() {
        String name = this.detector.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public final synchronized void initSync() {
        initState(true);
        if (this.isConnected.get()) {
            start();
        }
    }

    public final boolean isSupported() {
        if (!this.isSupported) {
            r1.Companion aVar = r1.INSTANCE;
            Context context = this.context;
            String name = this.detector.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            this.isSupported = aVar.j(context, name, getExtras());
        }
        return this.isSupported;
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "getDetectData", imports = {}))
    @NotNull
    public final yo5 query() {
        yo5 yo5VarQuery = this.detector.query();
        Intrinsics.checkNotNullExpressionValue(yo5VarQuery, "query(...)");
        return yo5VarQuery;
    }

    public final boolean remove(@NotNull h1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return this.callbackList.remove(callback);
    }

    public void removeUnitCache() {
        this.detector.removeUnit();
    }

    @Nullable
    public final <R> R runAction(@NotNull a<R> action) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            if (Trace.isEnabled()) {
                Trace.beginSection("AIConnector(" + this.TAG + ")#runAction");
            }
            o1.a(this.TAG, "runAction for " + getDetectName());
            long jCurrentTimeMillis = System.currentTimeMillis();
            initState(true);
            if (!this.isConnected.get()) {
                o1.n(this.TAG, "runAction no connected!");
                return action.failure(ErrorCode.kErrorInvalidServiceState, "service no connected");
            }
            int iStart = start();
            if (!this.isStarted.get()) {
                o1.n(this.TAG, "runAction no started!");
                ErrorCode errorCodeFind = ErrorCode.find(iStart);
                Intrinsics.checkNotNullExpressionValue(errorCodeFind, "find(...)");
                R rFailure = action.failure(errorCodeFind, "unit start failed");
                if (Trace.isEnabled()) {
                    Trace.endSection();
                }
                return rFailure;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = (R) Result.m4889constructorimpl(action.run());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                action.failure(ErrorCode.kErrorProcessFail, "runAction failed: " + thM4892exceptionOrNullimpl.getMessage());
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = (R) null;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            o1.f(this.TAG, "runAction: " + getDetectName() + " cost time " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms");
            if (Trace.isEnabled()) {
                Trace.endSection();
            }
            return (R) objM4889constructorimpl;
        } finally {
            if (Trace.isEnabled()) {
                Trace.endSection();
            }
        }
    }

    public void setSharedMemoryPool(@NotNull int[] pool) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        this.detector.setConfigMemoryPool(pool);
    }

    public final void setSupported(boolean z) {
        this.isSupported = z;
    }

    public final synchronized int start() {
        try {
            if (Trace.isEnabled()) {
                Trace.beginSection("AIConnector(" + this.TAG + ")#start");
            }
            initState(true);
            if (this.isStarted.get() && this.detector.checkActive().booleanValue()) {
                if (Trace.isEnabled()) {
                    Trace.endSection();
                }
                return 0;
            }
            this.detector.addCallback(this.aiCallback);
            Ref.IntRef intRef = new Ref.IntRef();
            long jCurrentTimeMillis = System.currentTimeMillis();
            intRef.element = this.detector.start();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            o1.f(this.TAG, "start code = " + intRef.element + ", cost time = " + jCurrentTimeMillis2);
            if (intRef.element == 0) {
                this.isStarted.set(true);
            }
            int i = intRef.element;
            if (Trace.isEnabled()) {
                Trace.endSection();
            }
            return i;
        } catch (Throwable th) {
            if (Trace.isEnabled()) {
                Trace.endSection();
            }
            throw th;
        }
    }

    public synchronized void stop() {
        try {
            o1.f(this.TAG, "stop: " + this.detector.getName() + ", isStarted = " + this.isStarted + ", isConnected = " + this.isConnected);
            if (this.isStarted.get()) {
                this.detector.stop();
                this.isStarted.set(false);
            }
            if (this.isConnected.get()) {
                this.isConnected.set(false);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void stopAndClear() {
        stop();
        clear();
    }

    public final void stopAsync() {
        this.detector.getExecutor().execute(new Runnable() { // from class: com.oplus.aiunit.vision.i1
            @Override // java.lang.Runnable
            public final void run() {
                k1.stopAsync$lambda$5(this.i);
            }
        });
    }
}
