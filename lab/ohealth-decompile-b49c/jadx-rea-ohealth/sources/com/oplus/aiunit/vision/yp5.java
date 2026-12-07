package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.accountsdk.authencation.UCAuthencationRequest;
import com.heytap.accountsdk.authencation.UCAuthencationResponse;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.DeviceTypeChoiceBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.processor.cloundaccess.reponse.ProductCategoryRsp;
import com.heytap.health.processor.cloundaccess.request.ProductCategoryRequest;
import com.heytap.health.watchpair.watchconnect.devicenocloud.DetailDeviceInfoHelper;
import com.oplus.aiunit.vision.es5;
import com.oplus.aiunit.vision.yp5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class yp5 implements fr9 {
    public static String a = xim.i();

    public class a extends yv0<o06> {
        public final /* synthetic */ mr5 i;

        public a(mr5 mr5Var) {
            this.i = mr5Var;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(o06 o06Var) {
            this.i.c(o06Var);
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            this.i.a(th);
        }
    }

    public class b extends yv0<BaseResponse<o06>> {
        public final /* synthetic */ mr5 i;

        public b(mr5 mr5Var) {
            this.i = mr5Var;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(BaseResponse<o06> baseResponse) {
            if (baseResponse.isSuccess()) {
                this.i.c(baseResponse.getBody());
                return;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("queryDeviceModelDetail faile,error:" + baseResponse.getErrorCode());
            this.i.b(illegalArgumentException, illegalArgumentException.getMessage());
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            this.i.b(th, th.getMessage());
        }
    }

    public class c extends yb1<n7o> {
        public final /* synthetic */ mr5 i;

        public c(mr5 mr5Var) {
            this.i = mr5Var;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            gp4.d("DeviceAccOseaNoCImpl", "queryUserInfoMast error");
            this.i.b(th, str);
            dxg.h("610121", "4");
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(n7o n7oVar) {
            this.i.c(n7oVar);
        }
    }

    public class d extends yv0<BaseResponse<ProductCategoryRsp>> {
        public final /* synthetic */ vv4 i;

        public d(vv4 vv4Var) {
            this.i = vv4Var;
        }

        public static /* synthetic */ DeviceModel a(DeviceModel deviceModel) {
            return deviceModel;
        }

        public static /* synthetic */ boolean c(DeviceTypeChoiceBean deviceTypeChoiceBean) {
            StringBuilder sb = new StringBuilder();
            sb.append(deviceTypeChoiceBean.getKeyword());
            sb.append(" 0000");
            return ((Boolean) ur5.a(sb.toString()).a(new n16())).booleanValue() && !vnd.a.b();
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void next(BaseResponse<ProductCategoryRsp> baseResponse) {
            if (!baseResponse.isSuccess()) {
                gp4.d("DeviceAccOseaNoCImpl", "requestDeviceTypeDatas fail,error code:" + baseResponse.getErrorCode());
                this.i.a();
                return;
            }
            ProductCategoryRsp body = baseResponse.getBody();
            if (df3.a(body.modelsList)) {
                gp4.d("DeviceAccOseaNoCImpl", "requestDeviceTypeDatas fail,modelsList ie empty");
                this.i.a();
                return;
            }
            LinkedList<DeviceTypeChoiceBean> linkedList = new LinkedList();
            for (ProductCategoryRsp.ProductCategory productCategory : body.modelsList) {
                if (df3.a(productCategory.modelList)) {
                    gp4.d("DeviceAccOseaNoCImpl", productCategory.deviceTypeName + " modelList is empty");
                } else {
                    for (ProductCategoryRsp.Product product : productCategory.modelList) {
                        DeviceTypeChoiceBean deviceTypeChoiceBean = new DeviceTypeChoiceBean();
                        deviceTypeChoiceBean.setTitle(product.deviceName);
                        deviceTypeChoiceBean.setType(product.deviceType);
                        deviceTypeChoiceBean.setImageUrl(product.imageUrl);
                        deviceTypeChoiceBean.setKeyword(product.keyword);
                        linkedList.add(deviceTypeChoiceBean);
                    }
                }
            }
            if (er5.a.d()) {
                Set<String> setKeySet = CollectionsKt.groupBy(DetailDeviceInfoHelper.c(), new Function1() { // from class: com.oplus.aiunit.vision.zp5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ((com.heytap.health.watchpair.watchconnect.devicenocloud.a) obj).a().a();
                    }
                }).keySet();
                gp4.a("DeviceAccOseaNoCImpl", "getDeviceInfo " + setKeySet);
                ArrayList arrayList = new ArrayList();
                for (String str : setKeySet) {
                    Iterator it = linkedList.iterator();
                    boolean z = false;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        DeviceTypeChoiceBean deviceTypeChoiceBean2 = (DeviceTypeChoiceBean) it.next();
                        es5.DeviceParams.Companion companion = es5.DeviceParams.INSTANCE;
                        boolean zD = companion.d(companion.a(deviceTypeChoiceBean2.getKeyword()), str + " 0000");
                        gp4.a("DeviceAccOseaNoCImpl", "match deviceName:" + str + " keyword:" + deviceTypeChoiceBean2.getKeyword() + " match:" + zD);
                        if (zD) {
                            z = zD;
                            break;
                        }
                        z = zD;
                    }
                    if (!z) {
                        DeviceTypeChoiceBean deviceTypeChoiceBean3 = new DeviceTypeChoiceBean();
                        deviceTypeChoiceBean3.setTitle(str);
                        deviceTypeChoiceBean3.setKeyword(str);
                        arrayList.add(deviceTypeChoiceBean3);
                    }
                }
                linkedList.addAll(arrayList);
            }
            for (DeviceTypeChoiceBean deviceTypeChoiceBean4 : linkedList) {
                DeviceModel deviceModel = (DeviceModel) ur5.a(deviceTypeChoiceBean4.getKeyword() + " 0000").a(new Function1() { // from class: com.oplus.aiunit.vision.aq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return yp5.d.a((DeviceModel) obj);
                    }
                });
                deviceTypeChoiceBean4.setDeviceModel(deviceModel.p7());
                deviceTypeChoiceBean4.setType(deviceModel.j7());
            }
            yp5 yp5Var = yp5.this;
            es5.Companion companion2 = es5.INSTANCE;
            yp5Var.r(companion2.h(), com.heytap.health.watchpair.R$drawable.icon_pair_round_watch, linkedList);
            yp5.this.r(companion2.i(), com.heytap.health.watchpair.R$drawable.icon_pair_band, linkedList);
            linkedList.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.bq5
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return yp5.d.c((DeviceTypeChoiceBean) obj);
                }
            });
            this.i.b(linkedList);
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            gp4.d("DeviceAccOseaNoCImpl", "requestDeviceTypeDatas fail," + th.getMessage());
            this.i.a();
        }
    }

    public class e extends yv0<List<UserDeviceInfo>> {
        public final /* synthetic */ yb1 i;

        public e(yb1 yb1Var) {
            this.i = yb1Var;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(List<UserDeviceInfo> list) {
            gp4.b("DeviceAccOseaNoCImpl", "dbDeviceInfos : " + list.toString());
            this.i.d(list);
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            this.i.onError(th);
        }
    }

    public class f extends Handler {
        public mr5 a;

        public f(mr5 mr5Var) {
            this.a = mr5Var;
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            yp5.this.s(message, this.a);
            removeCallbacksAndMessages(null);
            this.a = null;
        }
    }

    public static /* synthetic */ List m(z2h z2hVar) {
        return (List) z2hVar.a(new ArrayList());
    }

    public static /* synthetic */ DeviceModel n(DeviceModel deviceModel) {
        return deviceModel;
    }

    public static hq5 t() {
        return (hq5) k3h.b(hq5.class);
    }

    @Override // com.oplus.aiunit.vision.fr9
    public void a(Context context, String str, mr5 mr5Var) {
        gp4.a("DeviceAccOseaNoCImpl", "ssoid :" + str + " version is" + ml0.s());
        new UCAuthencationRequest.Builder().requestTag("fast_unbind_check").appId("64amCDVetjBS69zmS12ExK").businessId("REBIND").ssoid(str).formatTips(context.getString(com.heytap.health.watchpair.R$string.oobe_watch_connect_account_check_notice)).callback(new f(mr5Var)).build().auth(context);
    }

    @Override // com.oplus.aiunit.vision.fr9
    public void b(Context context, final mr5 mr5Var) {
        gp4.a("DeviceAccOseaNoCImpl", "queryAccountInfo");
        if (context != null) {
            final String strV = bm.a().v();
            gp4.a("DeviceAccOseaNoCImpl", "queryAccountInfo : accountName = " + strV);
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.vp5
                @Override // java.lang.Runnable
                public final void run() {
                    mr5Var.c(strV);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.fr9
    public void c(Context context, String str, int i, mr5<o06> mr5Var) {
        if (((Boolean) ur5.e(str).a(new Function1() { // from class: com.oplus.aiunit.vision.up5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).getWatch4());
            }
        })).booleanValue()) {
            DetailDeviceInfoHelper.b(context, str).D0(mqh.d()).D0(oc0.b()).subscribe(new a(mr5Var));
            return;
        }
        n06 n06Var = new n06();
        n06Var.b(i);
        n06Var.a(str);
        ((v26) k3h.c(v26.class)).a(n06Var).D0(mqh.d()).h0(oc0.b()).subscribe(new b(mr5Var));
    }

    @Override // com.oplus.aiunit.vision.fr9
    public void d(String str, mr5 mr5Var) {
        o7o o7oVar = new o7o();
        o7oVar.a(str);
        t().b(o7oVar).D0(mqh.d()).h0(oc0.b()).subscribe(new c(mr5Var));
    }

    @Override // com.oplus.aiunit.vision.fr9
    public void e(Context context, UserDeviceInfo userDeviceInfo) {
        if (userDeviceInfo == null) {
            gp4.a("DeviceAccOseaNoCImpl", "[bindDeviceByLocal] data is empty");
        } else {
            DMLocalDeviceManager.a.R(userDeviceInfo);
        }
    }

    @Override // com.oplus.aiunit.vision.fr9
    public void f(Context context, String str, i53 i53Var) {
        q(context, str, 1, i53Var);
    }

    @Override // com.oplus.aiunit.vision.fr9
    public void g(zwg zwgVar, mr5 mr5Var) {
        mr5Var.c(new al1());
    }

    @Override // com.oplus.aiunit.vision.fr9
    public void h(String str, String str2, mr5 mr5Var) {
        mr5Var.c(new Object());
    }

    @Override // com.oplus.aiunit.vision.fr9
    public void i(zwg zwgVar, mr5 mr5Var) {
        mr5Var.c(new Object());
    }

    @Override // com.oplus.aiunit.vision.fr9
    public void j(vv4<DeviceTypeChoiceBean> vv4Var) {
        ProductCategoryRequest productCategoryRequest = new ProductCategoryRequest();
        productCategoryRequest.version = ml0.h();
        productCategoryRequest.appVersion = ml0.g() + "00";
        ((v26) k3h.c(v26.class)).b(productCategoryRequest).D0(mqh.d()).h0(oc0.b()).subscribe(new d(vv4Var));
    }

    @Override // com.oplus.aiunit.vision.fr9
    public void k(BaseActivity baseActivity, yb1<List<UserDeviceInfo>> yb1Var) {
        DMLocalDeviceManager.a.H().n().e0(new g98() { // from class: com.oplus.aiunit.vision.wp5
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return yp5.m((z2h) obj);
            }
        }).D0(mqh.d()).h0(oc0.b()).subscribe(new e(yb1Var));
    }

    public void q(Context context, String str, int i, i53 i53Var) {
        i53Var.a();
    }

    public final void r(String str, int i, List<DeviceTypeChoiceBean> list) {
        DeviceModel deviceModel = (DeviceModel) ur5.a(str + " 0000").a(new Function1() { // from class: com.oplus.aiunit.vision.xp5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yp5.n((DeviceModel) obj);
            }
        });
        DeviceTypeChoiceBean deviceTypeChoiceBean = new DeviceTypeChoiceBean();
        deviceTypeChoiceBean.setImageResId(i);
        deviceTypeChoiceBean.setTitle(str);
        deviceTypeChoiceBean.setKeyword(str);
        deviceTypeChoiceBean.setDeviceModel(deviceModel.p7());
        deviceTypeChoiceBean.setType(deviceModel.j7());
        if (deviceModel.M()) {
            list.add(0, deviceTypeChoiceBean);
        } else if (list.size() > 2) {
            list.add(list.size() - 1, deviceTypeChoiceBean);
        } else {
            list.add(deviceTypeChoiceBean);
        }
    }

    public final void s(Message message, mr5 mr5Var) {
        String str;
        if (message.what == 194) {
            UCAuthencationResponse uCAuthencationResponse = (UCAuthencationResponse) message.obj;
            Throwable th = new Throwable("check account fail");
            String str2 = "1";
            if (uCAuthencationResponse == null || !TextUtils.equals(uCAuthencationResponse.requestTag, "fast_unbind_check")) {
                mr5Var.b(th, "INTERNAL_ERROR");
                dxg.h("610127", "1");
                return;
            }
            gp4.a("DeviceAccOseaNoCImpl", "authencation resp = " + uCAuthencationResponse.toString());
            if (uCAuthencationResponse.isSuccess) {
                gp4.a("DeviceAccOseaNoCImpl", "authencation resp ticketno = " + uCAuthencationResponse.ticketNo);
                mr5Var.c(uCAuthencationResponse.ticketNo);
                dxg.h("610127", "0");
                return;
            }
            if (TextUtils.equals(uCAuthencationResponse.errorCode, UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_AUTHTYPE_INVALIDATE)) {
                str = "AUTHENCATION_ERROR_AUTHTYPE_INVALIDATE";
            } else if (TextUtils.equals(uCAuthencationResponse.errorCode, UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_CANCLE)) {
                str = "AUTHENCATION_ERROR_CANCLE";
                str2 = "2";
            } else {
                str = TextUtils.equals(uCAuthencationResponse.errorCode, UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_NETWORK) ? "AUTHENCATION_ERROR_NETWORK" : TextUtils.equals(uCAuthencationResponse.errorCode, UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_PARAM_INVALIDATE) ? "AUTHENCATION_ERROR_PARAM_INVALIDATE" : TextUtils.equals(uCAuthencationResponse.errorCode, UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_TOKEN_INVALIDATE) ? "AUTHENCATION_ERROR_TOKEN_INVALIDATE" : TextUtils.equals(uCAuthencationResponse.errorCode, UCAuthencationResponse.UCAuthencationError.AUTHENCATION_ERROR_USER_INVALIDATE) ? "AUTHENCATION_ERROR_USER_INVALIDATE" : "";
            }
            mr5Var.b(th, str);
            dxg.h("610127", str2);
        }
    }
}
