package com.heytap.health.watch.initializer;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watch.initializer.DeviceBondListener;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.etc;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.i46;
import com.oplus.aiunit.vision.k46;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.ut7;
import com.oplus.aiunit.vision.wsc;
import com.oplus.aiunit.vision.xsc;
import com.oplus.aiunit.vision.ysc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0016\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0003H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/watch/initializer/DeviceBondListener;", "Landroidx/lifecycle/Observer;", "Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;", "Lcom/oplus/aiunit/vision/i46;", "", "<init>", "()V", "", "f", "oobeStatusBean", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;)V", "", IDeviceEvent.FLAG_MAC, "", "isReset", "isOobeFinish", "b", "(Ljava/lang/String;ZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "deviceStatusCallback", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;Lcom/oplus/aiunit/vision/i46;)V", "j", "(Ljava/lang/String;Z)V", "e", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class DeviceBondListener implements Observer<OobeStatusBean>, i46 {

    @NotNull
    public static final DeviceBondListener j = new DeviceBondListener();
    public static final int k = 8;
    public final /* synthetic */ k46 i = new k46();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public static final a<T> i = new a<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean i2) {
            Intrinsics.checkNotNullParameter(i2, "i");
            hnp.d("DeviceBondListener", "syncNfcTapWfStatus status " + i2);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public static final b<T> i = new b<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            hnp.g("DeviceBondListener", "syncNfcTapWfStatus error " + e);
        }
    }

    private DeviceBondListener() {
    }

    public static final void g() {
        lo4.devicePrimary.nodeApi.c().observeForever(j);
    }

    public static final void k(String str, boolean z, add it) {
        Intrinsics.checkNotNullParameter(it, "it");
        j.e(str, z);
        it.onNext(Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.i46
    public void a(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
    }

    @Override // com.oplus.aiunit.vision.i46
    public void b(@NotNull String mac, boolean isReset, boolean isOobeFinish) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(mac);
        String model = boundDeviceInfoByMac != null ? boundDeviceInfoByMac.getModel() : null;
        hnp.d("DeviceBondListener", "onConnect mac:" + d7b.a(mac) + " model:" + model + ",isReset:" + isReset + ",isOobeFinish:" + isOobeFinish);
        if (model == null || StringsKt.isBlank(model) || !tkp.b(model).k0(mac)) {
            return;
        }
        j(mac, isReset);
    }

    public final void e(String mac, boolean isReset) {
        boolean zA = etc.a.a();
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(mac);
        String otaVersion = boundDeviceInfoByMac != null ? boundDeviceInfoByMac.getOtaVersion() : null;
        int iC = ut7.c(otaVersion == null ? "" : otaVersion);
        hnp.d("DeviceBondListener", "syncNfcTapWfStatus isReset " + isReset + " supportNfcTouch " + zA + " currentFirmwareVersionCode " + iC + " otaVersion " + otaVersion);
        if (isReset) {
            wsc.a.a(mac, zA, iC);
            return;
        }
        int iE = ysc.e(mac, 0);
        int iA = ysc.a(mac, 0);
        long jC = ysc.c(mac, 0L);
        boolean zC = xsc.INSTANCE.c(iE, zA, iA, iC, jC, System.currentTimeMillis());
        hnp.d("DeviceBondListener", "localSupportStatus " + iE + " localFirmwareVersionCode " + iA + " localLastSyncTime " + jC + " needSend " + zC);
        if (zC) {
            wsc.a.a(mac, zA, iC);
        }
    }

    public final void f() {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.zq5
            @Override // java.lang.Runnable
            public final void run() {
                DeviceBondListener.g();
            }
        });
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull OobeStatusBean oobeStatusBean) {
        Intrinsics.checkNotNullParameter(oobeStatusBean, "oobeStatusBean");
        i(oobeStatusBean, this);
    }

    public void i(@NotNull OobeStatusBean oobeStatusBean, @NotNull i46 deviceStatusCallback) {
        Intrinsics.checkNotNullParameter(oobeStatusBean, "oobeStatusBean");
        Intrinsics.checkNotNullParameter(deviceStatusCallback, "deviceStatusCallback");
        this.i.c(oobeStatusBean, deviceStatusCallback);
    }

    public final void j(final String mac, final boolean isReset) {
        hnp.d("DeviceBondListener", "syncNfcTapWfStatus isReset " + isReset);
        Intrinsics.checkNotNullExpressionValue(ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ar5
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                DeviceBondListener.k(mac, isReset, addVar);
            }
        }).D0(mqh.d()).h0(mqh.d()).b(a.i, b.i), "subscribe(...)");
    }
}
