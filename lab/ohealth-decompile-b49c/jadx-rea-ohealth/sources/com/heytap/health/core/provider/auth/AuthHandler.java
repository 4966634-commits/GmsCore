package com.heytap.health.core.provider.auth;

import android.content.ContentProvider;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.core.provider.ContentAdapter;
import com.heytap.health.core.provider.PermissionChecker;
import com.heytap.health.core.provider.SportHealthProvider;
import com.heytap.health.core.provider.auth.AuthScope;
import com.heytap.health.core.provider.auth.struct.AuthCallerBody;
import com.heytap.health.dataShare.StravaActivity;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

@Keep
/* loaded from: classes10.dex */
public class AuthHandler {
    public static final String NOTIFICATION_USER_PERMISSION_AGREE = "content://com.heytap.health.sporthealthprovider/onUserPermissionGranted/agree";
    public static final String NOTIFICATION_USER_PERMISSION_CANCEL = "content://com.heytap.health.sporthealthprovider/onUserPermissionGranted/cancel";
    public static final int SDK_CALL_FAILED = 0;
    public static final int SDK_CALL_SUCCESS = 1;
    private static final String TAG = "ContentHandler";
    private final ContentProvider contentProvider;
    private final List<Scope> contentScopeList = new ArrayList();
    private final PermissionChecker mPermissionChecker;

    @Keep
    public static class ResultCode {
        public static final int APP_INTERNAL_ERROR = 1002;
        public static final int APP_NEVER_LAUNCH = 1000;
        public static final int APP_NOT_LOGIN = 1001;
        public static final int AUTH_USER_CANCEL = 1102;
        public static final int AUTH_USER_GRANTED = 1101;
        public static final int AUTH_USER_HAS_GRANTED = 1103;
        public static final int CALL_METHOD_ERROR = 1003;
    }

    @Keep
    public static class Scope {
        public String desc;
        public String read;
        public String write;

        public Scope(String str, String str2, String str3) {
            this.read = str;
            this.write = str2;
            this.desc = str3;
        }
    }

    public AuthHandler(ContentProvider contentProvider) {
        this.contentProvider = contentProvider;
        this.mPermissionChecker = new PermissionChecker(contentProvider.getContext());
    }

    private Bundle getGrantScopeList(Bundle bundle) {
        String string = bundle.getString("packageName");
        Set hashSet = new HashSet();
        if (!hnh.m("health_share_preference_settings" + bm.a().getSsoid()).g("scope_migrate_status")) {
            hashSet = AuthScope.getCallerGrantScope(string);
        }
        if (hashSet == null) {
            hashSet = new HashSet();
        }
        List<String> listConvertScopeBeanToSelectedScopeSet = AuthCallerBody.ScopeBean.convertScopeBeanToSelectedScopeSet(ThirdAuthScopeList.getCallerGrantScope(string));
        hashSet.addAll(listConvertScopeBeanToSelectedScopeSet);
        f2b.c(TAG, "callerscope: " + hashSet + "\nauthSet: " + listConvertScopeBeanToSelectedScopeSet);
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("grantScopeList", new ArrayList<>(hashSet));
        return bundle2;
    }

    private Bundle getScopeList(Bundle bundle) {
        Map<String, AuthCallerBody> authCallerMap = ThirdAuthScopeList.getAuthCallerMap();
        Set<String> setKeySet = authCallerMap.keySet();
        f2b.c(TAG, "packageSet: " + setKeySet);
        ArrayList<String> arrayList = new ArrayList<>();
        f2b.c(TAG, "authCallerMap:" + authCallerMap);
        for (String str : setKeySet) {
            JsonObject jsonObject = new JsonObject();
            AuthCallerBody authCallerBody = authCallerMap.get(str);
            HashSet hashSet = new HashSet();
            if (authCallerBody != null) {
                Iterator<AuthCallerBody.ScopeBean> it = authCallerBody.getScope().iterator();
                while (it.hasNext()) {
                    hashSet.add(it.next().getCode());
                }
            }
            JsonArray jsonArray = new JsonArray();
            for (Scope scope : this.contentScopeList) {
                String str2 = scope.read;
                String str3 = scope.write;
                String str4 = scope.desc;
                JsonObject jsonObject2 = new JsonObject();
                if (authCallerBody != null) {
                    if (hashSet.contains(str2)) {
                        jsonObject2.addProperty(StravaActivity.READ_SCOPE, str2);
                    }
                    if (hashSet.contains(str3)) {
                        jsonObject2.addProperty("write", str3);
                    }
                }
                if (jsonObject2.size() != 0) {
                    jsonObject2.addProperty(DBHealthReviewPlan.DESC, str4);
                    jsonArray.add(jsonObject2);
                }
            }
            jsonObject.addProperty("packageName", str);
            jsonObject.add("scopes", jsonArray);
            arrayList.add(jsonObject.toString());
        }
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("scopeList", arrayList);
        return bundle2;
    }

