package com.heytap.accessory.pair.common.db;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.heytap.accessory.pair.logging.SensitiveLogUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(indices = {@Index(unique = true, value = {"deviceId", "alias"})}, tableName = "ksc_info")
/* loaded from: classes8.dex */
public class EncryptedKscInfo {

    @ColumnInfo(name = "alias")
    public String alias;

    @PrimaryKey(autoGenerate = true)
    public int autoId;

    @ColumnInfo(name = "date")
    public long date;

    @ColumnInfo(name = "deviceId")
    public String deviceId;

    @ColumnInfo(name = "ksc")
    public String encryptedKsc;

    @ColumnInfo(name = "iv")
    public String iv;

    public String toString() {
        return "EncryptedKscInfo{deviceId = '" + SensitiveLogUtils.toHiddenIfNeed(this.deviceId) + "', alias = " + SensitiveLogUtils.toHiddenIfNeed(this.alias) + ", iv = " + SensitiveLogUtils.toHiddenIfNeed(this.iv) + ", encryptedKsc = '" + SensitiveLogUtils.toHiddenIfNeed(this.encryptedKsc) + "', date = '" + SensitiveLogUtils.toHiddenIfNeed(this.date) + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
