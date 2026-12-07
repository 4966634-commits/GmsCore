package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes2.dex */
public class CreationInstallStatusBean {
    private int count;
    private boolean isVisibleTips;
    private String previewUrl;

    public int getCount() {
        return this.count;
    }

    public String getPreviewUrl() {
        return this.previewUrl;
    }

    public boolean isVisibleTips() {
        return this.isVisibleTips;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public void setPreviewUrl(String str) {
        this.previewUrl = str;
    }

    public void setVisibleTips(boolean z) {
        this.isVisibleTips = z;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("CreationInstallStatusBean{isVisibleTips=");
        sb.append(this.isVisibleTips);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", previewUrl='");
        String str2 = this.previewUrl;
        if (str2 == null || str2.length() <= 50) {
            str = this.previewUrl;
        } else {
            str = this.previewUrl.substring(0, 50) + "...";
        }
        sb.append(str);
        sb.append('\'');
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }
}
