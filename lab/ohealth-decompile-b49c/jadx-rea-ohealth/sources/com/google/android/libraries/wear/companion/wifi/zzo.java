package com.google.android.libraries.wear.companion.wifi;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.internal.wear_companion.zzbav;
import com.google.android.gms.internal.wear_companion.zzbaw;
import com.google.android.gms.internal.wear_companion.zzbax;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.libraries.wear.companion.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzo {
    public static final zzm zza = new zzm(null);
    private final Context zzb;
    private final zzbla zzc;
    private zzn zzd;
    private zzbax zze;
    private zzq zzf;

    public zzo(Context context, zzbla messageClientSender) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        this.zzb = context;
        this.zzc = messageClientSender;
    }

    private final void zzf() {
        zzn zznVar = this.zzd;
        zzn zznVar2 = null;
        if (zznVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewClient");
            zznVar = null;
        }
        zzq zzqVar = this.zzf;
        if (zzqVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wifiEntryRequest");
            zzqVar = null;
        }
        zznVar.zze(zzqVar.zzc() != zzbax.SECURITY_NONE);
        zzq zzqVar2 = this.zzf;
        if (zzqVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wifiEntryRequest");
            zzqVar2 = null;
        }
        if (zzqVar2.zzd()) {
            zzn zznVar3 = this.zzd;
            if (zznVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewClient");
            } else {
                zznVar2 = zznVar3;
            }
            zznVar2.zzd();
        }
    }

    public final void zza(Intent intent, zzn viewClient) {
        String string;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(viewClient, "viewClient");
        this.zzd = viewClient;
        Parcelable parcelableExtra = intent.getParcelableExtra("WIFI_ENTRY_REQUEST");
        if (parcelableExtra == null) {
            throw new IllegalStateException("Missing WiFi entry request extra ");
        }
        zzq zzqVar = (zzq) parcelableExtra;
        this.zzf = zzqVar;
        this.zze = zzqVar.zzc();
        if (zzqVar.zze()) {
            viewClient.zzc();
            return;
        }
        zzq zzqVar2 = this.zzf;
        zzq zzqVar3 = null;
        if (zzqVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wifiEntryRequest");
            zzqVar2 = null;
        }
        if (zzqVar2.zzd()) {
            string = this.zzb.getString(R.string.add_network);
            Intrinsics.checkNotNull(string);
        } else {
            zzq zzqVar4 = this.zzf;
            if (zzqVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wifiEntryRequest");
                zzqVar4 = null;
            }
            string = zzqVar4.zzb();
        }
        zzn zznVar = this.zzd;
        if (zznVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewClient");
            zznVar = null;
        }
        zzq zzqVar5 = this.zzf;
        if (zzqVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wifiEntryRequest");
            zzqVar5 = null;
        }
        zzbax zzbaxVarZzc = zzqVar5.zzc();
        zzq zzqVar6 = this.zzf;
        if (zzqVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wifiEntryRequest");
        } else {
            zzqVar3 = zzqVar6;
        }
        zznVar.zzb(string, zzbaxVarZzc, zzqVar3.zzd());
        zzf();
    }

    public final void zzb(zzbax securityType) {
        Intrinsics.checkNotNullParameter(securityType, "securityType");
        this.zze = securityType;
        zzn zznVar = this.zzd;
        if (zznVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewClient");
            zznVar = null;
        }
        boolean z = false;
        if (securityType != zzbax.SECURITY_NONE && securityType != zzbax.SECURITY_OWE) {
            z = true;
        }
        zznVar.zze(z);
    }

    public final void zzc(String ssid, String password) {
        Intrinsics.checkNotNullParameter(ssid, "ssid");
        Intrinsics.checkNotNullParameter(password, "password");
        zzq zzqVar = this.zzf;
        zzn zznVar = null;
        if (zzqVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wifiEntryRequest");
            zzqVar = null;
        }
        if (!zzqVar.zzd()) {
            zzq zzqVar2 = this.zzf;
            if (zzqVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wifiEntryRequest");
                zzqVar2 = null;
            }
            ssid = zzqVar2.zzb();
        }
        zzbav zzbavVarZzb = zzbaw.zzb();
        zzbavVarZzb.zzb(ssid);
        zzbax zzbaxVar = this.zze;
        if (zzbaxVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("securityType");
            zzbaxVar = null;
        }
        zzbavVarZzb.zze(zzbaxVar);
        zzbavVarZzb.zzd(password);
        zzq zzqVar3 = this.zzf;
        if (zzqVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wifiEntryRequest");
            zzqVar3 = null;
        }
        zzbavVarZzb.zzc(zzqVar3.zzd());
        zzbaw zzbawVarZza = zzbavVarZzb.zza();
        zzbla zzblaVar = this.zzc;
        zzq zzqVar4 = this.zzf;
        if (zzqVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wifiEntryRequest");
            zzqVar4 = null;
        }
        String strZza = zzqVar4.zza();
        byte[] bArrZza = zzbawVarZza.zza();
        Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
        zzbla.zzb(zzblaVar, strZza, "/wifi/wifi_add_network", bArrZza, null, 8, null);
        zzn zznVar2 = this.zzd;
        if (zznVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewClient");
        } else {
            zznVar = zznVar2;
        }
        zznVar.zzf();
    }

    public final void zzd() {
        zzq zzqVar = this.zzf;
        zzn zznVar = null;
        if (zzqVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wifiEntryRequest");
            zzqVar = null;
        }
        zzbla.zzb(this.zzc, zzqVar.zza(), "/wifi/wifi_request_cancelled", null, null, 12, null);
        zzn zznVar2 = this.zzd;
        if (zznVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewClient");
        } else {
            zznVar = zznVar2;
        }
        zznVar.zzf();
    }

    public final void zze() {
        zzn zznVar = this.zzd;
        zzq zzqVar = null;
        if (zznVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewClient");
            zznVar = null;
        }
        zzq zzqVar2 = this.zzf;
        if (zzqVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wifiEntryRequest");
            zzqVar2 = null;
        }
        String strZzb = zzqVar2.zzb();
        zzq zzqVar3 = this.zzf;
        if (zzqVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wifiEntryRequest");
        } else {
            zzqVar = zzqVar3;
        }
        zznVar.zzb(strZzb, zzqVar.zzc(), false);
        zzf();
    }
}
