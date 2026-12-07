package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class UpdateUserInfoParams {

    @SerializedName(DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY)
    private String birthday;

    @SerializedName("bloodPressureType")
    private Integer bloodPressureType;

    @SerializedName(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT)
    private String height;

    @SerializedName("modifiedTime")
    private long modifiedTime;

    @SerializedName(DBTableConstants.DBFamilyMemberInfoTable.SEX)
    private String sex;

    @SerializedName("userName")
    private String userName;

    @SerializedName("weight")
    private String weight;

    public UpdateUserInfoParams(String str, String str2, String str3, String str4, long j) {
        this.height = str;
        this.weight = str2;
        this.birthday = str3;
        this.sex = str4;
        this.modifiedTime = j;
    }

    public int getBloodPressureType() {
        return this.bloodPressureType.intValue();
    }

    public void setBloodPressureType(int i) {
        this.bloodPressureType = Integer.valueOf(i);
    }

    public String toString() {
        return "UpdateUserInfoParams{height='" + this.height + "', weight='" + this.weight + "', birthday='" + this.birthday + "', sex='" + this.sex + "', bloodPressureType='" + this.bloodPressureType + "', modifiedTime=" + this.modifiedTime + AbstractJsonLexerKt.END_OBJ;
    }

    public UpdateUserInfoParams(String str, String str2, String str3, String str4, String str5, long j, int i) {
        this(str2, str3, str4, str5, j);
        this.userName = str;
        this.bloodPressureType = Integer.valueOf(i);
    }

    public UpdateUserInfoParams(String str, String str2, String str3, String str4, int i, long j) {
        this.height = str;
        this.weight = str2;
        this.birthday = str3;
        this.sex = str4;
        this.bloodPressureType = Integer.valueOf(i);
        this.modifiedTime = j;
    }
}
