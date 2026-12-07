package com.heytap.health.core.provider.auth;

import com.heytap.health.core.provider.auth.PackageScopesStore;
import com.heytap.health.core.provider.auth.ThirdAuthScopeList;
import com.heytap.health.core.provider.auth.struct.AuthCallerBody;
import com.heytap.health.core.provider.auth.struct.PackageInfoBody;
import com.heytap.health.core.provider.auth.struct.WhiteCallerBody;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.vse;
import com.oplus.aiunit.vision.yib;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class ThirdAuthScopeList {
    private static final String TAG = "ThirdAuthScopeList";

    public static /* synthetic */ Boolean e(String str, long j, long j2, Boolean bool, Boolean bool2) {
        if (!bool.booleanValue() || !bool2.booleanValue()) {
            f2b.o(TAG, "update info fail");
            return Boolean.FALSE;
        }
        f2b.o(TAG, "update info success");
        hnh.m("health_share_preference_scope").A("SYNC_TIME" + str, j);
        hnh.m("health_share_preference_scope").A("SYNC_TIME_AUTH" + str, j2);
        return Boolean.TRUE;
    }

    public static Map<String, AuthCallerBody> getAuthCallerMap() {
        return loadAuthList();
    }

    public static List<AuthCallerBody.ScopeBean> getCallerGrantScope(String str) {
        f2b.c(TAG, "getCallerGrantScope: " + str);
        AuthCallerBody authCallerBody = loadAuthList().get(str);
        if (authCallerBody == null) {
            return new ArrayList();
        }
        f2b.c(TAG, "scopes:" + authCallerBody.getScope());
        return authCallerBody.getScope();
    }

    public static Map<String, WhiteCallerBody.ConfigBean> getWhiteCallerMap() {
        return new WhitePackageStore().getCallerMap();
    }

    public static boolean hasScopeSelected(String str, String str2) {
        List<AuthCallerBody.ScopeBean> callerGrantScope = getCallerGrantScope(str);
        if (bwa.a(callerGrantScope)) {
            return false;
        }
        for (AuthCallerBody.ScopeBean scopeBean : callerGrantScope) {
            if (scopeBean.getCode().equals(str2) && scopeBean.isSelected()) {
                return true;
            }
        }
        return false;
    }

    public static void init() {
        initWithResult(false).k();
    }

    public static yib<Boolean> initWithResult(boolean z) {
        final String ssoid = bm.a().getSsoid();
        long jR = hnh.m("health_share_preference_scope").r("SYNC_TIME" + ssoid, 0L);
        final long epochMilli = LocalDate.now().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        yib yibVarC = null;
        yib<Boolean> yibVarC2 = (jR != epochMilli || z) ? new WhitePackageStore().initWhitePackageInfo().c(new a04() { // from class: com.oplus.aiunit.vision.m9n
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnh.m("health_share_preference_scope").A("SYNC_TIME" + ssoid, epochMilli);
            }
        }) : null;
        long jR2 = hnh.m("health_share_preference_scope").r("SYNC_TIME_AUTH" + ssoid, 0L);
        final long epochMilli2 = LocalDate.now().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        f2b.c(TAG, "ssoid: " + ssoid + "time2: " + jR2 + "todayStartTime2: " + epochMilli2);
        StringBuilder sb = new StringBuilder();
        sb.append("Third auth init start: ");
        sb.append(jR2 != epochMilli2);
        f2b.c(TAG, sb.toString());
        if (jR2 != epochMilli2 || z) {
            f2b.c(TAG, "Third auth init enter");
            yibVarC = new PackageInfoStore().initPackageInfo().e(new vse() { // from class: com.oplus.aiunit.vision.n9n
                @Override // com.oplus.aiunit.vision.vse
                public final boolean test(Object obj) {
                    return ((Boolean) obj).booleanValue();
                }
            }).f(new g98() { // from class: com.oplus.aiunit.vision.o9n
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return new PackageScopesStore().initPackageScopes();
                }
            }).e(new vse() { // from class: com.oplus.aiunit.vision.p9n
                @Override // com.oplus.aiunit.vision.vse
                public final boolean test(Object obj) {
                    return ((Boolean) obj).booleanValue();
                }
            }).c(new a04() { // from class: com.oplus.aiunit.vision.q9n
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    hnh.m("health_share_preference_scope").A("SYNC_TIME_AUTH" + ssoid, epochMilli2);
                }
            });
        }
        yib yibVar = yibVarC;
        return (yibVarC2 == null || yibVar == null) ? yib.h(Boolean.FALSE) : yib.p(yibVarC2, yibVar, new mk1() { // from class: com.oplus.aiunit.vision.r9n
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return ThirdAuthScopeList.e(ssoid, epochMilli, epochMilli2, (Boolean) obj, (Boolean) obj2);
            }
        });
    }

    private static Map<String, AuthCallerBody> loadAuthList() {
        PackageInfoBody packageInfoBody;
        HashMap map = new HashMap();
        String ssoid = bm.a().getSsoid();
        f2b.o(TAG, "load auth list start.");
        String[] strArrF = hnh.m("health_scopes_completed_list" + ssoid).f();
        f2b.c(TAG, "keySets: " + Arrays.toString(strArrF) + "ssoid: " + ssoid);
        for (String str : strArrF) {
            if (!str.equals(hnh.l().s()) && (packageInfoBody = (PackageInfoBody) nk8.a(hnh.m("sdkCallerClientIdList").t(str), PackageInfoBody.class)) != null) {
                AuthCallerBody authCallerBody = (AuthCallerBody) nk8.a(hnh.m("health_scopes_completed_list" + ssoid).t(str), AuthCallerBody.class);
                if (authCallerBody != null) {
                    authCallerBody.setClientUrl(packageInfoBody.getClientUrl());
                    authCallerBody.setClientOrder(packageInfoBody.getClientOrder());
                    map.put(packageInfoBody.getAppPackage(), authCallerBody);
                }
            }
        }
        return map;
    }

    public static void saveCallerGrantScope(String str, List<AuthCallerBody.ScopeBean> list) {
        f2b.c(TAG, "saveCallerGrantScope: " + str);
        AuthCallerBody authCallerBody = loadAuthList().get(str);
        if (authCallerBody == null || authCallerBody.getClientId() == null) {
            f2b.g(TAG, "authCallerBody or clientId is null");
            return;
        }
        authCallerBody.setScope(new ArrayList(list));
        authCallerBody.setUpdateTimestamp(System.currentTimeMillis());
        new PackageScopesStore().saveScopes(Collections.singletonList(authCallerBody), true);
    }
}
