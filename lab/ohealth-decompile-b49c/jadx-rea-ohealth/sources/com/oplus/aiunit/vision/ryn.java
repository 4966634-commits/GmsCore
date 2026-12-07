package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device_settings.health.SHSServiceApi;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.ryn;
import com.oplus.wearable.linkservice.sdk.Node;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ.\u0010\u0011\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u000b0\u000f¢\u0006\u0002\b\u00100\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/ryn;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", IDeviceEvent.FLAG_MAC, "model", "Lcom/oplus/aiunit/vision/qyn;", "callback", "", "e", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/qyn;)V", "Lcom/oplus/aiunit/vision/ocd;", "Lcom/oplus/aiunit/vision/z2h;", "Lkotlin/jvm/internal/EnhancedNullability;", "c", "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "b", "d", "(Ljava/lang/String;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ryn {

    @NotNull
    public static final ryn a = new ryn();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean apply(z2h<Boolean> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.a(Boolean.FALSE);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/ryn$b", "Lcom/oplus/aiunit/vision/yv0;", "", "result", "", "b", "(Z)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends yv0<Boolean> {
        public final /* synthetic */ String i;
        public final /* synthetic */ Context j;
        public final /* synthetic */ qyn k;

        public b(String str, Context context, qyn qynVar) {
            this.i = str;
            this.j = context;
            this.k = qynVar;
        }

        public static final void c(qyn qynVar) {
            qynVar.onSuccess();
        }

        public void b(boolean result) {
            Object objM4889constructorimpl;
            gp4.b("UnBindDeviceHelper", "clear cache result:" + result);
            String str = this.i;
            Context context = this.j;
            try {
                Result.Companion companion = Result.INSTANCE;
                ryn.a.d(str);
                ayo.a(str);
                mz0.s(context, str);
                yng.c().h(str);
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                gp4.b("UnBindDeviceHelper", "clear cache crash " + thM4892exceptionOrNullimpl.getMessage());
            }
            final qyn qynVar = this.k;
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.syn
                @Override // java.lang.Runnable
                public final void run() {
                    ryn.b.c(qynVar);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.yv0
        public /* bridge */ /* synthetic */ void next(Boolean bool) {
            b(bool.booleanValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;

        public c(String str, String str2) {
            this.i = str;
            this.j = str2;
        }

        public static final boolean d(DeviceModel applyMode) {
            Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
            return applyMode.B4();
        }

        public static final boolean e(DeviceModel applyMode) {
            Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
            return applyMode.S5();
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final z2h<Unit> apply(z2h<Unit> unitResultWrapper) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Intrinsics.checkNotNullParameter(unitResultWrapper, "unitResultWrapper");
            ip4 ip4Var = lo4.managerApi;
            ip4Var.disconnectDeviceByMac(new DMPairParams(this.i, this.j, "unbind", 0, null, null, null, 120, null));
            Node nodeByMac = ip4Var.getNodeByMac(this.i);
            if (nodeByMac != null) {
                ip4Var.a("unBond", nodeByMac, mvc.j.e);
            }
            f2b.c("UnBindDeviceHelper", "disableUnbindDeviceTryConnect, mac: " + this.i + "  model:" + this.j);
            kk3 kk3VarE = ur5.e(this.j);
            if (!((Boolean) kk3VarE.a(new Function1() { // from class: com.oplus.aiunit.vision.tyn
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ryn.c.d((DeviceModel) obj));
                }
            })).booleanValue()) {
                f2b.c("UnBindDeviceHelper", "removeDeviceBond and deletePairedInPhone");
                ip4Var.w(this.i, this.j, "unbind");
                if (!((Boolean) kk3VarE.a(new Function1() { // from class: com.oplus.aiunit.vision.uyn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ryn.c.e((DeviceModel) obj));
                    }
                })).booleanValue()) {
                    yx1.a.m(this.i);
                }
            }
            ip4Var.deleteDeviceByMac(this.i);
            return unitResultWrapper;
        }
    }

    public final void b(Context context, String mac, String model, qyn callback) {
        DMLocalDeviceManager.a.z(mac).n().e0(a.i).subscribe(new b(mac, context, callback));
    }

    @NotNull
    public final ocd<z2h<Unit>> c(@NotNull String mac, @NotNull String model) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
        ocd<z2h<Unit>> ocdVarD0 = WearOsHelper.a.v(mac, model).n().e0(new c(mac, model)).D0(oc0.b());
        Intrinsics.checkNotNullExpressionValue(ocdVarD0, "subscribeOn(...)");
        return ocdVarD0;
    }

    public final void d(String mac) {
        UserDeviceInfo userDeviceInfoB = w56.b(mac);
        if (userDeviceInfoB == null) {
            f2b.g("UnBindDeviceHelper", "Reset all SHS fail, device info not found");
            return;
        }
        Object objNavigation = u1.c().a("/settings/device/SHSettingManager").navigation();
        SHSServiceApi sHSServiceApi = objNavigation instanceof SHSServiceApi ? (SHSServiceApi) objNavigation : null;
        if (sHSServiceApi != null) {
            sHSServiceApi.t(userDeviceInfoB.getMac(), userDeviceInfoB.getModel());
        }
    }

    public final void e(@NotNull Context context, @NotNull String mac, @NotNull String model, @NotNull qyn callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        b(context, mac, model, callback);
    }
}
