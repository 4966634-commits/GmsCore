package com.heytap.health.band.watchface.utils.dialFetch;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.common.C;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.band.bean.DialOnlineBean;
import com.heytap.health.band.bean.DialTypeBean;
import com.heytap.health.band.bean.loaclDial.LocalDialBean;
import com.heytap.health.band.bean.loaclDial.LocalDialTypeBean;
import com.heytap.health.band.watchface.utils.dialFetch.BaseDialFetchApi;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.b86;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.ed7;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gli;
import com.oplus.aiunit.vision.hp7;
import com.oplus.aiunit.vision.inp;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.lli;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.n86;
import com.oplus.aiunit.vision.nr9;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.u86;
import com.oplus.aiunit.vision.v0h;
import com.oplus.aiunit.vision.v11;
import com.oplus.aiunit.vision.vki;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import t20.c;

/* loaded from: classes8.dex */
public abstract class BaseDialFetchApi implements nr9 {
    public static final DialOnlineBean d = new DialOnlineBean();
    public long a;
    public lki<Boolean> b = null;
    public Handler c = new Handler(Looper.getMainLooper());

    public static /* synthetic */ void f(u86 u86Var, List list) {
        if (u86Var != null) {
            u86Var.b(list);
        }
    }

    public static /* synthetic */ void h(String str, v11.g gVar, DialOnlineBean dialOnlineBean) {
        inp.a("BaseDialFetchApi", "fetchDialDetail dialId " + str + "dialOnlineBean " + dialOnlineBean);
        if (dialOnlineBean != null && dialOnlineBean != d) {
            gVar.a(0, dialOnlineBean, "");
            return;
        }
        DialOnlineBean dialOnlineBean2 = new DialOnlineBean();
        dialOnlineBean2.dialKey = str;
        gVar.a(1, dialOnlineBean2, "not found!");
    }

    public static /* synthetic */ void k(vki vkiVar, Float f) {
        inp.a("BaseDialFetchApi", "[preloadResource] process " + f);
        if (f.floatValue() == 100.0f) {
            vkiVar.onSuccess(Boolean.TRUE);
        }
    }

    public static /* synthetic */ void m(u86 u86Var, Throwable th) {
        inp.b("BaseDialFetchApi", "getDialType: onError() -->" + th.getMessage());
        if (u86Var != null) {
            u86Var.a();
        }
    }

    public static /* synthetic */ void o(String str, v11.g gVar, Throwable th) {
        inp.e("BaseDialFetchApi", "fetchDialDetail dialId " + str + " accept " + th);
        DialOnlineBean dialOnlineBean = new DialOnlineBean();
        dialOnlineBean.dialKey = str;
        gVar.a(1, dialOnlineBean, "load exception.");
    }

    public static /* synthetic */ void r(n86 n86Var, List list) {
        if (n86Var == null) {
            return;
        }
        if (list == null || list.isEmpty()) {
            n86Var.a();
        } else {
            n86Var.b(list, true);
        }
    }

    public final /* synthetic */ void A(Throwable th) throws Throwable {
        this.b = null;
    }

