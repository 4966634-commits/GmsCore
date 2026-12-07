package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothDevice;
import android.os.Bundle;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.EmulatorData;
import com.google.android.libraries.wear.companion.setup.SetupApi;
import com.google.android.libraries.wear.companion.setup.SetupEngine;
import com.google.android.libraries.wear.companion.setup.SetupEngineBuilder;
import com.google.android.libraries.wear.companion.setup.StepType;
import com.google.android.libraries.wear.companion.setup.model.CompanionDeviceData;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgke implements SetupApi {
    public static final zzgjf zza = new zzgjf(null);
    private static final zzdbp zzp = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[API]");
    private final zzhac zzb;
    private final com.google.android.libraries.wear.companion.setup.status.impl.zzg zzc;
    private final zzgnx zzd;
    private final zzjxg zze;
    private final zzgzz zzf;
    private final zzfyj zzg;
    private final com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzh;
    private final zzgfy zzi;
    private final zzhxi zzj;
    private final zzbpj zzk;
    private final zzcgs zzl;
    private final zzbpg zzm;
    private zzgnl zzn;
    private final ValueStream zzo;
    private final zzbhg zzq;
    private final zzdrl zzr;

    public zzgke(zzhac stepFactory, com.google.android.libraries.wear.companion.setup.status.impl.zzg setupStatusModel, zzgnx setupLogger, zzjxg stepChangedListenersProvider, zzgzz setupStateInternal, zzfyj rowLe, zzbhg clock, com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb watchSetupStatusModel, zzdrl featureFlags, zzgfy setupChannelController, zzhxi watchApiInternal, zzbpj eventLogger, zzcgs chinaPersistentServiceStarter) {
        Intrinsics.checkNotNullParameter(stepFactory, "stepFactory");
        Intrinsics.checkNotNullParameter(setupStatusModel, "setupStatusModel");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(stepChangedListenersProvider, "stepChangedListenersProvider");
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(rowLe, "rowLe");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(watchSetupStatusModel, "watchSetupStatusModel");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(setupChannelController, "setupChannelController");
        Intrinsics.checkNotNullParameter(watchApiInternal, "watchApiInternal");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(chinaPersistentServiceStarter, "chinaPersistentServiceStarter");
        this.zzb = stepFactory;
        this.zzc = setupStatusModel;
        this.zzd = setupLogger;
        this.zze = stepChangedListenersProvider;
        this.zzf = setupStateInternal;
        this.zzg = rowLe;
        this.zzq = clock;
        this.zzh = watchSetupStatusModel;
        this.zzr = featureFlags;
        this.zzi = setupChannelController;
        this.zzj = watchApiInternal;
        this.zzk = eventLogger;
        this.zzl = chinaPersistentServiceStarter;
        zzbpg zzbpgVar = new zzbpg(null);
        this.zzm = zzbpgVar;
        this.zzo = zzbpgVar.zzc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzp(int i) {
        return (i == 1 || i == 0) ? false : true;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupApi
    public final SetupEngineBuilder createSetupEngineBuilder() {
        zzp.zzi(zzgjj.zza);
        zzgkd zzgkdVar = new zzgkd(this, null, null, false, 7, null);
        Set setZzb = ((zzjsv) this.zze).zzb();
        Intrinsics.checkNotNullExpressionValue(setZzb, "get(...)");
        return zzgkdVar.zza(setZzb);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupApi
    public final SetupEngine createWatchEmulatorSetupEngine() {
        zzp.zzi(zzgjk.zza);
        List<StepType> listZzg = zzgnn.zza.zzg();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzg, 10));
        for (StepType stepType : listZzg) {
            arrayList.add(new zzgnv(this.zzb.zza(stepType), stepType.getZza()));
        }
        zzgnl zzgnlVar = new zzgnl(arrayList, null, this.zzc, null, null, null, this.zzd, null, false, false, false, false, null, null, false, this.zzq, null, null, null, null, null, false, 0L, 0L, 16744378, null);
        zzgnlVar.zzc();
        return zzgnlVar;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupApi
    public final SetupEngine getCurrentEngine() {
        zzgnl zzgnlVar = this.zzn;
        if (zzgnlVar != null && zzgnlVar.zzb().zzd()) {
            zzp.zze(zzgjm.zza);
            this.zzn = null;
        }
        return this.zzn;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupApi
    public final ValueStream<zzgnl> getLastCreatedEngine() {
        return this.zzo;
    }

    public final String toString() {
        zzgnl zzgnlVar = this.zzn;
        StringBuilder sb = new StringBuilder(String.valueOf(zzgnlVar).length() + 10);
        sb.append("SetupApi(");
        sb.append(zzgnlVar);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupApi
    public final SetupEngineBuilder createSetupEngineBuilder(BluetoothDevice watch) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        Intrinsics.checkNotNullParameter(watch, "watch");
        zzp.zzi(new zzgji(watch, false));
        zzgkd zzgkdVar = new zzgkd(this, zzbzd.zza(watch), null, false, 2, null);
        Set setZzb = ((zzjsv) this.zze).zzb();
        Intrinsics.checkNotNullExpressionValue(setZzb, "get(...)");
        return zzgkdVar.zza(setZzb);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupApi
    public final SetupEngine createWatchEmulatorSetupEngine(final EmulatorData emulatorData) {
        Intrinsics.checkNotNullParameter(emulatorData, "emulatorData");
        zzp.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgjl
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzgjf zzgjfVar = zzgke.zza;
                EmulatorData emulatorData2 = emulatorData;
                String name = emulatorData2.getName();
                String zzc = emulatorData2.getZzc();
                StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 33 + zzc.length() + 1);
                sb.append("createWatchEmulatorSetupEngine(");
                sb.append(name);
                sb.append(Consistents.SPLIT_DOS);
                sb.append(zzc);
                sb.append(")");
                return sb.toString();
            }
        });
        List<StepType> listZzg = zzgnn.zza.zzg();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzg, 10));
        for (StepType stepType : listZzg) {
            arrayList.add(new zzgnv(this.zzb.zza(stepType), stepType.getZza()));
        }
        zzgnl zzgnlVar = new zzgnl(arrayList, this.zzf, this.zzc, null, null, null, this.zzd, new CompanionDeviceData.EmulatorData(emulatorData.getIdentifier(), emulatorData.getName()), false, false, false, false, null, null, false, this.zzq, null, null, null, null, null, false, 0L, 0L, 16744248, null);
        zzgnlVar.zzc();
        return zzgnlVar;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupApi
    public final SetupEngineBuilder createSetupEngineBuilder(BluetoothDevice watch, boolean z) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        zzp.zzi(new zzgji(watch, z));
        zzgkd zzgkdVar = new zzgkd(this, zzbzd.zza(watch), null, z, 2, null);
        Set setZzb = ((zzjsv) this.zze).zzb();
        Intrinsics.checkNotNullExpressionValue(setZzb, "get(...)");
        return zzgkdVar.zza(setZzb);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupApi
    public final SetupEngineBuilder createSetupEngineBuilder(final Bundle extras) {
        zzbzc zzbzcVar;
        zzgzy zzgzyVar;
        Intrinsics.checkNotNullParameter(extras, "extras");
        zzdbp zzdbpVar = zzp;
        zzdbpVar.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgjg
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzgjf zzgjfVar = zzgke.zza;
                Bundle bundle = extras;
                StringBuilder sb = new StringBuilder(String.valueOf(bundle).length() + 26);
                sb.append("createSetupEngineBuilder(");
                sb.append(bundle);
                sb.append(")");
                return sb.toString();
            }
        });
        final String string = extras.getString("com.google.android.gms.nearby.discovery.fastpair.MODEL_ID");
        final zzbzc zzbzcVarZzb = zzbzd.zzb(extras, "android.bluetooth.device.extra.DEVICE");
        if (zzbzcVarZzb == null || string == null) {
            zzbzcVar = null;
            zzgzyVar = null;
        } else {
            final boolean zZzp = zzp(extras.getInt("com.google.android.gms.nearby.discovery.fastpair.EXTRA_BOND_RESULT"));
            final byte[] byteArray = extras.getByteArray("com.google.android.gms.nearby.discovery.EXTRA_FAST_PAIR_MANUFACTURER_SPECIFIC_DATA");
            zzgzy zzgzyVar2 = new zzgzy(string, zZzp, byteArray);
            zzdbpVar.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgjh
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzgjf zzgjfVar = zzgke.zza;
                    zzbzc zzbzcVar2 = zzbzcVarZzb;
                    int length = zzbzcVar2.zza().toString().length();
                    boolean z = zZzp;
                    int length2 = String.valueOf(z).length();
                    byte[] bArr = byteArray;
                    int length3 = String.valueOf(bArr).length();
                    String str = string;
                    StringBuilder sb = new StringBuilder(length + 32 + str.length() + 17 + length2 + 16 + length3 + 1);
                    sb.append("Device to setup: ");
                    sb.append(zzbzcVar2);
                    sb.append(". FP Model ID: ");
                    sb.append(str);
                    sb.append(". Needs pairing: ");
                    sb.append(z);
                    sb.append(". Pairing data: ");
                    sb.append(bArr);
                    sb.append(".");
                    return sb.toString();
                }
            });
            zzbzcVar = zzbzcVarZzb;
            zzgzyVar = zzgzyVar2;
        }
        zzgkd zzgkdVar = new zzgkd(this, zzbzcVar, zzgzyVar, false, 4, null);
        Set setZzb = ((zzjsv) this.zze).zzb();
        Intrinsics.checkNotNullExpressionValue(setZzb, "get(...)");
        return zzgkdVar.zza(setZzb);
    }
}
