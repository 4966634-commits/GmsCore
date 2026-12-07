package com.heytap.health.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.Initializer;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.u13;
import com.oplus.aiunit.vision.wjd;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/heytap/health/utils/QuickDiscoveryHelper;", "Lkotlinx/coroutines/CoroutineScope;", "Landroid/os/Handler$Callback;", "<init>", "()V", "", "e", CmcdData.STREAMING_FORMAT_HLS, "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)Z", "Lcom/oplus/aiunit/vision/u13;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "", "tag", "d", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "k", "I", "currCheckTime", "Landroid/os/Handler;", CmcdData.STREAM_TYPE_LIVE, "Landroid/os/Handler;", "handler", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "quickDiscoveryIsOpen", "n", "Lcom/oplus/aiunit/vision/u13;", "centralManagerProxy", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class QuickDiscoveryHelper implements CoroutineScope, Handler.Callback {

    @NotNull
    public static final QuickDiscoveryHelper j;

    /* renamed from: k, reason: from kotlin metadata */
    public static int currCheckTime;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Handler handler;

    /* renamed from: m, reason: from kotlin metadata */
    public static boolean quickDiscoveryIsOpen;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public static u13 centralManagerProxy;
    public final /* synthetic */ CoroutineScope i = CoroutineScopeKt.CoroutineScope(new CoroutineName("QD").plus(fw8.a.e()));

    static {
        QuickDiscoveryHelper quickDiscoveryHelper = new QuickDiscoveryHelper();
        j = quickDiscoveryHelper;
        handler = new Handler(Looper.getMainLooper(), quickDiscoveryHelper);
    }

    @JvmStatic
    public static final void e() {
        currCheckTime = 0;
        j.d("closeQuickDiscoveryFromBusiness");
    }

    @JvmStatic
    public static final void h() {
        currCheckTime = 0;
        BuildersKt__Builders_commonKt.launch$default(j, null, null, new QuickDiscoveryHelper$openQuickDiscovery$1(null), 3, null);
    }

    public final void d(String tag) {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new QuickDiscoveryHelper$closeQuickDiscoveryByApi$1(tag, null), 3, null);
    }

    public final void f() {
        d("closeQuickDiscoveryFromSelf");
    }

    public final Object g(Continuation<? super u13> continuation) {
        if (!Initializer.useOAFApp(jf8.a())) {
            gp4.b("QuickDiscoveryHelper", "getCentralManager not use oaf");
            return null;
        }
        if (centralManagerProxy == null) {
            centralManagerProxy = new u13();
        }
        return centralManagerProxy;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.i.getCoroutineContext();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NotNull Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        gp4.d("QuickDiscoveryHelper", "handleMessage msg.what:" + msg.what + ",quickDiscoveryIsOpen:" + quickDiscoveryIsOpen + ",currCheckTime:" + currCheckTime);
        int i = msg.what;
        if (i == 1) {
            Activity activityK = bt.j().k();
            gp4.d("QuickDiscoveryHelper", "handleMessage resumedActivity:" + activityK);
            if ((activityK instanceof wjd) || (!quickDiscoveryIsOpen && currCheckTime < 3)) {
                currCheckTime++;
                f();
            } else {
                i();
            }
        } else if (i == 2) {
            i();
        }
        return true;
    }

    public final void i() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new QuickDiscoveryHelper$openQuickDiscoveryByApi$1(null), 3, null);
    }
}
