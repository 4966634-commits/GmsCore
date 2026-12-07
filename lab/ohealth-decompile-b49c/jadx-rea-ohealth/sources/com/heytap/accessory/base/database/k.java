package com.heytap.accessory.base.database;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.heytap.accessory.logging.SensitiveLogUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(indices = {@Index(unique = true, value = {"deviceId", "alias"})}, tableName = "ksc_info")
/* loaded from: classes3.dex */
public class k {

    @ColumnInfo(name = "deviceId")
    public String a;

    @ColumnInfo(name = "alias")
    public String b;

    @PrimaryKey(autoGenerate = true)
    public int c;

    @ColumnInfo(name = "ksc")
    public String d;

    @ColumnInfo(name = "iv")
    public String e;

    @ColumnInfo(name = "date")
    public long f;

    public String toString() {
        return "EncryptedKscInfo{deviceId = '" + SensitiveLogUtils.toHiddenIfNeed(this.a) + "', alias = " + SensitiveLogUtils.toHiddenIfNeed(this.b) + ", iv = " + SensitiveLogUtils.toHiddenIfNeed(this.e) + ", encryptedKsc = '" + SensitiveLogUtils.toHiddenIfNeed(this.d) + "', date = '" + SensitiveLogUtils.toHiddenIfNeed(this.f) + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
