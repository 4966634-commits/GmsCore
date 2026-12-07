package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device_settings.unpair.UnPairService;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.tr5;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/tr5;", "", "<init>", "()V", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "userDeviceList", "", "e", "(Ljava/util/List;)V", "userDeviceInfo", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class tr5 {

    @NotNull
    public static final tr5 a = new tr5();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/tr5$a", "Lcom/oplus/aiunit/vision/qyn;", "", "onSuccess", "()V", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements qyn {
        public final /* synthetic */ UserDeviceInfo a;
        public final /* synthetic */ UnPairService b;

        public a(UserDeviceInfo userDeviceInfo, UnPairService unPairService) {
            this.a = userDeviceInfo;
            this.b = unPairService;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b() {
            lo4.businessApi.q(true);
        }

        @Override // com.oplus.aiunit.vision.qyn
        public void onSuccess() {
            gp4.d("DeviceCommonFilter", "removeDevice " + d7b.a(this.a.getMac()) + " done");
            this.b.p(this.a.getMac(), this.a.getModel()).c();
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.sr5
                @Override // java.lang.Runnable
                public final void run() {
                    tr5.a.b();
                }
            });
        }
    }

    public static final boolean f(final UserDeviceInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((Boolean) ur5.b(it).a(new Function1() { // from class: com.oplus.aiunit.vision.rr5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(tr5.g(it, (uv5) obj));
            }
        })).booleanValue();
    }

    public static final boolean g(UserDeviceInfo userDeviceInfo, uv5 applyInfo) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        if (!applyInfo.M()) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(!yx1.a.p(userDeviceInfo.getBleMac())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b("DeviceCommonFilter", "filterDevice check isDeviceBond fail " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objM4889constructorimpl).booleanValue();
        if (zBooleanValue) {
            gp4.b("DeviceCommonFilter", "filterDevice remove " + d7b.a(userDeviceInfo.getMac()) + " " + d7b.a(userDeviceInfo.getBleMac()));
        }
        return zBooleanValue;
    }

    public static final boolean h(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean j(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.M();
    }

    public final void e(@NotNull List<UserDeviceInfo> userDeviceList) {
        Intrinsics.checkNotNullParameter(userDeviceList, "userDeviceList");
        if (!yx1.a.l() || !BluetoothAdapter.getDefaultAdapter().isEnabled()) {
            gp4.b("DeviceCommonFilter", "not enable bluetooth or not bluetooth permission");
        } else {
            final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.pr5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(tr5.f((UserDeviceInfo) obj));
                }
            };
            userDeviceList.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.qr5
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return tr5.h(function1, obj);
                }
            });
        }
    }

    public final void i(@NotNull UserDeviceInfo userDeviceInfo) {
        Intrinsics.checkNotNullParameter(userDeviceInfo, "userDeviceInfo");
        if (((Boolean) ur5.b(userDeviceInfo).a(new Function1() { // from class: com.oplus.aiunit.vision.or5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(tr5.j((uv5) obj));
            }
        })).booleanValue()) {
            Object objNavigation = u1.c().a("/device_settings_impl/device/UnPairServiceImpl").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.unpair.UnPairService");
            UnPairService unPairService = (UnPairService) objNavigation;
            unPairService.q1(jf8.a(), userDeviceInfo.getMac(), userDeviceInfo.getModel(), new a(userDeviceInfo, unPairService));
        }
    }
}
