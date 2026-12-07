package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean;

import androidx.annotation.Keep;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes2.dex */
public class WfDownloadInfoBean {
    public static final int SOURCE_PKG_GENERAL = 0;
    public static final int SOURCE_PKG_NFC = 1;
    private int creationType;
    private String downUrl;
    private boolean isLocalCreationV2;
    private boolean isLocalModified;
    private boolean isUpdate;
    private boolean isWatch3;
    private String jumpUrl;
    private String key;
    private long masterId;
    private String packageName;
    private int payStatus;
    private String previewUrl;
    private String resMd5;
    private a screenInfo;
    private int size;
    private int source;
    private int styleIndex;
    private String uniqueId;
    private String version;
    private long versionId;
    private String watchKey;
    private String wfName;

    public static class a {
        public int a;
        public int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public String a() {
            return this.b + "x" + this.a;
        }

        public String toString() {
            return "ScreenInfo{width=" + this.a + ", height=" + this.b + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public WfDownloadInfoBean(String str) {
        this.uniqueId = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.uniqueId, ((WfDownloadInfoBean) obj).uniqueId);
    }

    public int getCreationType() {
        return this.creationType;
    }

    public String getDownUrl() {
        return this.downUrl;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public String getKey() {
        return this.key;
    }

    public long getMasterId() {
        return this.masterId;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getPayStatus() {
        return this.payStatus;
    }

    public String getPreviewUrl() {
        return this.previewUrl;
    }

    public String getResMd5() {
        return this.resMd5;
    }

    public String getScreenInfo() {
        return this.screenInfo.a();
    }

    public int getSize() {
        return this.size;
    }

    public int getSource() {
        return this.source;
    }

    public int getStyleIndex() {
        return this.styleIndex;
    }

    public String getUniqueId() {
        return this.uniqueId;
    }

    public String getVersion() {
        return this.version;
    }

    public long getVersionId() {
        return this.versionId;
    }

    public String getWatchKey() {
        return this.watchKey;
    }

    public String getWfName() {
        return this.wfName;
    }

    public int hashCode() {
        return Objects.hash(this.uniqueId);
    }

    public boolean isLocalCreationV2() {
        return this.isLocalCreationV2;
    }

    public boolean isLocalModified() {
        return this.isLocalModified;
    }

    public boolean isNoPay() {
        return this.payStatus == 0;
    }

    public boolean isUpdate() {
        return this.isUpdate;
    }

    public boolean isWatch3() {
        return this.isWatch3;
    }

    public void setCreationType(int i) {
        this.creationType = i;
    }

    public void setDownUrl(String str) {
        this.downUrl = str;
    }

    public void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setLocalCreationV2(boolean z) {
        this.isLocalCreationV2 = z;
    }

    public void setLocalModified(boolean z) {
        this.isLocalModified = z;
    }

    public void setMasterId(long j) {
        this.masterId = j;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setPayStatus(int i) {
        this.payStatus = i;
    }

    public void setPreviewUrl(String str) {
        this.previewUrl = str;
    }

    public void setResMd5(String str) {
        this.resMd5 = str;
    }

    public void setScreenInfo(a aVar) {
        this.screenInfo = aVar;
    }

    public void setSize(int i) {
        this.size = i;
    }

    public void setSource(int i) {
        this.source = i;
    }

    public void setStyleIndex(int i) {
        this.styleIndex = i;
    }

    public void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public void setUpdate(boolean z) {
        this.isUpdate = z;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public void setVersionId(long j) {
        this.versionId = j;
    }

    public void setWatch3(boolean z) {
        this.isWatch3 = z;
    }

    public void setWatchKey(String str) {
        this.watchKey = str;
    }

    public void setWfName(String str) {
        this.wfName = str;
    }

    public String toString() {
        return "WfDownloadInfoBean{masterId=" + this.masterId + ", versionId=" + this.versionId + ", downUrl='" + this.downUrl + "', resMd5='" + this.resMd5 + "', size=" + this.size + ", uniqueId='" + this.uniqueId + "', version='" + this.version + "', wfName='" + this.wfName + "', payStatus=" + this.payStatus + ", isUpdate=" + this.isUpdate + ", isLocalModified=" + this.isLocalModified + ", source=" + this.source + ", packageName=" + this.packageName + ", creationType=" + this.creationType + AbstractJsonLexerKt.END_OBJ;
    }

    public WfDownloadInfoBean(String str, String str2, String str3, int i, int i2) {
        this.uniqueId = str;
        this.version = str2;
        this.downUrl = str3;
        this.styleIndex = i;
        this.size = i2;
    }

    public WfDownloadInfoBean(String str, String str2, String str3, int i, int i2, a aVar) {
        this.uniqueId = str;
        this.version = str2;
        this.downUrl = str3;
        this.styleIndex = i;
        this.size = i2;
        this.screenInfo = aVar;
    }

    public WfDownloadInfoBean(String str, String str2, String str3, String str4, int i, int i2, String str5, String str6, int i3, String str7) {
        this.downUrl = str3;
        this.resMd5 = str4;
        this.size = i;
        this.uniqueId = str;
        this.version = str2;
        this.styleIndex = i2;
        this.wfName = str5;
        this.previewUrl = str6;
        this.payStatus = i3;
        this.jumpUrl = str7;
    }
}
