package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzfdd;
import com.google.android.gms.internal.wear_companion.zzfdh;
import com.google.android.gms.internal.wear_companion.zzfdj;
import com.google.android.gms.internal.wear_companion.zzfdl;
import com.google.android.gms.internal.wear_companion.zzfdn;
import com.google.android.gms.internal.wear_companion.zzfdu;
import com.google.android.gms.internal.wear_companion.zzfdw;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class zzfgz {
    private static final int MAX_FLOW_RETRY_COUNT = 10;
    public static final String SMS_OTP_CANCEL = "CANCEL";
    protected boolean isFailureCase;
    protected List<zzfea> mActivationStatusDataList;
    protected zzfez mAuthManager;
    protected zzfec mChangeSubscriptionType;
    protected zzfeg mDownloadInfo;
    protected zzfeh mDownloadType;
    protected zzfel mEsErrorCode;
    protected zzfki mFlowHandler;
    protected zzfhd mFlowManager;
    protected int mFlowRetryCount = 0;
    protected int mPollingInterval = 0;
    protected boolean mProvisioningRequired = false;
    private zzjxr<?> mRetrofitCall;
    protected int mSlotIndex;
    protected zzfjx mTelephonyManagerWrapper;
    protected int mUIMediatorRequest;
    protected zzfew mWebViewData;

    public zzfgz(Context context, int i, zzfhd zzfhdVar) {
        this.mSlotIndex = i;
        this.mFlowManager = zzfhdVar;
        baseInit(context);
    }

    public abstract void activateService(zzfdc zzfdcVar);

    public void baseInit(Context context) {
        OdsaLog.d("FlowBase init");
        this.mTelephonyManagerWrapper = new zzfjy(context, this.mSlotIndex);
        zzfhd.zza().zzaF(this.mTelephonyManagerWrapper.zza());
        zzfhd.zza().zzaG(this.mTelephonyManagerWrapper.zzf());
        zzfhd.zza().zzaH(this.mTelephonyManagerWrapper.zzb());
        zzfhd.zza().zzaI(this.mTelephonyManagerWrapper.zzj());
    }

    public void cancel() {
        this.mUIMediatorRequest = 0;
        if (this.mRetrofitCall != null) {
            OdsaLog.d("Retrofit call is canceled");
            this.mRetrofitCall.zzb();
        }
    }

    public abstract void changeSubscription(zzfdg zzfdgVar);

    public abstract void checkDownloadInfo(zzfdi zzfdiVar);

    public abstract void checkEligibleOnly(zzfdk zzfdkVar);

    public abstract void checkOneNumber(zzfdm zzfdmVar);

    public void clearFlowRetryCount() {
        this.mFlowRetryCount = 0;
    }

    public zzfez getAuthManager() {
        return this.mAuthManager;
    }

    public zzfki getFlowHandler() {
        return this.mFlowHandler;
    }

    public zzfki getFlowManagerHandler() {
        return this.mFlowManager.zzc();
    }

    public zzjxr<?> getRetrofitCall() {
        return this.mRetrofitCall;
    }

    public boolean isRetryMaxCountReached() {
        if (this.mFlowRetryCount < 10) {
            return false;
        }
        OdsaLog.d("Flow retry count exceeded");
        return true;
    }

    public abstract void registerPushToken(zzfdt zzfdtVar);

    public void sendResponse(zzfeo zzfeoVar, int i) {
        Object objZzg;
        int i2 = this.mUIMediatorRequest;
        if (i2 == 3) {
            zzfdw.zza zzaVarZza = zzfdw.zza();
            zzaVarZza.zza(zzfeoVar);
            zzaVarZza.zzb(i);
            zzaVarZza.zzc(this.mWebViewData);
            zzaVarZza.zzd(this.mDownloadInfo);
            zzaVarZza.zze(this.mProvisioningRequired);
            zzaVarZza.zzf(this.mEsErrorCode);
            objZzg = zzaVarZza.zzg();
        } else if (i2 == 7) {
            if (zzfeoVar == zzfeo.FAIL) {
                i = (zzfhd.zza().zzo() && i == 4010) ? 4010 : 2003;
            }
            zzfdd.zza zzaVarZza2 = zzfdd.zza();
            zzaVarZza2.zza(zzfeoVar);
            zzaVarZza2.zzb(i);
            zzaVarZza2.zzd(this.mDownloadType);
            zzaVarZza2.zzf(this.mWebViewData);
            List<zzfea> list = this.mActivationStatusDataList;
            zzaVarZza2.zze(list != null ? list.get(0) : null);
            zzaVarZza2.zzc(this.mEsErrorCode);
            objZzg = zzaVarZza2.zzg();
        } else if (i2 == 9) {
            zzfdn.zza zzaVarZza3 = zzfdn.zza();
            zzaVarZza3.zza(zzfeoVar);
            zzaVarZza3.zzb(i);
            zzaVarZza3.zze(this.mWebViewData);
            zzaVarZza3.zzd(this.mActivationStatusDataList);
            zzaVarZza3.zzf(this.mPollingInterval);
            zzaVarZza3.zzc(this.mEsErrorCode);
            objZzg = zzaVarZza3.zzg();
        } else if (i2 == 11) {
            zzfdj.zza zzaVarZza4 = zzfdj.zza();
            zzaVarZza4.zza(zzfeoVar);
            zzaVarZza4.zzb(i);
            zzaVarZza4.zzd(this.mDownloadInfo);
            zzaVarZza4.zze(this.mPollingInterval);
            zzaVarZza4.zzc(this.mEsErrorCode);
            objZzg = zzaVarZza4.zzf();
        } else if (i2 == 13) {
            zzfdl.zza zzaVarZza5 = zzfdl.zza();
            zzaVarZza5.zza(zzfeoVar);
            zzaVarZza5.zzb(i);
            zzaVarZza5.zzc(this.mWebViewData);
            zzaVarZza5.zzd(this.mEsErrorCode);
            objZzg = zzaVarZza5.zze();
        } else if (i2 == 15) {
            zzfdh.zza zzaVarZza6 = zzfdh.zza();
            zzaVarZza6.zza(zzfeoVar);
            zzaVarZza6.zzb(i);
            zzaVarZza6.zzc(this.mChangeSubscriptionType);
            zzaVarZza6.zzd(this.mWebViewData);
            zzaVarZza6.zze(this.mEsErrorCode);
            objZzg = zzaVarZza6.zzf();
        } else if (i2 != 19) {
            objZzg = null;
        } else {
            zzfdu.zza zzaVarZza7 = zzfdu.zza();
            zzaVarZza7.zza(zzfeoVar);
            zzaVarZza7.zzb(i);
            zzaVarZza7.zzd(this.mEsErrorCode);
            objZzg = zzaVarZza7.zze();
        }
        this.mFlowManager.zzc().obtainMessage(101, zzfhi.zza(this.mUIMediatorRequest), 0, objZzg).sendToTarget();
        this.mUIMediatorRequest = 0;
        this.mDownloadInfo = null;
        this.mWebViewData = null;
        this.mActivationStatusDataList = new ArrayList();
        this.mEsErrorCode = null;
        this.isFailureCase = false;
        clearFlowRetryCount();
    }

    public void setRetrofitCall(zzjxr<?> zzjxrVar) {
        this.mRetrofitCall = zzjxrVar;
    }

    public abstract void startSubscription(zzfdv zzfdvVar);
}
