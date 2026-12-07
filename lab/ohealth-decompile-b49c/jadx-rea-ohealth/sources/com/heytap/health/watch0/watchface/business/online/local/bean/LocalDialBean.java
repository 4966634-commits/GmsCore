package com.heytap.health.watch0.watchface.business.online.local.bean;

import com.heytap.health.watch0.watchface.datamanager.rswatch.bean.DialOnlineBean;
import com.oplus.aiunit.vision.wzg;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LocalDialBean {
    private String desc;
    private String dialKey;
    private String dialName;
    private int minRomVersionCode;
    private String previewImg;
    private String resPackageMd5;
    private int resPackageSize;
    private String resPackageUrl;
    private List<String> styleImgList;
    private int version;
    private int versionTime;

    public static List<DialOnlineBean> convertToOnLine(List<LocalDialBean> list, int i) {
        ArrayList arrayList = new ArrayList();
        for (LocalDialBean localDialBean : list) {
            if (localDialBean.getMinRomVersionCode() <= i) {
                DialOnlineBean dialOnlineBean = new DialOnlineBean();
                dialOnlineBean.setDialKey(localDialBean.getDialKey());
                dialOnlineBean.setDialType(localDialBean.getDialKey());
                dialOnlineBean.setPreviewImg(localDialBean.getPreviewImg());
                dialOnlineBean.setStyleImgList(localDialBean.getStyleImgList());
                dialOnlineBean.setChineseName(localDialBean.getDialName());
                dialOnlineBean.setEnglishName(localDialBean.getDialName());
                dialOnlineBean.setResPackageUrl(localDialBean.getResPackageUrl());
                dialOnlineBean.setResPackageSize(localDialBean.getResPackageSize());
                arrayList.add(dialOnlineBean);
            }
        }
        return arrayList;
    }

    public String getDesc() {
        return wzg.a(this.desc);
    }

    public String getDialKey() {
        return this.dialKey;
    }

    public String getDialName() {
        return wzg.a(this.dialName);
    }

    public int getMinRomVersionCode() {
        return this.minRomVersionCode;
    }

    public String getPreviewImg() {
        return this.previewImg;
    }

    public String getResPackageMd5() {
        return this.resPackageMd5;
    }

    public int getResPackageSize() {
        return this.resPackageSize;
    }

    public String getResPackageUrl() {
        return this.resPackageUrl;
    }

    public List<String> getStyleImgList() {
        return this.styleImgList;
    }

    public int getVersion() {
        return this.version;
    }

    public int getVersionTime() {
        return this.versionTime;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setDialKey(String str) {
        this.dialKey = str;
    }

    public void setDialName(String str) {
        this.dialName = str;
    }

    public void setMinRomVersionCode(int i) {
        this.minRomVersionCode = i;
    }

    public void setPreviewImg(String str) {
        this.previewImg = str;
    }

    public void setResPackageMd5(String str) {
        this.resPackageMd5 = str;
    }

    public void setResPackageSize(int i) {
        this.resPackageSize = i;
    }

    public void setResPackageUrl(String str) {
        this.resPackageUrl = str;
    }

    public void setStyleImgList(List<String> list) {
        this.styleImgList = list;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public void setVersionTime(int i) {
        this.versionTime = i;
    }
}
