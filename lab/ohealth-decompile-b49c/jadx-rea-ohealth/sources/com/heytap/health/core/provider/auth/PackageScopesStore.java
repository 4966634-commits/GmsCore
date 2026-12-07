package com.heytap.health.core.provider.auth;

import android.text.TextUtils;
import com.heytap.health.core.provider.auth.struct.AuthCallerBody;
import com.heytap.health.core.provider.auth.struct.PushAuthCallerListParas;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.yib;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

/* loaded from: classes10.dex */
public class PackageScopesStore {
    private static final String TAG = "PackageScopesStore";
    private static final int UPLOAD_DETAIL_GROUP_SIZE = 1000;
    private final String ssoid = bm.a().getSsoid();

    private void pushData(List<AuthCallerBody> list) {
        f2b.o(TAG, "pushData start!");
        f2b.c(TAG, "pushData : " + list.toString());
        ArrayList arrayList = new ArrayList();
        Iterator<AuthCallerBody> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new PushAuthCallerListParas(it.next()));
        }
    }

    private void pushScopeList(List<AuthCallerBody> list) {
        if (list.isEmpty()) {
            f2b.o(TAG, "push list is empty");
            return;
        }
        Iterator it = splitList(list).iterator();
        while (it.hasNext()) {
            pushData((List) it.next());
        }
    }

    private static <T> List<List<T>> splitList(List<T> list) {
        int size = list.size();
        int i = size % 1000 == 0 ? size / 1000 : (size / 1000) + 1;
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        while (i2 < i) {
            int i3 = i2 * 1000;
            i2++;
            arrayList.add(list.subList(i3, Math.min(i2 * 1000, size)));
        }
        return arrayList;
    }

    private String stringConvert(List<String> list) {
        if (list.isEmpty()) {
            return "";
        }
        StringJoiner stringJoiner = new StringJoiner(Consistents.CONTACT_DOS);
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            stringJoiner.add(it.next());
        }
        return stringJoiner.toString();
    }

    private void syncToOldConfig() {
        for (Map.Entry<String, AuthCallerBody> entry : ThirdAuthScopeList.getAuthCallerMap().entrySet()) {
            for (AuthCallerBody.ScopeBean scopeBean : entry.getValue().getScope()) {
                if (TextUtils.equals(scopeBean.getCode(), "READ_DAILY_ACTIVITY")) {
                    new ScopeMigrate().syncStatusToOldConfig(jf8.a(), entry.getKey(), scopeBean.getCode(), scopeBean.isSelected());
                }
            }
        }
    }

    public yib<Boolean> initPackageScopes() {
        ArrayList arrayList = new ArrayList(Arrays.asList(hnh.m("sdkCallerClientIdList").f()));
        arrayList.remove(hnh.l().s());
        return updateScopes(arrayList);
    }

    public void saveScopes(List<AuthCallerBody> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        f2b.c(TAG, "auth ssoid: " + this.ssoid);
        f2b.c(TAG, "auth list: " + list.toString());
        for (AuthCallerBody authCallerBody : list) {
            String strT = hnh.m("health_scopes_completed_list" + this.ssoid).t(authCallerBody.getClientId());
            if (strT.equals("")) {
                hnh.m("health_scopes_completed_list" + this.ssoid).B(authCallerBody.getClientId(), nk8.g(authCallerBody));
            } else {
                AuthCallerBody authCallerBody2 = (AuthCallerBody) nk8.a(strT, AuthCallerBody.class);
                if (authCallerBody2 != null) {
                    f2b.c(TAG, "authCallerBody: " + authCallerBody2);
                    if (z) {
                        arrayList.add(authCallerBody);
                    }
                    hnh.m("health_scopes_completed_list" + this.ssoid).B(authCallerBody.getClientId(), nk8.g(authCallerBody));
                }
            }
        }
        pushScopeList(arrayList);
    }

    public yib<Boolean> updateScopes(List<String> list) {
        return yib.d();
    }
}
