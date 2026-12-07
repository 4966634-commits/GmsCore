package com.oplus.aiunit.vision;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Entity(tableName = "bool_setting")
/* loaded from: classes4.dex */
public final class ihq {

    @PrimaryKey
    @JvmField
    @ColumnInfo(name = "path")
    public final String a;

    @JvmField
    @ColumnInfo(name = "value")
    public final boolean b;

    public ihq(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.a = path;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ihq)) {
            return false;
        }
        ihq ihqVar = (ihq) obj;
        return Intrinsics.areEqual(this.a, ihqVar.a) && this.b == ihqVar.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + Boolean.hashCode(this.b);
    }

    public final String toString() {
        String str = this.a;
        int length = String.valueOf(str).length();
        boolean z = this.b;
        StringBuilder sb = new StringBuilder(length + 25 + String.valueOf(z).length() + 1);
        sb.append("BoolSetting(path=");
        sb.append(str);
        sb.append(", value=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }
}
