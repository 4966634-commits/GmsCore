package com.heytap.nearx.cloudconfig.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.datasource.DirConfig;
import com.heytap.nearx.cloudconfig.device.DeviceInfo;
import com.oplus.aiunit.vision.gq9;
import com.oplus.aiunit.vision.n2b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/heytap/nearx/cloudconfig/receiver/NetStateChangeReceiver;", "Landroid/content/BroadcastReceiver;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfigCtrl", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "dirConfig", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "networkType", "d", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "currNetworkType", "", "b", "Z", "ignoreFirst", "Ljava/lang/Runnable;", "c", "Ljava/lang/Runnable;", "checkRunnable", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "e", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class NetStateChangeReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: from kotlin metadata */
    public String currNetworkType;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean ignoreFirst;

    /* renamed from: c, reason: from kotlin metadata */
    public final Runnable checkRunnable;

    /* renamed from: d, reason: from kotlin metadata */
    public final CloudConfigCtrl cloudConfigCtrl;

    /* renamed from: e, reason: from kotlin metadata */
    public final DirConfig dirConfig;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            DeviceInfo.Companion companion = DeviceInfo.INSTANCE;
            Context context = NetStateChangeReceiver.this.cloudConfigCtrl.getContext();
            if (context == null) {
                Intrinsics.throwNpe();
            }
            String strB = companion.b(context);
            if (Intrinsics.areEqual(NetStateChangeReceiver.this.currNetworkType, strB)) {
                n2b.b(NetStateChangeReceiver.this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", "延时过后判断当前网络状态", null, null, 12, null);
                NetStateChangeReceiver.this.d(strB);
            }
        }
    }

    public NetStateChangeReceiver(@NotNull CloudConfigCtrl cloudConfigCtrl, @NotNull DirConfig dirConfig) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        this.cloudConfigCtrl = cloudConfigCtrl;
        this.dirConfig = dirConfig;
        this.currNetworkType = gq9.a();
        this.checkRunnable = new a();
    }

    public final void d(String networkType) {
        if (this.dirConfig.D() == 0) {
            n2b.b(this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", "本地没有配置,现在开始拉取... ...", null, null, 12, null);
            this.cloudConfigCtrl.t(true);
            return;
        }
        int networkChangeState = this.dirConfig.getNetworkChangeState();
        if (networkChangeState == 0) {
            if (Intrinsics.areEqual(networkType, "UNKNOWN")) {
                return;
            }
            n2b.b(this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", "配置项设置全网络状态下载.....切换[" + networkType + "]...开始更新", null, null, 12, null);
            this.cloudConfigCtrl.t(true);
            return;
        }
        if (networkChangeState != 1) {
            n2b.b(this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", "当前网络更新类型：" + this.dirConfig.getNetworkChangeState(), null, null, 12, null);
            return;
        }
        if (Intrinsics.areEqual(networkType, "WIFI")) {
            n2b.b(this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", "配置项设置仅WIFI状态下载.....切换[" + networkType + "]...开始更新", null, null, 12, null);
            this.cloudConfigCtrl.t(true);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @NotNull Intent intent) {
        Intrinsics.checkParameterIsNotNull(intent, "intent");
        if (!this.ignoreFirst) {
            this.ignoreFirst = true;
            return;
        }
        if (Intrinsics.areEqual("android.net.conn.CONNECTIVITY_CHANGE", intent.getAction())) {
            n2b.b(this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", "监听到网络变化", null, null, 12, null);
            DeviceInfo.Companion companion = DeviceInfo.INSTANCE;
            if (context == null) {
                Intrinsics.throwNpe();
            }
            String strB = companion.b(context);
            this.cloudConfigCtrl.v().e(strB);
            if (Intrinsics.areEqual(this.currNetworkType, strB)) {
                return;
            }
            this.currNetworkType = strB;
            if (this.dirConfig.D() == 0) {
                Handler handler = new Handler();
                handler.removeCallbacks(this.checkRunnable);
                handler.postDelayed(this.checkRunnable, 1L);
            } else if (this.cloudConfigCtrl.getNetworkChangeUpdateSwitch()) {
                Handler handler2 = new Handler();
                handler2.removeCallbacks(this.checkRunnable);
                handler2.postDelayed(this.checkRunnable, 10000L);
            }
        }
    }
}
