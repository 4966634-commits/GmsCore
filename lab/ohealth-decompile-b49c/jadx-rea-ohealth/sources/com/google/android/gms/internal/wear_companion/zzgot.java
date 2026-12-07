package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.setup.WatchConnectionSetupStep;
import com.google.android.libraries.wear.companion.setup.WatchPairingSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.resumablesetup.ResumptionInitStep;
import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public abstract class zzgot implements zzgnx {
    private final zzhab zza;
    private final zzbpj zzb;
    private final zzdbp zzc;
    private final CoroutineDispatcher zzd;
    private boolean zze;
    private volatile zziys zzf;
    private volatile long zzg;
    private HashSet zzh;
    private zzbpi zzi;
    private Map zzj;
    private volatile Watch zzk;
    private boolean zzl;
    private final PackageInfo zzm;
    private final Object zzn;
    private final zzdrl zzo;

    public zzgot(zzhab stepCounterFactory, zzbpj eventLogger, zzdbp logger, Context appContext, boolean z, CoroutineDispatcher mainDispatcher, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(stepCounterFactory, "stepCounterFactory");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zza = stepCounterFactory;
        this.zzb = eventLogger;
        this.zzc = logger;
        this.zzd = mainDispatcher;
        this.zzo = featureFlags;
        this.zzm = appContext.getPackageManager().getPackageInfo(appContext.getPackageName(), 0);
        this.zzn = new Object();
    }

    public static /* synthetic */ String zzk(zzgot zzgotVar, SetupStep setupStep, zzbpo zzbpoVar, zzbpp zzbppVar) {
        String strConcat;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Long lValueOf = Long.valueOf(zzgotVar.zzg);
        if (zzbppVar != null) {
            new StringBuilder(zzbppVar.toString().length() + 1);
            zzbppVar.toString();
            strConcat = "_".concat(zzbppVar.toString());
        } else {
            strConcat = "";
        }
        String str = String.format("Session: %s, Step: %s, Event: %s%s", Arrays.copyOf(new Object[]{lValueOf, setupStep, zzbpoVar, strConcat}, 4));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ String zzl(zzgot zzgotVar) {
        zziys zziysVar = zzgotVar.zzf;
        new StringBuilder(String.valueOf(zziysVar).length() + 23);
        Objects.toString(zziysVar);
        return "Updated dimensions to: ".concat(String.valueOf(zziysVar));
    }

    public static /* synthetic */ String zzm(zzgot zzgotVar, SetupStep setupStep, Long l) {
        zzbph zzbphVarZzb = zzgotVar.zza.zzb(setupStep);
        StringBuilder sb = new StringBuilder(String.valueOf(zzbphVarZzb).length() + 31 + String.valueOf(l).length());
        sb.append("log step duration, ");
        sb.append(zzbphVarZzb);
        sb.append(", duration: ");
        sb.append(l);
        return sb.toString();
    }

    private final void zzn(final zzbph zzbphVar, zziys zziysVar) {
        this.zzc.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgog
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzbph zzbphVar2 = zzbphVar;
                new StringBuilder(String.valueOf(zzbphVar2).length() + 18);
                Objects.toString(zzbphVar2);
                return "incrementCounter: ".concat(String.valueOf(zzbphVar2));
            }
        });
        if (zziysVar == null) {
            zziysVar = this.zzf;
        }
        zzbpj.zzb(this.zzb, zzbphVar, zziysVar, 0L, 4, null);
    }

    private final void zzo() {
        this.zzb.zzf(true);
        HashSet hashSet = this.zzh;
        if (hashSet != null) {
            hashSet.clear();
        }
        Map map = this.zzj;
        if (map != null) {
            map.clear();
        }
        this.zzk = null;
        zzgou.zza.zzb(this);
    }

    private final void zzp() {
        zziye zziyeVarZza;
        zziys zziysVar = this.zzf;
        String strZzc = (zziysVar == null || (zziyeVarZza = zziysVar.zza()) == null) ? null : zziyeVarZza.zzc();
        if ((strZzc == null || StringsKt.isBlank(strZzc)) && this.zzk == null) {
            this.zzk = zzj();
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzd), null, null, new zzgos(this, null), 3, null);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnx
    public final void zza(final long j) {
        Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgoq
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                long j2 = j;
                StringBuilder sb = new StringBuilder(String.valueOf(j2).length() + 19);
                sb.append("startSession(time=");
                sb.append(j2);
                sb.append(")");
                return sb.toString();
            }
        };
        zzdbp zzdbpVar = this.zzc;
        zzdbpVar.zzi(function0);
        zzo();
        zzgou.zza.zza(this);
        this.zzg = j;
        int i = zziya.zzc;
        zzixx zzixxVarZzh = zziye.zzh();
        zzixxVarZzh.zza(j);
        String str = this.zzm.versionName;
        if (str == null) {
            str = "DEV";
        }
        zzixxVarZzh.zzb(str);
        zzixxVarZzh.zzj(i);
        Intrinsics.checkNotNullExpressionValue(zzixxVarZzh, "setResumableOobeCapability(...)");
        zziun zziunVarZzc = zziys.zzc();
        zziunVarZzc.zzd((zziye) zzixxVarZzh.zzR());
        zzjjo zzjjoVarZzR = zziunVarZzc.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        this.zzf = (zziys) zzjjoVarZzR;
        zzp();
        if (this.zze) {
            zzdbpVar.zze(zzgny.zza);
            zzn(zzckd.zze, null);
            this.zzb.zzf(false);
        }
        this.zzh = new HashSet();
        this.zze = true;
        this.zzi = this.zzb.zze(zzcke.zza, this.zzf);
        this.zzj = new LinkedHashMap();
        zzdbpVar.zzj(zzgoh.zza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnx
    public final void zzb(final boolean z) {
        Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgoi
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z2 = z;
                StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 20);
                sb.append("endSession(success=");
                sb.append(z2);
                sb.append(")");
                return sb.toString();
            }
        };
        zzdbp zzdbpVar = this.zzc;
        zzdbpVar.zzi(function0);
        zzp();
        if (!this.zze) {
            zzdbpVar.zze(zzgoj.zza);
            zzn(zzckd.zza, null);
        }
        this.zze = false;
        zzbpi zzbpiVar = this.zzi;
        if (zzbpiVar != null) {
            zzbpiVar.zzb(this.zzf);
        }
        if (z) {
            zzn(zzckd.zzf, null);
        } else {
            zzn(zzckd.zzg, null);
        }
        zzo();
        zzdbpVar.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgok
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z2 = z;
                StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 24);
                sb.append("Ended session (success=");
                sb.append(z2);
                sb.append(")");
                return sb.toString();
            }
        });
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnx
    public final void zzc(final SetupStep step, final zzbpo stepState, final zzbpp zzbppVar) {
        Map map;
        zzbpi zzbpiVar;
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(stepState, "stepState");
        zzp();
        if (!this.zze) {
            this.zzc.zze(zzgnz.zza);
            zzn(zzckd.zzd, null);
            return;
        }
        zzbpo zzbpoVar = zzbpo.zza;
        if (stepState == zzbpoVar) {
            HashSet hashSet = this.zzh;
            if (hashSet == null) {
                this.zzc.zze(zzgol.zza);
            } else if (!hashSet.add(step)) {
                this.zzc.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgom
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        SetupStep setupStep = step;
                        new StringBuilder(setupStep.toString().length() + 72);
                        setupStep.toString();
                        return "Attempted to log the beginning of a stage twice without logging an end: ".concat(setupStep.toString());
                    }
                });
                zzn(zzckd.zzb, null);
            }
        } else if (stepState == zzbpo.zzb && zzbppVar != zzbpp.zzg) {
            HashSet hashSet2 = this.zzh;
            if (hashSet2 == null) {
                this.zzc.zze(zzgon.zza);
            } else if (!hashSet2.remove(step)) {
                this.zzc.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgoo
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        SetupStep setupStep = step;
                        new StringBuilder(setupStep.toString().length() + 73);
                        setupStep.toString();
                        return "Attempted to log the end of a stage without first logging the beginning: ".concat(setupStep.toString());
                    }
                });
                zzn(zzckd.zzc, null);
            }
        }
        zzdbp zzdbpVar = this.zzc;
        zzdbpVar.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgop
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzgot.zzk(this.zza, step, stepState, zzbppVar);
            }
        });
        if (((step instanceof WatchPairingSetupStep) || (step instanceof WatchConnectionSetupStep) || (step instanceof ResumptionInitStep)) && stepState == zzbpoVar && !this.zzl) {
            this.zzl = true;
            zzn(zzckd.zzh, null);
        }
        zzhab zzhabVar = this.zza;
        zzbph zzbphVarZza = zzhabVar.zza(step, stepState, zzbppVar);
        if (zzbphVarZza != null) {
            zzn(zzbphVarZza, null);
        }
        if (stepState == zzbpoVar) {
            zzbph zzbphVarZzb = zzhabVar.zzb(step);
            if (zzbphVarZzb != null) {
                zzbpi zzbpiVarZze = this.zzb.zze(zzbphVarZzb, this.zzf);
                Map map2 = this.zzj;
                if (map2 != null) {
                }
            }
        } else if (stepState == zzbpo.zzb && zzbppVar == zzbpp.zzb && (map = this.zzj) != null && (zzbpiVar = (zzbpi) map.get(step)) != null) {
            final Long lZzb = zzbpiVar.zzb(this.zzf);
            zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgof
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzgot.zzm(this.zza, step, lZzb);
                }
            });
        }
        this.zzb.zzf(false);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnx
    public final void zzd(zzbph counter) {
        Intrinsics.checkNotNullParameter(counter, "counter");
        zziys zziysVar = this.zzf;
        zzbpj zzbpjVar = this.zzb;
        zzbpj.zzb(zzbpjVar, counter, zziysVar, 0L, 4, null);
        zzbpjVar.zzf(false);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnx
    public final void zze(SetupStep step, zzbpn error, boolean z) {
        zziye zziyeVarZzi;
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(error, "error");
        if (!this.zze) {
            this.zzc.zze(zzgoa.zza);
            zzn(zzckd.zzd, null);
            return;
        }
        zzbph zzbphVarZzc = this.zza.zzc(step);
        if (zzbphVarZzc == null) {
            this.zzc.zze(zzgob.zza);
            return;
        }
        zziys zziysVar = this.zzf;
        if (zziysVar == null || (zziyeVarZzi = zziysVar.zza()) == null) {
            zziyeVarZzi = zziye.zzi();
            Intrinsics.checkNotNullExpressionValue(zziyeVarZzi, "getDefaultInstance(...)");
        }
        zzixx zzixxVar = (zzixx) zziyeVarZzi.zzas();
        zzixxVar.zzg(error.zza());
        Intrinsics.checkNotNullExpressionValue(zzixxVar, "setErrorCode(...)");
        zziun zziunVarZzc = zziys.zzc();
        zziunVarZzc.zzd((zziye) zzixxVar.zzR());
        zzjjo zzjjoVarZzR = zziunVarZzc.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzn(zzbphVarZzc, (zziys) zzjjoVarZzR);
        this.zzb.zzf(z);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnx
    public final void zzg(Function1 newDimensions) {
        Intrinsics.checkNotNullParameter(newDimensions, "newDimensions");
        zzgou.zza.zzc(newDimensions);
    }

    @VisibleForTesting
    public final Watch zzh() {
        return this.zzk;
    }

    public final void zzi(Function1 newDimensions) {
        Intrinsics.checkNotNullParameter(newDimensions, "newDimensions");
        zziys zziysVar = this.zzf;
        zziys zziysVarZza = null;
        zziye zziyeVarZza = zziysVar != null ? zziysVar.zza() : null;
        if (zziyeVarZza == null) {
            this.zzc.zze(zzgoc.zza);
            return;
        }
        synchronized (this.zzn) {
            try {
                zziys zziysVar2 = this.zzf;
                if (zziysVar2 != null) {
                    zzizp zzizpVarZza = zzizp.zza.zza((zziun) zziysVar2.zzas());
                    zzjji zzjjiVarZzas = zzizpVarZza.zzb().zzas();
                    Intrinsics.checkNotNullExpressionValue(zzjjiVarZzas, "toBuilder(...)");
                    zzjjo zzjjoVarZzR = ((zzixx) newDimensions.invoke(zzjjiVarZzas)).zzR();
                    Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                    zziye zziyeVar = (zziye) zzjjoVarZzR;
                    boolean z = false;
                    if (zziyeVarZza.zza()) {
                        String strZzc = zziyeVarZza.zzc();
                        Intrinsics.checkNotNullExpressionValue(strZzc, "getWatchBuildVersion(...)");
                        if (strZzc.length() > 0) {
                            String strZzd = zziyeVarZza.zzd();
                            Intrinsics.checkNotNullExpressionValue(strZzd, "getWearOsBuildFingerprint(...)");
                            if (strZzd.length() > 0) {
                                String strZze = zziyeVarZza.zze();
                                Intrinsics.checkNotNullExpressionValue(strZze, "getWatchGmsVersion(...)");
                                if (strZze.length() > 0 && zziyeVarZza.zzg() != 0) {
                                    z = true;
                                }
                            }
                        }
                    }
                    if (zziyeVar.zzb() == zziyeVarZza.zzb() && (!z || (Intrinsics.areEqual(zziyeVar.zzc(), zziyeVarZza.zzc()) && Intrinsics.areEqual(zziyeVar.zzd(), zziyeVarZza.zzd()) && Intrinsics.areEqual(zziyeVar.zze(), zziyeVarZza.zze()) && zziyeVar.zzg() == zziyeVarZza.zzg()))) {
                        zzizpVarZza.zzc(zziyeVar);
                        zziysVarZza = zzizpVarZza.zza();
                    }
                    this.zzc.zze(zzgod.zza);
                    return;
                }
                this.zzf = zziysVarZza;
                this.zzc.zzj(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgoe
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        return zzgot.zzl(this.zza);
                    }
                });
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract Watch zzj();
}
