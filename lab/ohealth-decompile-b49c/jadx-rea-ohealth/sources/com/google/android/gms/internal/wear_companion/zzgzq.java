package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import androidx.annotation.GuardedBy;
import androidx.datastore.core.DataStore;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.connectionparams.ConnectionParams;
import com.google.android.libraries.wear.companion.init.configuration.DeviceExperience;
import com.google.android.libraries.wear.companion.setup.model.CompanionDeviceData;
import com.google.android.libraries.wear.companion.setup.model.ConnectionUserType;
import com.google.android.libraries.wear.companion.setup.model.UserType;
import com.google.android.libraries.wear.companion.wificonnection.common.ConnectedWifiSyncingState;
import com.google.common.collect.ImmutableList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes3.dex */
public final class zzgzq implements zzgzz {
    public static final /* synthetic */ int zzb = 0;
    private final zzbpe zzA;
    private final SingleValueStream zzB;
    private final ReadWriteProperty zzC;
    private final ReadWriteProperty zzD;
    private final ReadWriteProperty zzE;
    private final ReadWriteProperty zzF;
    private final ReadWriteProperty zzG;
    private final ReadWriteProperty zzH;
    private final ReadWriteProperty zzI;
    private final ReadWriteProperty zzJ;
    private final ReadWriteProperty zzK;
    private final ReadWriteProperty zzL;
    private final Object zzM;

    @GuardedBy("lock")
    private Deferred zzN;
    private final zzhxs zzP;
    private final zzdrl zzQ;
    private zzbzc zzR;
    private final BluetoothAdapter zzd;
    private final DataStore zze;
    private final CoroutineDispatcher zzf;
    private boolean zzg;
    private zzgzy zzh;
    private zzhxk zzi;
    private boolean zzj;
    private CompanionDeviceData.EmulatorData zzk;
    private boolean zzl;
    private List zzm;
    private boolean zzn;
    private ConnectionUserType zzo;
    private boolean zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private boolean zzt;
    private boolean zzu;
    private MutableStateFlow zzv;
    private ConnectionParams zzw;
    private boolean zzx;
    private boolean zzy;
    private boolean zzz;
    static final /* synthetic */ KProperty[] zza = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(zzgzq.class, "isAccountTransferred", "isAccountTransferred()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(zzgzq.class, "supervisedAccountTransferred", "getSupervisedAccountTransferred()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(zzgzq.class, "isLockScreenConfigured", "isLockScreenConfigured()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(zzgzq.class, "hasDayZeroOtaSucceeded", "getHasDayZeroOtaSucceeded()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(zzgzq.class, "hasPaySetupSucceeded", "getHasPaySetupSucceeded()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(zzgzq.class, "hasPlayAppInstallSucceeded", "getHasPlayAppInstallSucceeded()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(zzgzq.class, "setupCapabilities", "getSetupCapabilities()Lcom/google/common/collect/ImmutableList;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(zzgzq.class, "restoreStartTimeMs", "getRestoreStartTimeMs()J", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(zzgzq.class, "preloadedAssistants", "getPreloadedAssistants()Lcom/google/common/collect/ImmutableList;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(zzgzq.class, "originalSessionStartTimeMs", "getOriginalSessionStartTimeMs()J", 0))};
    private static final zzgze zzc = new zzgze(null);
    private static final zzdbp zzO = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[SetupState]");

    public zzgzq(zzhxs watchPrefs, BluetoothAdapter bluetoothAdapter, DataStore setupStateStore, zzdrl featureFlags, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(watchPrefs, "watchPrefs");
        Intrinsics.checkNotNullParameter(bluetoothAdapter, "bluetoothAdapter");
        Intrinsics.checkNotNullParameter(setupStateStore, "setupStateStore");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zzP = watchPrefs;
        this.zzd = bluetoothAdapter;
        this.zze = setupStateStore;
        this.zzQ = featureFlags;
        this.zzf = mainDispatcher;
        this.zzl = true;
        this.zzm = CollectionsKt.emptyList();
        this.zzo = ConnectionUserType.Default.INSTANCE;
        this.zzv = StateFlowKt.MutableStateFlow(ConnectedWifiSyncingState.NOT_STARTED);
        this.zzx = true;
        zzbpe zzbpeVar = new zzbpe(null);
        this.zzA = zzbpeVar;
        this.zzB = zzbpeVar.zzc();
        Boolean bool = Boolean.FALSE;
        this.zzC = zzar(bool);
        this.zzD = zzar(bool);
        this.zzE = zzar(bool);
        this.zzF = zzar(bool);
        this.zzG = zzar(bool);
        this.zzH = zzar(bool);
        this.zzI = zzar(ImmutableList.of());
        this.zzJ = zzar(0L);
        this.zzK = zzar(ImmutableList.of());
        this.zzL = zzar(0L);
        this.zzM = new Object();
    }

    public static final /* synthetic */ void zzan(zzgzq zzgzqVar) {
        if (zzgzqVar.zzas()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzgzqVar.zzf), null, null, new zzgzp(zzgzqVar, null), 3, null);
        }
    }

