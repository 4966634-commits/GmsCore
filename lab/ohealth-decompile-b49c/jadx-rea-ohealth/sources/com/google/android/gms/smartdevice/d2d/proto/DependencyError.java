package com.google.android.gms.smartdevice.d2d.proto;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.smartdevice.zzbu;
import com.google.android.gms.internal.smartdevice.zzbz;
import com.google.android.gms.internal.smartdevice.zzcc;
import com.google.android.gms.internal.smartdevice.zzck;
import com.google.android.gms.internal.smartdevice.zzcl;
import com.google.android.gms.internal.smartdevice.zzco;
import com.google.android.gms.internal.smartdevice.zzcp;
import com.google.android.gms.internal.smartdevice.zzcr;
import com.google.android.gms.internal.smartdevice.zzcs;
import com.google.android.gms.internal.smartdevice.zzct;
import com.google.android.gms.internal.smartdevice.zzcx;
import com.google.android.gms.internal.smartdevice.zzds;
import com.google.android.gms.internal.smartdevice.zzdy;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public final class DependencyError extends zzcp<DependencyError, Builder> implements zzds {
    public static final int ERROR_CODE_FROM_SOURCE_FIELD_NUMBER = 2;
    public static final int ERROR_SOURCE_FIELD_NUMBER = 1;
    private static final DependencyError zzb;
    private static volatile zzdy zzd;
    private int zze;
    private int zzf;
    private int zzg;

    public static final class Builder extends zzck<DependencyError, Builder> implements zzds {
        private Builder() {
            throw null;
        }

        @NonNull
        public Builder clearErrorCodeFromSource() {
            zzg();
            DependencyError.zzb((DependencyError) this.zza);
            return this;
        }

        @NonNull
        public Builder clearErrorSource() {
            zzg();
            DependencyError.zzc((DependencyError) this.zza);
            return this;
        }

        public int getErrorCodeFromSource() {
            return ((DependencyError) this.zza).getErrorCodeFromSource();
        }

        @NonNull
        public ErrorSource getErrorSource() {
            return ((DependencyError) this.zza).getErrorSource();
        }

        public boolean hasErrorCodeFromSource() {
            return ((DependencyError) this.zza).hasErrorCodeFromSource();
        }

        public boolean hasErrorSource() {
            return ((DependencyError) this.zza).hasErrorSource();
        }

        @NonNull
        public Builder setErrorCodeFromSource(int i) {
            zzg();
            DependencyError.zzd((DependencyError) this.zza, i);
            return this;
        }

        @NonNull
        public Builder setErrorSource(@NonNull ErrorSource errorSource) {
            zzg();
            DependencyError.zze((DependencyError) this.zza, errorSource);
            return this;
        }

        public /* synthetic */ Builder(zzc zzcVar) {
            super(DependencyError.zzb);
        }
    }

    public enum ErrorSource implements zzcr {
        UNKNOWN_ERROR_SOURCE(0),
        NEARBY(1),
        FIDO(2),
        IDENTITY_SERVER(3),
        QUICKSTART_QR_CODE_SCANNER(4),
        CHALLENGE_WEBVIEW(5),
        LSKF_WITH_FOLSOM(6),
        FOLSOM_API(7);

        public static final int CHALLENGE_WEBVIEW_VALUE = 5;
        public static final int FIDO_VALUE = 2;
        public static final int FOLSOM_API_VALUE = 7;
        public static final int IDENTITY_SERVER_VALUE = 3;
        public static final int LSKF_WITH_FOLSOM_VALUE = 6;
        public static final int NEARBY_VALUE = 1;
        public static final int QUICKSTART_QR_CODE_SCANNER_VALUE = 4;
        public static final int UNKNOWN_ERROR_SOURCE_VALUE = 0;
        private static final zzcs zza = new zza();
        private final int zzc;

        ErrorSource(int i) {
            this.zzc = i;
        }

        @NonNull
        public static ErrorSource forNumber(int i) {
            switch (i) {
                case 0:
                    return UNKNOWN_ERROR_SOURCE;
                case 1:
                    return NEARBY;
                case 2:
                    return FIDO;
                case 3:
                    return IDENTITY_SERVER;
                case 4:
                    return QUICKSTART_QR_CODE_SCANNER;
                case 5:
                    return CHALLENGE_WEBVIEW;
                case 6:
                    return LSKF_WITH_FOLSOM;
                case 7:
                    return FOLSOM_API;
                default:
                    return null;
            }
        }

        public static zzcs<ErrorSource> internalGetValueMap() {
            return zza;
        }

        public static zzct internalGetVerifier() {
            return zzb.zza;
        }

        public final int getNumber() {
            return this.zzc;
        }

        @Override // java.lang.Enum
        @NonNull
        public final String toString() {
            return Integer.toString(getNumber());
        }
    }

    static {
        DependencyError dependencyError = new DependencyError();
        zzb = dependencyError;
        zzcp.zzz(DependencyError.class, dependencyError);
    }

    private DependencyError() {
    }

    @NonNull
    public static DependencyError getDefaultInstance() {
        return zzb;
    }

    @NonNull
    public static Builder newBuilder() {
        return (Builder) zzb.zzh();
    }

    @NonNull
    public static DependencyError parseDelimitedFrom(@NonNull InputStream inputStream) throws IOException {
        return (DependencyError) zzcp.zzl(zzb, inputStream);
    }

    public static DependencyError parseFrom(zzbu zzbuVar) throws zzcx {
        return (DependencyError) zzcp.zzn(zzb, zzbuVar);
    }

    public static zzdy<DependencyError> parser() {
        return (zzdy) zzb.dynamicMethod(zzco.GET_PARSER, null, null);
    }

    public static /* synthetic */ void zzb(DependencyError dependencyError) {
        dependencyError.zze &= -3;
        dependencyError.zzg = 0;
    }

    public static /* synthetic */ void zzc(DependencyError dependencyError) {
        dependencyError.zze &= -2;
        dependencyError.zzf = 0;
    }

    public static /* synthetic */ void zzd(DependencyError dependencyError, int i) {
        dependencyError.zze |= 2;
        dependencyError.zzg = i;
    }

    public static /* synthetic */ void zze(DependencyError dependencyError, ErrorSource errorSource) {
        dependencyError.zzf = errorSource.getNumber();
        dependencyError.zze |= 1;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzcp
    public final Object dynamicMethod(zzco zzcoVar, Object obj, Object obj2) {
        zzdy zzclVar;
        int iOrdinal = zzcoVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzcp.zzw(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zze", "zzf", ErrorSource.internalGetVerifier(), "zzg"});
        }
        if (iOrdinal == 3) {
            return new DependencyError();
        }
        zzc zzcVar = null;
        if (iOrdinal == 4) {
            return new Builder(zzcVar);
        }
        if (iOrdinal == 5) {
            return zzb;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzdy zzdyVar = zzd;
        if (zzdyVar != null) {
            return zzdyVar;
        }
        synchronized (DependencyError.class) {
            try {
                zzclVar = zzd;
                if (zzclVar == null) {
                    zzclVar = new zzcl(zzb);
                    zzd = zzclVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzclVar;
    }

    public int getErrorCodeFromSource() {
        return this.zzg;
    }

    @NonNull
    public ErrorSource getErrorSource() {
        ErrorSource errorSourceForNumber = ErrorSource.forNumber(this.zzf);
        return errorSourceForNumber == null ? ErrorSource.UNKNOWN_ERROR_SOURCE : errorSourceForNumber;
    }

    public boolean hasErrorCodeFromSource() {
        return (this.zze & 2) != 0;
    }

    public boolean hasErrorSource() {
        return (this.zze & 1) != 0;
    }

    @NonNull
    public static Builder newBuilder(@NonNull DependencyError dependencyError) {
        zzck zzckVarZzh = zzb.zzh();
        zzckVarZzh.zzc(dependencyError);
        return (Builder) zzckVarZzh;
    }

    public static DependencyError parseDelimitedFrom(InputStream inputStream, zzcc zzccVar) throws IOException {
        return (DependencyError) zzcp.zzm(zzb, inputStream, zzccVar);
    }

    public static DependencyError parseFrom(zzbu zzbuVar, zzcc zzccVar) throws zzcx {
        return (DependencyError) zzcp.zzq(zzb, zzbuVar, zzccVar);
    }

    public static DependencyError parseFrom(zzbz zzbzVar) throws IOException {
        return (DependencyError) zzcp.zzr(zzb, zzbzVar, zzcc.zza());
    }

    public static DependencyError parseFrom(zzbz zzbzVar, zzcc zzccVar) throws IOException {
        return (DependencyError) zzcp.zzr(zzb, zzbzVar, zzccVar);
    }

    @NonNull
    public static DependencyError parseFrom(@NonNull InputStream inputStream) throws IOException {
        return (DependencyError) zzcp.zzo(zzb, inputStream);
    }

    public static DependencyError parseFrom(InputStream inputStream, zzcc zzccVar) throws IOException {
        return (DependencyError) zzcp.zzs(zzb, inputStream, zzccVar);
    }

    @NonNull
    public static DependencyError parseFrom(@NonNull ByteBuffer byteBuffer) throws zzcx {
        return (DependencyError) zzcp.zzt(zzb, byteBuffer, zzcc.zza());
    }

    public static DependencyError parseFrom(ByteBuffer byteBuffer, zzcc zzccVar) throws zzcx {
        return (DependencyError) zzcp.zzt(zzb, byteBuffer, zzccVar);
    }

    @NonNull
    public static DependencyError parseFrom(@NonNull byte[] bArr) throws zzcx {
        return (DependencyError) zzcp.zzp(zzb, bArr);
    }

    public static DependencyError parseFrom(byte[] bArr, zzcc zzccVar) throws zzcx {
        return (DependencyError) zzcp.zzu(zzb, bArr, zzccVar);
    }
}
