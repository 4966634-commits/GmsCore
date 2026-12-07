package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import java.io.Serializable;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(primaryKeys = {"device_flag", "img_id", "style_id"})
/* loaded from: classes2.dex */
public class LivePhotoRecord implements Serializable {

    @NonNull
    @ColumnInfo(defaultValue = "", name = "device_flag")
    public String deviceFlag = "";
    public String extraInfo;

    @NonNull
    @ColumnInfo(defaultValue = "", name = "img_id")
    public String imgId;
    public String imgPath;

    @NonNull
    @ColumnInfo(defaultValue = "", name = "style_id")
    public String styleId;
    public long taskId;
    public int taskStatus;
    public String videoPath;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LivePhotoRecord livePhotoRecord = (LivePhotoRecord) obj;
            if (Objects.equals(this.deviceFlag, livePhotoRecord.deviceFlag) && Objects.equals(this.imgId, livePhotoRecord.imgId) && Objects.equals(this.styleId, livePhotoRecord.styleId)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.deviceFlag, this.imgId, this.styleId);
    }

    public String toString() {
        return "LivePhotoRecord{styleId='" + this.styleId + "', videoPath='" + this.videoPath + "', imgId='" + this.imgId + "', taskStatus='" + this.taskStatus + "', filePath='" + this.imgPath + "', extraInfo='" + this.extraInfo + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
