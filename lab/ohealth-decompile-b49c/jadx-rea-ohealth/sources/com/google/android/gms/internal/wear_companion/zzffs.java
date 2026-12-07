package com.google.android.gms.internal.wear_companion;

import android.os.Handler;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
public abstract class zzffs extends zzfex implements zzffu {
    public zzffs(Handler handler, zzfjx zzfjxVar) {
        super(handler, zzfjxVar);
    }

    public String getIsimAuthentication(int i, String str) {
        try {
            return this.mTelephonyManagerWrapper.zzd(i, zzfft.zza(str));
        } catch (Exception e) {
            OdsaLog.d("getIsimAuthentication Exception : ".concat(String.valueOf(e.getMessage())));
            throw new zzfgd(e);
        }
    }

    public void retryEapAkaWithUsim(int i, String str) {
        Handler handler = this.mAuthHandler;
        if (i == 5) {
            handler.obtainMessage(12, str).sendToTarget();
        } else {
            handler.sendEmptyMessage(13);
        }
    }
}
