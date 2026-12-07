package com.heytap.health.band.settings.sporthealthsetting.appsedit;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.protobuf.ByteString;
import com.heytap.health.band.R$string;
import com.heytap.health.band.data.MenuCustomProperty;
import com.heytap.health.band.utils.Bandsp;
import com.oplus.aiunit.vision.agd;
import com.oplus.aiunit.vision.bd1;
import com.oplus.aiunit.vision.ed7;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.j11;
import com.oplus.aiunit.vision.k11;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.t5c;
import com.oplus.aiunit.vision.zg0;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class AppEditPresenter implements bd1 {
    public static final byte[] o = {1, 2, 4, 3, 5, 17, 7, 9, 10, 0};
    public final String i;
    public ArrayList<AppEditBean> j;
    public final zg0 l;
    public final j11 m;
    public List<AppEditBean> k = new ArrayList();
    public agd n = new a();

    public class a extends t5c {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.t5c, com.oplus.aiunit.vision.agd
        public void a(int i, int i2, byte[] bArr) {
            if (i2 != 16 || AppEditPresenter.this.k == null) {
                return;
            }
            Collections.sort(AppEditPresenter.this.k);
            AppEditPresenter.this.j.clear();
            for (AppEditBean appEditBean : AppEditPresenter.this.k) {
                AppEditPresenter.this.j.add(new AppEditBean(appEditBean.getId(), appEditBean.isSeleted()));
            }
            Bandsp.c(Bandsp.SpName.MOREMANAGER).B(AppEditPresenter.this.r0("AppEditPresenter"), nk8.g(AppEditPresenter.this.j));
            f2b.u("AppEditPresenter", "putData: jsonString:" + nk8.g(AppEditPresenter.this.j));
            AppEditPresenter.this.l.p(AppEditPresenter.this.j);
        }

        @Override // com.oplus.aiunit.vision.t5c, com.oplus.aiunit.vision.agd
        public void b(int i, int i2, byte[] bArr) {
            if (i2 == 16) {
                AppEditPresenter.this.q0();
            }
        }
    }

    public AppEditPresenter(zg0 zg0Var, String str, boolean z, String str2) {
        this.l = zg0Var;
        this.i = str;
        j11 j11VarA = k11.a();
        this.m = j11VarA;
        j11VarA.c(11, this.n);
    }

    public static boolean p0(ArrayList<?> arrayList) {
        byte id;
        if (arrayList == null || arrayList.isEmpty()) {
            f2b.g("AppEditPresenter", "checkSavedEditBeanData has error data: list is empty or null!");
            return true;
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        Iterator<?> it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof AppEditBean) {
                id = ((AppEditBean) next).getId();
            } else {
                if (!(next instanceof AppEditBeanOld)) {
                    f2b.g("AppEditPresenter", "checkSavedEditBeanData has error data: list has unknown bean");
                    return true;
                }
                id = ((AppEditBeanOld) next).getId();
            }
            if (sparseBooleanArray.get(id, false)) {
                f2b.g("AppEditPresenter", "checkSavedEditBeanData has error data: list has two or more id, id:" + ((int) id));
                return true;
            }
            sparseBooleanArray.put(id, true);
        }
        return false;
    }

    public void c0() {
        this.j = new ArrayList<>();
        String strT = Bandsp.c(Bandsp.SpName.MOREMANAGER).t(r0("AppEditPresenter"));
        f2b.u("AppEditPresenter", "requestData: jsonString:" + strT);
        if (!TextUtils.isEmpty(strT)) {
            ArrayList arrayList = (ArrayList) new Gson().fromJson(strT, new TypeToken<ArrayList<AppEditBean>>() { // from class: com.heytap.health.band.settings.sporthealthsetting.appsedit.AppEditPresenter.2
            }.getType());
            if (p0(arrayList)) {
                f2b.g("AppEditPresenter", "requestData has error data by AppEditBean");
                ArrayList arrayList2 = (ArrayList) new Gson().fromJson(strT, new TypeToken<ArrayList<AppEditBeanOld>>() { // from class: com.heytap.health.band.settings.sporthealthsetting.appsedit.AppEditPresenter.3
                }.getType());
                if (p0(arrayList2)) {
                    f2b.g("AppEditPresenter", "requestData has error data by AppEditBeanOld");
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        AppEditBeanOld appEditBeanOld = (AppEditBeanOld) it.next();
                        arrayList.add(new AppEditBean(appEditBeanOld.getId(), appEditBeanOld.isSeleted()));
                    }
                    f2b.o("AppEditPresenter", "requestData AppEditBeanOld cover to AppEditBean");
                }
            }
            f2b.u("AppEditPresenter", "requestData: list:" + arrayList);
            StringBuilder sb = new StringBuilder();
            sb.append("requestData DEF_LIST size: ");
            byte[] bArr = o;
            sb.append(bArr.length);
            sb.append(";list size:");
            sb.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
            f2b.o("AppEditPresenter", sb.toString());
            if (arrayList != null && arrayList.size() == bArr.length) {
                this.j.addAll(arrayList);
            }
        }
        if (this.j.isEmpty()) {
            f2b.g("AppEditPresenter", "requestData AppEditBeans.isEmpty(), reset to default list!");
            for (byte b : o) {
                this.j.add(new AppEditBean(b, true));
            }
            s0(new ArrayList(this.j));
        }
        this.l.p(this.j);
    }

    public final void q0() {
        this.l.p(this.j);
        iin.e(ed7.c(R$string.band_settings_toast_disconnected_with_watch));
    }

    public final String r0(String str) {
        if (TextUtils.isEmpty(this.i)) {
            return str;
        }
        return this.i + str;
    }

    public void s0(List<AppEditBean> list) {
        this.k = list;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (AppEditBean appEditBean : this.k) {
            if (appEditBean.isSeleted()) {
                arrayList.add(Byte.valueOf(appEditBean.getId()));
            } else {
                arrayList2.add(Byte.valueOf(appEditBean.getId()));
            }
        }
        int size = arrayList.size();
        byte[] bArr = new byte[size];
        for (int i = 0; i < size; i++) {
            bArr[i] = ((Byte) arrayList.get(i)).byteValue();
        }
        int size2 = arrayList2.size();
        byte[] bArr2 = new byte[size2];
        for (int i2 = 0; i2 < size2; i2++) {
            bArr2[i2] = ((Byte) arrayList2.get(i2)).byteValue();
        }
        this.m.b(new MessageEvent(11, 16, MenuCustomProperty.MenuCustomInfo.newBuilder().setPageList(ByteString.copyFrom(bArr)).setEnableDisableControl(true).setDisablePageList(ByteString.copyFrom(bArr2)).build().toByteArray()));
    }
}
