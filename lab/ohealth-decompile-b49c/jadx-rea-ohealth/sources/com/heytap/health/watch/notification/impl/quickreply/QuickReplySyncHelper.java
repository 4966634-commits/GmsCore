package com.heytap.health.watch.notification.impl.quickreply;

import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.watch.notification.impl.quickreply.QuickReplySyncHelper;
import com.oplus.aiunit.vision.c8f;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i46;
import com.oplus.aiunit.vision.k46;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.rwc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0016\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0003H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplySyncHelper;", "Landroidx/lifecycle/Observer;", "Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;", "Lcom/oplus/aiunit/vision/i46;", "", "<init>", "()V", "", "f", "oobeStatusBean", "d", "(Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;)V", "", IDeviceEvent.FLAG_MAC, "", "isReset", "isOobeFinish", "b", "(Ljava/lang/String;ZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "deviceStatusCallback", "e", "(Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;Lcom/oplus/aiunit/vision/i46;)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class QuickReplySyncHelper implements Observer<OobeStatusBean>, i46 {

    @NotNull
    public static final QuickReplySyncHelper j = new QuickReplySyncHelper();
    public final /* synthetic */ k46 i = new k46();

    private QuickReplySyncHelper() {
    }

    public static final void g() {
        lo4.devicePrimary.nodeApi.c().observeForever(j);
    }

    @Override // com.oplus.aiunit.vision.i46
    public void a(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
    }

    @Override // com.oplus.aiunit.vision.i46
    public void b(@NotNull String mac, boolean isReset, boolean isOobeFinish) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        f2b.o("NTF_QRSyncHelper", "onConnect isReset: " + isReset + ", isOobeFinish: " + isOobeFinish + ": " + d7b.a(mac));
        if (!rwc.a(mac).e()) {
            f2b.c("NTF_QRSyncHelper", "onConnect: device not support");
            return;
        }
        if (isReset) {
            c8f.k(mac, -1L);
        }
        if (isOobeFinish) {
            c.c(new c(new QuickReplyRepository(mac)), mac, null, 2, null);
        }
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull OobeStatusBean oobeStatusBean) {
        Intrinsics.checkNotNullParameter(oobeStatusBean, "oobeStatusBean");
        e(oobeStatusBean, this);
    }

    public void e(@NotNull OobeStatusBean oobeStatusBean, @NotNull i46 deviceStatusCallback) {
        Intrinsics.checkNotNullParameter(oobeStatusBean, "oobeStatusBean");
        Intrinsics.checkNotNullParameter(deviceStatusCallback, "deviceStatusCallback");
        this.i.c(oobeStatusBean, deviceStatusCallback);
    }

    public final void f() {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.d8f
            @Override // java.lang.Runnable
            public final void run() {
                QuickReplySyncHelper.g();
            }
        });
    }
}
