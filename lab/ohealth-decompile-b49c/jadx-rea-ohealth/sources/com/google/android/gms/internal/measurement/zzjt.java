package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* loaded from: classes3.dex */
public class zzjt extends IOException {
    public zzjt(String str) {
        super(str);
    }

    public static zzjs zza() {
        return new zzjs("Protocol message tag had invalid wire type.");
    }

    public static zzjt zzb() {
        return new zzjt("Protocol message end-group tag did not match expected tag.");
    }

    public static zzjt zzc() {
        return new zzjt("Protocol message contained an invalid tag (zero).");
    }

    public static zzjt zzd() {
        return new zzjt("Protocol message had invalid UTF-8.");
    }

    public static zzjt zze() {
        return new zzjt("CodedInputStream encountered a malformed varint.");
    }

    public static zzjt zzf() {
        return new zzjt("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static zzjt zzg() {
        return new zzjt("Failed to parse the message.");
    }

    public static zzjt zzh() {
        return new zzjt("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
