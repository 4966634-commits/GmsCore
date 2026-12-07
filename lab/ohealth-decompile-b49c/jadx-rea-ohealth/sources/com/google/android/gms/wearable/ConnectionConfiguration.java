package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

@zzv
/* loaded from: classes3.dex */
public class ConnectionConfiguration extends AbstractSafeParcelable implements ReflectedParcelable {

    @zzv
    public static final int CONNECTION_RETRY_STRATEGY_DEFAULT = 0;

    @zzv
    public static final int CONNECTION_RETRY_STRATEGY_LOW_LATENCY = 1;

    @zzv
    public static final int CONNECTION_RETRY_STRATEGY_LOW_POWER = 2;

    @zzv
    public static final int CONNECTION_RETRY_STRATEGY_OFF = 3;

    @zzv
    public static final int CONNECTION_TYPE_BLUETOOTH = 1;

    @zzv
    public static final int CONNECTION_TYPE_BLUETOOTH_DUAL = 5;

    @zzv
    public static final int CONNECTION_TYPE_BLUETOOTH_LOW_ENERGY = 3;

    @zzv
    public static final int CONNECTION_TYPE_NETWORK = 2;

    @NonNull
    public static final Parcelable.Creator<ConnectionConfiguration> CREATOR = new zzk();

    @zzv
    public static final int ROLE_CLIENT = 1;

    @zzv
    public static final int ROLE_SERVER = 2;

    @Nullable
    private String zza;

    @Nullable
    private String zzb;
    private final int zzc;
    private final int zzd;
    private final boolean zze;
    private boolean zzf;

    @Nullable
    private volatile String zzg;
    private boolean zzh;

    @Nullable
    private String zzi;

    @Nullable
    private String zzj;
    private int zzk;

    @Nullable
    private List zzl;
    private boolean zzm;
    private boolean zzn;

    @Nullable
    private final ConnectionRestrictions zzo;
    private boolean zzp;

    @Nullable
    private ConnectionDelayFilters zzq;
    private final int zzr;
    private final int zzs;
    private boolean zzt;

    @zzv
    public static abstract class Builder {
        @NonNull
        @zzv
        public abstract ConnectionConfiguration build();

        @NonNull
        @zzv
        public abstract Builder setAddress(@Nullable String str);

        @NonNull
        @zzv
        public abstract Builder setConnectionDelayFilters(@Nullable ConnectionDelayFilters connectionDelayFilters);

        @NonNull
        @zzv
        public abstract Builder setConnectionEnabled(boolean z);

        @NonNull
        @zzv
        public abstract Builder setConnectionRetryStrategy(int i);

        @NonNull
        @zzv
        public abstract Builder setDataItemSyncEnabled(boolean z);

        @NonNull
        @zzv
        public abstract Builder setIsMigrating(boolean z);

        @NonNull
        @zzv
        public abstract Builder setMaxSupportedRemoteAndroidSdkVersion(int i);

        @NonNull
        @zzv
        public abstract Builder setName(@Nullable String str);

        @NonNull
        @zzv
        public abstract Builder setNodeId(@Nullable String str);

        @NonNull
        @zzv
        public abstract Builder setRemoveConnectionWhenBondRemovedByUser(boolean z);

        @NonNull
        @zzv
        public abstract Builder setRestrictions(@Nullable ConnectionRestrictions connectionRestrictions);

        @NonNull
        @zzv
        public abstract Builder setRole(int i);

        @NonNull
        @zzv
        public abstract Builder setRuntimeType(int i);

        @NonNull
        @zzv
        public abstract Builder setSkipConnectingIfDeviceNotBonded(boolean z);

        @NonNull
        @zzv
        public abstract Builder setType(int i);

        @NonNull
        public abstract Builder zza(boolean z);

        @NonNull
        public abstract Builder zzb(@Nullable String str);

        @NonNull
        public abstract Builder zzc(boolean z);

        @NonNull
        public abstract Builder zzd(@Nullable String str);

        @NonNull
        public abstract Builder zze(@Nullable List list);
    }

    @zzv
    @Retention(RetentionPolicy.SOURCE)
    public @interface ConnectionRetryStrategy {
    }

    @zzv
    public ConnectionConfiguration(@Nullable String str, @Nullable String str2, int i, int i2, boolean z) {
        this(str, str2, i, i2, z, false, null, true, null, null, 0, null, false, true, null, true, null, 0, 0);
    }