    private Bundle hasPermission(Bundle bundle) {
        f2b.c(TAG, "hasPermission");
        Bundle bundle2 = new Bundle();
        String callingPackage = this.contentProvider.getCallingPackage();
        ArrayList<String> stringArrayList = bundle.getStringArrayList("scopes");
        if (stringArrayList == null || stringArrayList.size() == 0) {
            bundle2.putInt("code", 0);
            bundle2.putInt("subCode", 1003);
            bundle2.putString(DBHealthReviewPlan.DESC, "request scopes can not be null ...");
            return bundle2;
        }
        Bundle bundle3 = new Bundle();
        bundle2.putInt("code", 1);
        AuthScope.Configuration configuration = AuthScope.getCallerWhiteListConfigMap().get(callingPackage);
        if (configuration != null) {
            List<String> list = configuration.scopes;
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (list == null || list.size() == 0) {
                    bundle3.putBoolean(next, false);
                } else {
                    bundle3.putBoolean(next, list.contains(next));
                }
            }
        } else {
            Set<String> callerGrantScope = AuthScope.getCallerGrantScope(callingPackage);
            List<String> listConvertScopeBeanToSelectedScopeSet = AuthCallerBody.ScopeBean.convertScopeBeanToSelectedScopeSet(ThirdAuthScopeList.getCallerGrantScope(callingPackage));
            Iterator<String> it2 = stringArrayList.iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                String str = next2.equals("READ_SPORT_DATA") ? "READ_DAILY_ACTIVITY" : next2;
                if (callerGrantScope != null && callerGrantScope.size() != 0) {
                    bundle3.putBoolean(next2, callerGrantScope.contains(next2));
                } else if (listConvertScopeBeanToSelectedScopeSet.size() != 0) {
                    bundle3.putBoolean(next2, listConvertScopeBeanToSelectedScopeSet.contains(str));
                } else {
                    bundle3.putBoolean(next2, false);
                }
            }
        }
        bundle2.putBundle("grantPermission", bundle3);
        return bundle2;
    }

    private Bundle onCheckScopeSupport(Bundle bundle) {
        f2b.c(TAG, "onCheckScopeSupport");
        Bundle bundle2 = new Bundle();
        bundle2.putString(HttpHeaders.METHOD, "checkScopeSupport");
        bundle2.putString("packageName", this.contentProvider.getCallingPackage());
        if (bundle == null || bwa.a(bundle.getStringArrayList("scopes"))) {
            bundle2.putInt("code", 0);
            bundle2.putInt("subCode", 1003);
            bundle2.putString(DBHealthReviewPlan.DESC, "request scopes can not be null ...");
            return bundle2;
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList("scopes");
        Bundle bundle3 = new Bundle();
        try {
            Objects.requireNonNull(stringArrayList);
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                bundle3.putBoolean(next, false);
                for (Scope scope : this.contentScopeList) {
                    if (!next.equalsIgnoreCase(scope.read) && !next.equalsIgnoreCase(scope.write)) {
                    }
                    bundle3.putBoolean(next, true);
                }
            }
            bundle2.putInt("code", 1);
            bundle2.putBundle("scopeSupportList", bundle3);
            return bundle2;
        } catch (Exception e) {
            f2b.g(TAG, "onCheckScopeSupport Exception:" + e.getMessage());
            bundle2.putInt("code", 0);
            bundle2.putInt("subCode", 1002);
            bundle2.putString(DBHealthReviewPlan.DESC, "Exception: " + e.getMessage());
            return bundle2;
        }
    }

    private Bundle onRequestPermission(Bundle bundle) {
        f2b.c(TAG, "onRequestPermission");
        Bundle bundle2 = new Bundle();
        bundle2.putString(HttpHeaders.METHOD, "requestPermission");
        bundle2.putString("packageName", this.contentProvider.getCallingPackage());
        int i = 0;
        if (bundle == null || bwa.a(bundle.getStringArrayList("scopes"))) {
            bundle2.putInt("code", 0);
            bundle2.putInt("subCode", 1003);
            bundle2.putString(DBHealthReviewPlan.DESC, "request scopes can not be null ...");
            return bundle2;
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList("scopes");
        AuthScope.Configuration configuration = AuthScope.getCallerWhiteListConfigMap().get(this.contentProvider.getCallingPackage());
        if (configuration != null) {
            List<String> list = configuration.scopes;
            bundle2.putInt("code", 0);
            if (list == null || !list.containsAll(stringArrayList)) {
                bundle2.putInt("subCode", 1003);
                bundle2.putString(DBHealthReviewPlan.DESC, "request scopes may not be allowed, please check scopes or contact to health app ...");
                return bundle2;
            }
            bundle2.putInt("subCode", ResultCode.AUTH_USER_HAS_GRANTED);
            bundle2.putString(DBHealthReviewPlan.DESC, "permission has been granted, please do not request again ...");
            return bundle2;
        }
        AuthScope.Configuration configuration2 = AuthScope.getCallerListConfigMap().get(this.contentProvider.getCallingPackage());
        AuthCallerBody authCallerBody = ThirdAuthScopeList.getAuthCallerMap().get(this.contentProvider.getCallingPackage());
        if (configuration2 == null && authCallerBody == null) {
            bundle2.putInt("code", 0);
            bundle2.putInt("subCode", 1003);
            bundle2.putString(DBHealthReviewPlan.DESC, this.contentProvider.getCallingPackage() + " is not config, please contact to health app ...");
            return bundle2;
        }
        List arrayList = new ArrayList();
        if (configuration2 != null) {
            arrayList = configuration2.scopes;
        }
        HashSet hashSet = new HashSet();
        if (authCallerBody != null) {
            Iterator<AuthCallerBody.ScopeBean> it = authCallerBody.getScope().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getCode());
            }
        }
        if (!arrayList.containsAll(stringArrayList) && !hashSet.containsAll(stringArrayList)) {
            bundle2.putInt("code", 0);
            bundle2.putInt("subCode", 1003);
            bundle2.putString(DBHealthReviewPlan.DESC, "request scopes may not be allowed, please check scopes or contact to health app ...");
            return bundle2;
        }
        Set callerGrantScope = AuthScope.getCallerGrantScope(this.contentProvider.getCallingPackage());
        if (callerGrantScope == null) {
            callerGrantScope = new HashSet();
        }
        List<String> listConvertScopeBeanToSelectedScopeSet = AuthCallerBody.ScopeBean.convertScopeBeanToSelectedScopeSet(ThirdAuthScopeList.getCallerGrantScope(this.contentProvider.getCallingPackage()));
        callerGrantScope.addAll(listConvertScopeBeanToSelectedScopeSet);
        Iterator<String> it2 = stringArrayList.iterator();
        String str = null;
        while (it2.hasNext()) {
            String next = it2.next();
            Iterator<Scope> it3 = this.contentScopeList.iterator();
            while (it3.hasNext()) {
                Iterator<Scope> it4 = it3;
                Scope next2 = it3.next();
                Iterator<String> it5 = it2;
                if (next.equals(next2.read) || next.equals(next2.write)) {
                    if (callerGrantScope.size() != 0) {
                        if (callerGrantScope.contains(next)) {
                            it5.remove();
                        }
                    } else if (listConvertScopeBeanToSelectedScopeSet.contains(next)) {
                        it5.remove();
                    }
                    if (next.equals(str)) {
                        it5.remove();
                    }
                    str = next;
                    it2 = it5;
                    i = 0;
                } else {
                    it2 = it5;
                    it3 = it4;
                }
            }
            bundle2.putInt("code", 0);
            bundle2.putInt("subCode", 1003);
            bundle2.putString(DBHealthReviewPlan.DESC, "request scopes may not support in this version of app ...");
            return bundle2;
        }
        if (stringArrayList.size() == 0) {
            bundle2.putInt("code", i);
            bundle2.putInt("subCode", ResultCode.AUTH_USER_HAS_GRANTED);
            bundle2.putString(DBHealthReviewPlan.DESC, "permission has been granted, please do not request again ...");
            return bundle2;
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        try {
            for (Scope scope : this.contentScopeList) {
                JsonObject jsonObject = new JsonObject();
                String str2 = scope.read;
                String str3 = scope.write;
                String str4 = scope.desc;
                if (stringArrayList.contains(str2)) {
                    jsonObject.addProperty(StravaActivity.READ_SCOPE, str2);
                }
                if (stringArrayList.contains(str3)) {
                    jsonObject.addProperty("write", str3);
                }
                if (jsonObject.size() != 0) {
                    jsonObject.addProperty(DBHealthReviewPlan.DESC, str4);
                    arrayList2.add(jsonObject.toString());
                }
            }
            try {
                Intent intent = new Intent("com.heytap.health.sdk.AuthenticationActivity");
                intent.putExtra("packageName", this.contentProvider.getCallingPackage());
                intent.putStringArrayListExtra("scopes", arrayList2);
                bundle2.putInt("code", 1);
                bundle2.putParcelable("intent", intent);
            } catch (Exception e) {
                f2b.f(e.getMessage());
            }
        } catch (Exception e2) {
            f2b.g(TAG, "onRequestPermission Exception: " + e2.getMessage());
            bundle2.clear();
            bundle2.putInt("code", 0);
            bundle2.putInt("subCode", 1002);
            bundle2.putString(DBHealthReviewPlan.DESC, "Exception: " + e2.getMessage());
        }
        return bundle2;
    }

    private void onUserPermissionGranted(Bundle bundle) {
        f2b.c(TAG, "onUserPermissionGranted");
        int i = bundle.getInt("code");
        String string = bundle.getString("packageName");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("scopes");
        if (i != 1101) {
            this.contentProvider.getContext().getContentResolver().notifyChange(Uri.parse(NOTIFICATION_USER_PERMISSION_CANCEL), null);
            return;
        }
        Set<String> callerGrantScope = AuthScope.getCallerGrantScope(string);
        if (stringArrayList != null && AuthScope.getCallerListConfigMap().get(string) != null) {
            if (callerGrantScope == null || callerGrantScope.size() == 0) {
                AuthScope.saveCallerGrantScope(string, new HashSet(stringArrayList));
            } else {
                callerGrantScope.addAll(stringArrayList);
                AuthScope.saveCallerGrantScope(string, callerGrantScope);
            }
        }
        new ScopeMigrate().execute();
        this.contentProvider.getContext().getContentResolver().notifyChange(Uri.parse(NOTIFICATION_USER_PERMISSION_AGREE), null);
    }

    private void updateGrantScope(Bundle bundle) {
        String string = bundle.getString("packageName");
        String string2 = bundle.getString("scope");
        boolean z = bundle.getBoolean("isChecked");
        if (AuthScope.getCallerListConfigMap().get(string) != null) {
            Set callerGrantScope = AuthScope.getCallerGrantScope(string);
            if (callerGrantScope != null) {
                if (z) {
                    callerGrantScope.add(string2);
                }
                if (!z) {
                    callerGrantScope.remove(string2);
                }
            } else if (z) {
                callerGrantScope = new HashSet();
                callerGrantScope.add(string2);
            }
            if (callerGrantScope != null) {
                AuthScope.saveCallerGrantScope(string, callerGrantScope);
            }
        }
    }

    public void addContentScope(ContentAdapter contentAdapter) {
        String scope = contentAdapter.readScope();
        String strWriteScope = contentAdapter.writeScope();
        String strDesc = contentAdapter.desc();
        if (TextUtils.isEmpty(scope) && TextUtils.isEmpty(strWriteScope)) {
            return;
        }
        this.contentScopeList.add(new Scope(scope, strWriteScope, strDesc));
    }

    public void addThirdAuthSelector() {
    }

    public Bundle call(String str, String str2, Bundle bundle) {
        if (!SportHealthProvider.AUTHORITY.equalsIgnoreCase(str)) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        if (!hnh.l().h("has_launched", false)) {
            bundle2.putInt("code", 0);
            bundle2.putInt("subCode", 1000);
            bundle2.putString(DBHealthReviewPlan.DESC, "health app has never launched ...");
            bundle2.putParcelable("intent", this.contentProvider.getContext().getPackageManager().getLaunchIntentForPackage(this.contentProvider.getContext().getPackageName()));
            return bundle2;
        }
        if (!this.mPermissionChecker.checkSha1(this.contentProvider.getCallingPackage())) {
            return null;
        }
        if (str2.equalsIgnoreCase("requestPermission")) {
            return onRequestPermission(bundle);
        }
        if (str2.equalsIgnoreCase("checkScopeSupport")) {
            return onCheckScopeSupport(bundle);
        }
        if (str2.equalsIgnoreCase("onUserPermissionGranted")) {
            onUserPermissionGranted(bundle);
        } else {
            if (str2.equalsIgnoreCase("hasPermission")) {
                return hasPermission(bundle);
            }
            if (str2.equalsIgnoreCase("getScopeList")) {
                return getScopeList(bundle);
            }
            if (str2.equalsIgnoreCase("getGrantScopeList")) {
                return getGrantScopeList(bundle);
            }
            if (str2.equalsIgnoreCase("updateGrantScope")) {
                updateGrantScope(bundle);
            }
        }
        return null;
    }
}
