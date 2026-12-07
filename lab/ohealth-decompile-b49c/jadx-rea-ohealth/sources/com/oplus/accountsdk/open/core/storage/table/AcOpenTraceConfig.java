package com.oplus.accountsdk.open.core.storage.table;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.oplus.aiunit.vision.ib;
import java.io.Serializable;

@Entity(tableName = "ac_open_trace_config_tb")
@Keep
/* loaded from: classes11.dex */
public class AcOpenTraceConfig implements Serializable {

    @NonNull
    @PrimaryKey
    private String configKey;

    @NonNull
    private long configValue;

    @NonNull
    public String getConfigKey() {
        return this.configKey;
    }

    public long getConfigValue() {
        return this.configValue;
    }

    public void setConfigKey(@NonNull String str) {
        this.configKey = str;
    }

    public void setConfigValue(long j) {
        this.configValue = j;
    }

    public String toString() {
        return ib.d(this);
    }
}
