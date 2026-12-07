package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.heytap.health.band.bean.DialListBean;
import com.heytap.health.band.bean.DialTypeListBean;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.v11;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class l86 implements nr9 {
    public io.reactivex.rxjava3.disposables.a a;
    public boolean b;

    public class a extends yv0<BaseResponse<DialTypeListBean>> {
        public final /* synthetic */ u86 i;

        public a(u86 u86Var) {
            this.i = u86Var;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(BaseResponse<DialTypeListBean> baseResponse) {
            if (baseResponse != null) {
                this.i.b(baseResponse.getBody().dialTypeList);
            } else {
                this.i.a();
            }
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            this.i.a();
        }
    }

    public class b extends yv0<BaseResponse<DialListBean>> {
        public final /* synthetic */ n86 i;

        public b(n86 n86Var) {
            this.i = n86Var;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(BaseResponse<DialListBean> baseResponse) {
            if (baseResponse == null || baseResponse.getBody() == null) {
                this.i.a();
            } else {
                this.i.b(baseResponse.getBody().dialList, false);
            }
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            this.i.a();
        }
    }

    public class c implements a04<Throwable> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            inp.b("DialFetchOnlineImpl", th.getMessage());
        }
    }

    public class d implements odd<Float> {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.odd
        public void a(add<Float> addVar) throws Exception {
            addVar.onError(new Throwable("retry fail"));
        }
    }

    public static class e {
        public static final l86 a = new l86();
    }

    public static /* synthetic */ Integer f(Throwable th, Integer num) {
        return num;
    }

    public static /* synthetic */ Float j(Float f) throws Exception {
        inp.a(u11.m, "download progress=" + f);
        if (f.floatValue() != -600.0f) {
            return Float.valueOf(f.floatValue() / 100.0f);
        }
        throw new Exception("download error");
    }

    public static l86 l() {
        return e.a;
    }

    @Override // com.oplus.aiunit.vision.nr9
    public void a(LifecycleOwner lifecycleOwner, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, u86 u86Var) {
        HashMap map = new HashMap();
        map.put("os", 1);
        map.put("deviceType", 2);
        map.put("model", dMProto$ConnectDeviceInfo.getDeviceModel());
        map.put("skuCode", dMProto$ConnectDeviceInfo.getDeviceSku());
        map.put("firmwareVersion", v11.l(dMProto$ConnectDeviceInfo));
        map.put("firmwareId", v11.k(dMProto$ConnectDeviceInfo));
        ((wdd) ((i11) k3h.b(i11.class)).b(map).D0(mqh.d()).h0(oc0.b()).P0(sv0.b(ac0.j(lifecycleOwner, Lifecycle.Event.ON_DESTROY)))).subscribe(new a(u86Var));
    }

    @Override // com.oplus.aiunit.vision.nr9
    @SuppressLint({"AutoDispose"})
    public void b(String str, final b86 b86Var) {
        final String strA = v6b.a(str);
        gfh.F(new c());
        this.b = false;
        this.a = oi6.j().i(str, hp7.d, strA).e0(new g98() { // from class: com.oplus.aiunit.vision.f86
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return l86.j((Float) obj);
            }
        }).u0(new g98() { // from class: com.oplus.aiunit.vision.g86
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.n((ocd) obj);
            }
        }).b(new a04() { // from class: com.oplus.aiunit.vision.h86
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.o(b86Var, strA, (Float) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.i86
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                b86Var.onError((Throwable) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.nr9
    public void c() {
        io.reactivex.rxjava3.disposables.a aVar = this.a;
        if (aVar == null || aVar.isDisposed()) {
            return;
        }
        this.a.dispose();
    }

    @Override // com.oplus.aiunit.vision.nr9
    public void d(String str, String str2, Context context, v11.g gVar) {
        v11.g(str, str2, context, gVar);
    }

    @Override // com.oplus.aiunit.vision.nr9
    public void e(String str, int i, int i2, LifecycleOwner lifecycleOwner, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, n86 n86Var) {
        HashMap map = new HashMap();
        map.put("os", 1);
        map.put("deviceType", 2);
        map.put("dialType", str);
        map.put("pageNo", Integer.valueOf(i));
        map.put("pageSize", Integer.valueOf(i2));
        map.put("firmwareVersion", v11.l(dMProto$ConnectDeviceInfo));
        map.put("firmwareId", v11.k(dMProto$ConnectDeviceInfo));
        map.put("model", dMProto$ConnectDeviceInfo.getDeviceModel());
        map.put("skuCode", dMProto$ConnectDeviceInfo.getDeviceSku());
        ((wdd) ((i11) k3h.b(i11.class)).c(map).D0(mqh.d()).h0(oc0.b()).P0(sv0.b(ac0.j(lifecycleOwner, Lifecycle.Event.ON_DESTROY)))).subscribe(new b(n86Var));
    }

    public final /* synthetic */ udd m(Integer num) throws Throwable {
        inp.a(u11.m, "retry =" + num);
        return num.intValue() == 3 ? ocd.q(new d()) : ocd.N0(2L, TimeUnit.SECONDS);
    }

    public final /* synthetic */ udd n(ocd ocdVar) throws Throwable {
        return ocdVar.e1(ocd.q0(1, 3), new mk1() { // from class: com.oplus.aiunit.vision.j86
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return l86.f((Throwable) obj, (Integer) obj2);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.k86
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.m((Integer) obj);
            }
        });
    }

    public final /* synthetic */ void o(b86 b86Var, String str, Float f) throws Throwable {
        inp.a(u11.m, "download progress=" + f);
        if (f.floatValue() == -200.0f || f.floatValue() == -400.0f) {
            return;
        }
        if (f.floatValue() < 1.0f) {
            b86Var.onProgress(f.floatValue());
            return;
        }
        if ((f.floatValue() == 1.0f || f.floatValue() == 1.0f) && !this.b) {
            this.b = true;
            b86Var.a(new File(hp7.d, str));
        } else {
            if (this.b) {
                return;
            }
            b86Var.onStart();
        }
    }

    public l86() {
    }
}
