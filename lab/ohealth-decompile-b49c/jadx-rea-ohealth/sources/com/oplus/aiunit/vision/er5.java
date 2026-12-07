package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.manager.BTStateChangeReceiver;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.oplus.aiunit.vision.er5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\tJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\tJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\tJ3\u0010\u0016\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001c\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010!\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/er5;", "", "<init>", "()V", "", "e", "", "reason", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)V", "", "queryCloud", "j", "(Ljava/lang/String;Z)V", "g", IDeviceEvent.FLAG_MAC, CmcdData.STREAM_TYPE_LIVE, "f", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "userDeviceInfos", "supportedModels", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "b", "Z", "d", "()Z", "TEST_DEBUG", "c", "getAlreadyGetDevice", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "alreadyGetDevice", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class er5 {

    @NotNull
    public static final er5 a = new er5();

    /* renamed from: b, reason: from kotlin metadata */
    public static final boolean TEST_DEBUG = !ml0.s();

    /* renamed from: c, reason: from kotlin metadata */
    public static volatile boolean alreadyGetDevice;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<UserDeviceInfo> apply(z2h<List<UserDeviceInfo>> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.a(new ArrayList());
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/er5$b", "Lcom/oplus/aiunit/vision/yv0;", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends yv0<List<? extends UserDeviceInfo>> {
        public final /* synthetic */ String i;

        public b(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(List<? extends UserDeviceInfo> result) {
            List<? extends UserDeviceInfo> list = result;
            if (list == null || list.isEmpty()) {
                gp4.d("DeviceBusinessManager", "queryCacheDeviceList empty, return");
                lo4.managerApi.updateDeviceInfos(CollectionsKt.emptyList(), "datebase empty");
                return;
            }
            er5 er5Var = er5.a;
            er5Var.h(true);
            er5Var.m(result, CollectionsKt.emptyList(), this.i + " and queryDeviceListFromCache");
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/oplus/aiunit/vision/er5$c", "Lcom/oplus/aiunit/vision/yb1;", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "userDeviceInfos", "", "f", "(Ljava/util/List;)V", "", "e", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends yb1<List<? extends UserDeviceInfo>> {
        public final /* synthetic */ String i;

        public c(String str) {
            this.i = str;
        }

        public static final void g() {
            lo4.businessApi.q(false);
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            gp4.b("DeviceBusinessManager", "queryDeviceListFromCloud error:" + e.getMessage() + ",reason:" + this.i);
            er5.a.f(this.i);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(List<? extends UserDeviceInfo> userDeviceInfos) {
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.fr5
                @Override // java.lang.Runnable
                public final void run() {
                    er5.c.g();
                }
            });
            List<? extends UserDeviceInfo> list = userDeviceInfos;
            if (list == null || list.isEmpty()) {
                gp4.b("DeviceBusinessManager", "onSuccess, result empty");
                lo4.managerApi.updateDeviceInfos(CollectionsKt.emptyList(), "push,device list is empty");
                return;
            }
            er5 er5Var = er5.a;
            er5Var.h(true);
            er5Var.m(userDeviceInfos, CollectionsKt.emptyList(), this.i + " and queryDeviceListFromCloud");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/er5$d", "Lcom/oplus/aiunit/vision/yb1;", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "userDeviceInfos", "", "e", "(Ljava/util/List;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDeviceBusinessManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceBusinessManager.kt\ncom/heytap/health/devicemanagerimpl/manager/DeviceBusinessManager$updateDeviceListForSecondBond$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1#2:164\n*E\n"})
    public static final class d extends yb1<List<? extends UserDeviceInfo>> {
        public final /* synthetic */ String i;

        public d(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            gp4.b("DeviceBusinessManager", "updateDeviceListForSecondBond");
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<? extends UserDeviceInfo> userDeviceInfos) {
            Object next;
            List<? extends UserDeviceInfo> list = userDeviceInfos;
            if (list == null || list.isEmpty()) {
                gp4.b("DeviceBusinessManager", "onSuccess, result empty");
                lo4.managerApi.updateDeviceInfos(CollectionsKt.emptyList(), "push,device list is empty");
                return;
            }
            er5.a.h(true);
            String str = this.i;
            Iterator<T> it = userDeviceInfos.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((UserDeviceInfo) next).getMac().equals(str)) {
                        break;
                    }
                }
            }
            UserDeviceInfo userDeviceInfo = (UserDeviceInfo) next;
            if (userDeviceInfo != null) {
                userDeviceInfo.setBindSecondary(1);
            }
            DMLocalDeviceManager.a.V(userDeviceInfos);
            lo4.managerApi.updateDeviceInfos(userDeviceInfos, "updateDeviceListForSecondBond");
        }
    }

    public static final void k(String str) {
        a.j(str, true);
    }

    public final boolean d() {
        return TEST_DEBUG;
    }

    public final void e() {
        BTStateChangeReceiver.a(jf8.a());
    }

    public final void f(String reason) {
        DMLocalDeviceManager.a.H().n().e0(a.i).subscribe(new b(reason));
    }

    public final void g(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (wrc.e()) {
            gp4.a("DeviceBusinessManager", " queryDeviceListFromCloud() ");
            wl.a().a(new c(reason));
        } else {
            gp4.b("DeviceBusinessManager", "network unavailable");
            f(reason);
        }
    }

    public final void h(boolean z) {
        alreadyGetDevice = z;
    }

    public final void i(@NotNull final String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.dr5
            @Override // java.lang.Runnable
            public final void run() {
                er5.k(reason);
            }
        });
    }

    public final void j(@NotNull String reason, boolean queryCloud) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        gp4.d("DeviceBusinessManager", "tryConnectOrGetDeviceList,reason:" + reason);
        if (alreadyGetDevice) {
            lo4.managerApi.k(reason, true);
        } else if (queryCloud) {
            g(reason);
        } else {
            f(reason);
        }
    }

    public final void l(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        gp4.a("DeviceBusinessManager", "updateDeviceListForSecondBond");
        wl.a().a(new d(mac));
    }

    public final void m(List<? extends UserDeviceInfo> userDeviceInfos, List<String> supportedModels, String reason) {
        lo4.managerApi.updateDeviceInfos(userDeviceInfos, reason);
        ArrayList arrayList = new ArrayList();
        for (UserDeviceInfo userDeviceInfo : userDeviceInfos) {
            if (!supportedModels.isEmpty() && !supportedModels.contains(userDeviceInfo.getModel())) {
                arrayList.add(userDeviceInfo.getMac());
            }
        }
        lo4.managerApi.b(reason);
    }
}
