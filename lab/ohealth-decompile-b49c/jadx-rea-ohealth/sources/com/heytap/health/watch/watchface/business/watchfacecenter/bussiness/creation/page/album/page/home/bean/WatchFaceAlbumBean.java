package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home.bean;

import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.WatchFaceCustomSettingBean;
import java.util.List;

/* loaded from: classes2.dex */
public class WatchFaceAlbumBean extends WatchFaceCustomSettingBean {
    private boolean mIsCustomAlbum;
    private boolean mIsSupportMemory;
    private boolean mIsSupportTextColorChange;
    private List<ImageItem> mPicturePaths;
    private int mSupportPhotoCount;
    private int mTimeStyleColor;

    public List<ImageItem> getPicturePaths() {
        return this.mPicturePaths;
    }

    public int getSupportPhotoCount() {
        return this.mSupportPhotoCount;
    }

    public int getTimeStyleColor() {
        return this.mTimeStyleColor;
    }

    public boolean isCustomAlbum() {
        return this.mIsCustomAlbum;
    }

    public boolean isSupportMemory() {
        return this.mIsSupportMemory;
    }

    public boolean isSupportTextColorChange() {
        return this.mIsSupportTextColorChange;
    }

    public void setCustomAlbum(boolean z) {
        this.mIsCustomAlbum = z;
    }

    public void setPicturePaths(List<ImageItem> list) {
        this.mPicturePaths = list;
    }

    public void setSupportMemory(boolean z) {
        this.mIsSupportMemory = z;
    }

    public void setSupportPhotoCount(int i) {
        this.mSupportPhotoCount = i;
    }

    public void setSupportTextColorChange(boolean z) {
        this.mIsSupportTextColorChange = z;
    }

    public void setTimeStyleColor(int i) {
        this.mTimeStyleColor = i;
    }
}