    private final ReadWriteProperty zzar(Object obj) {
        Delegates delegates = Delegates.INSTANCE;
        return new zzgzk(obj, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzas() {
        Boolean boolValueOf;
        zzbzc zzbzcVarZzao = zzao();
        if ((zzbzcVarZzao != null ? zzbzcVarZzao.zza() : null) == null) {
            zzO.zzk(zzgzh.zza);
            return false;
        }
        synchronized (this.zzM) {
            try {
                if (this.zzu && this.zzN == null) {
                    final String str = "Try to write data from a resumed setup flow before loading, which may erase existing persisted data";
                    zzO.zzd(new IllegalStateException("Try to write data from a resumed setup flow before loading, which may erase existing persisted data"), new Function0(str) { // from class: com.google.android.gms.internal.wear_companion.zzgzg
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Object invoke() {
                            int i = zzgzq.zzb;
                            return "Try to write data from a resumed setup flow before loading, which may erase existing persisted data";
                        }
                    });
                }
                Deferred deferred = this.zzN;
                boolValueOf = deferred != null ? Boolean.valueOf(deferred.isActive()) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return true;
        }
        zzO.zzg(zzgzf.zza);
        return false;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz, com.google.android.libraries.wear.companion.setup.steps.factory.SetupState
    public final ConnectionUserType getConnectionUserType() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.factory.SetupState
    public final SingleValueStream<DeviceExperience> getDeviceSetupExperience() {
        return this.zzB;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz, com.google.android.libraries.wear.companion.setup.steps.factory.SetupState
    public final boolean isPhoneSwitching() {
        return this.zzg;
    }

    public final String toString() {
        String strZzai = zzai();
        StringBuilder sb = new StringBuilder(strZzai.length() + 12);
        sb.append("SetupState(");
        sb.append(strZzai);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzA() {
        return this.zzu;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzB(boolean z) {
        this.zzu = z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final MutableStateFlow zzC() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final ConnectionParams zzD() {
        return this.zzw;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzE(ConnectionParams connectionParams) {
        this.zzw = connectionParams;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzF() {
        return this.zzx;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzG(boolean z) {
        this.zzx = z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzH() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzI(boolean z) {
        this.zzy = true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzJ() {
        return this.zzz;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzK(boolean z) {
        this.zzz = true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzL() {
        return ((Boolean) this.zzC.getValue(this, zza[0])).booleanValue();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzM(boolean z) {
        this.zzC.setValue(this, zza[0], Boolean.valueOf(z));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzN() {
        return ((Boolean) this.zzD.getValue(this, zza[1])).booleanValue();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzO(boolean z) {
        this.zzD.setValue(this, zza[1], Boolean.valueOf(z));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzP() {
        return ((Boolean) this.zzE.getValue(this, zza[2])).booleanValue();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzQ(boolean z) {
        this.zzE.setValue(this, zza[2], Boolean.valueOf(z));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzR() {
        return ((Boolean) this.zzF.getValue(this, zza[3])).booleanValue();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzS(boolean z) {
        this.zzF.setValue(this, zza[3], Boolean.valueOf(z));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzT() {
        return ((Boolean) this.zzG.getValue(this, zza[4])).booleanValue();
    }

    public final void zzU(boolean z) {
        this.zzG.setValue(this, zza[4], Boolean.valueOf(z));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzV() {
        return ((Boolean) this.zzH.getValue(this, zza[5])).booleanValue();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzW(boolean z) {
        this.zzH.setValue(this, zza[5], Boolean.valueOf(z));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final ImmutableList zzX() {
        Object value = this.zzI.getValue(this, zza[6]);
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImmutableList) value;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzY(ImmutableList immutableList) {
        Intrinsics.checkNotNullParameter(immutableList, "<set-?>");
        this.zzI.setValue(this, zza[6], immutableList);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final long zzZ() {
        return ((Number) this.zzJ.getValue(this, zza[7])).longValue();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zza(boolean z) {
        this.zzg = z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzaa(long j) {
        this.zzJ.setValue(this, zza[7], Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final ImmutableList zzab() {
        Object value = this.zzK.getValue(this, zza[8]);
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImmutableList) value;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzac(ImmutableList immutableList) {
        Intrinsics.checkNotNullParameter(immutableList, "<set-?>");
        this.zzK.setValue(this, zza[8], immutableList);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final long zzad() {
        return ((Number) this.zzL.getValue(this, zza[9])).longValue();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzae(long j) {
        this.zzL.setValue(this, zza[9], Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final Object zzaf(Continuation continuation) {
        Deferred deferredAsync$default;
        synchronized (this.zzM) {
            try {
                Deferred deferred = this.zzN;
                if (deferred != null && deferred.isActive()) {
                    throw new IllegalStateException("Already loading data from DataStore");
                }
                zzbzc zzbzcVarZzao = zzao();
                zzbyb zzbybVarZza = zzbzcVarZzao != null ? zzbzcVarZzao.zza() : null;
                if (zzbybVarZza == null) {
                    throw new IllegalStateException("Cannot load data for null MAC address");
                }
                deferredAsync$default = BuildersKt__Builders_commonKt.async$default(CoroutineScopeKt.CoroutineScope(this.zzf), null, null, new zzgzn(this, zzbybVarZza, null), 3, null);
                this.zzN = deferredAsync$default;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objAwait = deferredAsync$default.await(continuation);
        return objAwait == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final Object zzag(zzbyb zzbybVar, Continuation continuation) {
        Object objUpdateData = this.zze.updateData(new zzgzj(zzbybVar, null), continuation);
        return objUpdateData == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateData : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzah() {
        synchronized (this.zzM) {
            try {
                Deferred deferred = this.zzN;
                if (deferred != null) {
                    JobKt__JobKt.cancel$default(deferred, "reset", null, 2, null);
                }
                this.zzN = null;
                zzap(null);
                this.zzh = null;
                this.zzi = null;
                this.zzj = false;
                this.zzk = null;
                this.zzl = true;
                zzM(false);
                zzO(false);
                zzm(CollectionsKt.emptyList());
                this.zzn = false;
                this.zzg = false;
                ImmutableList immutableListOf = ImmutableList.of();
                Intrinsics.checkNotNullExpressionValue(immutableListOf, "of(...)");
                zzY(immutableListOf);
                this.zzp = false;
                this.zzq = false;
                zzQ(false);
                this.zzr = false;
                this.zzs = false;
                this.zzw = null;
                ImmutableList immutableListOf2 = ImmutableList.of();
                Intrinsics.checkNotNullExpressionValue(immutableListOf2, "of(...)");
                zzac(immutableListOf2);
                this.zzx = true;
                this.zzt = false;
                MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(ConnectedWifiSyncingState.NOT_STARTED);
                Intrinsics.checkNotNullParameter(MutableStateFlow, "<set-?>");
                this.zzv = MutableStateFlow;
                zzS(false);
                this.zzy = false;
                this.zzu = false;
                zzU(false);
                zzW(false);
                this.zzz = false;
                zzae(0L);
                zzaa(0L);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final String zzai() {
        String str;
        String str2 = true != this.zzg ? "OOBE" : "PS";
        UserType zza2 = this.zzo.getZza();
        UserType userType = UserType.SUPERVISED_CHILD;
        int i = zzgzi.zza[this.zzo.getZzb().ordinal()];
        if (i == 1) {
            str = "TETH";
        } else if (i == 2) {
            str = "UNTETH";
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "REST";
        }
        String strZza = this.zzP.zza();
        String str3 = true != this.zzu ? "NEW" : "RSM";
        int length = str2.length() + 1 + str3.length() + 1;
        String str4 = zza2 == userType ? "SUPR" : "STD";
        StringBuilder sb = new StringBuilder(length + str4.length() + 1 + str.length() + 1 + String.valueOf(strZza).length());
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        sb.append("|");
        sb.append(str4);
        sb.append("|");
        sb.append(str);
        sb.append("|");
        sb.append(strZza);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzaj(DeviceExperience deviceExperience) {
        Intrinsics.checkNotNullParameter(deviceExperience, "deviceExperience");
        this.zzA.zzb(DeviceExperience.DEFAULT);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final zzbzc zzao() {
        zzbzc zzbzcVarZza;
        zzbzc zzbzcVar = this.zzR;
        if (zzbzcVar != null) {
            return zzbzcVar;
        }
        String strZza = this.zzP.zza();
        if (strZza != null) {
            BluetoothDevice remoteDevice = this.zzd.getRemoteDevice(strZza);
            Intrinsics.checkNotNullExpressionValue(remoteDevice, "getRemoteDevice(...)");
            zzbzcVarZza = zzbzd.zza(remoteDevice);
        } else {
            zzbzcVarZza = null;
        }
        this.zzR = zzbzcVarZza;
        return zzbzcVarZza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzap(zzbzc zzbzcVar) {
        this.zzP.zzb(zzbzcVar != null ? zzbzcVar.zza().zza() : null);
        this.zzR = zzbzcVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final zzgzy zzb() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzc(zzgzy zzgzyVar) {
        this.zzh = zzgzyVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final zzhxk zzd() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zze(zzhxk zzhxkVar) {
        this.zzi = zzhxkVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzf() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzg(boolean z) {
        this.zzj = z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final CompanionDeviceData.EmulatorData zzh() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzi(CompanionDeviceData.EmulatorData emulatorData) {
        this.zzk = emulatorData;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzj() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzk(boolean z) {
        this.zzl = false;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final List zzl() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzm(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.zzm = list;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzn() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzo(boolean z) {
        this.zzn = z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzp(ConnectionUserType connectionUserType) {
        Intrinsics.checkNotNullParameter(connectionUserType, "<set-?>");
        this.zzo = connectionUserType;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzq() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzr(boolean z) {
        this.zzp = true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzs() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzt(boolean z) {
        this.zzq = true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzu() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzv(boolean z) {
        this.zzr = z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzw() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzx(boolean z) {
        this.zzs = z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final boolean zzy() {
        return this.zzt;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgzz
    public final void zzz(boolean z) {
        this.zzt = true;
    }
}
