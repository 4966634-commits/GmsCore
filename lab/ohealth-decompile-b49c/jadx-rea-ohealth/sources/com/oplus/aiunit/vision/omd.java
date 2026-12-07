package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.health.core.provider.PermissionChecker;
import com.heytap.health.core.provider.adapter.open.SportDataAdapter;
import com.heytap.health.core.provider.auth.AuthorityScopeType;
import com.heytap.health.core.provider.auth.PackageRevokeStore;
import com.heytap.health.core.provider.auth.ThirdAuthScopeList;
import com.heytap.health.core.provider.auth.struct.AuthCallerBody;
import com.heytap.health.core.provider.auth.struct.PackageInfoBody;
import com.heytap.health.core.provider.auth.struct.WhiteCallerBody;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b'\u0010(J%\u0010)\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0002¢\u0006\u0004\b)\u0010\u000b¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/omd;", "Lcom/oplus/aiunit/vision/yt9;", "Lcom/oplus/aiunit/vision/zt9;", "<init>", "()V", "", "packageName", "", "scopeList", "", "f", "(Ljava/lang/String;Ljava/util/List;)Z", "scope", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Z", "pkgName", "Lcom/heytap/databaseengine/callback/ICommonListener;", "listener", "", "e", "(Ljava/lang/String;Lcom/heytap/databaseengine/callback/ICommonListener;)V", "d", "()Ljava/lang/String;", "g", "j", "", "packageNames", "Lcom/heytap/databaseengine/apiv3/data/DataSet$b;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([Ljava/lang/String;)Lcom/heytap/databaseengine/apiv3/data/DataSet$b;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Landroid/os/Bundle;", "Landroid/content/ContentValues;", "values", "b", "(Landroid/content/Context;Landroid/content/ContentValues;)V", "c", "(Landroid/content/Context;)V", "k", "depend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class omd implements yt9, zt9 {
    @Override // com.oplus.aiunit.vision.zt9
    @NotNull
    public Bundle a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundleQuerySportData = SportDataAdapter.querySportData(context);
        Intrinsics.checkNotNullExpressionValue(bundleQuerySportData, "querySportData(...)");
        return bundleQuerySportData;
    }

    @Override // com.oplus.aiunit.vision.zt9
    public void b(@NotNull Context context, @NotNull ContentValues values) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(values, "values");
        SportDataAdapter.updateSportData(context, values);
    }

    @Override // com.oplus.aiunit.vision.zt9
    public void c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.yt9
    @NotNull
    public String d() {
        String read = AuthorityScopeType.getREAD();
        Intrinsics.checkNotNullExpressionValue(read, "getREAD(...)");
        return read;
    }

    @Override // com.oplus.aiunit.vision.yt9
    public void e(@NotNull String pkgName, @NotNull ICommonListener listener) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        new PackageRevokeStore().revoke(pkgName, listener);
    }

    @Override // com.oplus.aiunit.vision.yt9
    public boolean f(@NotNull String packageName, @NotNull List<String> scopeList) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(scopeList, "scopeList");
        return k(packageName, scopeList);
    }

    @Override // com.oplus.aiunit.vision.yt9
    @NotNull
    public String g() {
        String write = AuthorityScopeType.getWRITE();
        Intrinsics.checkNotNullExpressionValue(write, "getWRITE(...)");
        return write;
    }

    @Override // com.oplus.aiunit.vision.yt9
    public boolean h(@NotNull String scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        return AuthorityScopeType.authorityCheck(scope);
    }

    @Override // com.oplus.aiunit.vision.yt9
    @NotNull
    public DataSet.b i(@NotNull String[] packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_USER_INFO);
        for (String str : packageNames) {
            AuthCallerBody authCallerBody = ThirdAuthScopeList.getAuthCallerMap().get(str);
            if (authCallerBody != null && !TextUtils.isEmpty(authCallerBody.getOpenId()) && authCallerBody.isAuthorized()) {
                bVarBuilder.a(DataPoint.builder(DataType.TYPE_USER_INFO).d(Element.ELEMENT_OPENID, authCallerBody.getOpenId()).a());
            }
        }
        Intrinsics.checkNotNull(bVarBuilder);
        return bVarBuilder;
    }

    @Override // com.oplus.aiunit.vision.yt9
    @NotNull
    public String j() {
        String readProfile = AuthorityScopeType.getReadProfile();
        Intrinsics.checkNotNullExpressionValue(readProfile, "getReadProfile(...)");
        return readProfile;
    }

    public final boolean k(String packageName, List<String> scopeList) {
        PermissionChecker permissionChecker = new PermissionChecker(jf8.a());
        WhiteCallerBody.ConfigBean configBean = ThirdAuthScopeList.getWhiteCallerMap().get(packageName);
        if (configBean != null) {
            wm4.a("OperationDelegate", packageName + " is in white list ...");
            if (permissionChecker.checkCallerSha1Valid(packageName, configBean.getSha1())) {
                List<String> scopes = configBean.getScopes();
                Intrinsics.checkNotNullExpressionValue(scopes, "getScopes(...)");
                scopeList.addAll(scopes);
                return true;
            }
            wm4.c("OperationDelegate", "checkCallerSha1Valid false");
        }
        wm4.a("OperationDelegate", packageName + " is not in white list ...");
        AuthCallerBody authCallerBody = ThirdAuthScopeList.getAuthCallerMap().get(packageName);
        if (authCallerBody == null) {
            wm4.a("OperationDelegate", packageName + " is not in caller list ...");
            return false;
        }
        String strT = hnh.m("sdkCallerClientIdList").t(authCallerBody.getClientId());
        Intrinsics.checkNotNullExpressionValue(strT, "getString(...)");
        PackageInfoBody packageInfoBody = (PackageInfoBody) nk8.a(strT, PackageInfoBody.class);
        Objects.requireNonNull(packageInfoBody);
        if (!permissionChecker.checkCallerSha1Valid(packageName, packageInfoBody.getSha1sums())) {
            return false;
        }
        for (AuthCallerBody.ScopeBean scopeBean : authCallerBody.getScope()) {
            if (scopeBean.isSelected()) {
                String code = scopeBean.getCode();
                Intrinsics.checkNotNullExpressionValue(code, "getCode(...)");
                scopeList.add(code);
            }
        }
        return true;
    }
}
