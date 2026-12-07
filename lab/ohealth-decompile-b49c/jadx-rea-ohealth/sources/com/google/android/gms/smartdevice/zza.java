package com.google.android.gms.smartdevice;

import com.google.android.gms.common.Feature;

/* loaded from: classes3.dex */
public final class zza {
    public static final Feature zza;
    public static final Feature zzb;
    public static final Feature zzc;
    public static final Feature zzd;
    public static final Feature zze;
    public static final Feature zzf;
    public static final Feature zzg;
    public static final Feature zzh;
    public static final Feature zzi;
    public static final Feature zzj;
    public static final Feature zzk;
    public static final Feature zzl;
    public static final Feature zzm;
    public static final Feature zzn;
    public static final Feature zzo;
    public static final Feature zzp;
    public static final Feature[] zzq;

    static {
        Feature feature = new Feature("post_setup_pair", 4L);
        zza = feature;
        Feature feature2 = new Feature("managed_account_setup", 2L);
        zzb = feature2;
        Feature feature3 = new Feature("esim_activation_setup", 2L);
        zzc = feature3;
        Feature feature4 = new Feature("source_bootstrap_api", 2L);
        zzd = feature4;
        Feature feature5 = new Feature("source_direct_transfer_api", 1L);
        zze = feature5;
        Feature feature6 = new Feature("target_direct_transfer_api", 1L);
        zzf = feature6;
        Feature feature7 = new Feature("post_setup_api", 1L);
        zzg = feature7;
        Feature feature8 = new Feature("source_direct_transfer_with_progress_api", 1L);
        zzh = feature8;
        Feature feature9 = new Feature("target_direct_transfer_with_progress_api", 1L);
        zzi = feature9;
        Feature feature10 = new Feature("second_device_auth_api", 4L);
        zzj = feature10;
        Feature feature11 = new Feature("post_setup_restore_api", 1L);
        zzk = feature11;
        Feature feature12 = new Feature("post_setup_start_restore", 1L);
        zzl = feature12;
        Feature feature13 = new Feature("post_setup_3p_restore_api", 1L);
        zzm = feature13;
        Feature feature14 = new Feature("post_setup_start_service_on_source_api", 3L);
        zzn = feature14;
        Feature feature15 = new Feature("target_quick_start_api", 2L);
        zzo = feature15;
        Feature feature16 = new Feature("post_setup_clean_restore_api", 1L);
        zzp = feature16;
        zzq = new Feature[]{feature, feature2, feature3, feature4, feature5, feature6, feature7, feature8, feature9, feature10, feature11, feature12, feature13, feature14, feature15, feature16};
    }
}
