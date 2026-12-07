package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.dataShare.StravaActivity;
import com.platform.account.webview.constant.Constants;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 $2\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\u0003J\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001d\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/up0;", "Lcom/oplus/aiunit/vision/yhn;", "<init>", "()V", "", "now", "remainingNanos", "(J)J", "", "enter", "", "exit", "()Z", "timedOut", "Lcom/oplus/aiunit/vision/ypi;", "sink", "(Lcom/oplus/aiunit/vision/ypi;)Lcom/oplus/aiunit/vision/ypi;", "Lcom/oplus/aiunit/vision/ztj;", "source", "(Lcom/oplus/aiunit/vision/ztj;)Lcom/oplus/aiunit/vision/ztj;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Function0;", "block", "withTimeout", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Ljava/io/IOException;", "cause", "access$newTimeoutException", "(Ljava/io/IOException;)Ljava/io/IOException;", "newTimeoutException", "inQueue", "Z", Constants.JS_VIP_NEXT_BTN_PRESS, "Lcom/oplus/aiunit/vision/up0;", "timeoutAt", "J", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public class up0 extends yhn {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long IDLE_TIMEOUT_MILLIS;
    private static final long IDLE_TIMEOUT_NANOS;
    private static final int TIMEOUT_WRITE_SIZE = 65536;

    @NotNull
    private static final Condition condition;

    @Nullable
    private static up0 head;

    @NotNull
    private static final ReentrantLock lock;
    private boolean inQueue;

    @Nullable
    private up0 next;
    private long timeoutAt;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/up0$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/up0;", "c", "()Lcom/oplus/aiunit/vision/up0;", "node", "", "timeoutNanos", "", "hasDeadline", "", "g", "(Lcom/oplus/aiunit/vision/up0;JZ)V", "d", "(Lcom/oplus/aiunit/vision/up0;)Z", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "f", "()Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/Condition;", "condition", "Ljava/util/concurrent/locks/Condition;", "e", "()Ljava/util/concurrent/locks/Condition;", "IDLE_TIMEOUT_MILLIS", "J", "IDLE_TIMEOUT_NANOS", "", "TIMEOUT_WRITE_SIZE", "I", TtmlNode.TAG_HEAD, "Lcom/oplus/aiunit/vision/up0;", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAsyncTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,331:1\n1#2:332\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.up0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final up0 c() throws InterruptedException {
            up0 up0Var = up0.head;
            Intrinsics.checkNotNull(up0Var);
            up0 up0Var2 = up0Var.next;
            if (up0Var2 == null) {
                long jNanoTime = System.nanoTime();
                e().await(up0.IDLE_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS);
                up0 up0Var3 = up0.head;
                Intrinsics.checkNotNull(up0Var3);
                if (up0Var3.next != null || System.nanoTime() - jNanoTime < up0.IDLE_TIMEOUT_NANOS) {
                    return null;
                }
                return up0.head;
            }
            long jRemainingNanos = up0Var2.remainingNanos(System.nanoTime());
            if (jRemainingNanos > 0) {
                e().await(jRemainingNanos, TimeUnit.NANOSECONDS);
                return null;
            }
            up0 up0Var4 = up0.head;
            Intrinsics.checkNotNull(up0Var4);
            up0Var4.next = up0Var2.next;
            up0Var2.next = null;
            return up0Var2;
        }

        public final boolean d(up0 node) {
            ReentrantLock reentrantLockF = up0.INSTANCE.f();
            reentrantLockF.lock();
            try {
                if (!node.inQueue) {
                    return false;
                }
                node.inQueue = false;
                for (up0 up0Var = up0.head; up0Var != null; up0Var = up0Var.next) {
                    if (up0Var.next == node) {
                        up0Var.next = node.next;
                        node.next = null;
                        return false;
                    }
                }
                reentrantLockF.unlock();
                return true;
            } finally {
                reentrantLockF.unlock();
            }
        }

        @NotNull
        public final Condition e() {
            return up0.condition;
        }

        @NotNull
        public final ReentrantLock f() {
            return up0.lock;
        }

        public final void g(up0 node, long timeoutNanos, boolean hasDeadline) {
            ReentrantLock reentrantLockF = up0.INSTANCE.f();
            reentrantLockF.lock();
            try {
                if (node.inQueue) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                node.inQueue = true;
                if (up0.head == null) {
                    up0.head = new up0();
                    new b().start();
                }
                long jNanoTime = System.nanoTime();
                if (timeoutNanos != 0 && hasDeadline) {
                    node.timeoutAt = Math.min(timeoutNanos, node.deadlineNanoTime() - jNanoTime) + jNanoTime;
                } else if (timeoutNanos != 0) {
                    node.timeoutAt = timeoutNanos + jNanoTime;
                } else {
                    if (!hasDeadline) {
                        throw new AssertionError();
                    }
                    node.timeoutAt = node.deadlineNanoTime();
                }
                long jRemainingNanos = node.remainingNanos(jNanoTime);
                up0 up0Var = up0.head;
                Intrinsics.checkNotNull(up0Var);
                while (up0Var.next != null) {
                    up0 up0Var2 = up0Var.next;
                    Intrinsics.checkNotNull(up0Var2);
                    if (jRemainingNanos < up0Var2.remainingNanos(jNanoTime)) {
                        break;
                    }
                    up0Var = up0Var.next;
                    Intrinsics.checkNotNull(up0Var);
                }
                node.next = up0Var.next;
                up0Var.next = node;
                if (up0Var == up0.head) {
                    up0.INSTANCE.e().signal();
                }
                Unit unit = Unit.INSTANCE;
                reentrantLockF.unlock();
            } catch (Throwable th) {
                reentrantLockF.unlock();
                throw th;
            }
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/vision/up0$b;", "Ljava/lang/Thread;", "<init>", "()V", "", "run", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock reentrantLockF;
            up0 up0VarC;
            while (true) {
                try {
                    Companion companion = up0.INSTANCE;
                    reentrantLockF = companion.f();
                    reentrantLockF.lock();
                    try {
                        up0VarC = companion.c();
                    } finally {
                        reentrantLockF.unlock();
                    }
                } catch (InterruptedException unused) {
                }
                if (up0VarC == up0.head) {
                    up0.head = null;
                    return;
                }
                Unit unit = Unit.INSTANCE;
                reentrantLockF.unlock();
                if (up0VarC != null) {
                    up0VarC.timedOut();
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/oplus/aiunit/vision/up0$c", "Lcom/oplus/aiunit/vision/ypi;", "Lcom/oplus/aiunit/vision/l22;", "source", "", "byteCount", "", "write", "(Lcom/oplus/aiunit/vision/l22;J)V", "flush", "()V", "close", "Lcom/oplus/aiunit/vision/up0;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/up0;", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAsyncTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$sink$1\n+ 2 AsyncTimeout.kt\nokio/AsyncTimeout\n*L\n1#1,331:1\n146#2,11:332\n146#2,11:343\n146#2,11:354\n*S KotlinDebug\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$sink$1\n*L\n102#1:332,11\n108#1:343,11\n112#1:354,11\n*E\n"})
    public static final class c implements ypi {
        public final /* synthetic */ ypi j;

        public c(ypi ypiVar) {
            this.j = ypiVar;
        }

        @Override // com.oplus.aiunit.vision.ypi, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            up0 up0Var = up0.this;
            ypi ypiVar = this.j;
            up0Var.enter();
            try {
                ypiVar.close();
                Unit unit = Unit.INSTANCE;
                if (up0Var.exit()) {
                    throw up0Var.access$newTimeoutException(null);
                }
            } catch (IOException e) {
                if (!up0Var.exit()) {
                    throw e;
                }
                throw up0Var.access$newTimeoutException(e);
            } finally {
                up0Var.exit();
            }
        }

        @Override // com.oplus.aiunit.vision.ypi, java.io.Flushable
        public void flush() throws IOException {
            up0 up0Var = up0.this;
            ypi ypiVar = this.j;
            up0Var.enter();
            try {
                ypiVar.flush();
                Unit unit = Unit.INSTANCE;
                if (up0Var.exit()) {
                    throw up0Var.access$newTimeoutException(null);
                }
            } catch (IOException e) {
                if (!up0Var.exit()) {
                    throw e;
                }
                throw up0Var.access$newTimeoutException(e);
            } finally {
                up0Var.exit();
            }
        }

        @Override // com.oplus.aiunit.vision.ypi
        @NotNull
        /* renamed from: h, reason: from getter and merged with bridge method [inline-methods] */
        public up0 getTimeout() {
            return up0.this;
        }

        @NotNull
        public String toString() {
            return "AsyncTimeout.sink(" + this.j + ')';
        }

        @Override // com.oplus.aiunit.vision.ypi
        public void write(@NotNull l22 source, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            e.b(source.getSize(), 0L, byteCount);
            while (true) {
                long j = 0;
                if (byteCount <= 0) {
                    return;
                }
                zvh zvhVar = source.head;
                Intrinsics.checkNotNull(zvhVar);
                while (true) {
                    if (j >= 65536) {
                        break;
                    }
                    j += zvhVar.limit - zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String;
                    if (j >= byteCount) {
                        j = byteCount;
                        break;
                    } else {
                        zvhVar = zvhVar.com.platform.account.webview.constant.Constants.JS_VIP_NEXT_BTN_PRESS java.lang.String;
                        Intrinsics.checkNotNull(zvhVar);
                    }
                }
                up0 up0Var = up0.this;
                ypi ypiVar = this.j;
                up0Var.enter();
                try {
                    try {
                        ypiVar.write(source, j);
                        Unit unit = Unit.INSTANCE;
                        if (up0Var.exit()) {
                            throw up0Var.access$newTimeoutException(null);
                        }
                        byteCount -= j;
                    } catch (IOException e) {
                        if (!up0Var.exit()) {
                            throw e;
                        }
                        throw up0Var.access$newTimeoutException(e);
                    }
                } catch (Throwable th) {
                    up0Var.exit();
                    throw th;
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/oplus/aiunit/vision/up0$d", "Lcom/oplus/aiunit/vision/ztj;", "Lcom/oplus/aiunit/vision/l22;", "sink", "", "byteCount", StravaActivity.READ_SCOPE, "(Lcom/oplus/aiunit/vision/l22;J)J", "", "close", "()V", "Lcom/oplus/aiunit/vision/up0;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/up0;", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAsyncTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$source$1\n+ 2 AsyncTimeout.kt\nokio/AsyncTimeout\n*L\n1#1,331:1\n146#2,11:332\n146#2,11:343\n*S KotlinDebug\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$source$1\n*L\n128#1:332,11\n132#1:343,11\n*E\n"})
    public static final class d implements ztj {
        public final /* synthetic */ ztj j;

        public d(ztj ztjVar) {
            this.j = ztjVar;
        }

        @Override // com.oplus.aiunit.vision.ztj, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            up0 up0Var = up0.this;
            ztj ztjVar = this.j;
            up0Var.enter();
            try {
                ztjVar.close();
                Unit unit = Unit.INSTANCE;
                if (up0Var.exit()) {
                    throw up0Var.access$newTimeoutException(null);
                }
            } catch (IOException e) {
                if (!up0Var.exit()) {
                    throw e;
                }
                throw up0Var.access$newTimeoutException(e);
            } finally {
                up0Var.exit();
            }
        }

        @Override // com.oplus.aiunit.vision.ztj
        @NotNull
        /* renamed from: h, reason: from getter and merged with bridge method [inline-methods] */
        public up0 getTimeout() {
            return up0.this;
        }

        @Override // com.oplus.aiunit.vision.ztj
        public long read(@NotNull l22 sink, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            up0 up0Var = up0.this;
            ztj ztjVar = this.j;
            up0Var.enter();
            try {
                long j = ztjVar.read(sink, byteCount);
                if (up0Var.exit()) {
                    throw up0Var.access$newTimeoutException(null);
                }
                return j;
            } catch (IOException e) {
                if (up0Var.exit()) {
                    throw up0Var.access$newTimeoutException(e);
                }
                throw e;
            } finally {
                up0Var.exit();
            }
        }

        @NotNull
        public String toString() {
            return "AsyncTimeout.source(" + this.j + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        lock = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "lock.newCondition()");
        condition = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        IDLE_TIMEOUT_MILLIS = millis;
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long remainingNanos(long now) {
        return this.timeoutAt - now;
    }

    @PublishedApi
    @NotNull
    public final IOException access$newTimeoutException(@Nullable IOException cause) {
        return newTimeoutException(cause);
    }

    public final void enter() {
        long timeoutNanos = getTimeoutNanos();
        boolean hasDeadline = getHasDeadline();
        if (timeoutNanos != 0 || hasDeadline) {
            INSTANCE.g(this, timeoutNanos, hasDeadline);
        }
    }

    public final boolean exit() {
        return INSTANCE.d(this);
    }

    @NotNull
    public IOException newTimeoutException(@Nullable IOException cause) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (cause != null) {
            interruptedIOException.initCause(cause);
        }
        return interruptedIOException;
    }

    @NotNull
    public final ypi sink(@NotNull ypi sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return new c(sink);
    }

    @NotNull
    public final ztj source(@NotNull ztj source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new d(source);
    }

    public void timedOut() {
    }

    public final <T> T withTimeout(@NotNull Function0<? extends T> block) throws IOException {
        Intrinsics.checkNotNullParameter(block, "block");
        enter();
        try {
            try {
                T tInvoke = block.invoke();
                InlineMarker.finallyStart(1);
                if (exit()) {
                    throw access$newTimeoutException(null);
                }
                InlineMarker.finallyEnd(1);
                return tInvoke;
            } catch (IOException e) {
                if (exit()) {
                    throw access$newTimeoutException(e);
                }
                throw e;
            }
        } catch (Throwable th) {
            InlineMarker.finallyStart(1);
            exit();
            InlineMarker.finallyEnd(1);
            throw th;
        }
    }
}
