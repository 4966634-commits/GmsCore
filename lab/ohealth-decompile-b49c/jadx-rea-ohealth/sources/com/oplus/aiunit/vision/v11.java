package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.heytap.health.band.bean.DialOnlineBean;
import com.heytap.health.band.utils.Bandsp;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.o06;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

/* loaded from: classes8.dex */
public class v11 {
    public static String a;

    public class a implements xv5 {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ g c;

        public a(String str, Context context, g gVar) {
            this.a = str;
            this.b = context;
            this.c = gVar;
        }

        @Override // com.oplus.aiunit.vision.xv5
        public void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
            if (dMProto$ConnectDeviceInfo != null) {
                v11.s(this.a, this.b, dMProto$ConnectDeviceInfo, this.c);
            }
        }
    }

    public class b extends yb1<DialOnlineBean> {
        public final /* synthetic */ String i;
        public final /* synthetic */ g j;

        public b(String str, g gVar) {
            this.i = str;
            this.j = gVar;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            DialOnlineBean dialOnlineBean = new DialOnlineBean();
            dialOnlineBean.dialKey = this.i;
            this.j.a(1, dialOnlineBean, str);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(DialOnlineBean dialOnlineBean) {
            v11.q(this.i, dialOnlineBean);
            this.j.a(0, dialOnlineBean, "");
        }
    }

    public class c extends yb1<DialOnlineBean> {
        public final /* synthetic */ String i;
        public final /* synthetic */ g j;

        public c(String str, g gVar) {
            this.i = str;
            this.j = gVar;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            DialOnlineBean dialOnlineBean = new DialOnlineBean();
            dialOnlineBean.dialKey = this.i;
            this.j.a(1, dialOnlineBean, str);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(DialOnlineBean dialOnlineBean) {
            v11.q(this.i, dialOnlineBean);
            this.j.a(0, dialOnlineBean, "");
        }
    }

    public class d implements xv5 {
        public final /* synthetic */ LifecycleOwner a;
        public final /* synthetic */ String b;
        public final /* synthetic */ f c;

        public d(LifecycleOwner lifecycleOwner, String str, f fVar) {
            this.a = lifecycleOwner;
            this.b = str;
            this.c = fVar;
        }

        @Override // com.oplus.aiunit.vision.xv5
        public void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
            if (dMProto$ConnectDeviceInfo != null) {
                v11.i(this.a, this.b, dMProto$ConnectDeviceInfo.getDeviceModel(), dMProto$ConnectDeviceInfo.getDeviceSku(), this.c);
            } else {
                this.c.a(null);
            }
        }
    }

    public class e extends yb1<o06> {
        public final /* synthetic */ f i;
        public final /* synthetic */ String j;
        public final /* synthetic */ String k;
        public final /* synthetic */ String l;

        public e(f fVar, String str, String str2, String str3) {
            this.i = fVar;
            this.j = str;
            this.k = str2;
            this.l = str3;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            this.i.a(null);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(o06 o06Var) {
            List<o06.b> listB = o06Var.b();
            if (listB == null || listB.isEmpty()) {
                this.i.a(null);
                return;
            }
            int size = listB.size();
            int i = 0;
            loop0: while (true) {
                if (i >= size) {
                    break;
                }
                o06.b bVar = listB.get(i);
                inp.a("bandFaceRes", "cur = " + this.j + ";model's skucode = " + bVar.c());
                if (bVar.c().equals(this.j)) {
                    List<o06.a> listB2 = bVar.b();
                    for (int i2 = 0; i2 < listB2.size(); i2++) {
                        o06.a aVar = listB2.get(i2);
                        if (TextUtils.equals(aVar.a(), "picture_id")) {
                            v11.r(this.k, this.l, this.j, aVar.b());
                            break loop0;
                        }
                    }
                }
                i++;
            }
            this.i.a(v11.m(this.k, this.l, this.j));
        }
    }

    public interface f {
        void a(String str);
    }

    public interface g {
        void a(int i, DialOnlineBean dialOnlineBean, String str);
    }

    public static String e(int i) {
        return i == 1 ? ed7.c(com.heytap.health.band.R$string.band_settings_toast_disconnected_with_watch) : (i == 3 || i == 2) ? ed7.c(com.heytap.health.band.R$string.band_settings_watch_more_settings_bt_disconnected) : ed7.c(com.heytap.health.band.R$string.band_face_sync_fail);
    }

    public static void f(LifecycleOwner lifecycleOwner, String str, f fVar) {
        if (TextUtils.isEmpty(str) || fVar == null) {
            return;
        }
        lx5.z(str).A(new d(lifecycleOwner, str, fVar));
    }

    public static void g(String str, String str2, Context context, g gVar) {
        DialOnlineBean dialOnlineBeanJ = j(str2);
        if (dialOnlineBeanJ != null) {
            gVar.a(0, dialOnlineBeanJ, "");
        } else {
            lx5.z(str).A(new a(str2, context, gVar));
        }
    }

    public static String h(String str) {
        return Bandsp.b().t(o(str));
    }

    public static void i(LifecycleOwner lifecycleOwner, String str, String str2, String str3, f fVar) {
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getState() == Lifecycle.State.DESTROYED) {
            return;
        }
        String strM = m(str, str2, str3);
        if (!TextUtils.isEmpty(strM)) {
            fVar.a(strM);
            return;
        }
        try {
            n06 n06Var = new n06();
            n06Var.b(2);
            n06Var.a(str2);
            ((wdd) ((hq5) k3h.b(hq5.class)).a(n06Var).D0(mqh.d()).h0(oc0.b()).P0(kfh.a(lifecycleOwner))).subscribe(new e(fVar, str3, str, str2));
        } catch (Exception e2) {
            inp.e("bandFaceRes", "getBindDeviceInfoFromCloud Exception " + e2);
            fVar.a(null);
        }
    }

    public static DialOnlineBean j(String str) {
        return DialOnlineBean.jsonItem(Bandsp.b().t(o(str)));
    }

    public static String k(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        if (dMProto$ConnectDeviceInfo == null) {
            return "";
        }
        String deviceSoftVersion = dMProto$ConnectDeviceInfo.getDeviceSoftVersion();
        return deviceSoftVersion.contains(".") ? deviceSoftVersion.substring(0, deviceSoftVersion.indexOf(".")) : "";
    }

    public static String l(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        if (dMProto$ConnectDeviceInfo == null) {
            return "";
        }
        return dMProto$ConnectDeviceInfo.getDeviceSku() + "_" + dMProto$ConnectDeviceInfo.getDeviceHardVersion() + "." + dMProto$ConnectDeviceInfo.getDeviceSoftVersion();
    }

    public static String m(String str, String str2, String str3) {
        String strT = Bandsp.b().t(str + str2 + str3);
        a = strT;
        return strT;
    }

    public static String n() {
        return xim.i() + (System.currentTimeMillis() + "" + new Random().nextInt());
    }

    public static String o(String str) {
        return str;
    }

    public static void p(String str, String str2) {
        Bandsp.b().B(o(str), str2);
    }

    public static void q(String str, DialOnlineBean dialOnlineBean) {
        if (dialOnlineBean != null) {
            Bandsp.b().B(o(str), dialOnlineBean.jsonData());
        }
    }

    public static void r(String str, String str2, String str3, String str4) {
        Bandsp.b().B(str + str2 + str3, str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void s(String str, Context context, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, g gVar) {
        HashMap map = new HashMap();
        map.put("os", 1);
        map.put("deviceType", 2);
        map.put("dialKey", str);
        map.put("firmwareVersion", l(dMProto$ConnectDeviceInfo));
        map.put("firmwareId", k(dMProto$ConnectDeviceInfo));
        LifecycleOwner lifecycleOwner = context instanceof LifecycleOwner ? (LifecycleOwner) context : null;
        ocd<BaseResponse<DialOnlineBean>> ocdVarH0 = ((i11) k3h.b(i11.class)).a(map).D0(mqh.d()).h0(oc0.b());
        if (lifecycleOwner != null) {
            ((wdd) ocdVarH0.P0(kfh.a(lifecycleOwner))).subscribe(new b(str, gVar));
        } else {
            ocdVarH0.subscribe(new c(str, gVar));
        }
    }

    public static void t(Context context, String str, ImageView imageView) {
        xyg xygVar = new xyg();
        int i = com.heytap.health.band.R$drawable.band_dial_default;
        m3a.f(context, str, imageView, xygVar.j(i).d0(i));
    }

    public static void u(Context context, String str, ImageView imageView) {
        inp.a("bandFaceRes", "showFaceImage url " + str);
        m3a.f(context, str, imageView, new xyg().f(ta6.c).j(com.heytap.health.band.R$drawable.band_face_default_icon));
    }
}
