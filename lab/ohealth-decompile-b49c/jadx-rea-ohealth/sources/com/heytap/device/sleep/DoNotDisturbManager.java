package com.heytap.device.sleep;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.device.sleep.DoNotDisturbManager;
import com.heytap.device.sleep.DoNotDisturbRepository;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.protocol.dnd.DNDProto$DoNotDisturb;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.my5;
import com.oplus.aiunit.vision.y9k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J%\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\"0%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/heytap/device/sleep/DoNotDisturbManager;", "Lcom/oplus/aiunit/vision/my5;", "<init>", "()V", "", CmcdData.STREAMING_FORMAT_HLS, "", "deviceDNDEnable", "", "deviceUpdateTime", "isSync", "j", "(ZIZ)V", "fromDeviceSleepMode", TtmlNode.TAG_P, "k", "deviceListSize", "b", "(I)V", CmcdData.STREAMING_FORMAT_SS, CmcdData.STREAM_TYPE_LIVE, "o", "n", "t", "", "syncReason", "r", "(Ljava/lang/String;)V", "Landroid/database/ContentObserver;", "Landroid/database/ContentObserver;", "phoneDNDStatusObserver", "Z", "isSyncOpen", "Landroidx/lifecycle/LiveData;", "Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;", "Landroidx/lifecycle/LiveData;", "deviceConnectStatus", "Landroidx/lifecycle/Observer;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/lifecycle/Observer;", "deviceConnectStatusObserver", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class DoNotDisturbManager implements my5 {

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public static ContentObserver phoneDNDStatusObserver;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public static LiveData<OobeStatusBean> deviceConnectStatus;

    @NotNull
    public static final DoNotDisturbManager i = new DoNotDisturbManager();

    /* renamed from: k, reason: from kotlin metadata */
    public static volatile boolean isSyncOpen = true;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static Observer<OobeStatusBean> deviceConnectStatusObserver = new Observer() { // from class: com.oplus.aiunit.vision.vg6
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            DoNotDisturbManager.g((OobeStatusBean) obj);
        }
    };

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/device/sleep/DoNotDisturbManager$a", "Landroid/database/ContentObserver;", "", "selfChange", "Landroid/net/Uri;", "uri", "", "onChange", "(ZLandroid/net/Uri;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends ContentObserver {
        public a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange, Uri uri) {
            super.onChange(selfChange, uri);
            DoNotDisturbManager.i.k();
        }
    }

    public static final void g(OobeStatusBean it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isConnect()) {
            DoNotDisturbRepository.Companion companion = DoNotDisturbRepository.INSTANCE;
            if (companion.d()) {
                companion.j(companion.f());
            }
            i.r("Device connect state changed");
        }
    }

    public static final void i() {
        DoNotDisturbManager doNotDisturbManager = i;
        doNotDisturbManager.s();
        lo4.managerApi.j(doNotDisturbManager);
    }

    public static final void m() {
        LiveData<OobeStatusBean> liveData = deviceConnectStatus;
        if (liveData != null) {
            liveData.observeForever(deviceConnectStatusObserver);
        }
        f2b.o("DoNotDisturbMgr", "Register device connect listener for dnd");
    }

    public static /* synthetic */ void q(DoNotDisturbManager doNotDisturbManager, boolean z, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        doNotDisturbManager.p(z, i2, z2);
    }

    @Override // com.oplus.aiunit.vision.my5
    public void b(int deviceListSize) {
        s();
    }

    public final void h() {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.wg6
            @Override // java.lang.Runnable
            public final void run() {
                DoNotDisturbManager.i();
            }
        });
    }

    public final void j(boolean deviceDNDEnable, int deviceUpdateTime, boolean isSync) {
        isSyncOpen = isSync;
        f2b.c("DoNotDisturbMgr", "On device dnd changed, isEnable=" + deviceDNDEnable + " time=" + deviceUpdateTime + " isSyncOpen=" + isSyncOpen);
        if (isSyncOpen) {
            q(this, deviceDNDEnable, deviceUpdateTime, false, 4, null);
        }
    }

    public final void k() {
        DNDProto$DoNotDisturb dNDProto$DoNotDisturbH = DoNotDisturbRepository.INSTANCE.h();
        if (dNDProto$DoNotDisturbH != null && dNDProto$DoNotDisturbH.getStatus() == 1) {
            o();
        }
        if (isSyncOpen) {
            r("Phone dnd changed");
        } else {
            f2b.c("DoNotDisturbMgr", "On phone dnd changed, isSyncOpen=false");
        }
    }

    public final void l() {
        if (deviceConnectStatus == null) {
            deviceConnectStatus = lo4.devicePrimary.nodeApi.c();
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.xg6
                @Override // java.lang.Runnable
                public final void run() {
                    DoNotDisturbManager.m();
                }
            });
        }
    }

    public final void n() {
        if (phoneDNDStatusObserver == null) {
            Looper mainLooper = Looper.getMainLooper();
            Intrinsics.checkNotNull(mainLooper);
            phoneDNDStatusObserver = new a(new Handler(mainLooper));
            ContentResolver contentResolver = jf8.a().getContentResolver();
            Uri uriC = DoNotDisturbRepository.INSTANCE.c();
            ContentObserver contentObserver = phoneDNDStatusObserver;
            Intrinsics.checkNotNull(contentObserver);
            contentResolver.registerContentObserver(uriC, true, contentObserver);
            f2b.o("DoNotDisturbMgr", "Register phone dnd listener");
        }
    }

    public final void o() {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (currentConnectId != null) {
            if (y9k.a(currentConnectId).X5()) {
                DoNotDisturbRepository.INSTANCE.i();
            } else {
                f2b.o("DoNotDisturbMgr", "sendPhoneDNDChangeToDeviceForNoice  Not supported");
            }
        }
    }

    public final void p(boolean deviceDNDEnable, int deviceUpdateTime, boolean fromDeviceSleepMode) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), null, null, new DoNotDisturbManager$syncDNDByDeviceData$1(deviceDNDEnable, deviceUpdateTime, fromDeviceSleepMode, null), 3, null);
    }

    public final void r(String syncReason) {
        f2b.o("DoNotDisturbHelper", "Sync dnd reason= " + syncReason);
        DoNotDisturbRepository.Companion companion = DoNotDisturbRepository.INSTANCE;
        if (!companion.f()) {
            f2b.o("DoNotDisturbMgr", "Phone not support dnd");
        } else if (companion.d()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), null, null, new DoNotDisturbManager$syncPhoneAndDeviceDND$1(null), 3, null);
        } else {
            f2b.o("DoNotDisturbMgr", "Device not support dnd");
        }
    }

    public final void s() {
        if (DoNotDisturbRepository.INSTANCE.f()) {
            n();
            r("Init sync");
        } else {
            t();
        }
        l();
    }

    public final void t() {
        if (phoneDNDStatusObserver != null) {
            ContentResolver contentResolver = jf8.a().getContentResolver();
            ContentObserver contentObserver = phoneDNDStatusObserver;
            Intrinsics.checkNotNull(contentObserver);
            contentResolver.unregisterContentObserver(contentObserver);
            phoneDNDStatusObserver = null;
            f2b.o("DoNotDisturbMgr", "Unregister phone dnd listener");
        }
    }
}
