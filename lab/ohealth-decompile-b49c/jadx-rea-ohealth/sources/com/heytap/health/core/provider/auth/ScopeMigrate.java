package com.heytap.health.core.provider.auth;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.heytap.health.core.provider.auth.AuthScope;
import com.heytap.health.core.provider.auth.struct.AuthCallerBody;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J(\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/core/provider/auth/ScopeMigrate;", "", "<init>", "()V", "execute", "", "syncStatusToOldConfig", "context", "Landroid/content/Context;", "packageName", "", "scope", "checked", "", "Companion", "operations_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScopeMigrate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScopeMigrate.kt\ncom/heytap/health/core/provider/auth/ScopeMigrate\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1869#2,2:71\n*S KotlinDebug\n*F\n+ 1 ScopeMigrate.kt\ncom/heytap/health/core/provider/auth/ScopeMigrate\n*L\n30#1:71,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ScopeMigrate {

    @NotNull
    private static final String HEALTH_AUTHORITY = "content://com.heytap.health.sporthealthprovider";

    @NotNull
    private static final String TAG = "ScopeMigrate";

    public final void execute() {
        List<AuthCallerBody.ScopeBean> scope;
        Map<String, AuthScope.Configuration> callerListConfigMap = AuthScope.getCallerListConfigMap();
        ArrayList arrayList = new ArrayList();
        for (String str : callerListConfigMap.keySet()) {
            Set<String> callerGrantScope = AuthScope.getCallerGrantScope(str);
            if (callerGrantScope != null && callerGrantScope.contains("READ_SPORT_DATA")) {
                AuthCallerBody authCallerBody = ThirdAuthScopeList.getAuthCallerMap().get(str);
                if (authCallerBody != null) {
                    authCallerBody.setUpdateTimestamp(System.currentTimeMillis());
                }
                if (authCallerBody != null && (scope = authCallerBody.getScope()) != null) {
                    for (AuthCallerBody.ScopeBean scopeBean : scope) {
                        if (Intrinsics.areEqual(scopeBean.getCode(), "READ_DAILY_ACTIVITY") && !scopeBean.isSelected()) {
                            scopeBean.setSelected(true);
                            arrayList.add(authCallerBody);
                        }
                    }
                }
            }
        }
        new PackageScopesStore().saveScopes(arrayList, true);
        f2b.o(TAG, "scope migrate finish");
    }

    public final void syncStatusToOldConfig(@NotNull Context context, @Nullable String packageName, @NotNull String scope, boolean checked) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (Intrinsics.areEqual(scope, "READ_DAILY_ACTIVITY")) {
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = null;
            try {
                try {
                    contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(Uri.parse(HEALTH_AUTHORITY));
                    Bundle bundle = new Bundle();
                    bundle.putString("packageName", packageName);
                    bundle.putString("scope", "READ_SPORT_DATA");
                    bundle.putBoolean("isChecked", checked);
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        contentProviderClientAcquireUnstableContentProviderClient.call("updateGrantScope", "", bundle);
                    }
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                    }
                } catch (Exception e) {
                    f2b.g(TAG, "Exception: " + e.getMessage());
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                    }
                }
            } catch (Throwable th) {
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                }
                throw th;
            }
        }
    }
}
