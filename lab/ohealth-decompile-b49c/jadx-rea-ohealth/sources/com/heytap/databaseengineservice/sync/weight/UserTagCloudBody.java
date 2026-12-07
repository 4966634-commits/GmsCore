package com.heytap.databaseengineservice.sync.weight;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengineservice.db.table.DBTableConstants;

@Keep
/* loaded from: classes8.dex */
public class UserTagCloudBody {

    @SerializedName(DBTableConstants.DBFamilyMemberInfoTable.AVATAR)
    private String avatar;

    @SerializedName(DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY)
    private String birthday;

    @SerializedName("createTime")
    private long createTime;

    @SerializedName(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT)
    private String height;

    @SerializedName(DBTableConstants.DBFamilyMemberInfoTable.SEX)
    private String sex;

    @SerializedName("userName")
    private String userName;

    @SerializedName("userTagId")
    private String userTagId;

    public String getAvatar() {
        return this.avatar;
    }

    public String getBirthday() {
        return this.birthday;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getHeight() {
        return this.height;
    }

    public String getSex() {
        return this.sex;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getUserTagId() {
        return this.userTagId;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBirthday(String str) {
        this.birthday = str;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setHeight(String str) {
        this.height = str;
    }

    public void setSex(String str) {
        this.sex = str;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public void setUserTagId(String str) {
        this.userTagId = str;
    }
}
