package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.connectionparams.ConnectionParams;
import com.google.android.libraries.wear.companion.init.configuration.DeviceExperience;
import com.google.android.libraries.wear.companion.setup.model.CompanionDeviceData;
import com.google.android.libraries.wear.companion.setup.model.ConnectionUserType;
import com.google.android.libraries.wear.companion.setup.steps.factory.SetupState;
import com.google.common.collect.ImmutableList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes3.dex */
public interface zzgzz extends SetupState {
    @Override // com.google.android.libraries.wear.companion.setup.steps.factory.SetupState
    ConnectionUserType getConnectionUserType();

    @Override // com.google.android.libraries.wear.companion.setup.steps.factory.SetupState
    boolean isPhoneSwitching();

    boolean zzA();

    void zzB(boolean z);

    MutableStateFlow zzC();

    ConnectionParams zzD();

    void zzE(ConnectionParams connectionParams);

    boolean zzF();

    void zzG(boolean z);

    boolean zzH();

    void zzI(boolean z);

    boolean zzJ();

    void zzK(boolean z);

    boolean zzL();

    void zzM(boolean z);

    boolean zzN();

    void zzO(boolean z);

    boolean zzP();

    void zzQ(boolean z);

    boolean zzR();

    void zzS(boolean z);

    boolean zzT();

    boolean zzV();

    void zzW(boolean z);

    ImmutableList zzX();

    void zzY(ImmutableList immutableList);

    long zzZ();

    void zza(boolean z);

    void zzaa(long j);

    ImmutableList zzab();

    void zzac(ImmutableList immutableList);

    long zzad();

    void zzae(long j);

    Object zzaf(Continuation continuation);

    Object zzag(zzbyb zzbybVar, Continuation continuation);

    void zzah();

    String zzai();

    void zzaj(DeviceExperience deviceExperience);

    zzbzc zzao();

    void zzap(zzbzc zzbzcVar);

    default zzhxk zzaq() {
        zzhxk zzhxkVarZzd = zzd();
        if (zzhxkVarZzd != null) {
            return zzhxkVarZzd;
        }
        throw new IllegalStateException("Watch object should be available post connect");
    }

    zzgzy zzb();

    void zzc(zzgzy zzgzyVar);

    zzhxk zzd();

    void zze(zzhxk zzhxkVar);

    boolean zzf();

    void zzg(boolean z);

    CompanionDeviceData.EmulatorData zzh();

    void zzi(CompanionDeviceData.EmulatorData emulatorData);

    boolean zzj();

    void zzk(boolean z);

    List zzl();

    void zzm(List list);

    boolean zzn();

    void zzo(boolean z);

    void zzp(ConnectionUserType connectionUserType);

    boolean zzq();

    void zzr(boolean z);

    boolean zzs();

    void zzt(boolean z);

    boolean zzu();

    void zzv(boolean z);

    boolean zzw();

    void zzx(boolean z);

    boolean zzy();

    void zzz(boolean z);
}
