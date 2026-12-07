package com.heytap.theme.watch.domain.dto.response;

import com.oplus.aiunit.vision.tjm;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class DownloadDto {

    @tjm(6)
    private long fileSize;

    @tjm(8)
    private int fileType;

    @tjm(5)
    private List<String> fileUrl;

    @tjm(4)
    private String headerMd5;

    @tjm(12)
    private String key;

    @tjm(1)
    private long masterId;

    @tjm(3)
    private String md5;

    @tjm(10)
    private String pkgName;

    @tjm(11)
    private String pkgNameMd5;

    @tjm(9)
    private int status;

    @tjm(7)
    private int type;

    @tjm(2)
    private long versionId;

    public long getFileSize() {
        return this.fileSize;
    }

    public int getFileType() {
        return this.fileType;
    }

    public List<String> getFileUrl() {
        return this.fileUrl;
    }

    public String getHeaderMd5() {
        return this.headerMd5;
    }

    public String getKey() {
        return this.key;
    }

    public long getMasterId() {
        return this.masterId;
    }

    public String getMd5() {
        return this.md5;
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

    public int getType() {
        return this.type;
    }

    public long getVersionId() {
        return this.versionId;
    }

    public void setFileSize(long j) {
        this.fileSize = j;
    }

    public void setFileType(int i) {
        this.fileType = i;
    }

    public void setFileUrl(List<String> list) {
        this.fileUrl = list;
    }

    public void setHeaderMd5(String str) {
        this.headerMd5 = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setMasterId(long j) {
        this.masterId = j;
    }

    public void setMd5(String str) {
        this.md5 = str;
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

    public void setType(int i) {
        this.type = i;
    }

    public void setVersionId(long j) {
        this.versionId = j;
    }

    public String toString() {
        return "DownloadDto{masterId=" + this.masterId + ", versionId=" + this.versionId + ", md5='" + this.md5 + "', headerMd5='" + this.headerMd5 + "', fileUrl=" + this.fileUrl + ", fileSize=" + this.fileSize + ", type=" + this.type + ", fileType=" + this.fileType + ", status=" + this.status + ", pkgName='" + this.pkgName + "', pkgNameMd5='" + this.pkgNameMd5 + "', key='" + this.key + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
