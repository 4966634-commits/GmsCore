package com.google.android.gms.internal.wear_companion;

import androidx.annotation.Size;
import kotlin.PublishedApi;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@JvmInline
/* loaded from: classes3.dex */
public final class zzbni {
    public static final zzbnh zza = new zzbnh(null);
    private final String zzb;

    @PublishedApi
    private /* synthetic */ zzbni(@Size(max = 23, min = 1) String str) {
        this.zzb = str;
    }

    public static final String[] zza(String str, String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return zzbng.zza.zza(str, prefix);
    }

    @PublishedApi
    public static String zzb(@Size(max = 23, min = 1) String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (StringsKt.isBlank(tag)) {
            throw new IllegalArgumentException("The log tag must not be empty");
        }
        if (tag.length() <= 23) {
            return tag;
        }
        throw new IllegalArgumentException("The log tag must be shorter than 23 characters: ".concat(tag));
    }

    public static final /* synthetic */ zzbni zzc(String str) {
        return new zzbni(str);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzbni) && Intrinsics.areEqual(this.zzb, ((zzbni) obj).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zzb;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 15);
        sb.append("TagLogger(tag=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final /* synthetic */ String zzd() {
        return this.zzb;
    }
}
