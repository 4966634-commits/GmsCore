package com.google.android.gms.smartdevice.d2d;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.smartdevice.zzbd;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes3.dex */
public class ConnectionRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ConnectionRequest> CREATOR = new zze();

    @Nullable
    private final D2DDevice zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final String zzc;

    @Nullable
    private final byte[] zzd;

    @Nullable
    private final String zze;
    private final int zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;

    public static class Builder {
        private D2DDevice zza;
        private String zzb;
        private String zzc;
        private byte[] zzd;
        private String zze;
        private int zzf;
        private boolean zzg;
        private boolean zzh;
        private boolean zzi;
        private int zzj;
        private int zzk;

        @NonNull
        public ConnectionRequest build() {
            return new ConnectionRequest(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk);
        }

        @NonNull
        public Builder setDeeplinkPairingCode(@Nullable String str) {
            this.zzc = str;
            return this;
        }

        @NonNull
        public Builder setDevice(@NonNull D2DDevice d2DDevice) {
            this.zza = d2DDevice;
            return this;
        }

        @NonNull
        public Builder setFastpairCode(@NonNull byte[] bArr) {
            this.zzd = bArr;
            return this;
        }

        @NonNull
        public Builder setIsQuickStartConnection(boolean z) {
            this.zzh = z;
            return this;
        }

        @NonNull
        public Builder setIsQuickStartReconnect(boolean z) {
            this.zzg = z;
            return this;
        }

        @NonNull
        public Builder setOemType(int i) {
            this.zzj = i;
            return this;
        }

        @NonNull
        public Builder setOutOfBandKey(@Nullable String str) {
            this.zze = str;
            return this;
        }

        @NonNull
        public Builder setPin(@NonNull String str) {
            this.zzb = str;
            return this;
        }

        @NonNull
        public Builder setRequiresLongTimeout(boolean z) {
            this.zzi = z;
            return this;
        }

        @NonNull
        public Builder setTargetDeviceType(int i) {
            this.zzk = i;
            return this;
        }

        @NonNull
        public Builder setTriggerType(int i) {
            this.zzf = i;
            return this;
        }

        public Builder setOemType(zzbd zzbdVar) {
            this.zzj = zzbdVar.zza();
            return this;
        }
    }

    public ConnectionRequest(@Nullable D2DDevice d2DDevice, @Nullable String str, @Nullable String str2, @Nullable byte[] bArr, @Nullable String str3, int i, boolean z, boolean z2, boolean z3, int i2, int i3) {
        this.zza = d2DDevice;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = bArr;
        this.zze = str3;
        this.zzf = i;
        this.zzg = z;
        this.zzh = z2;
        this.zzi = z3;
        this.zzj = i2;
        this.zzk = i3;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    @NonNull
    public Builder buildUpon() {
        Builder builder = new Builder();
        builder.setDevice(this.zza);
        builder.setPin(this.zzb);
        builder.setDeeplinkPairingCode(this.zzc);
        builder.setFastpairCode(this.zzd);
        builder.setOutOfBandKey(this.zze);
        builder.setTriggerType(this.zzf);
        builder.setIsQuickStartReconnect(this.zzg);
        builder.setIsQuickStartConnection(this.zzh);
        builder.setRequiresLongTimeout(this.zzi);
        builder.setOemType(this.zzj);
        builder.setTargetDeviceType(this.zzk);
        return builder;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof ConnectionRequest) {
            ConnectionRequest connectionRequest = (ConnectionRequest) obj;
            D2DDevice device = connectionRequest.getDevice();
            String pin = connectionRequest.getPin();
            String deeplinkPairingCode = connectionRequest.getDeeplinkPairingCode();
            byte[] fastpairCode = connectionRequest.getFastpairCode();
            String outOfBandKey = connectionRequest.getOutOfBandKey();
            int triggerType = connectionRequest.getTriggerType();
            boolean zIsQuickStartReconnect = connectionRequest.isQuickStartReconnect();
            boolean zIsQuickStartConnection = connectionRequest.isQuickStartConnection();
            int oemType = connectionRequest.getOemType();
            int targetDeviceType = connectionRequest.getTargetDeviceType();
            if (icd.a(device, this.zza) && icd.a(pin, this.zzb) && icd.a(deeplinkPairingCode, this.zzc) && Arrays.equals(fastpairCode, this.zzd) && icd.a(outOfBandKey, this.zze) && triggerType == this.zzf && zIsQuickStartReconnect == this.zzg && zIsQuickStartConnection == this.zzh && connectionRequest.zzi == this.zzi && oemType == this.zzj && targetDeviceType == this.zzk) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public String getDeeplinkPairingCode() {
        return this.zzc;
    }

    @Nullable
    public D2DDevice getDevice() {
        return this.zza;
    }

    @Nullable
    public byte[] getFastpairCode() {
        return this.zzd;
    }

    public int getOemType() {
        return this.zzj;
    }

    public zzbd getOemTypeEnum() {
        int i = this.zzj;
        if (i == 0) {
            return zzbd.UNKNOWN_OEM_TYPE;
        }
        if (i == 1) {
            return zzbd.SAMSUNG;
        }
        if (i != 2) {
            return null;
        }
        return zzbd.GOOGLE;
    }

    @Nullable
    public String getOutOfBandKey() {
        return this.zze;
    }

    @Nullable
    public String getPin() {
        return this.zzb;
    }

    public int getTargetDeviceType() {
        return this.zzk;
    }

    public int getTriggerType() {
        return this.zzf;
    }

    public int hashCode() {
        return icd.b(this.zza, this.zzb, Integer.valueOf(Arrays.hashCode(this.zzd)), this.zzc, this.zze, Integer.valueOf(this.zzf), Boolean.valueOf(this.zzg), Boolean.valueOf(this.zzh), Boolean.valueOf(this.zzi), Integer.valueOf(this.zzj), Integer.valueOf(this.zzk));
    }

    public boolean isLongTimeoutRequired() {
        return this.zzi;
    }

    public boolean isQuickStartConnection() {
        return this.zzh;
    }

    public boolean isQuickStartReconnect() {
        return this.zzg;
    }

    @NonNull
    public String toString() {
        return String.format(Locale.US, "device: %s, pin: %s, deeplinkPairingCode: %s, fastpairCode: %s, outOfBandKey: %s, triggerType: %d, isQuickStartReconnect: %b, isQuickStartConnection: %b, requiresLongTimeout: %b, oemType: %s, targetDeviceType: %s", this.zza, this.zzb, this.zzc, Arrays.toString(this.zzd), this.zze, Integer.valueOf(this.zzf), Boolean.valueOf(this.zzg), Boolean.valueOf(this.zzh), Boolean.valueOf(this.zzi), Integer.valueOf(this.zzj), Integer.valueOf(this.zzk));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getDevice(), i, false);
        xoh.H(parcel, 2, getPin(), false);
        xoh.H(parcel, 3, getDeeplinkPairingCode(), false);
        xoh.l(parcel, 4, getFastpairCode(), false);
        xoh.H(parcel, 5, getOutOfBandKey(), false);
        xoh.u(parcel, 6, getTriggerType());
        xoh.g(parcel, 7, isQuickStartReconnect());
        xoh.g(parcel, 8, isQuickStartConnection());
        xoh.g(parcel, 9, isLongTimeoutRequired());
        xoh.u(parcel, 10, getOemType());
        xoh.u(parcel, 11, getTargetDeviceType());
        xoh.b(parcel, iA);
    }
}
