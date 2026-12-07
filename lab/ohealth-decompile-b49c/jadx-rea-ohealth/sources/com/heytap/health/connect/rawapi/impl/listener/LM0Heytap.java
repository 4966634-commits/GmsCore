package com.heytap.health.connect.rawapi.impl.listener;

import android.content.Context;
import android.content.IntentFilter;
import android.os.IBinder;
import androidx.annotation.CallSuper;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.annotation.ProcessName;
import com.heytap.health.connect.rawapi.IHeytap;
import com.heytap.health.connect.rawapi.impl.listener.LM0Heytap;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.swa;
import com.oplus.aiunit.vision.yc9;
import com.oplus.health.apiprovider.ClientManager;
import java.io.PrintWriter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004*\u00013\b&\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\u0011\u0010\u0004J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J%\u0010\u001a\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u00182\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\u001c\u0010\u0004J7\u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00028\u00002\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00028\u00000 ¢\u0006\u0004\b#\u0010$J?\u0010&\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00028\u00002\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00028\u00000 ¢\u0006\u0004\b&\u0010'R\u001f\u0010-\u001a\n )*\u0004\u0018\u00010(0(8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u00102\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u00101R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00104¨\u00066"}, d2 = {"Lcom/heytap/health/connect/rawapi/impl/listener/LM0Heytap;", "Lcom/oplus/health/apiprovider/ClientManager$b;", "Lcom/oplus/health/apiprovider/ClientManager$d;", "<init>", "()V", "", "debug", "", "j", "(Z)V", "Ljava/io/PrintWriter;", "writer", "", "", "param", "dumpWithParam", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "n", "name", "Lcom/heytap/health/annotation/ProcessName;", "processName", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/heytap/health/annotation/ProcessName;)V", "d", "", "diedService", "c", "(Ljava/util/List;Lcom/heytap/health/annotation/ProcessName;)V", CmcdData.OBJECT_TYPE_MANIFEST, ExifInterface.GPS_DIRECTION_TRUE, HttpHeaders.METHOD, "defRtn", "Lkotlin/Function1;", "Lcom/heytap/health/connect/rawapi/IHeytap;", "cb", "k", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "autoCreate", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;ZLjava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Landroid/content/Context;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "()Landroid/content/Context;", "mContext", "Lcom/oplus/aiunit/vision/swa;", "Lcom/oplus/aiunit/vision/swa;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/swa;", "mClientExecutor", "com/heytap/health/connect/rawapi/impl/listener/LM0Heytap$mReAdd$1", "Lcom/heytap/health/connect/rawapi/impl/listener/LM0Heytap$mReAdd$1;", "mReAdd", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class LM0Heytap implements ClientManager.b, ClientManager.d {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i, reason: from kotlin metadata */
    public final Context mContext;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final swa mClientExecutor;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final LM0Heytap$mReAdd$1 mReAdd;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0005¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/connect/rawapi/impl/listener/LM0Heytap$a;", "", "<init>", "()V", "", "tag", "cookie", "Lkotlin/Function0;", "", "run", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "TAG", "Ljava/lang/String;", "", "LISTENER_LIMIT", "I", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.connect.rawapi.impl.listener.LM0Heytap$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull String tag, @Nullable Object cookie, @NotNull Function0<Unit> run) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(run, "run");
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                run.invoke();
            } catch (Exception e) {
                r6p.b("ListenerManager", tag + ": failed " + cookie + " e=" + e);
                ml0.n();
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > 100) {
                r6p.k("ListenerManager", tag + ": timeout " + jCurrentTimeMillis2 + "  " + cookie);
            }
        }

        public Companion() {
        }
    }

    public LM0Heytap() {
        Context contextA = jf8.a();
        this.mContext = contextA;
        this.mClientExecutor = swa.a;
        LM0Heytap$mReAdd$1 lM0Heytap$mReAdd$1 = new LM0Heytap$mReAdd$1(this);
        this.mReAdd = lM0Heytap$mReAdd$1;
        ClientManager.getInstance().addDumpables(this);
        ClientManager.getInstance().addServiceStatusListener(this);
        ClientManager.getInstance().addOnBinderFirstGetListener(new ClientManager.c() { // from class: com.oplus.aiunit.vision.yma
            @Override // com.oplus.health.apiprovider.ClientManager.c
            public final void a(String str, ProcessName processName) {
                LM0Heytap.g(this.a, str, processName);
            }
        });
        orf.a(contextA, lM0Heytap$mReAdd$1, new IntentFilter("com.heytap.health.iheytap_reconnect_api"), 4);
    }

    public static final void g(LM0Heytap lM0Heytap, String str, ProcessName processName) {
        if (Intrinsics.areEqual(str, "iheytap")) {
            lM0Heytap.m();
        }
    }

    public static final void o(LM0Heytap lM0Heytap, final String str) {
        lM0Heytap.l("tryGetBinderOnServiceAdd", true, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.bna
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LM0Heytap.p(str, (IHeytap) obj);
            }
        });
    }

    public static final Unit p(String str, IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        r6p.d("ListenerManager", "on onServiceAdd " + str + ", got binder " + iHeytap);
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final void q(@NotNull String str, @Nullable Object obj, @NotNull Function0<Unit> function0) {
        INSTANCE.a(str, obj, function0);
    }

    @Override // com.oplus.health.apiprovider.ClientManager.d
    public void a(@NotNull final String name, @NotNull ProcessName processName) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(processName, "processName");
        if (Intrinsics.areEqual(name, "iheytap")) {
            r6p.d("ListenerManager", "onServiceAdd onConnect ");
            this.mClientExecutor.g(new Runnable() { // from class: com.oplus.aiunit.vision.zma
                @Override // java.lang.Runnable
                public final void run() {
                    LM0Heytap.o(this.i, name);
                }
            });
        }
    }

    @Override // com.oplus.health.apiprovider.ClientManager.d
    public void c(@NotNull List<String> diedService, @NotNull ProcessName processName) {
        Intrinsics.checkNotNullParameter(diedService, "diedService");
        Intrinsics.checkNotNullParameter(processName, "processName");
        if (diedService.contains("iheytap")) {
            n();
        }
    }

    @Override // com.oplus.health.apiprovider.ClientManager.d
    public void d(@NotNull String name, @NotNull ProcessName processName) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(processName, "processName");
        if (Intrinsics.areEqual(name, "iheytap")) {
            n();
        }
    }

    @Override // com.oplus.health.apiprovider.ClientManager.b
    @CallSuper
    public void dumpWithParam(@NotNull PrintWriter writer, @Nullable String[] param) {
        Intrinsics.checkNotNullParameter(writer, "writer");
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final swa getMClientExecutor() {
        return this.mClientExecutor;
    }

    /* renamed from: i, reason: from getter */
    public final Context getMContext() {
        return this.mContext;
    }

    public final void j(boolean debug) {
    }

    public final <T> T k(@NotNull String method, T defRtn, @NotNull Function1<? super IHeytap, ? extends T> cb) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(cb, "cb");
        return (T) l(method, false, defRtn, cb);
    }

    public final <T> T l(@NotNull String method, boolean autoCreate, T defRtn, @NotNull Function1<? super IHeytap, ? extends T> cb) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(cb, "cb");
        IHeytap iHeytap = (IHeytap) ClientManager.getInstance().getBuildService("iheytap", autoCreate, new ClientManager.a() { // from class: com.oplus.aiunit.vision.ana
            @Override // com.oplus.health.apiprovider.ClientManager.a
            public final Object a(IBinder iBinder) {
                return IHeytap.Stub.asInterface(iBinder);
            }
        });
        if (iHeytap == null) {
            r6p.k("ListenerManager", method + ": api is null");
            return defRtn;
        }
        try {
            return cb.invoke(iHeytap);
        } catch (Exception e) {
            if (yc9.InitApi.a()) {
                r6p.l("ListenerManager", method + ": ex " + e, e);
            } else {
                r6p.k("ListenerManager", method + ": ex " + e);
            }
            return defRtn;
        }
    }

    @CallSuper
    public void m() {
        r6p.d("ListenerManager", "onConnect: " + this + "  process:" + c0f.a());
    }

    @CallSuper
    public void n() {
        r6p.d("ListenerManager", "onRemoteDied: ");
    }
}
