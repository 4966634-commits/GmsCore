package com.google.android.gms.wearable;

import androidx.annotation.Nullable;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.google.android.gms.wearable.ConnectionConfiguration;
import java.util.List;

/* loaded from: classes3.dex */
final class zzd extends ConnectionConfiguration.Builder {
    private String zza;
    private String zzb;
    private int zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private String zzg;
    private boolean zzh;
    private String zzi;
    private String zzj;
    private int zzk;
    private List zzl;
    private boolean zzm;
    private boolean zzn;
    private ConnectionRestrictions zzo;
    private boolean zzp;
    private ConnectionDelayFilters zzq;
    private int zzr;
    private int zzs;
    private boolean zzt;
    private short zzu;

    public zzd() {
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration build() {
        if (this.zzu == 4095) {
            return new ConnectionConfiguration(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzo, this.zzp, this.zzq, this.zzr, this.zzs, this.zzt);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.zzu & 1) == 0) {
            sb.append(" type");
        }
        if ((this.zzu & 2) == 0) {
            sb.append(" role");
        }
        if ((this.zzu & 4) == 0) {
            sb.append(" connectionEnabled");
        }
        if ((this.zzu & 8) == 0) {
            sb.append(" isConnected");
        }
        if ((this.zzu & 16) == 0) {
            sb.append(" btlePriority");
        }
        if ((this.zzu & 32) == 0) {
            sb.append(" connectionRetryStrategy");
        }
        if ((this.zzu & 64) == 0) {
            sb.append(" isMigrating");
        }
        if ((this.zzu & 128) == 0) {
            sb.append(" dataItemSyncEnabled");
        }
        if ((this.zzu & 256) == 0) {
            sb.append(" removeConnectionWhenBondRemovedByUser");
        }
        if ((this.zzu & 512) == 0) {
            sb.append(" maxSupportedRemoteAndroidSdkVersion");
        }
        if ((this.zzu & SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL) == 0) {
            sb.append(" runtimeType");
        }
        if ((this.zzu & 2048) == 0) {
            sb.append(" skipConnectingIfDeviceNotBonded");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setAddress(@Nullable String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setConnectionDelayFilters(@Nullable ConnectionDelayFilters connectionDelayFilters) {
        this.zzq = connectionDelayFilters;
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setConnectionEnabled(boolean z) {
        this.zze = z;
        this.zzu = (short) (this.zzu | 4);
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setConnectionRetryStrategy(int i) {
        this.zzk = i;
        this.zzu = (short) (this.zzu | 32);
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setDataItemSyncEnabled(boolean z) {
        this.zzn = z;
        this.zzu = (short) (this.zzu | 128);
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setIsMigrating(boolean z) {
        this.zzm = z;
        this.zzu = (short) (this.zzu | 64);
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setMaxSupportedRemoteAndroidSdkVersion(int i) {
        this.zzr = i;
        this.zzu = (short) (this.zzu | 512);
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setName(@Nullable String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setNodeId(@Nullable String str) {
        this.zzi = str;
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setRemoveConnectionWhenBondRemovedByUser(boolean z) {
        this.zzp = z;
        this.zzu = (short) (this.zzu | 256);
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setRestrictions(@Nullable ConnectionRestrictions connectionRestrictions) {
        this.zzo = connectionRestrictions;
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setRole(int i) {
        this.zzd = i;
        this.zzu = (short) (this.zzu | 2);
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setRuntimeType(int i) {
        this.zzs = i;
        this.zzu = (short) (this.zzu | SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL);
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setSkipConnectingIfDeviceNotBonded(boolean z) {
        this.zzt = z;
        this.zzu = (short) (this.zzu | 2048);
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder setType(int i) {
        this.zzc = i;
        this.zzu = (short) (this.zzu | 1);
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder zza(boolean z) {
        this.zzf = false;
        this.zzu = (short) (this.zzu | 8);
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder zzb(@Nullable String str) {
        this.zzg = null;
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder zzc(boolean z) {
        this.zzh = true;
        this.zzu = (short) (this.zzu | 16);
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder zzd(@Nullable String str) {
        this.zzj = null;
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionConfiguration.Builder
    public final ConnectionConfiguration.Builder zze(@Nullable List list) {
        this.zzl = null;
        return this;
    }

    public zzd(ConnectionConfiguration connectionConfiguration) {
        this.zza = connectionConfiguration.getName();
        this.zzb = connectionConfiguration.getAddress();
        this.zzc = connectionConfiguration.getType();
        this.zzd = connectionConfiguration.getRole();
        this.zze = connectionConfiguration.zza();
        this.zzf = connectionConfiguration.isConnected();
        this.zzg = connectionConfiguration.getPeerNodeId();
        this.zzh = connectionConfiguration.getBtlePriority();
        this.zzi = connectionConfiguration.getNodeId();
        this.zzj = connectionConfiguration.getPackageName();
        this.zzk = connectionConfiguration.getConnectionRetryStrategy();
        this.zzl = connectionConfiguration.getAllowedConfigPackages();
        this.zzm = connectionConfiguration.isMigrating();
        this.zzn = connectionConfiguration.isDataItemSyncEnabled();
        this.zzo = connectionConfiguration.getRestrictions();
        this.zzp = connectionConfiguration.isRemoveConnectionWhenBondRemovedByUser();
        this.zzq = connectionConfiguration.getConnectionDelayFilters();
        this.zzr = connectionConfiguration.getMaxSupportedRemoteAndroidSdkVersion();
        this.zzs = connectionConfiguration.getRuntimeType();
        this.zzt = connectionConfiguration.getSkipConnectingIfDeviceNotBonded();
        this.zzu = (short) 4095;
    }
}
