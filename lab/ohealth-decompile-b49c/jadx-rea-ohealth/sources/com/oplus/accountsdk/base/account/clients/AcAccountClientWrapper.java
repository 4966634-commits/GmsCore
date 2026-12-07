package com.oplus.accountsdk.base.account.clients;

import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.accountsdk.base.account.beans.AcAccountToken;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.aiunit.vision.fo9;
import com.oplus.aiunit.vision.o9;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes11.dex */
public class AcAccountClientWrapper implements fo9 {
    private fo9 mClient;

    public AcAccountClientWrapper(fo9 fo9Var) {
        setClient(fo9Var);
    }

    @Override // com.oplus.aiunit.vision.fo9
    public AcApiResponse<AcAccountInfo> getAccountInfo() {
        fo9 fo9Var = this.mClient;
        return fo9Var != null ? fo9Var.getAccountInfo() : new AcApiResponse<>(ResponseEnum.ERROR_UNKNOWN_INNER_ERROR, null);
    }

    @Override // com.oplus.aiunit.vision.fo9
    @NonNull
    public AcApiResponse<AcAccountToken> getAccountToken() {
        fo9 fo9Var = this.mClient;
        return fo9Var != null ? fo9Var.getAccountToken() : new AcApiResponse<>(ResponseEnum.ERROR_UNKNOWN_INNER_ERROR, null);
    }

    @Override // com.oplus.aiunit.vision.fo9
    public AcApiResponse<AcAccountToken> getV1Token() {
        fo9 fo9Var = this.mClient;
        return fo9Var != null ? fo9Var.getV1Token() : new AcApiResponse<>(ResponseEnum.ERROR_UNKNOWN_INNER_ERROR, null);
    }

    @Override // com.oplus.aiunit.vision.fo9
    public boolean isLogin() {
        fo9 fo9Var = this.mClient;
        if (fo9Var != null) {
            return fo9Var.isLogin();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fo9
    public void login(@NonNull Context context, @NonNull o9<AcApiResponse<String>> o9Var) {
        fo9 fo9Var = this.mClient;
        if (fo9Var != null) {
            fo9Var.login(context, o9Var);
        } else {
            o9Var.call(new AcApiResponse<>(ResponseEnum.ERROR_UNKNOWN_INNER_ERROR, null));
        }
    }

    @Override // com.oplus.aiunit.vision.fo9
    public AcApiResponse<String> refresh() {
        fo9 fo9Var = this.mClient;
        return fo9Var != null ? fo9Var.refresh() : new AcApiResponse<>(ResponseEnum.ERROR_UNKNOWN_INNER_ERROR, null);
    }

    public void setClient(fo9 fo9Var) {
        this.mClient = fo9Var;
    }

    @Override // com.oplus.aiunit.vision.fo9
    public void login(@NotNull Context context, @Nullable AcLoginParam acLoginParam, @NotNull o9<AcApiResponse<String>> o9Var) {
        fo9 fo9Var = this.mClient;
        if (fo9Var != null) {
            fo9Var.login(context, acLoginParam, o9Var);
        } else {
            o9Var.call(new AcApiResponse<>(ResponseEnum.ERROR_UNKNOWN_INNER_ERROR, null));
        }
    }
}
