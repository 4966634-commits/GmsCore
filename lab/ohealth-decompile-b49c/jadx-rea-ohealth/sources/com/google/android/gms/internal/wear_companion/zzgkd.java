package com.google.android.gms.internal.wear_companion;

import android.os.Bundle;
import com.google.android.libraries.wear.companion.connectionparams.ConnectionParams;
import com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep;
import com.google.android.libraries.wear.companion.setup.SetupEngine;
import com.google.android.libraries.wear.companion.setup.SetupEngineBuilder;
import com.google.android.libraries.wear.companion.setup.StepType;
import com.google.android.libraries.wear.companion.setup.model.CompanionDeviceData;
import com.google.android.libraries.wear.companion.setup.model.ConnectionUserType;
import com.google.android.libraries.wear.companion.setup.steps.factory.SetupState;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzgkd implements SetupEngineBuilder {
    final /* synthetic */ zzgke zza;
    private zzgzy zzb;
    private boolean zzc;
    private boolean zzd;
    private final Map zze;
    private zzgjc zzf;
    private final List zzg;
    private boolean zzh;
    private ConnectionParams zzi;
    private boolean zzj;
    private boolean zzk;
    private ConnectionUserType zzl;
    private CompanionDeviceData.EmulatorData zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private long zzq;
    private long zzr;
    private zzbzc zzs;

    public /* synthetic */ zzgkd(zzgke zzgkeVar, zzbzc zzbzcVar, zzgzy zzgzyVar, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = zzgkeVar;
        this.zzs = 1 == (i & 1) ? null : zzbzcVar;
        this.zzb = (i & 2) != 0 ? null : zzgzyVar;
        this.zzc = ((i & 4) == 0) & z;
        this.zze = new LinkedHashMap();
        this.zzg = new ArrayList();
        this.zzk = true;
        this.zzl = ConnectionUserType.Default.INSTANCE;
        SetupEngine.Companion companion = SetupEngine.INSTANCE;
        this.zzq = companion.getDEFAULT_HEARTBEAT_INTERVAL_MILLIS();
        this.zzr = companion.getDEFAULT_HEARTBEAT_TIMEOUT_MILLIS();
    }

    public static /* synthetic */ String zze(zzgkd zzgkdVar, zzgke zzgkeVar) {
        String peerId;
        zzhxk zzhxkVarZzh;
        zzbzc zzbzcVar = zzgkdVar.zzs;
        zzbyb zzbybVarZza = zzbzcVar != null ? zzbzcVar.zza() : null;
        if (zzbybVarZza == null || (zzhxkVarZzh = zzgkeVar.zzj.zzh(zzbybVarZza, false)) == null || (peerId = zzhxkVarZzh.getPeerId()) == null) {
            peerId = "new watch";
        }
        String str = true != zzgkdVar.zzp ? ImageElement.CONTENT_TYPE_NORMAL : "resumed";
        StringBuilder sb = new StringBuilder(String.valueOf(zzbybVarZza).length() + 12 + str.length() + 11 + peerId.length());
        sb.append("[");
        sb.append(zzbybVarZza);
        sb.append("] Building ");
        sb.append(str);
        sb.append(" setup for ");
        sb.append(peerId);
        return sb.toString();
    }

    private final boolean zzf() {
        return zzgps.zza(this.zza.zzr, this.zzl, Boolean.valueOf(this.zzc));
    }

    private final void zzg(List list, boolean z) {
        int i;
        CollectionsKt.removeAll(list, (Function1) zzgjv.zza);
        if (z) {
            return;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = -1;
            if (!it.hasNext()) {
                i3 = -1;
                break;
            } else if (((zzgnv) it.next()).zza() instanceof GoogleAccountsSetupStep) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 != -1) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((zzgnv) it2.next()).zza() instanceof zzhob) {
                    i = i2;
                    break;
                }
                i2++;
            }
            list.remove(i);
            list.add(i3, zzh(StepType.TERMS_OF_SERVICE));
        }
    }

    private final zzgnv zzh(StepType stepType) {
        return new zzgnv(this.zza.zzb.zza(stepType), stepType.getZza());
    }

    private final List zzi(StepType stepType) {
        List list = (List) this.zze.get(stepType);
        return list == null ? CollectionsKt.emptyList() : list;
    }

    private final void zzj() {
        if (this.zzs != null) {
            Map map = this.zze;
            StepType stepType = StepType.LOCATION_PERMISSION;
            Collection collection = (Collection) map.get(stepType);
            if (collection != null && !collection.isEmpty()) {
                Object obj = map.get(stepType);
                StringBuilder sb = new StringBuilder(String.valueOf(obj).length() + 32 + String.valueOf(stepType).length() + 47);
                sb.append("Can not add custom steps ");
                sb.append(obj);
                sb.append(" after ");
                sb.append(stepType);
                sb.append(".  This step does not exist for this OOBE flow.");
                throw new IllegalStateException(sb.toString());
            }
            StepType stepType2 = StepType.DISCOVERY;
            Collection collection2 = (Collection) map.get(stepType2);
            if (collection2 != null && !collection2.isEmpty()) {
                Object obj2 = map.get(stepType2);
                StringBuilder sb2 = new StringBuilder(String.valueOf(obj2).length() + 32 + String.valueOf(stepType2).length() + 47);
                sb2.append("Can not add custom steps ");
                sb2.append(obj2);
                sb2.append(" after ");
                sb2.append(stepType2);
                sb2.append(".  This step does not exist for this OOBE flow.");
                throw new IllegalStateException(sb2.toString());
            }
            StepType stepType3 = StepType.PAIRING;
            Collection collection3 = (Collection) map.get(stepType3);
            if (collection3 != null && !collection3.isEmpty()) {
                Object obj3 = map.get(stepType3);
                StringBuilder sb3 = new StringBuilder(String.valueOf(obj3).length() + 32 + String.valueOf(stepType3).length() + 47);
                sb3.append("Can not add custom steps ");
                sb3.append(obj3);
                sb3.append(" after ");
                sb3.append(stepType3);
                sb3.append(".  This step does not exist for this OOBE flow.");
                throw new IllegalStateException(sb3.toString());
            }
        }
        if (this.zzo) {
            Map map2 = this.zze;
            ArrayList<zzgjc> arrayList = new ArrayList();
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList, (Iterable) ((Map.Entry) it.next()).getValue());
            }
            if (arrayList.isEmpty()) {
                return;
            }
            for (zzgjc zzgjcVar : arrayList) {
                if ((zzgjcVar instanceof zzgje) && ((zzgje) zzgjcVar).zza() == StepType.SECONDARY_TERMS_OF_SERVICE) {
                    throw new IllegalStateException("Can not add SECONDARY_TERMS_OF_SERVICE step if moveTosAfterAccountTransfer builder method is set.");
                }
            }
        }
    }

    private final boolean zzk(zzgjd zzgjdVar, List list, StepType stepType, int i) {
        if (!(zzgjdVar.zza().zza() instanceof zzhle)) {
            return false;
        }
        CollectionsKt.removeAll(list, (Function1) zzgjr.zza);
        boolean z = this.zzo;
        if (z) {
            if (stepType != StepType.GOOGLE_ACCOUNTS || i != 0) {
                throw new IllegalStateException("Custom terms of service must be the first custom step added to GOOGLE_ACCOUNTS step type if moveTosAfterAccountTransfer builder flag is set");
            }
            i = 0;
        }
        if (z) {
            return true;
        }
        if (stepType == StepType.TERMS_OF_SERVICE && i == 0) {
            return true;
        }
        throw new IllegalStateException("Custom terms of service must be the first custom step added to TERMS_OF_SERVICE step type unless moveTosAfterAccountTransfer builder flag is set");
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngineBuilder.StepsBuilder addAfter(StepType stepType) {
        Intrinsics.checkNotNullParameter(stepType, "stepType");
        return new zzgkc(this, stepType);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngine build() {
        List listZzc;
        boolean z;
        boolean z2;
        int iIntValue;
        boolean z3;
        List listZzb;
        zzgke.zzp.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgjn
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzgkd zzgkdVar = this.zza;
                new StringBuilder(zzgkdVar.toString().length() + 17);
                zzgkdVar.toString();
                return "Building engine: ".concat(zzgkdVar.toString());
            }
        });
        if (this.zzc) {
            if (!Intrinsics.areEqual(this.zzl, ConnectionUserType.TetheredChild.INSTANCE) && !Intrinsics.areEqual(this.zzl, ConnectionUserType.Default.INSTANCE)) {
                ConnectionUserType connectionUserType = this.zzl;
                StringBuilder sb = new StringBuilder(String.valueOf(connectionUserType).length() + 54);
                sb.append("ConnectionUserType: ");
                sb.append(connectionUserType);
                sb.append(" does not support phone switching.");
                throw new IllegalStateException(sb.toString());
            }
            if (this.zzn) {
                throw new IllegalStateException("Emulator setup does not support phone switching.");
            }
            if (this.zzp) {
                throw new IllegalStateException("Cannot resume phone switching setup flow.");
            }
        }
        if (this.zzn && this.zzs != null) {
            throw new IllegalStateException("Can not set companion device to watch and set pairWithEmulator.");
        }
        if (this.zzi != null && com.google.android.libraries.wear.companion.setup.model.zzb.zzb(this.zzl)) {
            throw new IllegalStateException("Missing connection params for tethered case.");
        }
        if (this.zzp) {
            if (!com.google.android.libraries.wear.companion.setup.model.zzb.zzb(this.zzl)) {
                throw new IllegalStateException("Cannot resume non tethered setup flow.");
            }
            if (this.zzs == null) {
                throw new IllegalStateException("Cannot resume setup flow without a watch's Bluetooth Device.");
            }
        }
        ArrayList<StepType> arrayList = new ArrayList();
        final zzgke zzgkeVar = this.zza;
        if (zzgkeVar.zzg.zza()) {
            arrayList.add(StepType.CHINA_PERSISTENT_SERVICE);
        }
        boolean z4 = true;
        if (this.zzs != null) {
            zzgzy zzgzyVar = this.zzb;
            if (zzgzyVar == null || !zzgzyVar.zzb()) {
                listZzc = zzgnn.zza.zze();
                z = true;
            } else {
                listZzc = zzgnn.zza.zzf();
                z = false;
            }
        } else {
            if (this.zzn) {
                listZzc = zzgnn.zza.zzg();
            } else if (this.zzh) {
                listZzc = zzgnn.zza.zzc();
            } else {
                listZzc = zzgnn.zza.zzd();
                z = true;
            }
            z = false;
        }
        arrayList.addAll(listZzc);
        zzgkeVar.zzg.zza();
        if (!this.zzn) {
            ConnectionUserType connectionUserType2 = this.zzl;
            if (Intrinsics.areEqual(connectionUserType2, ConnectionUserType.UntetheredChild.INSTANCE) || Intrinsics.areEqual(connectionUserType2, ConnectionUserType.TetheredChild.INSTANCE) || Intrinsics.areEqual(connectionUserType2, ConnectionUserType.RestrictedSupervisedChild.INSTANCE)) {
                listZzb = zzgnn.zza.zzb();
            } else {
                if (!Intrinsics.areEqual(connectionUserType2, ConnectionUserType.Default.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                zzgkeVar.zzg.zza();
                listZzb = zzgnn.zza.zza();
            }
            arrayList.addAll(listZzb);
        }
        final ArrayList arrayList2 = new ArrayList();
        Set mutableSet = CollectionsKt.toMutableSet(arrayList);
        zzj();
        boolean z5 = false;
        Object objLast = null;
        for (StepType stepType : arrayList) {
            arrayList2.add(zzh(stepType));
            if (zzf() && stepType == SetupEngine.INSTANCE.getLAST_CRITICAL_PHASE_STEP()) {
                objLast = CollectionsKt.last((List<? extends Object>) arrayList2);
            }
            int i = 0;
            for (Object obj : zzi(stepType)) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                zzgjc zzgjcVar = (zzgjc) obj;
                if (zzgjcVar instanceof zzgjd) {
                    zzgjd zzgjdVar = (zzgjd) zzgjcVar;
                    boolean zZzk = zzk(zzgjdVar, arrayList2, stepType, i);
                    if (z4 != z5) {
                        z5 = zZzk;
                    }
                    arrayList2.add(zzgjdVar.zza());
                } else {
                    if (!(zzgjcVar instanceof zzgje)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    final StepType stepTypeZza = ((zzgje) zzgjcVar).zza();
                    if (mutableSet.add(stepTypeZza)) {
                        arrayList2.add(zzh(stepTypeZza));
                    } else {
                        z3 = z4;
                        zzgke.zzp.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgjs
                            @Override // kotlin.jvm.functions.Function0
                            public final /* synthetic */ Object invoke() {
                                StepType stepType2 = stepTypeZza;
                                new StringBuilder(String.valueOf(stepType2).length() + 45);
                                Objects.toString(stepType2);
                                return "Duplicate custom step found: customStepType: ".concat(String.valueOf(stepType2));
                            }
                        });
                        if (!zzf() && Intrinsics.areEqual(zzgjcVar, this.zzf)) {
                            objLast = CollectionsKt.last((List<? extends Object>) arrayList2);
                        }
                        i = i2;
                        z4 = z3;
                    }
                }
                z3 = z4;
                if (!zzf()) {
                }
                i = i2;
                z4 = z3;
            }
        }
        if (this.zzo) {
            zzg(arrayList2, z5);
        }
        int iIndexOf = CollectionsKt.indexOf((List<? extends Object>) arrayList2, objLast);
        final Integer numValueOf = Integer.valueOf(iIndexOf);
        if (zzf()) {
            zzgke.zzp.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgjw
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzgkd.zze(this.zza, zzgkeVar);
                }
            });
            z2 = this.zzp;
        } else {
            zzgke.zzp.zzg(zzgjx.zza);
            z2 = false;
        }
        if (z2) {
            zzgke.zzp.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgjy
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    Integer num = numValueOf;
                    new StringBuilder(num.toString().length() + 44);
                    return "Filtering critical phase steps, last index: ".concat(num.toString());
                }
            });
            if (iIndexOf < 0) {
                zzgke.zzp.zze(zzgjz.zza);
            } else {
                final int size = arrayList2.size();
                arrayList2.subList(0, iIndexOf + 1).clear();
                zzgke.zzp.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgka
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        int size2 = arrayList2.size();
                        int i3 = size;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i3).length() + 48 + String.valueOf(size2).length());
                        sb2.append("Critical phase steps filtered, steps count: ");
                        sb2.append(i3);
                        sb2.append(" -> ");
                        sb2.append(size2);
                        return sb2.toString();
                    }
                });
            }
            StepType stepType2 = StepType.RESUME_SETUP_INITIALIZATION;
            List listMutableListOf = CollectionsKt.mutableListOf(zzh(stepType2));
            for (zzgjc zzgjcVar2 : zzi(stepType2)) {
                if (zzgjcVar2 instanceof zzgjd) {
                    listMutableListOf.add(((zzgjd) zzgjcVar2).zza());
                } else {
                    if (!(zzgjcVar2 instanceof zzgje)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    final StepType stepTypeZza2 = ((zzgje) zzgjcVar2).zza();
                    if (mutableSet.add(stepTypeZza2)) {
                        listMutableListOf.add(zzh(stepTypeZza2));
                    } else {
                        zzgke.zzp.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgjt
                            @Override // kotlin.jvm.functions.Function0
                            public final /* synthetic */ Object invoke() {
                                StepType stepType3 = stepTypeZza2;
                                new StringBuilder(String.valueOf(stepType3).length() + 45);
                                Objects.toString(stepType3);
                                return "Duplicate custom step found: customStepType: ".concat(String.valueOf(stepType3));
                            }
                        });
                    }
                }
            }
            arrayList2.addAll(0, listMutableListOf);
            numValueOf = null;
        }
        if (numValueOf == null || (iIntValue = numValueOf.intValue()) < 0 || iIntValue >= CollectionsKt.getLastIndex(arrayList2)) {
            numValueOf = null;
        }
        zzgke.zzp.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgju
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                Integer num = numValueOf;
                new StringBuilder(String.valueOf(num).length() + 26);
                return "Last critical step index: ".concat(String.valueOf(num));
            }
        });
        Set set = CollectionsKt.toSet(mutableSet);
        zzgzz zzgzzVar = zzgkeVar.zzf;
        com.google.android.libraries.wear.companion.setup.status.impl.zzg zzgVar = zzgkeVar.zzc;
        zzbzc zzbzcVar = this.zzs;
        List list = this.zzg;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (((zzgnw) obj2).zzb(set)) {
                arrayList3.add(obj2);
            }
        }
        zzgnl zzgnlVar = new zzgnl(arrayList2, zzgzzVar, zzgVar, zzbzcVar, arrayList3, this.zzb, zzgkeVar.zzd, this.zzm, z, this.zzc, this.zzd, this.zzj, this.zzl, this.zzi, this.zzk, zzgkeVar.zzq, zzgkeVar.zzh, numValueOf, null, zzgkeVar.zzr, zzgkeVar.zzi, z2, this.zzq, this.zzr, 262144, null);
        final zzgnl zzgnlVar2 = (zzgnl) zzgkeVar.zzm.zza();
        if (zzgnlVar2 != null && (zzgnlVar2.getEngineLifecycleEvents().getCurrentValue() instanceof SetupEngine.LifecycleEvent.Started)) {
            zzgke.zzp.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgjo
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzgnl zzgnlVar3 = zzgnlVar2;
                    new StringBuilder(zzgnlVar3.toString().length() + 175);
                    zzgnlVar3.toString();
                    return "There is an existing setup engine in use when trying to create a new one!  This could potentially happen if user killed app but process remained running.  Attempting to abort ".concat(zzgnlVar3.toString());
                }
            });
            SetupState setupState = zzgnlVar2.getSetupState();
            final zzgzz zzgzzVar2 = setupState instanceof zzgzz ? (zzgzz) setupState : null;
            zzbpj.zzb(zzgkeVar.zzk, zzgov.zza, null, 0L, 6, null);
            if (zzgzzVar2 == null) {
                zzgke.zzp.zze(zzgjq.zza);
            } else {
                zzgke.zzp.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgjp
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        SetupEngine.SetupStepChange currentValue = zzgnlVar2.getCurrentStep().getCurrentValue();
                        zzgzz zzgzzVar3 = zzgzzVar2;
                        zzbzc zzbzcVarZzao = zzgzzVar3.zzao();
                        zzbyb zzbybVarZza = zzbzcVarZzao != null ? zzbzcVarZzao.zza() : null;
                        boolean zZzA = zzgzzVar3.zzA();
                        zzhxk zzhxkVarZzd = zzgzzVar3.zzd();
                        String peerId = zzhxkVarZzd != null ? zzhxkVarZzd.getPeerId() : null;
                        boolean zIsPhoneSwitching = zzgzzVar3.isPhoneSwitching();
                        long jZzad = zzgzzVar3.zzad();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(currentValue).length() + 52 + String.valueOf(zzbybVarZza).length() + 17 + String.valueOf(zZzA).length() + 16 + String.valueOf(peerId).length() + 19 + String.valueOf(zIsPhoneSwitching).length() + 20 + String.valueOf(jZzad).length());
                        sb2.append("Existing setup parameters: Current step=");
                        sb2.append(currentValue);
                        sb2.append(",BT address=");
                        sb2.append(zzbybVarZza);
                        sb2.append(", isResumedSetup=");
                        sb2.append(zZzA);
                        sb2.append(", watch peer ID=");
                        sb2.append(peerId);
                        sb2.append(", isPhoneSwitching=");
                        sb2.append(zIsPhoneSwitching);
                        sb2.append(", originalStartTime=");
                        sb2.append(jZzad);
                        return sb2.toString();
                    }
                });
            }
            zzgnlVar2.abort("Abort existing engine before setup", false);
        }
        zzgkeVar.zzn = zzgnlVar;
        zzgnlVar.zzc();
        zzgkeVar.zzm.zzb(zzgnlVar);
        return zzgnlVar;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngineBuilder configureHeartbeatTimeouts(long j, long j2) {
        this.zzq = j;
        this.zzr = j2;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngineBuilder enableWear3GoogleAssistantStep() {
        this.zzj = true;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngineBuilder forCompanionDevice(CompanionDeviceData companionDeviceData) {
        Intrinsics.checkNotNullParameter(companionDeviceData, "companionDeviceData");
        if (companionDeviceData instanceof CompanionDeviceData.WatchData) {
            this.zzs = zzbzd.zza(((CompanionDeviceData.WatchData) companionDeviceData).getBluetoothDevice());
            return this;
        }
        if (!(companionDeviceData instanceof CompanionDeviceData.EmulatorData)) {
            throw new NoWhenBranchMatchedException();
        }
        this.zzm = (CompanionDeviceData.EmulatorData) companionDeviceData;
        this.zzn = true;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngineBuilder moveTosStepAfterAccountTransfer() {
        this.zzo = true;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngineBuilder pairWithEmulator() {
        this.zzn = true;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngineBuilder setConnectionParams(ConnectionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.zzi = params;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngineBuilder setConnectionUserType(ConnectionUserType connectionUserType) {
        Intrinsics.checkNotNullParameter(connectionUserType, "connectionUserType");
        this.zzl = connectionUserType;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngineBuilder setDataItemSyncDelayEnabled(boolean z) {
        this.zzd = z;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngineBuilder setEnableDeviceProfile(boolean z) {
        this.zzk = z;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngineBuilder setPhoneSwitching(boolean z) {
        this.zzc = z;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngineBuilder setResumedSetup(boolean z) {
        this.zzp = z;
        return this;
    }

    public final String toString() {
        zzbzc zzbzcVar = this.zzs;
        zzgzy zzgzyVar = this.zzb;
        ConnectionUserType connectionUserType = this.zzl;
        boolean z = this.zzc;
        int length = String.valueOf(zzbzcVar).length();
        int length2 = String.valueOf(zzgzyVar).length();
        Map map = this.zze;
        int length3 = map.toString().length();
        StringBuilder sb = new StringBuilder(length + 41 + length2 + 14 + length3 + 21 + String.valueOf(connectionUserType).length() + 19 + String.valueOf(z).length() + 1);
        sb.append("SetupEngineBuilder(device=");
        sb.append(zzbzcVar);
        sb.append(", fastPairData=");
        sb.append(zzgzyVar);
        sb.append(", customSteps=");
        sb.append(map);
        sb.append(", connectionUserType=");
        sb.append(connectionUserType);
        sb.append(", isPhoneSwitching=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngineBuilder useLegacyDiscoveryStep() {
        this.zzh = true;
        return this;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupEngineBuilder
    public final SetupEngineBuilder withFastPairExtras(Bundle extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        final zzbzc zzbzcVarZzb = zzbzd.zzb(extras, "android.bluetooth.device.extra.DEVICE");
        final String string = extras.getString("com.google.android.gms.nearby.discovery.fastpair.MODEL_ID");
        if (zzbzcVarZzb != null && string != null) {
            final boolean zZzp = this.zza.zzp(extras.getInt("com.google.android.gms.nearby.discovery.fastpair.EXTRA_BOND_RESULT"));
            final byte[] byteArray = extras.getByteArray("com.google.android.gms.nearby.discovery.EXTRA_FAST_PAIR_MANUFACTURER_SPECIFIC_DATA");
            this.zzb = new zzgzy(string, zZzp, byteArray);
            this.zzs = zzbzcVarZzb;
            zzgke.zzp.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgkb
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzbzc zzbzcVar = zzbzcVarZzb;
                    int length = zzbzcVar.zza().toString().length();
                    boolean z = zZzp;
                    int length2 = String.valueOf(z).length();
                    byte[] bArr = byteArray;
                    int length3 = String.valueOf(bArr).length();
                    String str = string;
                    StringBuilder sb = new StringBuilder(length + 32 + str.length() + 17 + length2 + 16 + length3 + 1);
                    sb.append("Device to setup: ");
                    sb.append(zzbzcVar);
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
        }
        return this;
    }

    public final SetupEngineBuilder zza(Collection listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.zzg.addAll(listener);
        return this;
    }
}
