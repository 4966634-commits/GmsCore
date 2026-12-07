package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.Node;
import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;

/* loaded from: classes3.dex */
public final class zzedn {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;
    private final zzjss zzf;
    private final zzjss zzg;
    private final zzjss zzh;
    private final zzjss zzi;

    private zzedn(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7, zzjss zzjssVar8, zzjss zzjssVar9) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
        this.zzf = zzjssVar6;
        this.zzg = zzjssVar7;
        this.zzh = zzjssVar8;
        this.zzi = zzjssVar9;
    }

    public static zzedn zzb(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7, zzjss zzjssVar8, zzjss zzjssVar9) {
        return new zzedn(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5, zzjssVar6, zzjssVar7, zzjssVar8, zzjssVar9);
    }

    public final zzedm zza(Node node) {
        return new zzedm(node, (MessageClient) this.zza.zzb(), (zzehb) this.zzb.zzb(), (zzeku) this.zzc.zzb(), ((zzeir) this.zzd).zzb(), (zzekj) this.zze.zzb(), (zzbhg) this.zzf.zzb(), ((zzedu) this.zzg).zzb(), (zzbpj) this.zzh.zzb(), (ISdkConfiguration) this.zzi.zzb());
    }
}