    public final /* synthetic */ DialOnlineBean B(String str, List list) throws Throwable {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DialTypeBean dialTypeBean = (DialTypeBean) it.next();
            inp.a("BaseDialFetchApi", "fetchDialDetail dialId " + str + " dialTypeBean " + dialTypeBean);
            List<LocalDialBean> listI = I(v0h.b(v(), dialTypeBean.dialType));
            if (!bwa.a(listI)) {
                for (LocalDialBean localDialBean : listI) {
                    if (str.equals(localDialBean.dialKey)) {
                        return localDialBean;
                    }
                }
            }
        }
        return d;
    }

    public final /* synthetic */ List C(String str, List list) throws Throwable {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DialTypeBean dialTypeBean = (DialTypeBean) it.next();
            if (str.equals(dialTypeBean.dialType)) {
                return I(v0h.b(v(), dialTypeBean.dialType));
            }
        }
        return new ArrayList();
    }

    public final /* synthetic */ void D(String str, b86 b86Var) {
        inp.a("BaseDialFetchApi", "getDialRes() called with: uri = [" + str + "], callback = [" + b86Var + "]");
        w(str, b86Var);
        this.a = System.currentTimeMillis();
    }

    public final /* synthetic */ void E(vki vkiVar) throws Throwable {
        String strY = y(lo4.managerApi.h().getSkuCode());
        List<DialTypeBean> listG = G(strY);
        StringBuilder sb = new StringBuilder();
        sb.append("getAssetDialTypeObservable path=");
        sb.append(strY);
        sb.append(" size=");
        sb.append(listG == null ? 0 : listG.size());
        inp.a("BaseDialFetchApi", sb.toString());
        if (listG == null) {
            vkiVar.onError(new RuntimeException("list is null"));
        } else {
            vkiVar.onSuccess(listG);
        }
    }

    public final /* synthetic */ lli F(Boolean bool) throws Throwable {
        return lki.f(new gli() { // from class: com.oplus.aiunit.vision.m61
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.E(vkiVar);
            }
        });
    }

    public final List<DialTypeBean> G(String str) {
        try {
            List<DialTypeBean> list = (List) new Gson().fromJson(hp7.r(str), new TypeToken<List<LocalDialTypeBean>>() { // from class: com.heytap.health.band.watchface.utils.dialFetch.BaseDialFetchApi.1
            }.getType());
            StringBuilder sb = new StringBuilder();
            sb.append("parseDialtypeList  path = [");
            sb.append(str);
            sb.append("] size=");
            sb.append(list == null ? 0 : list.size());
            inp.a("BaseDialFetchApi", sb.toString());
            return list;
        } catch (Exception e) {
            inp.b("BaseDialFetchApi", e.getMessage());
            return null;
        }
    }

    public final void H(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, final u86 u86Var) {
        x().y(mqh.d()).t(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.s61
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                BaseDialFetchApi.f(u86Var, (List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.t61
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                BaseDialFetchApi.m(u86Var, (Throwable) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<LocalDialBean> I(String str) {
        List<LocalDialBean> list;
        Gson gson = new Gson();
        List<LocalDialBean> arrayList = new ArrayList<>();
        try {
            list = (List) gson.fromJson(hp7.r(str), new TypeToken<List<LocalDialBean>>() { // from class: com.heytap.health.band.watchface.utils.dialFetch.BaseDialFetchApi.2
            }.getType());
        } catch (Exception e) {
            e = e;
        }
        try {
            s(list);
        } catch (Exception e2) {
            e = e2;
            arrayList = list;
            inp.b("BaseDialFetchApi", e.getMessage());
            list = arrayList;
            StringBuilder sb = new StringBuilder();
            sb.append("readConfigDialList dialList size:");
            sb.append(list != null ? 0 : list.size());
            sb.append(" path=");
            sb.append(str);
            inp.a("BaseDialFetchApi", sb.toString());
            return list;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("readConfigDialList dialList size:");
        sb2.append(list != null ? 0 : list.size());
        sb2.append(" path=");
        sb2.append(str);
        inp.a("BaseDialFetchApi", sb2.toString());
        return list;
    }

    @Override // com.oplus.aiunit.vision.nr9
    public void a(LifecycleOwner lifecycleOwner, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, u86 u86Var) {
        H(dMProto$ConnectDeviceInfo, u86Var);
        inp.a("BaseDialFetchApi", "getDialType | deviceInfo=" + dMProto$ConnectDeviceInfo);
    }

    @Override // com.oplus.aiunit.vision.nr9
    public void b(final String str, final b86 b86Var) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
        long j = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS - jCurrentTimeMillis;
        if (j <= 0) {
            j = 0;
        }
        inp.a("BaseDialFetchApi", "getDialRes | diffT=" + jCurrentTimeMillis + " delayT=" + j);
        this.c.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.w61
            @Override // java.lang.Runnable
            public final void run() {
                this.i.D(str, b86Var);
            }
        }, j);
    }

    @Override // com.oplus.aiunit.vision.nr9
    public void c() {
        inp.a("BaseDialFetchApi", "cancelRes");
        this.c.removeCallbacksAndMessages(null);
        this.a = System.currentTimeMillis();
    }

    @Override // com.oplus.aiunit.vision.nr9
    public void d(String str, final String str2, Context context, final v11.g gVar) {
        inp.a("BaseDialFetchApi", "fetchDialDetail macAddress " + str + " dialId " + str2);
        x().y(mqh.d()).s(new g98() { // from class: com.oplus.aiunit.vision.l61
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.B(str2, (List) obj);
            }
        }).t(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.q61
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                BaseDialFetchApi.h(str2, gVar, (DialOnlineBean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.r61
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                BaseDialFetchApi.o(str2, gVar, (Throwable) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.nr9
    public void e(final String str, int i, int i2, LifecycleOwner lifecycleOwner, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, final n86 n86Var) {
        inp.a("BaseDialFetchApi", "getDialList " + str);
        x().y(mqh.d()).s(new g98() { // from class: com.oplus.aiunit.vision.u61
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.C(str, (List) obj);
            }
        }).t(oc0.b()).w(new a04() { // from class: com.oplus.aiunit.vision.v61
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                BaseDialFetchApi.r(n86Var, (List) obj);
            }
        });
    }

    public final void s(List<LocalDialBean> list) {
        if (list != null) {
            for (LocalDialBean localDialBean : list) {
                localDialBean.dialName = ed7.d(localDialBean.dialName);
                localDialBean.previewImg = v0h.c(v(), localDialBean.previewImg);
            }
        }
    }

    public final lki<Boolean> t() {
        return lki.f(new gli() { // from class: com.oplus.aiunit.vision.n61
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.z(vkiVar);
            }
        });
    }

    public final synchronized lki<Boolean> u() {
        try {
            inp.a("BaseDialFetchApi", "downloadResource");
            if (this.b == null) {
                this.b = t().j(new a04() { // from class: com.oplus.aiunit.vision.y61
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj) throws Throwable {
                        this.i.A((Throwable) obj);
                    }
                }).d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }

    public abstract String v();

    public final void w(String str, b86 b86Var) {
        try {
            b86Var.a(new File(v0h.a(v(), str)));
        } catch (Exception e) {
            inp.e("BaseDialFetchApi", "createFileFromAssets Exception " + e);
            if (b86Var != null) {
                b86Var.onError(e);
            }
        }
    }

    public final synchronized lki<List<DialTypeBean>> x() {
        return u().o(new g98() { // from class: com.oplus.aiunit.vision.x61
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.F((Boolean) obj);
            }
        });
    }

    public String y(String str) {
        inp.a("BaseDialFetchApi", "getDialTypePath skucode " + str);
        return v0h.d(v()) + "json/local_dialtype_" + str + ".json";
    }

    public final /* synthetic */ void z(final vki vkiVar) throws Throwable {
        String str = c.a;
        String strV = v();
        a04 a04Var = new a04() { // from class: com.oplus.aiunit.vision.o61
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                BaseDialFetchApi.k(vkiVar, (Float) obj);
            }
        };
        Objects.requireNonNull(vkiVar);
        c.f(str, strV, a04Var, new a04() { // from class: com.oplus.aiunit.vision.p61
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                vkiVar.onError((Throwable) obj);
            }
        });
    }
}
