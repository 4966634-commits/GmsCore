package com.oplus.accountsdk.open.core.storage.table;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.oplus.aiunit.vision.ib;
import java.io.Serializable;

@Entity(tableName = "ac_open_sql_config_tb")
@Keep
/* loaded from: classes11.dex */
public class AcOpenSQLKeyValue implements Serializable {

    @NonNull
    @PrimaryKey
    private String sqlKey;

    @NonNull
    private String sqlValue;

    @NonNull
    public String getSqlKey() {
        return this.sqlKey;
    }

    public String getSqlValue() {
        return this.sqlValue;
    }

    public void setSqlKey(@NonNull String str) {
        this.sqlKey = str;
    }

    public void setSqlValue(String str) {
        this.sqlValue = str;
    }

    @NonNull
    public String toString() {
        return ib.d(this);
    }
}