    @NonNull
    @zzv
    public static Builder builder() {
        zzd zzdVar = new zzd();
        zzdVar.setName(null);
        zzdVar.setAddress(null);
        zzdVar.zza(false);
        zzdVar.setConnectionEnabled(true);
        zzdVar.zzb(null);
        zzdVar.zzc(true);
        zzdVar.setNodeId(null);
        zzdVar.zzd(null);
        zzdVar.setConnectionRetryStrategy(0);
        zzdVar.zze(null);
        zzdVar.setIsMigrating(false);
        zzdVar.setDataItemSyncEnabled(true);
        zzdVar.setRestrictions(null);
        zzdVar.setRemoveConnectionWhenBondRemovedByUser(true);
        zzdVar.setMaxSupportedRemoteAndroidSdkVersion(0);
        zzdVar.setRuntimeType(0);
        zzdVar.setSkipConnectingIfDeviceNotBonded(false);
        return zzdVar;
    }

    @NonNull
    @zzv
    public static ConnectionConfiguration createNetworkServerConfig() {
        Builder builder = builder();
        builder.setType(2);
        builder.setRole(2);
        builder.setConnectionEnabled(true);
        return builder.build();
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ConnectionConfiguration)) {
            return false;
        }
        ConnectionConfiguration connectionConfiguration = (ConnectionConfiguration) obj;
        return icd.a(this.zza, connectionConfiguration.zza) && icd.a(this.zzb, connectionConfiguration.zzb) && icd.a(Integer.valueOf(this.zzc), Integer.valueOf(connectionConfiguration.zzc)) && icd.a(Integer.valueOf(this.zzd), Integer.valueOf(connectionConfiguration.zzd)) && icd.a(Boolean.valueOf(this.zze), Boolean.valueOf(connectionConfiguration.zze)) && icd.a(Boolean.valueOf(this.zzh), Boolean.valueOf(connectionConfiguration.zzh)) && icd.a(Boolean.valueOf(this.zzm), Boolean.valueOf(connectionConfiguration.zzm)) && icd.a(Boolean.valueOf(this.zzn), Boolean.valueOf(connectionConfiguration.zzn));
    }

    @Nullable
    @zzv
    public String getAddress() {
        return this.zzb;
    }

    @Nullable
    @zzv
    public List<String> getAllowedConfigPackages() {
        return this.zzl;
    }

    @zzv
    public boolean getBtlePriority() {
        return this.zzh;
    }

    @Nullable
    @zzv
    public ConnectionDelayFilters getConnectionDelayFilters() {
        return this.zzq;
    }

    @zzv
    public int getConnectionRetryStrategy() {
        return this.zzk;
    }

    @zzv
    public int getMaxSupportedRemoteAndroidSdkVersion() {
        return this.zzr;
    }

    @Nullable
    @zzv
    public String getName() {
        return this.zza;
    }

    @Nullable
    @zzv
    public String getNodeId() {
        return this.zzi;
    }

    @Nullable
    @zzv
    public String getPackageName() {
        return this.zzj;
    }

    @Nullable
    @zzv
    public String getPeerNodeId() {
        return this.zzg;
    }

    @Nullable
    @zzv
    public ConnectionRestrictions getRestrictions() {
        return this.zzo;
    }

    @zzv
    public int getRole() {
        return this.zzd;
    }

    @zzv
    public int getRuntimeType() {
        return this.zzs;
    }

    @zzv
    public boolean getSkipConnectingIfDeviceNotBonded() {
        return this.zzt;
    }

    @zzv
    public int getType() {
        return this.zzc;
    }

    public final int hashCode() {
        return icd.b(this.zza, this.zzb, Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), Boolean.valueOf(this.zze), Boolean.valueOf(this.zzh), Boolean.valueOf(this.zzm), Boolean.valueOf(this.zzn));
    }

    @zzv
    public boolean isBluetoothDualMode() {
        return this.zzc == 5;
    }

    @zzv
    public boolean isBtleMode() {
        return this.zzc == 3;
    }

    @zzv
    public boolean isConnected() {
        return this.zzf;
    }

    @zzv
    public boolean isDataItemSyncEnabled() {
        return this.zzn;
    }

    @zzv
    public boolean isEnabled() {
        return this.zze;
    }

    @zzv
    public boolean isMigrating() {
        return this.zzm;
    }

    @zzv
    public boolean isRemoveConnectionWhenBondRemovedByUser() {
        return this.zzp;
    }

    @zzv
    public boolean isValid() {
        int i = this.zzc;
        if (i == 1) {
            if (this.zzd == 1 && (this.zzb == null || this.zza == null)) {
                return false;
            }
        } else if (i == 5) {
            i = 5;
            if (this.zzd == 1) {
                return false;
            }
        }
        return this.zzd > 0 && i > 0;
    }

    @zzv
    public void setConnectionDelayFilters(@Nullable ConnectionDelayFilters connectionDelayFilters) {
        this.zzq = connectionDelayFilters;
    }

    @zzv
    public void setConnectionRetryStrategy(int i) {
        this.zzk = i;
    }

    @zzv
    public void setIsMigrating(boolean z) {
        this.zzm = z;
    }

    @zzv
    public void setRemoveConnectionWhenBondRemovedByUser(boolean z) {
        this.zzp = z;
    }

    @zzv
    public void setSkipConnectingIfDeviceNotBonded(boolean z) {
        this.zzt = z;
    }

    @NonNull
    @zzv
    public String toString() {
        return "ConnectionConfiguration[ Name=" + this.zza + ", Address=" + this.zzb + ", Type=" + this.zzc + ", Role=" + this.zzd + ", Enabled=" + this.zze + ", IsConnected=" + this.zzf + ", PeerNodeId=" + this.zzg + ", BtlePriority=" + this.zzh + ", NodeId=" + this.zzi + ", PackageName=" + this.zzj + ", ConnectionRetryStrategy=" + this.zzk + ", allowedConfigPackages=" + this.zzl + ", Migrating=" + this.zzm + ", DataItemSyncEnabled=" + this.zzn + ", ConnectionRestrictions=" + this.zzo + ", removeConnectionWhenBondRemovedByUser=" + this.zzp + ", maxSupportedRemoteAndroidSdkVersion=" + this.zzr + ", runtimeType=" + this.zzs + ", skipConnectingIfDeviceNotBonded=" + this.zzt + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 2, getName(), false);
        xoh.H(parcel, 3, getAddress(), false);
        xoh.u(parcel, 4, getType());
        xoh.u(parcel, 5, getRole());
        xoh.g(parcel, 6, isEnabled());
        xoh.g(parcel, 7, isConnected());
        xoh.H(parcel, 8, getPeerNodeId(), false);
        xoh.g(parcel, 9, getBtlePriority());
        xoh.H(parcel, 10, getNodeId(), false);
        xoh.H(parcel, 11, getPackageName(), false);
        xoh.u(parcel, 12, getConnectionRetryStrategy());
        xoh.J(parcel, 13, getAllowedConfigPackages(), false);
        xoh.g(parcel, 14, isMigrating());
        xoh.g(parcel, 15, isDataItemSyncEnabled());
        xoh.F(parcel, 16, getRestrictions(), i, false);
        xoh.g(parcel, 17, isRemoveConnectionWhenBondRemovedByUser());
        xoh.F(parcel, 18, getConnectionDelayFilters(), i, false);
        xoh.u(parcel, 19, getMaxSupportedRemoteAndroidSdkVersion());
        xoh.u(parcel, 20, getRuntimeType());
        xoh.g(parcel, 21, getSkipConnectingIfDeviceNotBonded());
        xoh.b(parcel, iA);
    }

    public final boolean zza() {
        return this.zze;
    }

    @zzv
    public ConnectionConfiguration(@NonNull String str, @NonNull String str2, int i, int i2, boolean z, @NonNull String str3) {
        this(str, str2, i, i2, z, false, null, true, str3, null, 0, null, false, true, null, true, null, 0, 0);
    }

    @zzv
    public ConnectionConfiguration(@Nullable String str, @Nullable String str2, int i, int i2, boolean z, boolean z2) {
        this(str, str2, i, i2, z, false, null, true, null, null, 0, null, z2, true, null, true, null, 0, 0);
    }

    private ConnectionConfiguration(@Nullable String str, @Nullable String str2, int i, int i2, boolean z, boolean z2, @Nullable String str3, boolean z3, @Nullable String str4, @Nullable String str5, int i3, @Nullable List list, boolean z4, boolean z5, @Nullable ConnectionRestrictions connectionRestrictions, boolean z6, @Nullable ConnectionDelayFilters connectionDelayFilters, int i4, int i5) {
        this(str, str2, i, i2, z, false, null, true, str4, null, 0, null, z4, true, null, true, null, 0, 0, false);
    }

    public ConnectionConfiguration(@Nullable String str, @Nullable String str2, int i, int i2, boolean z, boolean z2, @Nullable String str3, boolean z3, @Nullable String str4, @Nullable String str5, int i3, @Nullable List list, boolean z4, boolean z5, @Nullable ConnectionRestrictions connectionRestrictions, boolean z6, @Nullable ConnectionDelayFilters connectionDelayFilters, int i4, int i5, boolean z7) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i;
        this.zzd = i2;
        this.zze = z;
        this.zzf = z2;
        this.zzg = str3;
        this.zzh = z3;
        this.zzi = str4;
        this.zzj = str5;
        this.zzk = i3;
        this.zzl = list;
        this.zzm = z4;
        this.zzn = z5;
        this.zzo = connectionRestrictions;
        this.zzp = z6;
        this.zzq = connectionDelayFilters;
        this.zzr = i4;
        this.zzs = i5;
        this.zzt = z7;
    }

    @NonNull
    @zzv
    public static Builder builder(@NonNull ConnectionConfiguration connectionConfiguration) {
        return new zzd(connectionConfiguration);
    }
}
