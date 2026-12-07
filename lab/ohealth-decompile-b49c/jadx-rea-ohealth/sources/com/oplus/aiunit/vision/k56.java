package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.client.params.ConnectParams;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watchpair.PairStateControl;
import com.oplus.aiunit.vision.k56;
import com.oplus.aiunit.vision.kx1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/k56;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)V", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "userDeviceInfo", "", "reason", "Lkotlin/Function0;", "deniedCallback", "f", "(Landroid/content/Context;Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "d", "b", "Ljava/lang/String;", "TAG", "Lcom/oplus/aiunit/vision/kx1;", "c", "Lcom/oplus/aiunit/vision/kx1;", "mBluetoothPermissionTool", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class k56 {

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static kx1 mBluetoothPermissionTool;

    @NotNull
    public static final k56 a = new k56();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String TAG = "DeviceTabUtils";
    public static final int d = 8;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/k56$a", "Ljava/lang/Runnable;", "", "run", "()V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Runnable {
        public final /* synthetic */ UserDeviceInfo i;
        public final /* synthetic */ Context j;
        public final /* synthetic */ String k;
        public final /* synthetic */ Function0<Unit> l;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/oplus/aiunit/vision/k56$a$a", "Lcom/oplus/aiunit/vision/kx1$b;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.k56$a$a, reason: collision with other inner class name */
        public static final class C0536a implements kx1.b {
            public final /* synthetic */ UserDeviceInfo a;
            public final /* synthetic */ String b;
            public final /* synthetic */ Function0<Unit> c;

            public C0536a(UserDeviceInfo userDeviceInfo, String str, Function0<Unit> function0) {
                this.a = userDeviceInfo;
                this.b = str;
                this.c = function0;
            }

            public static final void d(UserDeviceInfo userDeviceInfo, String str) {
                ip4 ip4Var = lo4.managerApi;
                String mac = userDeviceInfo.getMac();
                Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
                ip4Var.updateDeviceConnectState(mac, 101, str);
                ip4Var.connectDeviceByMac(new ConnectParams(userDeviceInfo.getMac(), str));
            }

            @Override // com.oplus.aiunit.vision.kx1.b
            public void a() {
                final UserDeviceInfo userDeviceInfo = this.a;
                final String str = this.b;
                ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.j56
                    @Override // java.lang.Runnable
                    public final void run() {
                        k56.a.C0536a.d(userDeviceInfo, str);
                    }
                });
            }

            @Override // com.oplus.aiunit.vision.kx1.b
            public void b() {
                this.c.invoke();
            }
        }

        public a(UserDeviceInfo userDeviceInfo, Context context, String str, Function0<Unit> function0) {
            this.i = userDeviceInfo;
            this.j = context;
            this.k = str;
            this.l = function0;
        }

        @Override // java.lang.Runnable
        public void run() {
            kx1 kx1VarN = k56.mBluetoothPermissionTool;
            if (kx1VarN == null) {
                Context context = this.j;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                kx1VarN = kx1.n((AppCompatActivity) context);
                k56.mBluetoothPermissionTool = kx1VarN;
            }
            kx1VarN.A(new C0536a(this.i, this.k, this.l));
            kx1VarN.C(this.i.getModel());
            kx1VarN.F();
        }
    }

    public static final boolean e(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.F7();
    }

    public final void d(Context context, UserDeviceInfo userDeviceInfo, String reason, Function0<Unit> deniedCallback) {
        gp4.d(TAG, "connectDevice " + d7b.a(userDeviceInfo.getMac()) + ",reason:" + reason);
        ayo.e(false);
        a aVar = new a(userDeviceInfo, context, reason, deniedCallback);
        if (((Boolean) ur5.b(userDeviceInfo).a(new Function1() { // from class: com.oplus.aiunit.vision.i56
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(k56.e((uv5) obj));
            }
        })).booleanValue()) {
            aVar.run();
        } else {
            aVar.run();
        }
    }

    public final void f(@NotNull Context context, @NotNull UserDeviceInfo userDeviceInfo, @NotNull String reason, @NotNull Function0<Unit> deniedCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userDeviceInfo, "userDeviceInfo");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(deniedCallback, "deniedCallback");
        gp4.d(TAG, "doConnectDevice " + d7b.a(userDeviceInfo.getMac()) + " reason:" + reason);
        d(context, userDeviceInfo, reason, deniedCallback);
    }

    public final void g(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (g5d.f()) {
            return;
        }
        gp4.a(TAG, " start enter OOBE");
        Bundle bundle = new Bundle();
        bundle.putString("device_pair_type", "type_self");
        Object objNavigation = u1.c().a("/watch/pair/PairStateControl").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.watchpair.PairStateControl");
        ((PairStateControl) objNavigation).D1(context, new Intent().putExtras(bundle));
    }
}
