package com.heytap.databaseengineservice.sync.responsebean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0005H\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/UserSettingPOJO;", "", "<init>", "()V", "module", "", "getModule", "()Ljava/lang/String;", "setModule", "(Ljava/lang/String;)V", "settingValue", "getSettingValue", "setSettingValue", "settingKey", "getSettingKey", "setSettingKey", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class UserSettingPOJO {

    @SerializedName("module")
    @Nullable
    private String module;

    @SerializedName("settingKey")
    @Nullable
    private String settingKey;

    @SerializedName("settingValue")
    @Nullable
    private String settingValue;

    @Nullable
    public final String getModule() {
        return this.module;
    }

    @Nullable
    public final String getSettingKey() {
        return this.settingKey;
    }

    @Nullable
    public final String getSettingValue() {
        return this.settingValue;
    }

    public final void setModule(@Nullable String str) {
        this.module = str;
    }

    public final void setSettingKey(@Nullable String str) {
        this.settingKey = str;
    }

    public final void setSettingValue(@Nullable String str) {
        this.settingValue = str;
    }

    @NotNull
    public String toString() {
        return "UserSettingPOJO(module=" + this.module + ", settingValue=" + this.settingValue + ", settingKey=" + this.settingKey + ")";
    }
}
