package com.heytap.health.base.model;

import androidx.annotation.Keep;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class SimpleWatchFaceBean {
    private String previewUrl;
    private int radius;
    private int screenHeight;
    private int screenWidth;
    private String wfUnique;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            SimpleWatchFaceBean simpleWatchFaceBean = (SimpleWatchFaceBean) obj;
            if (this.radius == simpleWatchFaceBean.radius && this.screenWidth == simpleWatchFaceBean.screenWidth && this.screenHeight == simpleWatchFaceBean.screenHeight && Objects.equals(this.wfUnique, simpleWatchFaceBean.wfUnique) && Objects.equals(this.previewUrl, simpleWatchFaceBean.previewUrl)) {
                return true;
            }
        }
        return false;
    }

    public String getPreviewUrl() {
        return this.previewUrl;
    }

    public int getRadius() {
        return this.radius;
    }

    public int getScreenHeight() {
        return this.screenHeight;
    }

    public int getScreenWidth() {
        return this.screenWidth;
    }

    public String getWfUnique() {
        return this.wfUnique;
    }

    public int hashCode() {
        return Objects.hash(this.wfUnique, this.previewUrl, Integer.valueOf(this.radius), Integer.valueOf(this.screenWidth), Integer.valueOf(this.screenHeight));
    }

    public void setPreviewUrl(String str) {
        this.previewUrl = str;
    }

    public void setRadius(int i) {
        this.radius = i;
    }

    public void setScreenHeight(int i) {
        this.screenHeight = i;
    }

    public void setScreenWidth(int i) {
        this.screenWidth = i;
    }

    public void setWfUnique(String str) {
        this.wfUnique = str;
    }

    public String toString() {
        return "SimpleWatchFaceBean{wfUnique='" + this.wfUnique + "', previewUrl='" + this.previewUrl + "', radius=" + this.radius + ", screen_width=" + this.screenWidth + ", screen_height=" + this.screenHeight + AbstractJsonLexerKt.END_OBJ;
    }
}
