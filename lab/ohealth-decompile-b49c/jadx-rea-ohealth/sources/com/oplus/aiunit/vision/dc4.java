package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.accessory.pair.provider.ProtocolEventManager;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(primaryKeys = {"unique_flag", ProtocolEventManager.Event.MAC_ADDRESS})
/* loaded from: classes2.dex */
public class dc4 {

    @NonNull
    @ColumnInfo(defaultValue = "", name = "unique_flag")
    public String b;
    public String d;
    public String e;
    public boolean f;
    public int g;
    public int h;
    public String i;
    public boolean j;
    public String k;

    @NonNull
    @ColumnInfo(defaultValue = "", name = ProtocolEventManager.Event.MAC_ADDRESS)
    public String a = "";

    @NonNull
    @ColumnInfo(defaultValue = "", name = "zip_file")
    public String c = "";

    @ColumnInfo(defaultValue = "0", name = "isLinkageTemplate")
    public boolean l = false;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            dc4 dc4Var = (dc4) obj;
            if (this.a.equals(dc4Var.a) && this.b.equals(dc4Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public String toString() {
        return "CreationRecord{macAddress='" + this.a + "', uniqueFlag='" + this.b + "', zipFile='" + this.c + "', preview='" + this.d + "', originImg='" + this.e + "', isCurrent=" + this.f + ", position=" + this.g + ", type=" + this.h + ", remark='" + this.i + "', isDelete=" + this.j + ", packageName='" + this.k + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
