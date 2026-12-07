package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.msp.ipc.annotation.IPCType;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class iu9 {
    public Context a;
    public p2i b;
    public final List<jkm> c;
    public Bundle d;
    public List<k93> e = new ArrayList();
    public kkm f;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[IPCType.values().length];
            a = iArr;
            try {
                iArr[IPCType.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[IPCType.SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[IPCType.PROVIDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public iu9(List<jkm> list) {
        this.c = list;
    }

    public Intent a(String str, String str2, String str3, Bundle bundle) {
        tjc.a("BaseActivityClient", "getActivityIntent --- packageName:" + str + ", targetComponentClass:" + str2 + ", action:" + str3 + ", bundle:" + bundle);
        Intent intent = new Intent();
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                intent.setPackage(str);
            } else {
                intent.setComponent(new ComponentName(str, str2));
            }
        }
        if (!TextUtils.isEmpty(str3) && !"NoAction".equals(str3)) {
            intent.setAction(str3);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        return intent;
    }

    public abstract IPCType b();

    public Intent c(String str, String str2, String str3, Bundle bundle) {
        tjc.a("BaseActivityClient", "getServiceIntent --- packageName:" + str + ", targetClass:" + str2 + ", action" + str3 + ", bundle:" + bundle);
        Intent intent = new Intent();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            intent.setComponent(new ComponentName(str, str2));
        }
        intent.setPackage(str);
        intent.setAction(str3);
        intent.putExtra("callingPackage", this.a.getPackageName());
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        return intent;
    }

    public abstract String d();

    public List<jkm> e(List<jkm> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<jkm> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new jkm(it.next()));
        }
        return arrayList;
    }

    public final List<jkm> f(Context context, PackageManager packageManager) {
        ProviderInfo providerInfoResolveContentProvider;
        ArrayList arrayList = new ArrayList();
        kkm kkmVar = this.f;
        for (jkm jkmVarC : kkmVar != null ? kkmVar.a(context, this.c) : this.c) {
            kkm kkmVar2 = this.f;
            if (kkmVar2 != null) {
                jkmVarC = kkmVar2.c(context, jkmVarC);
            }
            if (jkmVarC == null || !jkmVarC.h()) {
                tjc.g("BaseActivityClient", "originTarget is not valid" + jkmVarC);
            } else {
                int i = a.a[b().ordinal()];
                if (i == 1) {
                    for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(a(jkmVarC.b, d(), jkmVarC.d, null), 128)) {
                        ActivityInfo activityInfo = resolveInfo.activityInfo;
                        if (activityInfo != null && !TextUtils.isEmpty(activityInfo.packageName)) {
                            ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                            jkm jkmVarB = jkm.b(activityInfo2.packageName, activityInfo2.processName, jkmVarC.d, activityInfo2.name);
                            if (jkmVarB != null) {
                                arrayList.add(jkmVarB);
                            }
                        }
                    }
                } else if (i == 2) {
                    for (ResolveInfo resolveInfo2 : packageManager.queryIntentServices(c(jkmVarC.b, d(), jkmVarC.d, null), 128)) {
                        ServiceInfo serviceInfo = resolveInfo2.serviceInfo;
                        if (serviceInfo != null && !TextUtils.isEmpty(serviceInfo.packageName)) {
                            ServiceInfo serviceInfo2 = resolveInfo2.serviceInfo;
                            jkm jkmVarB2 = jkm.b(serviceInfo2.packageName, serviceInfo2.processName, jkmVarC.d, serviceInfo2.name);
                            if (jkmVarB2 != null) {
                                arrayList.add(jkmVarB2);
                            }
                        }
                    }
                } else if (i == 3 && (providerInfoResolveContentProvider = packageManager.resolveContentProvider(jkmVarC.c, 128)) != null && !TextUtils.isEmpty(providerInfoResolveContentProvider.packageName) && (TextUtils.isEmpty(d()) || providerInfoResolveContentProvider.name.equals(d()))) {
                    jkm jkmVarD = jkm.d(providerInfoResolveContentProvider.packageName, providerInfoResolveContentProvider.processName, jkmVarC.c, providerInfoResolveContentProvider.name);
                    if (jkmVarD != null) {
                        arrayList.add(jkmVarD);
                    }
                }
            }
        }
        return arrayList;
    }

    public jkm g(Context context) throws IPCBridgeException {
        List<jkm> listF = f(context, this.a.getPackageManager());
        tjc.g("BaseActivityClient", "get targets:" + vpl.a(listF));
        if (listF.isEmpty()) {
            tjc.b("BaseActivityClient", "No target found for targets");
            throw new IPCBridgeException("No target found for all targets", 101001);
        }
        if (this.b == null) {
            jkm jkmVar = listF.get(0);
            tjc.g("BaseActivityClient", "select first package:" + jkmVar);
            return jkmVar;
        }
        tjc.g("BaseActivityClient", "serverFilter:" + this.b.getClass().getName());
        jkm jkmVarB = this.b.b(context, e(listF));
        if (jkmVarB == null || !listF.contains(jkmVarB)) {
            throw new IPCBridgeException("serverFilter block all app package", 101003);
        }
        tjc.g("BaseActivityClient", "filterr result" + jkmVarB);
        if (jkmVarB.h()) {
            return jkmVarB;
        }
        throw new IPCBridgeException("serverFilter return unknown package", 101003);
    }

    public void h(kkm kkmVar) {
        this.f = kkmVar;
    }
}
