package com.google.android.libraries.wear.companion.watchfaces.database;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import kotlin.jvm.internal.Intrinsics;

@Entity(indices = {@Index({"component_name", "digest_hash"}), @Index({"component_name"})}, primaryKeys = {"component_name", "digest_hash"})
/* loaded from: classes4.dex */
public final class zzn {

    @ColumnInfo(name = "component_name")
    private final String zza;

    @ColumnInfo(name = "digest_hash")
    private final String zzb;

    @ColumnInfo(name = "user_style_schema", typeAffinity = 5)
    private final byte[] zzc;

    public zzn(String componentName, String digestHash, byte[] userStyleSchemaByteArray) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(digestHash, "digestHash");
        Intrinsics.checkNotNullParameter(userStyleSchemaByteArray, "userStyleSchemaByteArray");
        this.zza = componentName;
        this.zzb = digestHash;
        this.zzc = userStyleSchemaByteArray;
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final byte[] zzc() {
        return this.zzc;
    }
}
