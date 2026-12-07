package com.heytap.health.watch0.watchface.business.main.bean;

import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class WatchPrepareRequestBean {
    private String mModel;
    private List<ResourceRequestBean> mResourceRequestBeans;
    private String mSku;

    public WatchPrepareRequestBean(List<ResourceRequestBean> list, String str, String str2) {
        this.mResourceRequestBeans = list;
        this.mModel = str;
        this.mSku = str2;
    }

    public String getModel() {
        return this.mModel;
    }

    public List<ResourceRequestBean> getResourceRequestBeans() {
        return this.mResourceRequestBeans;
    }

    public String getSku() {
        return this.mSku;
    }

    public String toString() {
        return "WatchPrepareRequestBean{mResourceRequestBeans=" + this.mResourceRequestBeans + ", mModel='" + this.mModel + "', mSku='" + this.mSku + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
