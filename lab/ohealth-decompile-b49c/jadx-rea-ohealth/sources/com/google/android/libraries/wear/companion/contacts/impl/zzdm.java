package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbbs;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzcny;
import com.google.android.gms.internal.wear_companion.zzcyc;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.battery.BatterySaverMode;
import com.google.android.libraries.wear.companion.battery.BatteryStatistics;
import com.google.android.libraries.wear.companion.battery.BatteryStatus;
import com.google.android.libraries.wear.companion.init.configuration.ContactSyncConfiguration;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes4.dex */
public final class zzdm implements zzcyc {
    public static final zzdf zza = new zzdf(null);
    private static final long zzf;
    private static final long zzg;
    private static final List zzh;
    private static final List zzi;
    private final ContactSyncConfiguration zzb;
    private final WatchApi zzc;
    private final a zzd;
    private final zzbpj zze;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        zzf = DurationKt.toDuration(5, durationUnit);
        zzg = DurationKt.toDuration(5, durationUnit);
        DurationKt.toDuration(5, durationUnit);
        zzh = CollectionsKt.listOf((Object[]) new BatterySaverMode[]{BatterySaverMode.LIGHT, BatterySaverMode.TRADITIONAL_WATCH, BatterySaverMode.TIME_ONLY});
        zzi = CollectionsKt.listOf((Object[]) new BatteryStatus[]{BatteryStatus.CHARGING, BatteryStatus.FULL});
    }

    public zzdm(ContactSyncConfiguration contactSyncConfiguration, WatchApi watchApi, a settingManager, zzbpj eventLogger) {
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        this.zzb = contactSyncConfiguration;
        this.zzc = watchApi;
        this.zzd = settingManager;
        this.zze = eventLogger;
    }

    private final Object zzf(Continuation continuation) {
        return TimeoutKt.m6363withTimeoutOrNullKLykuaI(zzf, new zzdi(this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005c -> B:23:0x005f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzg(List list, Continuation continuation) {
        zzdg zzdgVar;
        Iterator it;
        if (continuation instanceof zzdg) {
            zzdgVar = (zzdg) continuation;
            int i = zzdgVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdgVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdgVar = new zzdg(this, continuation);
            }
        }
        Object objM6363withTimeoutOrNullKLykuaI = zzdgVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdgVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            if (list == null) {
                return null;
            }
            it = list.iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) zzdgVar.zza;
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            BatteryStatistics batteryStatistics = (BatteryStatistics) objM6363withTimeoutOrNullKLykuaI;
            if (batteryStatistics != null) {
                return batteryStatistics;
            }
            if (it.hasNext()) {
                Watch watch = (Watch) it.next();
                long j = zzg;
                zzdh zzdhVar = new zzdh(watch, null);
                zzdgVar.zza = it;
                zzdgVar.zzd = 1;
                objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzdhVar, zzdgVar);
                if (objM6363withTimeoutOrNullKLykuaI == coroutine_suspended) {
                    return coroutine_suspended;
                }
                BatteryStatistics batteryStatistics2 = (BatteryStatistics) objM6363withTimeoutOrNullKLykuaI;
                if (batteryStatistics2 != null) {
                }
                if (it.hasNext()) {
                    return null;
                }
            }
        }
    }

    private final Object zzh(BatteryStatistics batteryStatistics, Continuation continuation) {
        return Boxing.boxBoolean(zzi.contains(batteryStatistics.getBatteryStatus()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(Continuation continuation) {
        zzdk zzdkVar;
        if (continuation instanceof zzdk) {
            zzdkVar = (zzdk) continuation;
            int i = zzdkVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdkVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdkVar = new zzdk(this, continuation);
            }
        }
        Object objAwait = zzdkVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdkVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            a aVar = this.zzd;
            SharedSetting SETTING_PIXEL_BEDTIME_MODE = zzbbs.zza;
            Intrinsics.checkNotNullExpressionValue(SETTING_PIXEL_BEDTIME_MODE, "SETTING_PIXEL_BEDTIME_MODE");
            SingleValueStream singleValueStreamZzb = aVar.zzb(SETTING_PIXEL_BEDTIME_MODE);
            zzdkVar.zzc = 1;
            objAwait = singleValueStreamZzb.await(zzdkVar);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        Integer num = (Integer) ((SettingResult) objAwait).getValue();
        return Boxing.boxBoolean(num != null && num.intValue() == 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0104, code lost:
    
        if (r1 != r3) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.google.android.gms.internal.wear_companion.zzcyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Continuation continuation) {
        zzdj zzdjVar;
        BatteryStatistics batteryStatistics;
        BatteryStatistics batteryStatistics2;
        if (continuation instanceof zzdj) {
            zzdjVar = (zzdj) continuation;
            int i = zzdjVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdjVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdjVar = new zzdj(this, continuation);
            }
        }
        Object objZzf = zzdjVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdjVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzf);
            if (!this.zzb.getSkipSyncWhenWatchModeConditionIsNotMet()) {
                return Boxing.boxBoolean(true);
            }
            zzdjVar.zzc = 1;
            objZzf = zzf(zzdjVar);
            if (objZzf != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objZzf);
        } else {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objZzf);
                batteryStatistics = (BatteryStatistics) objZzf;
                if (batteryStatistics != null) {
                    return Boxing.boxBoolean(true);
                }
                zzdjVar.zzd = batteryStatistics;
                zzdjVar.zzc = 3;
                Object objZzh = zzh(batteryStatistics, zzdjVar);
                if (objZzh != coroutine_suspended) {
                    batteryStatistics2 = batteryStatistics;
                    objZzf = objZzh;
                    if (!((Boolean) objZzf).booleanValue()) {
                    }
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                batteryStatistics2 = zzdjVar.zzd;
                ResultKt.throwOnFailure(objZzf);
                if (!((Boolean) objZzf).booleanValue()) {
                    zzbpj.zzb(this.zze, zzcny.zzp, null, 0L, 6, null);
                    return Boxing.boxBoolean(true);
                }
                zzdjVar.zzd = batteryStatistics2;
                zzdjVar.zzc = 4;
                objZzf = Boxing.boxBoolean(zzh.contains(batteryStatistics2.getBatterySaverMode()));
                if (objZzf != coroutine_suspended) {
                    if (!((Boolean) objZzf).booleanValue()) {
                    }
                }
                return coroutine_suspended;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objZzf);
                if (((Boolean) objZzf).booleanValue()) {
                    zzbpj.zzb(this.zze, zzcny.zzs, null, 0L, 6, null);
                    return Boxing.boxBoolean(false);
                }
                zzbpj.zzb(this.zze, zzcny.zzp, null, 0L, 6, null);
                return Boxing.boxBoolean(true);
            }
            batteryStatistics2 = zzdjVar.zzd;
            ResultKt.throwOnFailure(objZzf);
            if (!((Boolean) objZzf).booleanValue()) {
                zzbpj.zzb(this.zze, zzcny.zzq, null, 0L, 6, null);
                return Boxing.boxBoolean(false);
            }
            if (batteryStatistics2.getBatteryLevel() <= batteryStatistics2.getCriticalBatteryLevel()) {
                zzbpj.zzb(this.zze, zzcny.zzr, null, 0L, 6, null);
                return Boxing.boxBoolean(false);
            }
            zzdjVar.zzd = null;
            zzdjVar.zzc = 5;
            objZzf = zzi(zzdjVar);
        }
        zzdjVar.zzc = 2;
        objZzf = zzg((List) objZzf, zzdjVar);
        if (objZzf != coroutine_suspended) {
            batteryStatistics = (BatteryStatistics) objZzf;
            if (batteryStatistics != null) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        if (r10 != r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Continuation continuation) {
        zzdl zzdlVar;
        BatteryStatistics batteryStatistics;
        String str;
        if (continuation instanceof zzdl) {
            zzdlVar = (zzdl) continuation;
            int i = zzdlVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdlVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdlVar = new zzdl(this, continuation);
            }
        }
        Object objZzf = zzdlVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdlVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzf);
            if (!this.zzb.getRequirePeriodicFullSyncWatchOnCharging()) {
                return Boxing.boxBoolean(true);
            }
            zzdlVar.zzc = 1;
            objZzf = zzf(zzdlVar);
            if (objZzf != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objZzf);
                batteryStatistics = (BatteryStatistics) objZzf;
                if (batteryStatistics != null) {
                    zzdlVar.zzc = 3;
                    objZzf = zzh(batteryStatistics, zzdlVar);
                }
                str = zzdn.zza;
                if (Log.isLoggable(str, 4)) {
                }
                zzbpj.zzb(this.zze, zzcny.zzo, null, 0L, 6, null);
                return Boxing.boxBoolean(false);
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzf);
            if (((Boolean) objZzf).booleanValue()) {
                return Boxing.boxBoolean(true);
            }
            str = zzdn.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Skip periodic full sync because watch is not in charging.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzbpj.zzb(this.zze, zzcny.zzo, null, 0L, 6, null);
            return Boxing.boxBoolean(false);
        }
        ResultKt.throwOnFailure(objZzf);
        zzdlVar.zzc = 2;
        objZzf = zzg((List) objZzf, zzdlVar);
        if (objZzf != coroutine_suspended) {
            batteryStatistics = (BatteryStatistics) objZzf;
            if (batteryStatistics != null) {
            }
            str = zzdn.zza;
            if (Log.isLoggable(str, 4)) {
            }
            zzbpj.zzb(this.zze, zzcny.zzo, null, 0L, 6, null);
            return Boxing.boxBoolean(false);
        }
        return coroutine_suspended;
    }
}
