package com.heytap.health.device.ota.check;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.device.ota.R$id;
import com.heytap.health.device.ota.R$layout;
import com.heytap.health.device.ota.R$string;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.device.ota.check.OTACheckManager;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.OTAVersionParam;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i46;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k46;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ls;
import com.oplus.aiunit.vision.n8d;
import com.oplus.aiunit.vision.q8d;
import com.oplus.aiunit.vision.qqc;
import com.oplus.aiunit.vision.r6d;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.wjd;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.yv5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\fJ \u0010\u0018\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0003H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001c\u0010\fJ'\u0010\"\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u0011H\u0002¢\u0006\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/heytap/health/device/ota/check/OTACheckManager;", "Landroidx/lifecycle/Observer;", "Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;", "Lcom/oplus/aiunit/vision/i46;", "", "<init>", "()V", "", "y", "", "nodeId", "v", "(Ljava/lang/String;)V", "oobeStatusBean", "B", "(Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;)V", IDeviceEvent.FLAG_MAC, "", "isReset", "isOobeFinish", "b", "(Ljava/lang/String;ZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "deviceStatusCallback", "C", "(Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;Lcom/oplus/aiunit/vision/i46;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)Z", "w", "btMac", "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "deviceInfo", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "otaVersion", TtmlNode.TAG_P, "(Ljava/lang/String;Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Lcom/heytap/health/device/ota/bean/OTAVersion;)V", "isPositive", "D", "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Z)V", "Landroidx/appcompat/app/AlertDialog;", "k", "Landroidx/appcompat/app/AlertDialog;", "mOTADialog", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "mRequestingList", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "mCurShowingMac", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OTACheckManager implements Observer<OobeStatusBean>, i46 {

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public static AlertDialog mOTADialog;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public static String mCurShowingMac;
    public final /* synthetic */ k46 i = new k46();

    @NotNull
    public static final OTACheckManager j = new OTACheckManager();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<String> mRequestingList = new ArrayList();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/device/ota/check/OTACheckManager$a", "Lcom/oplus/aiunit/vision/ls;", "Landroid/app/Activity;", "activity", "", "onActivityDestroyed", "(Landroid/app/Activity;)V", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements ls {
        public final /* synthetic */ Activity i;
        public final /* synthetic */ String j;

        public a(Activity activity, String str) {
            this.i = activity;
            this.j = str;
        }

        @Override // com.oplus.aiunit.vision.ls, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Intrinsics.areEqual(activity, this.i)) {
                f2b.o("OTACheckManager", "activity destroyed, dismiss dialog: " + activity.getClass().getSimpleName());
                OTACheckManager.j.w(this.j);
            }
            super.onActivityDestroyed(activity);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/device/ota/check/OTACheckManager$b", "Ljava/lang/Runnable;", "", "run", "()V", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Runnable {
        public final /* synthetic */ String i;

        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/device/ota/check/OTACheckManager$b$a", "Lcom/oplus/aiunit/vision/n8d;", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "otaVersion", "", "b", "(Lcom/heytap/health/device/ota/bean/OTAVersion;)V", "", "throwable", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Throwable;)V", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements n8d {
            public final /* synthetic */ String a;
            public final /* synthetic */ DMProto$ConnectDeviceInfo b;

            public a(String str, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
                this.a = str;
                this.b = dMProto$ConnectDeviceInfo;
            }

            public static final boolean e(DeviceModel applyMode) {
                Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
                return applyMode.F7();
            }

            public static final void f(String str, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, OTAVersion oTAVersion) {
                OTACheckManager.j.p(str, dMProto$ConnectDeviceInfo, oTAVersion);
                if (OTACheckManager.mOTADialog != null) {
                    OTACheckManager.mCurShowingMac = str;
                    OTACheckHelper.g(str, oTAVersion);
                }
            }

            @Override // com.oplus.aiunit.vision.n8d
            public void a(Throwable throwable) {
                f2b.g("OTACheckManager", "checkDeviceVersion--> request ota error: " + (throwable != null ? throwable.getMessage() : null));
                OTACheckManager.mRequestingList.remove(this.a);
            }

            @Override // com.oplus.aiunit.vision.n8d
            public void b(final OTAVersion otaVersion) throws InterruptedException {
                if (otaVersion == null) {
                    f2b.o("OTACheckManager", "checkDeviceVersion--> there is no newer version from server");
                    OTACheckManager.mRequestingList.remove(this.a);
                    return;
                }
                if (!lo4.managerApi.isConnected(this.a)) {
                    f2b.g("OTACheckManager", "checkDeviceVersion--> disconnected after get ota version, return");
                    OTACheckManager.mRequestingList.remove(this.a);
                    return;
                }
                f2b.c("OTACheckManager", "checkDeviceVersion--> " + otaVersion);
                if (((Boolean) ur5.e(this.b.getDeviceModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.i6d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(OTACheckManager.b.a.e((DeviceModel) obj));
                    }
                })).booleanValue() && !otaVersion.forceUpdate) {
                    OTACheckManager.mRequestingList.remove(this.a);
                    f2b.o("OTACheckManager", "checkDeviceVersion--> band only shows force update dialog, return");
                    return;
                }
                if (!OTACheckHelper.d(this.a, otaVersion)) {
                    OTACheckManager.mRequestingList.remove(this.a);
                    f2b.o("OTACheckManager", "checkDeviceVersion--> cannot show same dialog in one day");
                    return;
                }
                if (OTACheckManager.j.A(this.a)) {
                    f2b.o("OTACheckManager", "checkDeviceVersion--> dialog showing, return");
                    OTACheckManager.mRequestingList.remove(this.a);
                    return;
                }
                for (int i = 0; i < 10 && !bt.j().c("MainActivity"); i++) {
                    f2b.o("OTACheckManager", "checkDeviceVersion--> there is no MainActivity, waiting");
                    Thread.sleep(1000L);
                }
                if (wrc.e()) {
                    final String str = this.a;
                    final DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo = this.b;
                    ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.j6d
                        @Override // java.lang.Runnable
                        public final void run() {
                            OTACheckManager.b.a.f(str, dMProto$ConnectDeviceInfo, otaVersion);
                        }
                    });
                } else {
                    f2b.o("OTACheckManager", "checkDeviceVersion--> network disable, donot show dialog");
                }
                OTACheckManager.mRequestingList.remove(this.a);
            }
        }

        public b(String str) {
            this.i = str;
        }

        public static final void b(String str, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
            if (dMProto$ConnectDeviceInfo == null) {
                f2b.g("OTACheckManager", "checkDeviceVersion--> device info is null, return");
                OTACheckManager.mRequestingList.remove(str);
            } else if (!lo4.managerApi.isConnected(str)) {
                f2b.g("OTACheckManager", "checkDeviceVersion--> disconnected after get device info, return");
                OTACheckManager.mRequestingList.remove(str);
            } else if (!TextUtils.isEmpty(dMProto$ConnectDeviceInfo.getDeviceOtaVersion())) {
                q8d.p(dMProto$ConnectDeviceInfo, new OTAVersionParam(false, false, false, null, 15, null), new a(str, dMProto$ConnectDeviceInfo));
            } else {
                f2b.o("OTACheckManager", "checkDeviceVersion--> empty device otaVersion, return");
                OTACheckManager.mRequestingList.remove(str);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            r6d r6dVarC = r6d.c();
            final String str = this.i;
            r6dVarC.d(str, new yv5() { // from class: com.oplus.aiunit.vision.h6d
                @Override // com.oplus.aiunit.vision.yv5
                public final void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
                    OTACheckManager.b.b(str, dMProto$ConnectDeviceInfo);
                }
            });
        }
    }

    private OTACheckManager() {
    }

    public static final boolean q(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.P7();
    }

    public static final void r(OTAVersion oTAVersion, String str, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Bundle bundle = new Bundle();
        bundle.putBoolean("force_update", oTAVersion.forceUpdate);
        bundle.putBoolean("auto_start", true);
        bundle.putString("settingsDeviceMac", str);
        bundle.putString("settingsDeviceMacType", dMProto$ConnectDeviceInfo.getDeviceModel());
        bundle.putString("settingsDeviceBleMac", dMProto$ConnectDeviceInfo.getDeviceBleMac());
        if (((Boolean) ur5.e(dMProto$ConnectDeviceInfo.getDeviceModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.g6d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OTACheckManager.s((DeviceModel) obj));
            }
        })).booleanValue()) {
            u1.c().a("/band/DeviceUpdateActivity").withBundle("settingsDeviceMacBundle", bundle).navigation();
        } else {
            u1.c().a("/deviceota/DeviceUpdateActivity").withBundle("settingsDeviceMacBundle", bundle).navigation();
        }
        dialog.dismiss();
        j.D(dMProto$ConnectDeviceInfo, true);
    }

    public static final boolean s(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.F7();
    }

    public static final void t(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        j.D(dMProto$ConnectDeviceInfo, false);
    }

    public static final void u(Activity activity, a aVar, DialogInterface dialogInterface) {
        f2b.c("OTACheckManager", "ota dialog dismiss");
        ((BaseActivity) activity).getApplication().unregisterActivityLifecycleCallbacks(aVar);
        mCurShowingMac = null;
        mOTADialog = null;
    }

    @JvmStatic
    public static final void v(@Nullable String nodeId) {
        if (nodeId == null || StringsKt.isBlank(nodeId)) {
            f2b.o("OTACheckManager", "checkDeviceVersion--> node id is empty, return");
            return;
        }
        if (j.A(nodeId)) {
            f2b.o("OTACheckManager", "checkDeviceVersion--> dialog showing, return");
            return;
        }
        List<String> list = mRequestingList;
        if (list.contains(nodeId)) {
            f2b.o("OTACheckManager", "checkDeviceVersion--> requesting, return");
        } else {
            list.add(nodeId);
            ThreadUtils.doInBackground(new b(nodeId), 300L);
        }
    }

    public static final void x(AlertDialog alertDialog) {
        if (alertDialog.isShowing()) {
            alertDialog.dismiss();
        }
    }

    @JvmStatic
    public static final void y() {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.b6d
            @Override // java.lang.Runnable
            public final void run() {
                OTACheckManager.z();
            }
        });
    }

    public static final void z() {
        lo4.devicePrimary.nodeApi.c().observeForever(j);
    }

    public final boolean A(String nodeId) {
        String str = mCurShowingMac;
        return (str == null || nodeId == null || !TextUtils.equals(str, nodeId)) ? false : true;
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull OobeStatusBean oobeStatusBean) {
        Intrinsics.checkNotNullParameter(oobeStatusBean, "oobeStatusBean");
        C(oobeStatusBean, this);
    }

    public void C(@NotNull OobeStatusBean oobeStatusBean, @NotNull i46 deviceStatusCallback) {
        Intrinsics.checkNotNullParameter(oobeStatusBean, "oobeStatusBean");
        Intrinsics.checkNotNullParameter(deviceStatusCallback, "deviceStatusCallback");
        this.i.c(oobeStatusBean, deviceStatusCallback);
    }

    public final void D(DMProto$ConnectDeviceInfo deviceInfo, boolean isPositive) {
        qqc.g().a("op_type", Integer.valueOf(isPositive ? 1 : 2)).a("device_model", deviceInfo.getDeviceModel()).a("device_sku", deviceInfo.getDeviceSku()).a("device_ota_version", deviceInfo.getDeviceOtaVersion()).b();
    }

    @Override // com.oplus.aiunit.vision.i46
    public void a(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        f2b.o("OTACheckManager", "disconnect, dismiss dialog: " + d7b.a(mac));
        w(mac);
    }

    @Override // com.oplus.aiunit.vision.i46
    public void b(@NotNull String mac, boolean isReset, boolean isOobeFinish) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        f2b.o("OTACheckManager", "onConnect isReset: " + isReset + ", isOobeFinish: " + isOobeFinish + ": " + d7b.a(mac));
        if (isReset) {
            OTACheckHelper.f(mac);
        }
        if (isOobeFinish) {
            v(mac);
        }
    }

    public final void p(final String btMac, final DMProto$ConnectDeviceInfo deviceInfo, final OTAVersion otaVersion) {
        View viewInflate = LayoutInflater.from(jf8.a()).inflate(R$layout.settings_dialog_device_ota, (ViewGroup) null);
        if (wrc.d(jf8.a()) && !((Boolean) ur5.e(deviceInfo.getDeviceModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.c6d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OTACheckManager.q((DeviceModel) obj));
            }
        })).booleanValue()) {
            ((TextView) viewInflate.findViewById(R$id.tipsTv)).setVisibility(0);
        }
        ((TextView) viewInflate.findViewById(R$id.contentTv)).setText(jf8.a().getString(R$string.settings_devices_ota_recommend_head) + "\n" + otaVersion.summary);
        String string = jf8.a().getString(R$string.device_ota_find_newversion);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final Activity activityK = bt.j().k();
        if (activityK == null) {
            f2b.v("OTACheckManager", "topActivity is null, cannot show dialog");
            return;
        }
        String simpleName = activityK.getClass().getSimpleName();
        if (activityK.isDestroyed() || activityK.isFinishing()) {
            f2b.v("OTACheckManager", "topActivity is finishing: " + simpleName);
            return;
        }
        if (!(activityK instanceof BaseActivity)) {
            f2b.v("OTACheckManager", "topActivity is not baseActivity: " + simpleName);
            return;
        }
        if ((activityK instanceof wjd) || TextUtils.equals(simpleName, "OTAUpdateActivity") || TextUtils.equals(simpleName, "SetSyncActivity")) {
            f2b.o("OTACheckManager", "topActivity is " + simpleName + ", return");
            return;
        }
        final a aVar = new a(activityK, btMac);
        BaseActivity baseActivity = (BaseActivity) activityK;
        baseActivity.getApplication().registerActivityLifecycleCallbacks(aVar);
        AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(activityK);
        builder.setTitle(string);
        builder.setView(viewInflate);
        builder.setCancelable(false);
        builder.setPositiveButton(baseActivity.getString(R$string.settings_devices_ota_update_now), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.d6d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                OTACheckManager.r(otaVersion, btMac, deviceInfo, dialogInterface, i);
            }
        });
        if (!otaVersion.forceUpdate) {
            builder.setNegativeButton(R$string.settings_device_ota_later, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.e6d
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    OTACheckManager.t(deviceInfo, dialogInterface, i);
                }
            });
        }
        builder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.f6d
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                OTACheckManager.u(activityK, aVar, dialogInterface);
            }
        });
        mOTADialog = builder.show();
    }

    public final void w(String nodeId) {
        final AlertDialog alertDialog;
        if (!A(nodeId) || (alertDialog = mOTADialog) == null) {
            return;
        }
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.a6d
            @Override // java.lang.Runnable
            public final void run() {
                OTACheckManager.x(alertDialog);
            }
        });
    }
}
