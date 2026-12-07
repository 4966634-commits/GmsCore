package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.device.DeviceInfo;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u0013\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u0016J\u000f\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u0016J3\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010\u0016R\u0016\u0010&\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010*R\u001c\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b<\u00103R\u0014\u0010?\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b>\u00103R$\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010%R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lcom/oplus/aiunit/vision/if4;", "Lcom/oplus/aiunit/vision/wv9;", "", "retryNum", "", "retryTime", "<init>", "(IJ)V", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfigCtrl", "Landroid/content/Context;", "context", "", "", "map", "", "c", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Landroid/content/Context;Ljava/util/Map;)V", "tag", "b", "(Ljava/lang/String;)V", "d", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()J", "q", "Ljava/util/concurrent/ScheduledFuture;", TtmlNode.TAG_P, "()Ljava/util/concurrent/ScheduledFuture;", "n", "r", "state", "success", "errorMessage", CmcdData.STREAMING_FORMAT_SS, "(ILjava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "o", "I", "calculationNum", "Ljava/util/concurrent/ScheduledExecutorService;", "Ljava/util/concurrent/ScheduledExecutorService;", "mScheduleService", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "mConfigCtrl", "Ljava/util/concurrent/ScheduledFuture;", "mScheduledFuture", "", "e", "Z", "mNetState", "f", "Ljava/lang/String;", "currTime", "Lcom/heytap/nearx/cloudconfig/device/DeviceInfo;", "g", "Lcom/heytap/nearx/cloudconfig/device/DeviceInfo;", "mDeviceInfo", CmcdData.STREAMING_FORMAT_HLS, "Landroid/content/Context;", "mContext", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "netDownStateErrorMsg", "j", "netConnectStateErrorMsg", "", "k", "Ljava/util/Map;", "mStatisticsData", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "J", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class if4 implements wv9 {

    /* renamed from: a, reason: from kotlin metadata */
    public int calculationNum;

    /* renamed from: b, reason: from kotlin metadata */
    public ScheduledExecutorService mScheduleService;

    /* renamed from: c, reason: from kotlin metadata */
    public CloudConfigCtrl mConfigCtrl;

    /* renamed from: d, reason: from kotlin metadata */
    public ScheduledFuture<?> mScheduledFuture;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean mNetState;

    /* renamed from: g, reason: from kotlin metadata */
    public DeviceInfo mDeviceInfo;

    /* renamed from: h, reason: from kotlin metadata */
    public Context mContext;

    /* renamed from: k, reason: from kotlin metadata */
    public Map<String, String> mStatisticsData;

    /* renamed from: l, reason: from kotlin metadata */
    public int retryNum;

    /* renamed from: m, reason: from kotlin metadata */
    public long retryTime;

    /* renamed from: f, reason: from kotlin metadata */
    public String currTime = "";

    /* renamed from: i, reason: from kotlin metadata */
    public final String netDownStateErrorMsg = "网络处于关闭状态....重试失败";

    /* renamed from: j, reason: from kotlin metadata */
    public final String netConnectStateErrorMsg = "网络处于连接状态....重试失败";

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            n2b logger;
            ScheduledExecutorService scheduledExecutorService = if4.this.mScheduleService;
            if (scheduledExecutorService == null) {
                Intrinsics.throwNpe();
            }
            if (scheduledExecutorService.isShutdown()) {
                return;
            }
            if4 if4Var = if4.this;
            DeviceInfo deviceInfo = if4Var.mDeviceInfo;
            if (deviceInfo == null) {
                Intrinsics.throwNpe();
            }
            if4Var.mNetState = deviceInfo.H();
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            if (threadCurrentThread.isInterrupted()) {
                CloudConfigCtrl cloudConfigCtrl = if4.this.mConfigCtrl;
                if (cloudConfigCtrl == null || (logger = cloudConfigCtrl.getLogger()) == null) {
                    return;
                }
                n2b.b(logger, "CustomPolicyTAG", "custom retry policy exception", null, null, 12, null);
                return;
            }
            if (if4.this.mNetState && if4.this.calculationNum > 0) {
                if4.this.r();
            } else {
                if4 if4Var2 = if4.this;
                if4Var2.calculationNum = if4Var2.retryNum;
            }
        }
    }

    public if4(int i, long j) {
        this.retryNum = i;
        this.retryTime = j;
        if (i <= 0) {
            this.retryNum = 1;
        }
        if (j <= 0) {
            this.retryTime = 30L;
        }
        this.calculationNum = this.retryNum;
        this.mScheduleService = Executors.newScheduledThreadPool(1);
    }

    @Override // com.oplus.aiunit.vision.wv9
    public long a() {
        return this.retryTime * 1000;
    }

    @Override // com.oplus.aiunit.vision.wv9
    public void b(@NotNull String tag) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        if (Intrinsics.areEqual(this.currTime, tag)) {
            return;
        }
        this.currTime = tag;
        q();
    }

    @Override // com.oplus.aiunit.vision.wv9
    public void c(@NotNull CloudConfigCtrl cloudConfigCtrl, @NotNull Context context, @NotNull Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(map, "map");
        this.mContext = context;
        this.mConfigCtrl = cloudConfigCtrl;
        this.mDeviceInfo = new DeviceInfo(context);
        Map<String, String> mutableMap = MapsKt.toMutableMap(map);
        this.mStatisticsData = mutableMap;
        if (mutableMap == null) {
            Intrinsics.throwNpe();
        }
        mutableMap.put("net_type", DeviceInfo.INSTANCE.b(context));
        Map<String, String> map2 = this.mStatisticsData;
        if (map2 == null) {
            Intrinsics.throwNpe();
        }
        map2.put("client_version", "2.4.2.9");
    }

    @Override // com.oplus.aiunit.vision.wv9
    public void d() {
        this.calculationNum = this.retryNum;
    }

    public final void n() {
        n2b logger;
        if (this.mScheduledFuture != null) {
            CloudConfigCtrl cloudConfigCtrl = this.mConfigCtrl;
            if (cloudConfigCtrl != null && (logger = cloudConfigCtrl.getLogger()) != null) {
                n2b.b(logger, "CustomPolicyTAG", "custom retry policy cancel Task", null, null, 12, null);
            }
            ScheduledFuture<?> scheduledFuture = this.mScheduledFuture;
            Boolean boolValueOf = scheduledFuture != null ? Boolean.valueOf(scheduledFuture.cancel(true)) : null;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                return;
            }
            this.mScheduledFuture = null;
        }
    }

    public final void o() {
        CloudConfigCtrl cloudConfigCtrl = this.mConfigCtrl;
        if (cloudConfigCtrl != null) {
            Context context = this.mContext;
            if (context == null) {
                Intrinsics.throwNpe();
            }
            boolean z = this.mNetState;
            cloudConfigCtrl.c(context, "10010", "10013", s(z ? -10 : -9, "false", z ? this.netConnectStateErrorMsg : this.netDownStateErrorMsg));
        }
    }

    public final ScheduledFuture<?> p() {
        ScheduledExecutorService scheduledExecutorService = this.mScheduleService;
        if (scheduledExecutorService == null) {
            Intrinsics.throwNpe();
        }
        a aVar = new a();
        long j = this.retryTime;
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = scheduledExecutorService.scheduleAtFixedRate(aVar, j, j, TimeUnit.SECONDS);
        Intrinsics.checkExpressionValueIsNotNull(scheduledFutureScheduleAtFixedRate, "mScheduleService!!.sched…ryTime, TimeUnit.SECONDS)");
        return scheduledFutureScheduleAtFixedRate;
    }

    public final void q() {
        if (this.calculationNum <= 0) {
            this.calculationNum = this.retryNum;
            o();
        } else {
            if (this.mScheduledFuture != null) {
                n();
            }
            this.mScheduledFuture = p();
        }
    }

    public final void r() {
        n2b logger;
        CloudConfigCtrl cloudConfigCtrl = this.mConfigCtrl;
        if (cloudConfigCtrl != null && (logger = cloudConfigCtrl.getLogger()) != null) {
            n2b.b(logger, "CustomPolicyTAG", "custom retry policy netState:" + this.mNetState + " start", null, null, 12, null);
        }
        CloudConfigCtrl cloudConfigCtrl2 = this.mConfigCtrl;
        if (cloudConfigCtrl2 != null) {
            cloudConfigCtrl2.t(true);
        }
        this.calculationNum--;
        n();
    }

    public final Map<String, String> s(int state, String success, String errorMessage) {
        Map<String, String> map = this.mStatisticsData;
        if (map == null) {
            Intrinsics.throwNpe();
        }
        map.put("time_stamp", String.valueOf(System.currentTimeMillis()));
        Map<String, String> map2 = this.mStatisticsData;
        if (map2 == null) {
            Intrinsics.throwNpe();
        }
        map2.put("step", String.valueOf(state));
        Map<String, String> map3 = this.mStatisticsData;
        if (map3 == null) {
            Intrinsics.throwNpe();
        }
        map3.put("is_success", success);
        Map<String, String> map4 = this.mStatisticsData;
        if (map4 == null) {
            Intrinsics.throwNpe();
        }
        map4.put("error_message", errorMessage);
        Map<String, String> map5 = this.mStatisticsData;
        if (map5 == null) {
            Intrinsics.throwNpe();
        }
        return MapsKt.toMap(map5);
    }
}
