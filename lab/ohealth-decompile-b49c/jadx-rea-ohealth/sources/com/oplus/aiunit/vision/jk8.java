package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.httpdns.HttpDnsCore;
import com.heytap.httpdns.env.DeviceResource;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \"2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/jk8;", "", "Lcom/heytap/httpdns/HttpDnsCore;", "httpDnsCore", "<init>", "(Lcom/heytap/httpdns/HttpDnsCore;)V", "Lcom/heytap/httpdns/env/DeviceResource;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/httpdns/env/DeviceResource;", "deviceResource", "Lcom/oplus/aiunit/vision/n2b;", "b", "Lcom/oplus/aiunit/vision/n2b;", "log", "Ljava/util/concurrent/ExecutorService;", "c", "Ljava/util/concurrent/ExecutorService;", "executor", "Ljava/util/concurrent/ConcurrentHashMap;", "", "d", "Ljava/util/concurrent/ConcurrentHashMap;", "pendingCmdMap", "Landroid/content/SharedPreferences;", "e", "Landroid/content/SharedPreferences;", "spConfig", "f", "Ljava/lang/Object;", "GLOBAL_CMD_LOCK", "g", "Lcom/heytap/httpdns/HttpDnsCore;", "getHttpDnsCore", "()Lcom/heytap/httpdns/HttpDnsCore;", "k", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class jk8 {

    /* renamed from: a, reason: from kotlin metadata */
    public final DeviceResource deviceResource;

    /* renamed from: b, reason: from kotlin metadata */
    public final n2b log;

    /* renamed from: c, reason: from kotlin metadata */
    public final ExecutorService executor;

    /* renamed from: d, reason: from kotlin metadata */
    public final ConcurrentHashMap<String, String> pendingCmdMap;

    /* renamed from: e, reason: from kotlin metadata */
    public final SharedPreferences spConfig;

    /* renamed from: f, reason: from kotlin metadata */
    public final Object GLOBAL_CMD_LOCK;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final HttpDnsCore httpDnsCore;

    /* renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String h = "gslb_cmd_ver_global_exec_time";

    @NotNull
    public static final String i = "gslb_cmd_ver_global";

    @NotNull
    public static final String j = "gslb_cmd_ver_host_";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/jk8$a;", "", "<init>", "()V", "", "KEY_GSLB_CMD_VER_GLOBAL", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "KEY_GSLB_CMD_VER_HOST", "b", "CMD_DELEMITER", "CMD_VERSION_DELEMITER", "TAG", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.jk8$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final String a() {
            return jk8.i;
        }

        @NotNull
        public final String b() {
            return jk8.j;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public jk8(@NotNull HttpDnsCore httpDnsCore) {
        Intrinsics.checkNotNullParameter(httpDnsCore, "httpDnsCore");
        this.httpDnsCore = httpDnsCore;
        DeviceResource deviceResourceF = httpDnsCore.getDeviceResource();
        this.deviceResource = deviceResourceF;
        this.log = deviceResourceF.getLogger();
        this.executor = deviceResourceF.getIoExecutor();
        this.pendingCmdMap = new ConcurrentHashMap<>();
        this.spConfig = deviceResourceF.getSpConfig();
        this.GLOBAL_CMD_LOCK = new Object();
    }
}
