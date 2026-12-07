package com.heytap.health.device.ota.bean;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.wmh;
import java.util.HashSet;
import java.util.Set;

@Keep
/* loaded from: classes10.dex */
public class OTASpBean {
    public static String TAG = "OTASpBean";
    private String mMac;
    private boolean isAutoDownload = false;
    private boolean isFirstUpdate = true;
    private Set<String> privacyAgreedOtaVersions = new HashSet();

    public static OTASpBean newItem(String str) {
        String strT = wmh.a().t(str + TAG);
        if (!TextUtils.isEmpty(strT)) {
            return (OTASpBean) nk8.a(strT, OTASpBean.class);
        }
        OTASpBean oTASpBean = new OTASpBean();
        oTASpBean.mMac = str;
        return oTASpBean;
    }

    public boolean getFirstUpdate() {
        return this.isFirstUpdate;
    }

    public boolean isAutoDownload() {
        return this.isAutoDownload;
    }

    public boolean isPrivacyAgreedForVersion(String str) {
        Set<String> set;
        if (TextUtils.isEmpty(str) || (set = this.privacyAgreedOtaVersions) == null) {
            return false;
        }
        return set.contains(str);
    }

    public void markPrivacyAgreed(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.privacyAgreedOtaVersions == null) {
            this.privacyAgreedOtaVersions = new HashSet();
        }
        this.privacyAgreedOtaVersions.add(str);
        save();
    }

    public void save() {
        wmh.a().B(this.mMac + TAG, nk8.g(this));
    }

    public void setAutoDownload(boolean z) {
        this.isAutoDownload = z;
    }

    public void setFirstUpdate(boolean z) {
        this.isFirstUpdate = z;
    }
}
