package com.oplus.nearx.cloudconfig.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.c2b;
import com.oplus.aiunit.vision.fq9;
import com.oplus.aiunit.vision.p96;
import com.oplus.aiunit.vision.q2b;
import com.oplus.aiunit.vision.vv5;
import com.oplus.nearx.cloudconfig.CloudConfigCtrl;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0014R\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010!¨\u0006#"}, d2 = {"Lcom/oplus/nearx/cloudconfig/receiver/NetStateReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "networkType", "Lcom/oplus/aiunit/vision/p96;", "dirConfig", "Lcom/oplus/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfigCtrl", "e", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/p96;Lcom/oplus/nearx/cloudconfig/CloudConfigCtrl;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "Landroid/content/IntentFilter;", "b", "Landroid/content/IntentFilter;", "intentFilter", "Ljava/util/WeakHashMap;", "c", "Ljava/util/WeakHashMap;", "weakHashMap", "d", "currNetworkType", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "checkRunnable", "com.oplus.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class NetStateReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: from kotlin metadata */
    public static final String TAG;

    /* renamed from: b, reason: from kotlin metadata */
    public static final IntentFilter intentFilter;

    /* renamed from: c, reason: from kotlin metadata */
    public static final WeakHashMap<CloudConfigCtrl, p96> weakHashMap;

    /* renamed from: d, reason: from kotlin metadata */
    public static String currNetworkType;

    /* renamed from: e, reason: from kotlin metadata */
    public static final Runnable checkRunnable;
    public static final NetStateReceiver f = new NetStateReceiver();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    public static final class a implements Runnable {
        public static final a i = new a();

        @Override // java.lang.Runnable
        public final void run() {
            NetStateReceiver netStateReceiver = NetStateReceiver.f;
            WeakHashMap weakHashMapD = NetStateReceiver.d(netStateReceiver);
            if (weakHashMapD == null || weakHashMapD.isEmpty()) {
                return;
            }
            for (Map.Entry entry : NetStateReceiver.d(netStateReceiver).entrySet()) {
                try {
                    CloudConfigCtrl cloudConfigCtrl = (CloudConfigCtrl) entry.getKey();
                    p96 dirConfig = (p96) entry.getValue();
                    c2b c2bVar = c2b.a;
                    NetStateReceiver netStateReceiver2 = NetStateReceiver.f;
                    c2b.b(c2bVar, NetStateReceiver.c(netStateReceiver2), "工作任务检查  " + cloudConfigCtrl.i() + "  ", null, new Object[0], 4, null);
                    String strB = NetStateReceiver.b(netStateReceiver2);
                    Intrinsics.checkExpressionValueIsNotNull(dirConfig, "dirConfig");
                    Intrinsics.checkExpressionValueIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
                    netStateReceiver2.e(strB, dirConfig, cloudConfigCtrl);
                } catch (Exception e) {
                    c2b.b(c2b.a, NetStateReceiver.c(NetStateReceiver.f), "工作任务检查出现问题  " + e.getMessage() + "  ", null, new Object[0], 4, null);
                }
            }
        }
    }

    static {
        String simpleName = NetStateReceiver.class.getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "NetStateReceiver::class.java.simpleName");
        TAG = simpleName;
        intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        weakHashMap = new WeakHashMap<>();
        currNetworkType = fq9.a();
        checkRunnable = a.i;
    }

    private NetStateReceiver() {
    }

    public static final /* synthetic */ String b(NetStateReceiver netStateReceiver) {
        return currNetworkType;
    }

    public static final /* synthetic */ String c(NetStateReceiver netStateReceiver) {
        return TAG;
    }

    public static final /* synthetic */ WeakHashMap d(NetStateReceiver netStateReceiver) {
        return weakHashMap;
    }

    public final void e(String networkType, p96 dirConfig, CloudConfigCtrl cloudConfigCtrl) {
        int networkChangeState = dirConfig.getNetworkChangeState();
        if (networkChangeState == -2) {
            cloudConfigCtrl.d();
            q2b.a(null, TAG, "配置项未下载....开始更新", null, null, 12, null);
            cloudConfigCtrl.a(true);
            return;
        }
        if (networkChangeState == 0) {
            if (Intrinsics.areEqual(networkType, "UNKNOWN")) {
                return;
            }
            cloudConfigCtrl.d();
            q2b.a(null, TAG, "配置项设置全网络状态下载.....切换[" + networkType + "]...开始更新", null, null, 12, null);
            cloudConfigCtrl.a(true);
            return;
        }
        if (networkChangeState != 1) {
            cloudConfigCtrl.d();
            q2b.a(null, TAG, "当前网络更新类型：" + dirConfig.getNetworkChangeState(), null, null, 12, null);
            return;
        }
        if (Intrinsics.areEqual(networkType, "WIFI")) {
            cloudConfigCtrl.d();
            q2b.a(null, TAG, "配置项设置仅WIFI状态下载.....切换[" + networkType + "]...开始更新", null, null, 12, null);
            cloudConfigCtrl.a(true);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        String strB;
        if (Intrinsics.areEqual("android.net.conn.CONNECTIVITY_CHANGE", intent != null ? intent.getAction() : null)) {
            if (context == null || (strB = vv5.INSTANCE.b(context)) == null) {
                strB = "";
            }
            c2b c2bVar = c2b.a;
            String str = TAG;
            c2b.b(c2bVar, str, "   收到网络状态变化广播 ,  当前网络状态是 " + strB + "  上一次网络状态是 " + currNetworkType, null, new Object[0], 4, null);
            if (Intrinsics.areEqual(currNetworkType, strB)) {
                return;
            }
            currNetworkType = strB;
            c2b.b(c2bVar, str, "  10s后启动更新检查任务  ", null, new Object[0], 4, null);
            Handler handler = new Handler();
            Runnable runnable = checkRunnable;
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, 10000L);
        }
    }
}
