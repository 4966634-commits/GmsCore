package com.oplus.aiunit.vision;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Entity(tableName = "int_setting")
/* loaded from: classes4.dex */
public final class trq {

    @PrimaryKey
    @JvmField
    @ColumnInfo(name = "path")
    public final String a;

    @JvmField
    @ColumnInfo(name = "value")
    public final int b;

    public trq(String path, int i) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.a = path;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof trq)) {
            return false;
        }
        trq trqVar = (trq) obj;
        return Intrinsics.areEqual(this.a, trqVar.a) && this.b == trqVar.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + Integer.hashCode(this.b);
    }

    public final String toString() {
        String str = this.a;
        int length = String.valueOf(str).length();
        int i = this.b;
        StringBuilder sb = new StringBuilder(length + 24 + String.valueOf(i).length() + 1);
        sb.append("IntSetting(path=");
        sb.append(str);
        sb.append(", value=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }
}
