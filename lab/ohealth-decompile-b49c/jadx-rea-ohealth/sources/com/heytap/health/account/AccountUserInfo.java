package com.heytap.health.account;

import androidx.annotation.Keep;
import com.google.gson.Gson;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class AccountUserInfo {
    public String accountName;
    public String avatarUrl;
    public String boundEmail;
    public String boundPhone;
    public String classifyByAge;
    public String country;
    public String countryCallingCode;
    public String gender;
    public String jsonString;
    public String registerTime;
    public String ssoid;
    public String status;
    public String userName;
    public boolean userNameNeedModify;
    public long validTime;

    public static final AccountUserInfo cover(String str) {
        return (AccountUserInfo) new Gson().fromJson(str, AccountUserInfo.class);
    }

    public String toString() {
        return "AccountUserInfo{accountName='" + this.accountName + "', avatarUrl='" + this.avatarUrl + "', boundEmail='" + this.boundEmail + "', boundPhone='" + this.boundPhone + "', country='" + this.country + "', countryCallingCode='" + this.countryCallingCode + "', status='" + this.status + "', userName='" + this.userName + "', ssoid='" + this.ssoid + "', gender='" + this.gender + "', userNameNeedModify=" + this.userNameNeedModify + ", validTime=" + this.validTime + ", jsonString='" + this.jsonString + "', registerTime='" + this.registerTime + "', classifyByAge='" + this.classifyByAge + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
