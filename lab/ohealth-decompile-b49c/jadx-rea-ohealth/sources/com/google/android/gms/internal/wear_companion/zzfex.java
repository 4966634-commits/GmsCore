package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.os.Handler;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
public abstract class zzfex {
    private static final int MAX_AUTH_RETRY_COUNT = 5;
    protected final Handler mAuthHandler;
    protected final zzfjx mTelephonyManagerWrapper;
    private String imei = null;
    protected int mAuthRetryCount = 0;

    public zzfex(Handler handler, zzfjx zzfjxVar) {
        this.mAuthHandler = handler;
        this.mTelephonyManagerWrapper = zzfjxVar;
    }

    public void clearAuthRetryCount() {
        this.mAuthRetryCount = 0;
    }

    @SuppressLint({"MissingPermission"})
    public String getDeviceId() {
        return zzfhd.zza().zzu();
    }

    public String getImsiInNai() {
        return this.mTelephonyManagerWrapper.zzh();
    }

    public String getSubscriberID() {
        return zzfhd.zza().zzw();
    }

    public String getValidTime(String str) {
        return String.valueOf((Integer.parseInt(str) * 1000) + System.currentTimeMillis());
    }

    public boolean isAuthRetryMaxCountReached() {
        if (this.mAuthRetryCount < 5) {
            return false;
        }
        OdsaLog.d("Auth retry count exceeded");
        return true;
    }

    public void sendMessageToAuthManager(int i) {
        clearAuthRetryCount();
        OdsaLog.d("sendMessageToAuthManager : " + i);
        this.mAuthHandler.sendEmptyMessage(i);
    }

    public void sendMessageToAuthManager(int i, Object obj) {
        clearAuthRetryCount();
        OdsaLog.d("sendMessageToAuthManager : " + i);
        this.mAuthHandler.obtainMessage(i, obj).sendToTarget();
    }
}
