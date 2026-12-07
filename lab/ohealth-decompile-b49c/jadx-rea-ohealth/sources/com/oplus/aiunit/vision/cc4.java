package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class cc4 {
    public static void a() {
        h7l.a(-1, 4);
        cxe.e().h();
    }

    public static void b(String str) {
        onp onpVarL = onp.l();
        List<BaseWatchFaceBean> listI = onpVarL.i();
        ConfigHolder configHolderF = onpVarL.f();
        int size = listI.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            BaseWatchFaceBean baseWatchFaceBean = listI.get(i);
            if (baseWatchFaceBean.getWfUnique().equals(str)) {
                if (baseWatchFaceBean.isCurrent()) {
                    int i2 = i + 1;
                    if (i2 < size) {
                        listI.get(i2).setCurrent(true);
                    } else {
                        listI.get(i - 1).setCurrent(true);
                    }
                }
                listI.remove(baseWatchFaceBean);
            } else {
                i++;
            }
        }
        oop.a(listI, configHolderF);
        a();
    }

    @Deprecated
    public static void c(String str, int i) {
        onp onpVarL = onp.l();
        if (onpVarL.h() == null) {
            hnp.d("CreationOperateHelper", "[setCurrentAndNotifyChanged] --> device info in main process is null");
            return;
        }
        List<BaseWatchFaceBean> listI = onpVarL.i();
        String deviceMac = onpVarL.h().getDeviceMac();
        ConfigHolder configHolderF = onpVarL.f();
        g(listI, deviceMac, str, i);
        oop.a(listI, configHolderF);
        a();
    }

    public static void d(String str, String str2) {
        onp onpVarL = onp.l();
        if (onpVarL.h() == null) {
            hnp.d("CreationOperateHelper", "[setCurrentAndNotifyChanged] --> device info in main process is null");
            return;
        }
        List<BaseWatchFaceBean> listI = onpVarL.i();
        String deviceMac = onpVarL.h().getDeviceMac();
        ConfigHolder configHolderF = onpVarL.f();
        h(listI, deviceMac, str, str2);
        oop.a(listI, configHolderF);
        a();
    }

    public static void e(String str, String str2, int i) {
        ConfigHolder configHolderF = onp.l().f();
        if (configHolderF != null) {
            if (configHolderF.isNewCreationInteractive()) {
                d(str, str2);
            } else {
                c(str, i);
            }
        }
    }

    public static void f(u51 u51Var, String str, String str2) {
        if (u51Var == null) {
            hnp.d("CreationOperateHelper", "[setCurrentAndNotifyChanged] --> device info in main process is null");
            return;
        }
        List<BaseWatchFaceBean> listK = u51Var.k();
        String deviceMac = u51Var.h().getDeviceMac();
        ConfigHolder configHolderE = u51Var.e();
        i(listK, deviceMac, str, str2, 0);
        oop.a(listK, configHolderE);
        a();
    }

    @Deprecated
    public static BaseWatchFaceBean g(List<BaseWatchFaceBean> list, String str, String str2, int i) {
        return i(list, str, str2, "", i);
    }

    public static BaseWatchFaceBean h(List<BaseWatchFaceBean> list, String str, String str2, String str3) {
        BaseWatchFaceBean baseWatchFaceBean;
        hnp.a("CreationOperateHelper", "[setLocalCurrent] ...operateWfUnique " + str2 + " styleUnique " + str3);
        synchronized (nto.class) {
            try {
                baseWatchFaceBean = null;
                boolean z = false;
                for (BaseWatchFaceBean baseWatchFaceBean2 : list) {
                    if (TextUtils.equals(baseWatchFaceBean2.getWfUnique(), str2)) {
                        if (baseWatchFaceBean2.isUniversal()) {
                            baseWatchFaceBean = baseWatchFaceBean2;
                        } else {
                            list.remove(baseWatchFaceBean2);
                            baseWatchFaceBean = baseWatchFaceBean2;
                            z = true;
                        }
                    }
                    baseWatchFaceBean2.setCurrent(false);
                }
                if (z) {
                    list.add(0, baseWatchFaceBean);
                }
                if (baseWatchFaceBean == null) {
                    baseWatchFaceBean = new BaseWatchFaceBean();
                    baseWatchFaceBean.setWfUnique(str2);
                    list.add(0, baseWatchFaceBean);
                }
                List<dc4> listW = CreationDatabase.g().f().w(bc4.b(str2), str);
                ArrayList arrayList = new ArrayList();
                Iterator<dc4> it = listW.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    dc4 next = it.next();
                    if (TextUtils.equals(str3, next.b)) {
                        arrayList.add(next.d);
                        break;
                    }
                }
                baseWatchFaceBean.setStyleUnique(str3);
                baseWatchFaceBean.setCurrent(true);
                baseWatchFaceBean.setUniversal(true);
                baseWatchFaceBean.setPreviewUrls(arrayList);
                baseWatchFaceBean.setCurrentStyleIndex(0);
                hnp.a("CreationOperateHelper", "[setLocalCurrent] target " + baseWatchFaceBean);
            } catch (Throwable th) {
                throw th;
            }
        }
        return baseWatchFaceBean;
    }

    @Deprecated
    public static BaseWatchFaceBean i(List<BaseWatchFaceBean> list, String str, String str2, String str3, int i) {
        BaseWatchFaceBean baseWatchFaceBean;
        hnp.a("CreationOperateHelper", "[setLocalCurrent] ...operateWfUnique " + str2 + " styleIndex " + i);
        synchronized (nto.class) {
            try {
                baseWatchFaceBean = null;
                boolean z = false;
                for (BaseWatchFaceBean baseWatchFaceBean2 : list) {
                    if (TextUtils.equals(baseWatchFaceBean2.getWfUnique(), str2)) {
                        if (baseWatchFaceBean2.isUniversal()) {
                            baseWatchFaceBean = baseWatchFaceBean2;
                        } else {
                            list.remove(baseWatchFaceBean2);
                            baseWatchFaceBean = baseWatchFaceBean2;
                            z = true;
                        }
                    }
                    baseWatchFaceBean2.setCurrent(false);
                }
                if (z) {
                    list.add(0, baseWatchFaceBean);
                }
                if (baseWatchFaceBean == null) {
                    baseWatchFaceBean = new BaseWatchFaceBean();
                    baseWatchFaceBean.setWfUnique(str2);
                    list.add(0, baseWatchFaceBean);
                }
                List<dc4> listW = CreationDatabase.g().f().w(bc4.c(str2, str3), str);
                ArrayList arrayList = new ArrayList();
                Iterator<dc4> it = listW.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().d);
                }
                baseWatchFaceBean.setCurrent(true);
                baseWatchFaceBean.setUniversal(true);
                baseWatchFaceBean.setPreviewUrls(arrayList);
                baseWatchFaceBean.setCurrentStyleIndex(i);
                hnp.a("CreationOperateHelper", "[setLocalCurrent] target " + baseWatchFaceBean);
            } catch (Throwable th) {
                throw th;
            }
        }
        return baseWatchFaceBean;
    }

    public static BaseWatchFaceBean j(String str, String str2, int i) {
        hnp.a("CreationOperateHelper", "[updatePreviewList] ...operateWfUnique " + str2 + " styleIndex " + i);
        synchronized (nto.class) {
            try {
                BaseWatchFaceBean baseWatchFaceBeanB = nto.b(str2);
                if (baseWatchFaceBeanB == null) {
                    return null;
                }
                List<dc4> listW = CreationDatabase.g().f().w(bc4.b(str2), str);
                ArrayList arrayList = new ArrayList();
                Iterator<dc4> it = listW.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().d);
                }
                baseWatchFaceBeanB.setPreviewUrls(arrayList);
                baseWatchFaceBeanB.setCurrentStyleIndex(i);
                hnp.a("CreationOperateHelper", "[updatePreviewList] target " + baseWatchFaceBeanB);
                return baseWatchFaceBeanB;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
