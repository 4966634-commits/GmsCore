package com.heytap.theme.watch.domain.dto.response;

import com.oplus.aiunit.vision.tjm;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class UpgradeInfo {

    @tjm(9)
    private long fileSize;

    @tjm(1)
    private boolean isNew;

    @tjm(3)
    private long masterId;

    @tjm(6)
    private String pkgName;

    @tjm(7)
    private String pkgNameMd5;

    @tjm(2)
    private int status;

    @tjm(8)
    private String updateDesc;

    @tjm(4)
    private int versionCode;

    @tjm(5)
    private long versionId;

    public long getFileSize() {
        return this.fileSize;
    }

    public boolean getIsNew() {
        return this.isNew;
    }

    public long getMasterId() {
        return this.masterId;
    }

    public String getPkgName() {
        return this.pkgName;
    }

    public String getPkgNameMd5() {
        return this.pkgNameMd5;
    }

    public int getStatus() {
        return this.status;
    }

    public String getUpdateDesc() {
        return this.updateDesc;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public long getVersionId() {
        return this.versionId;
    }

    public boolean isNew() {
        return this.isNew;
    }

    public void setFileSize(long j) {
        this.fileSize = j;
    }

    public void setIsNew(boolean z) {
        this.isNew = z;
    }

    public void setMasterId(long j) {
        this.masterId = j;
    }

    public void setNew(boolean z) {
        this.isNew = z;
    }

    public void setPkgName(String str) {
        this.pkgName = str;
    }

    public void setPkgNameMd5(String str) {
        this.pkgNameMd5 = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setUpdateDesc(String str) {
        this.updateDesc = str;
    }

    public void setVersionCode(int i) {
        this.versionCode = i;
    }

    public void setVersionId(long j) {
        this.versionId = j;
    }

    public String toString() {
        return "UpgradeInfo{isNew=" + this.isNew + ", status=" + this.status + ", masterId=" + this.masterId + ", versionCode=" + this.versionCode + ", versionId=" + this.versionId + ", pkgName='" + this.pkgName + "', pkgNameMd5='" + this.pkgNameMd5 + "', updateDesc='" + this.updateDesc + "', fileSize=" + this.fileSize + AbstractJsonLexerKt.END_OBJ;
    }
}
