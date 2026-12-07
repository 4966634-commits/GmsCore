package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.phoneapps.PhoneAppsApi;
import com.google.android.libraries.wear.companion.settings.notifications.App;
import com.google.android.libraries.wear.companion.settings.notifications.AppMuteStates;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes3.dex */
public final class zzgch implements NotificationFilteringModel {
    public static final zzgay zza = new zzgay(null);
    private final a zzb;
    private final CoroutineDispatcher zzc;
    private final CoroutineDispatcher zzd;
    private final zzgcu zze;
    private final UserManager zzf;
    private final zzget zzg;
    private final zzget zzh;
    private final zzgcz zzi;
    private final PhoneAppsApi zzj;
    private final zzgcv zzk;
    private final zzenj zzl;
    private final Mutex zzm;
    private final CoroutineScope zzn;
    private final Set zzo;
    private zzgcx zzp;
    private final MutableSharedFlow zzq;
    private final SharedFlow zzr;
    private final ValueStream zzs;
    private final ValueStream zzt;

    static {
        TimeUnit.DAYS.toMillis(30L);
    }

    public zzgch(a settingManager, CoroutineDispatcher mainCoroutineDispatcher, CoroutineDispatcher ioCoroutineDispatcher, zzgcu appsModel, UserManager userManager, zzget recentPhoneAppsModel, zzget recentWatchAppsModel, zzgcz watchAppsModel, PhoneAppsApi phoneAppsApi, zzgcv consistentBlockingModel, zzenj userProfileHelper) {
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(appsModel, "appsModel");
        Intrinsics.checkNotNullParameter(userManager, "userManager");
        Intrinsics.checkNotNullParameter(recentPhoneAppsModel, "recentPhoneAppsModel");
        Intrinsics.checkNotNullParameter(recentWatchAppsModel, "recentWatchAppsModel");
        Intrinsics.checkNotNullParameter(watchAppsModel, "watchAppsModel");
        Intrinsics.checkNotNullParameter(phoneAppsApi, "phoneAppsApi");
        Intrinsics.checkNotNullParameter(consistentBlockingModel, "consistentBlockingModel");
        Intrinsics.checkNotNullParameter(userProfileHelper, "userProfileHelper");
        this.zzb = settingManager;
        this.zzc = mainCoroutineDispatcher;
        this.zzd = ioCoroutineDispatcher;
        this.zze = appsModel;
        this.zzf = userManager;
        this.zzg = recentPhoneAppsModel;
        this.zzh = recentWatchAppsModel;
        this.zzi = watchAppsModel;
        this.zzj = phoneAppsApi;
        this.zzk = consistentBlockingModel;
        this.zzl = userProfileHelper;
        this.zzm = MutexKt.Mutex$default(false, 1, null);
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher);
        this.zzn = CoroutineScope;
        this.zzo = new LinkedHashSet();
        this.zzq = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        Flow flowChannelFlow = FlowKt.channelFlow(new zzgbf(this, null));
        SharingStarted.Companion companion = SharingStarted.INSTANCE;
        SharedFlow sharedFlowShareIn = FlowKt.shareIn(flowChannelFlow, CoroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 0L, 3, null), 1);
        this.zzr = sharedFlowShareIn;
        this.zzs = zzcjo.zzc(new zzgbv(sharedFlowShareIn), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 0L, 3, null), mainCoroutineDispatcher);
        this.zzt = zzcjo.zzc(new zzgby(consistentBlockingModel.zza()), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 0L, 3, null), mainCoroutineDispatcher);
    }

    private final void zzA(com.google.android.clockwork.api.common.settings.zzaq zzaqVar) {
        Set setZzb = zzaqVar != null ? zzgaf.zzb(zzaqVar) : null;
        Set set = this.zzo;
        set.clear();
        Set set2 = setZzb;
        if (set2 == null || set2.isEmpty()) {
            return;
        }
        String str = zzgci.zza;
        if (Log.isLoggable(str, 3)) {
            new StringBuilder(String.valueOf(setZzb).length() + 25);
            Objects.toString(setZzb);
            Iterator<String> it = StringsKt.chunked("Explicitly unmuted apps: ".concat(String.valueOf(setZzb)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        set.addAll(set2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzB(zzgcx zzgcxVar, zzgab zzgabVar, Continuation continuation) {
        zzgba zzgbaVar;
        if (continuation instanceof zzgba) {
            zzgbaVar = (zzgba) continuation;
            int i = zzgbaVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgbaVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzgbaVar = new zzgba(this, continuation);
            }
        }
        Object objWithContext = zzgbaVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgbaVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (!zzgcxVar.zzb(zzgabVar)) {
                CoroutineDispatcher coroutineDispatcher = this.zzd;
                zzgbb zzgbbVar = new zzgbb(this, zzgabVar, null);
                zzgbaVar.zza = zzgcxVar;
                zzgbaVar.zze = zzgabVar;
                zzgbaVar.zzd = 1;
                objWithContext = BuildersKt.withContext(coroutineDispatcher, zzgbbVar, zzgbaVar);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        zzgabVar = zzgbaVar.zze;
        zzgcxVar = (zzgcx) zzgbaVar.zza;
        ResultKt.throwOnFailure(objWithContext);
        zzgct zzgctVar = (zzgct) objWithContext;
        if (zzgctVar != null) {
            zzgcxVar.zzc(zzgabVar, zzgctVar);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzt(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new zzgcf(this, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(3:(1:(8:13|93|14|77|(3:79|80|81)|83|84|85)(2:18|19))(5:20|95|21|46|(4:48|49|(4:50|(6:53|(1:55)(1:56)|57|(1:(1:60)(1:61))(1:62)|(2:100|66)|51)|96|97)|(5:68|(3:70|(2:73|71)|101)|74|(6:76|77|(0)|83|84|85)|89)(4:82|83|84|85))(3:86|87|88))|91|92)(1:25))(5:26|(4:(1:29)(1:30)|31|(2:34|32)|102)|35|(0)|89)|94|38|(4:40|49|(4:50|(1:51)|96|97)|(0)(0))(3:43|(3:45|46|(0)(0))|89)) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01e2, code lost:
    
        r3 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0114 A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:21:0x0058, B:46:0x0110, B:48:0x0114, B:49:0x011b, B:51:0x0128, B:53:0x012e, B:55:0x0136, B:57:0x013f, B:60:0x0153, B:61:0x015a, B:56:0x013b, B:68:0x016c, B:70:0x0176, B:71:0x0186, B:73:0x018c, B:74:0x0196, B:86:0x01db), top: B:95:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012e A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:21:0x0058, B:46:0x0110, B:48:0x0114, B:49:0x011b, B:51:0x0128, B:53:0x012e, B:55:0x0136, B:57:0x013f, B:60:0x0153, B:61:0x015a, B:56:0x013b, B:68:0x016c, B:70:0x0176, B:71:0x0186, B:73:0x018c, B:74:0x0196, B:86:0x01db), top: B:95:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016c A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:21:0x0058, B:46:0x0110, B:48:0x0114, B:49:0x011b, B:51:0x0128, B:53:0x012e, B:55:0x0136, B:57:0x013f, B:60:0x0153, B:61:0x015a, B:56:0x013b, B:68:0x016c, B:70:0x0176, B:71:0x0186, B:73:0x018c, B:74:0x0196, B:86:0x01db), top: B:95:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c4 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:77:0x01bc, B:79:0x01c4, B:83:0x01d3), top: B:93:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01db A[Catch: all -> 0x005d, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x005d, blocks: (B:21:0x0058, B:46:0x0110, B:48:0x0114, B:49:0x011b, B:51:0x0128, B:53:0x012e, B:55:0x0136, B:57:0x013f, B:60:0x0153, B:61:0x015a, B:56:0x013b, B:68:0x016c, B:70:0x0176, B:71:0x0186, B:73:0x018c, B:74:0x0196, B:86:0x01db), top: B:95:0x0058 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzu(Iterable iterable, boolean z, Continuation continuation) throws Throwable {
        zzgbr zzgbrVar;
        Mutex mutex;
        Iterable<zzgab> iterable2;
        Mutex mutex2;
        Mutex mutex3;
        Iterable iterable3;
        Set mutableSet;
        boolean z2;
        Set set;
        List list;
        Set set2;
        boolean z3 = z;
        if (continuation instanceof zzgbr) {
            zzgbrVar = (zzgbr) continuation;
            int i = zzgbrVar.zzg;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgbrVar.zzg = i - Integer.MIN_VALUE;
            } else {
                zzgbrVar = new zzgbr(this, continuation);
            }
        }
        Object obj = zzgbrVar.zze;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgbrVar.zzg;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = zzgci.zza;
            if (Log.isLoggable(str, 4)) {
                String str2 = true != z3 ? "Unmuting" : "Muting";
                String strJoinToString$default = CollectionsKt.joinToString$default(iterable, null, "[", "]", 0, null, null, 57, null);
                StringBuilder sb = new StringBuilder(str2.length() + 2 + String.valueOf(strJoinToString$default).length());
                sb.append(str2);
                sb.append(": ");
                sb.append(strJoinToString$default);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            mutex = this.zzm;
            iterable2 = iterable;
            zzgbrVar.zza = iterable2;
            zzgbrVar.zzb = mutex;
            zzgbrVar.zzd = z3;
            zzgbrVar.zzg = 1;
            if (mutex.lock(null, zzgbrVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                z3 = zzgbrVar.zzd;
                mutex3 = (Mutex) zzgbrVar.zzb;
                iterable3 = (Iterable) zzgbrVar.zza;
                try {
                    ResultKt.throwOnFailure(obj);
                    set2 = (Set) obj;
                    if (set2 != null) {
                        SuccessOrFailure successOrFailure = SuccessOrFailure.FAILURE;
                        mutex3.unlock(null);
                        return successOrFailure;
                    }
                    mutableSet = CollectionsKt.toMutableSet(set2);
                    iterable2 = iterable3;
                    List list2 = CollectionsKt.toList(mutableSet);
                    loop0: while (true) {
                        for (zzgab zzgabVar : iterable2) {
                            z2 = (z3 ? mutableSet.add(zzgabVar) : mutableSet.remove(zzgabVar)) || (((Boolean) this.zzk.zza().getValue()).booleanValue() ? z3 ? this.zzo.remove(zzgabVar) : this.zzo.add(zzgabVar) : false) || z2;
                        }
                    }
                    if (z2) {
                        mutex2 = mutex3;
                        Unit unit = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return SuccessOrFailure.SUCCESS;
                    }
                    String str3 = zzgci.zza;
                    if (Log.isLoggable(str3, 3)) {
                        Iterator<String> it2 = StringsKt.chunked("Writing mute state data item", 4064 - str3.length()).iterator();
                        while (it2.hasNext()) {
                            Log.d(str3, it2.next());
                        }
                    }
                    com.google.android.clockwork.api.common.settings.zzaq zzaqVarZza = zzgaf.zza(mutableSet, this.zzo);
                    a aVar = this.zzb;
                    SharedSetting SETTING_MUTED_APPS = com.google.android.clockwork.api.common.settings.zzat.zzc;
                    Intrinsics.checkNotNullExpressionValue(SETTING_MUTED_APPS, "SETTING_MUTED_APPS");
                    SingleValueStream singleValueStreamZza = aVar.zza(SETTING_MUTED_APPS, zzaqVarZza);
                    zzgbrVar.zza = mutex3;
                    zzgbrVar.zzb = list2;
                    zzgbrVar.zzc = mutableSet;
                    zzgbrVar.zzg = 3;
                    Object objAwait = singleValueStreamZza.await(zzgbrVar);
                    if (objAwait != coroutine_suspended) {
                        Set set3 = mutableSet;
                        obj = objAwait;
                        set = set3;
                        mutex2 = mutex3;
                        list = list2;
                        if (!((SuccessOrFailure) obj).isSuccess()) {
                        }
                        Unit unit2 = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return SuccessOrFailure.SUCCESS;
                    }
                    return coroutine_suspended;
                } catch (Throwable th) {
                    th = th;
                    mutex2 = mutex3;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                set = (Set) zzgbrVar.zzc;
                list = (List) zzgbrVar.zzb;
                mutex2 = (Mutex) zzgbrVar.zza;
                try {
                    ResultKt.throwOnFailure(obj);
                    if (!((SuccessOrFailure) obj).isSuccess()) {
                        set.clear();
                        set.addAll(list);
                        SuccessOrFailure successOrFailure2 = SuccessOrFailure.FAILURE;
                        mutex2.unlock(null);
                        return successOrFailure2;
                    }
                    Unit unit22 = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return SuccessOrFailure.SUCCESS;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            mutex2.unlock(null);
            throw th;
        }
        z3 = zzgbrVar.zzd;
        Mutex mutex4 = (Mutex) zzgbrVar.zzb;
        iterable2 = (Iterable) zzgbrVar.zza;
        ResultKt.throwOnFailure(obj);
        mutex = mutex4;
        zzgcx zzgcxVar = this.zzp;
        if (zzgcxVar == null) {
            zzgbrVar.zza = iterable2;
            zzgbrVar.zzb = mutex;
            zzgbrVar.zzd = z3;
            zzgbrVar.zzg = 2;
            Object objZzv = zzv(zzgbrVar);
            if (objZzv != coroutine_suspended) {
                mutex3 = mutex;
                obj = objZzv;
                iterable3 = iterable2;
                set2 = (Set) obj;
                if (set2 != null) {
                }
            }
            return coroutine_suspended;
        }
        Set setZza = zzgcxVar.zza();
        mutex3 = mutex;
        mutableSet = setZza;
        List list22 = CollectionsKt.toList(mutableSet);
        loop0: while (true) {
            while (r10.hasNext()) {
            }
        }
        if (z2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzv(Continuation continuation) {
        zzgbh zzgbhVar;
        Set setEmptySet;
        if (continuation instanceof zzgbh) {
            zzgbhVar = (zzgbh) continuation;
            int i = zzgbhVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgbhVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgbhVar = new zzgbh(this, continuation);
            }
        }
        Object objAwait = zzgbhVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgbhVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            String str = zzgci.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Fetching muted apps", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            a aVar = this.zzb;
            SharedSetting SETTING_MUTED_APPS = com.google.android.clockwork.api.common.settings.zzat.zzc;
            Intrinsics.checkNotNullExpressionValue(SETTING_MUTED_APPS, "SETTING_MUTED_APPS");
            SingleValueStream singleValueStreamZzb = aVar.zzb(SETTING_MUTED_APPS);
            zzgbhVar.zzc = 1;
            objAwait = singleValueStreamZzb.await(zzgbhVar);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        SettingResult settingResult = (SettingResult) objAwait;
        if (settingResult.getIsError()) {
            return null;
        }
        com.google.android.clockwork.api.common.settings.zzaq zzaqVar = (com.google.android.clockwork.api.common.settings.zzaq) settingResult.getValue();
        if (zzaqVar == null || (setEmptySet = zzgaf.zzc(zzaqVar)) == null) {
            setEmptySet = SetsKt.emptySet();
        }
        zzA((com.google.android.clockwork.api.common.settings.zzaq) settingResult.getValue());
        String str2 = zzgci.zza;
        if (Log.isLoggable(str2, 3)) {
            new StringBuilder(String.valueOf(setEmptySet).length() + 27);
            Objects.toString(setEmptySet);
            Iterator<String> it2 = StringsKt.chunked("Muted apps fetch complete: ".concat(String.valueOf(setEmptySet)), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        return setEmptySet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0117 A[Catch: all -> 0x004d, TRY_LEAVE, TryCatch #1 {all -> 0x004d, blocks: (B:21:0x0048, B:51:0x0113, B:53:0x0117, B:29:0x0076, B:31:0x0080, B:34:0x008c, B:35:0x00c2, B:37:0x00c8, B:38:0x00d2, B:41:0x00eb, B:43:0x00f6, B:44:0x00fa, B:45:0x00ff, B:46:0x0100, B:48:0x0104, B:32:0x0085), top: B:65:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.google.android.gms.internal.wear_companion.zzgch] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v13, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzw(zzgar zzgarVar, AppType appType, Continuation continuation) throws Throwable {
        zzgbo zzgboVar;
        Throwable th;
        ?? r12;
        zzgar zzgarVar2;
        Mutex mutex;
        zzgcx zzgcxVar;
        if (continuation instanceof zzgbo) {
            zzgboVar = (zzgbo) continuation;
            int i = zzgboVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgboVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzgboVar = new zzgbo(this, continuation);
            }
        }
        Object obj = zzgboVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgboVar.zze;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = this.zzm;
                zzgboVar.zza = zzgarVar;
                zzgboVar.zzf = appType;
                zzgboVar.zzb = mutex2;
                zzgboVar.zze = 1;
                if (mutex2.lock(null, zzgboVar) != coroutine_suspended) {
                    zzgarVar2 = zzgarVar;
                    mutex = mutex2;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r12 = (Mutex) zzgboVar.zza;
                    try {
                        ResultKt.throwOnFailure(obj);
                        r12 = r12;
                        Unit unit = Unit.INSTANCE;
                        mutex = r12;
                        mutex.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        r12.unlock(null);
                        throw th;
                    }
                }
                mutex = (Mutex) zzgboVar.zza;
                ResultKt.throwOnFailure(obj);
                zzgcxVar = this.zzp;
                if (zzgcxVar != null) {
                    MutableSharedFlow mutableSharedFlow = this.zzq;
                    zzgboVar.zza = mutex;
                    zzgboVar.zzf = null;
                    zzgboVar.zzb = null;
                    zzgboVar.zze = 3;
                    if (mutableSharedFlow.emit(zzgcxVar, zzgboVar) != coroutine_suspended) {
                        r12 = mutex;
                        Unit unit2 = Unit.INSTANCE;
                        mutex = r12;
                    }
                    return coroutine_suspended;
                }
                mutex.unlock(null);
                return Unit.INSTANCE;
            }
            mutex = (Mutex) zzgboVar.zzb;
            appType = zzgboVar.zzf;
            zzgarVar2 = (zzgar) zzgboVar.zza;
            ResultKt.throwOnFailure(obj);
            String str = zzgci.zza;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(appType).length() + 22 + String.valueOf(zzgarVar2).length());
                sb.append("Received ");
                sb.append(appType);
                sb.append(" app update: ");
                sb.append(zzgarVar2);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            zzgab zzgabVar = new zzgab(zzgarVar2.zza(), appType);
            int i3 = zzgaz.zza[zzgarVar2.zzb().ordinal()];
            if (i3 == 1) {
                zzgcx zzgcxVar2 = this.zzp;
                if (zzgcxVar2 != null) {
                    zzgboVar.zza = mutex;
                    zzgboVar.zzf = null;
                    zzgboVar.zzb = null;
                    zzgboVar.zze = 2;
                    if (zzB(zzgcxVar2, zzgabVar, zzgboVar) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                mutex.unlock(null);
                return Unit.INSTANCE;
            }
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            System.out.print(this.zzp);
            zzgcx zzgcxVar3 = this.zzp;
            if (zzgcxVar3 != null) {
                zzgcxVar3.zzd(zzgabVar);
            }
            zzgcxVar = this.zzp;
            if (zzgcxVar != null) {
            }
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
            r12 = zzgarVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e4, code lost:
    
        if (zzB(r11, r5, r0) != r1) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00ba, code lost:
    
        r4 = r10;
        r10 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009c A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:22:0x004b, B:58:0x00e6, B:60:0x00ea, B:66:0x0105, B:68:0x0109, B:38:0x0096, B:40:0x009c, B:42:0x00a6, B:35:0x0087, B:37:0x008b, B:52:0x00c7, B:54:0x00cb, B:56:0x00cf, B:61:0x00f4, B:63:0x00f8, B:65:0x00fc, B:75:0x0123, B:76:0x0128), top: B:80:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #1 {all -> 0x00c2, blocks: (B:45:0x00ba, B:47:0x00be), top: B:81:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ea A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:22:0x004b, B:58:0x00e6, B:60:0x00ea, B:66:0x0105, B:68:0x0109, B:38:0x0096, B:40:0x009c, B:42:0x00a6, B:35:0x0087, B:37:0x008b, B:52:0x00c7, B:54:0x00cb, B:56:0x00cf, B:61:0x00f4, B:63:0x00f8, B:65:0x00fc, B:75:0x0123, B:76:0x0128), top: B:80:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0105 A[Catch: all -> 0x0050, PHI: r10
  0x0105: PHI (r10v12 kotlinx.coroutines.sync.Mutex) = 
  (r10v4 kotlinx.coroutines.sync.Mutex)
  (r10v4 kotlinx.coroutines.sync.Mutex)
  (r10v6 kotlinx.coroutines.sync.Mutex)
  (r10v13 kotlinx.coroutines.sync.Mutex)
  (r10v13 kotlinx.coroutines.sync.Mutex)
 binds: [B:64:0x00fa, B:65:0x00fc, B:39:0x009a, B:59:0x00e8, B:60:0x00ea] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0050, blocks: (B:22:0x004b, B:58:0x00e6, B:60:0x00ea, B:66:0x0105, B:68:0x0109, B:38:0x0096, B:40:0x009c, B:42:0x00a6, B:35:0x0087, B:37:0x008b, B:52:0x00c7, B:54:0x00cb, B:56:0x00cf, B:61:0x00f4, B:63:0x00f8, B:65:0x00fc, B:75:0x0123, B:76:0x0128), top: B:80:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0109 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:22:0x004b, B:58:0x00e6, B:60:0x00ea, B:66:0x0105, B:68:0x0109, B:38:0x0096, B:40:0x009c, B:42:0x00a6, B:35:0x0087, B:37:0x008b, B:52:0x00c7, B:54:0x00cb, B:56:0x00cf, B:61:0x00f4, B:63:0x00f8, B:65:0x00fc, B:75:0x0123, B:76:0x0128), top: B:80:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.google.android.gms.internal.wear_companion.zzgch] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v15, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzx(zzges zzgesVar, Continuation continuation) throws Throwable {
        zzgbq zzgbqVar;
        Throwable th;
        ?? r9;
        zzges zzgesVar2;
        Mutex mutex;
        Iterator it;
        zzgcx zzgcxVar;
        zzgcx zzgcxVar2;
        if (continuation instanceof zzgbq) {
            zzgbqVar = (zzgbq) continuation;
            int i = zzgbqVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgbqVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzgbqVar = new zzgbq(this, continuation);
            }
        }
        Object obj = zzgbqVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgbqVar.zze;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = this.zzm;
                zzgbqVar.zza = zzgesVar;
                zzgbqVar.zzb = mutex2;
                zzgbqVar.zze = 1;
                if (mutex2.lock(null, zzgbqVar) != coroutine_suspended) {
                    zzgesVar2 = zzgesVar;
                    mutex = mutex2;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r9 = (Mutex) zzgbqVar.zza;
                        try {
                            ResultKt.throwOnFailure(obj);
                            r9 = r9;
                            Unit unit = Unit.INSTANCE;
                            mutex = r9;
                            mutex.unlock(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            th = th2;
                            r9.unlock(null);
                            throw th;
                        }
                    }
                    mutex = (Mutex) zzgbqVar.zzb;
                    zzgesVar2 = (zzges) zzgbqVar.zza;
                    ResultKt.throwOnFailure(obj);
                    zzgcxVar2 = this.zzp;
                    if (zzgcxVar2 != null) {
                        zzgcxVar2.zzf(((zzger) zzgesVar2).zza());
                    }
                    zzgcxVar = this.zzp;
                    if (zzgcxVar != null) {
                        MutableSharedFlow mutableSharedFlow = this.zzq;
                        zzgbqVar.zza = mutex;
                        zzgbqVar.zzb = null;
                        zzgbqVar.zzf = null;
                        zzgbqVar.zze = 4;
                        if (mutableSharedFlow.emit(zzgcxVar, zzgbqVar) != coroutine_suspended) {
                            r9 = mutex;
                            Unit unit2 = Unit.INSTANCE;
                            mutex = r9;
                        }
                        return coroutine_suspended;
                    }
                    mutex.unlock(null);
                    return Unit.INSTANCE;
                }
                zzgag zzgagVar = zzgbqVar.zzf;
                it = (Iterator) zzgbqVar.zzb;
                Mutex mutex3 = (Mutex) zzgbqVar.zza;
                try {
                    ResultKt.throwOnFailure(obj);
                    try {
                        zzgcx zzgcxVar3 = this.zzp;
                        if (zzgcxVar3 != null) {
                            zzgcxVar3.zzf(zzgagVar);
                        }
                        mutex = mutex3;
                        if (it.hasNext()) {
                            zzgag zzgagVar2 = (zzgag) it.next();
                            zzgcx zzgcxVar4 = this.zzp;
                            if (zzgcxVar4 != null) {
                                zzgab zzgabVarZza = zzgagVar2.zza();
                                zzgbqVar.zza = mutex;
                                zzgbqVar.zzb = it;
                                zzgbqVar.zzf = zzgagVar2;
                                zzgbqVar.zze = 2;
                                if (zzB(zzgcxVar4, zzgabVarZza, zzgbqVar) != coroutine_suspended) {
                                    mutex3 = mutex;
                                    zzgagVar = zzgagVar2;
                                }
                            }
                            zzgcx zzgcxVar32 = this.zzp;
                            if (zzgcxVar32 != null) {
                            }
                            mutex = mutex3;
                            if (it.hasNext()) {
                                zzgcxVar = this.zzp;
                                if (zzgcxVar != null) {
                                }
                                mutex.unlock(null);
                                return Unit.INSTANCE;
                            }
                        }
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th = th3;
                        r9 = mutex3;
                        r9.unlock(null);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r9 = mutex3;
                    r9.unlock(null);
                    throw th;
                }
            }
            mutex = (Mutex) zzgbqVar.zzb;
            zzgesVar2 = (zzges) zzgbqVar.zza;
            ResultKt.throwOnFailure(obj);
            if (zzgesVar2 instanceof zzgep) {
                it = ((zzgep) zzgesVar2).zza().iterator();
                if (it.hasNext()) {
                }
                return coroutine_suspended;
            }
            if (!(zzgesVar2 instanceof zzger)) {
                if (!(zzgesVar2 instanceof zzgeq)) {
                    throw new NoWhenBranchMatchedException();
                }
                zzgcx zzgcxVar5 = this.zzp;
                if (zzgcxVar5 != null) {
                    zzgcxVar5.zzg(((zzgeq) zzgesVar2).zza());
                }
                zzgcxVar = this.zzp;
                if (zzgcxVar != null) {
                }
                mutex.unlock(null);
                return Unit.INSTANCE;
            }
            zzgcx zzgcxVar6 = this.zzp;
            if (zzgcxVar6 != null) {
                zzgab zzgabVarZza2 = ((zzger) zzgesVar2).zza().zza();
                zzgbqVar.zza = zzgesVar2;
                zzgbqVar.zzb = mutex;
                zzgbqVar.zze = 3;
            }
            zzgcxVar2 = this.zzp;
            if (zzgcxVar2 != null) {
            }
            zzgcxVar = this.zzp;
            if (zzgcxVar != null) {
            }
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th5) {
            th = th5;
            r9 = zzgesVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzy(SettingResult settingResult, Continuation continuation) throws Throwable {
        zzgbp zzgbpVar;
        SettingResult settingResult2;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        if (continuation instanceof zzgbp) {
            zzgbpVar = (zzgbp) continuation;
            int i = zzgbpVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgbpVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzgbpVar = new zzgbp(this, continuation);
            }
        }
        Object obj = zzgbpVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgbpVar.zze;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (settingResult.getIsError()) {
                    String str = zzgci.zza;
                    if (Log.isLoggable(str, 6)) {
                        Iterator<String> it = StringsKt.chunked("Error result received for muted apps subscription", 4064 - str.length()).iterator();
                        while (it.hasNext()) {
                            Log.e(str, it.next());
                        }
                    }
                    return Unit.INSTANCE;
                }
                Mutex mutex3 = this.zzm;
                zzgbpVar.zza = settingResult;
                zzgbpVar.zzb = mutex3;
                zzgbpVar.zze = 1;
                if (mutex3.lock(null, zzgbpVar) != coroutine_suspended) {
                    settingResult2 = settingResult;
                    mutex = mutex3;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) zzgbpVar.zza;
                try {
                    ResultKt.throwOnFailure(obj);
                    Unit unit = Unit.INSTANCE;
                    mutex = mutex2;
                    mutex.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            mutex = (Mutex) zzgbpVar.zzb;
            settingResult2 = (SettingResult) zzgbpVar.zza;
            ResultKt.throwOnFailure(obj);
            zzgcx zzgcxVar = this.zzp;
            if (zzgcxVar != null) {
                zzgcxVar.zza().clear();
            }
            if (!settingResult2.isAbsent()) {
                Object value = settingResult2.getValue();
                Intrinsics.checkNotNull(value);
                com.google.android.clockwork.api.common.settings.zzaq zzaqVar = (com.google.android.clockwork.api.common.settings.zzaq) value;
                zzgcx zzgcxVar2 = this.zzp;
                if (zzgcxVar2 != null) {
                    Boxing.boxBoolean(zzgcxVar2.zza().addAll(zzgaf.zzc(zzaqVar)));
                }
            }
            zzA((com.google.android.clockwork.api.common.settings.zzaq) settingResult2.getValue());
            String str2 = zzgci.zza;
            if (Log.isLoggable(str2, 3)) {
                zzgcx zzgcxVar3 = this.zzp;
                Set setZza = zzgcxVar3 != null ? zzgcxVar3.zza() : null;
                StringBuilder sb = new StringBuilder(String.valueOf(setZza).length() + 22);
                sb.append("Muted apps onChanged: ");
                sb.append(setZza);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str2, it2.next());
                }
            }
            zzgcx zzgcxVar4 = this.zzp;
            if (zzgcxVar4 != null) {
                MutableSharedFlow mutableSharedFlow = this.zzq;
                zzgbpVar.zza = mutex;
                zzgbpVar.zzb = null;
                zzgbpVar.zze = 2;
                if (mutableSharedFlow.emit(zzgcxVar4, zzgbpVar) != coroutine_suspended) {
                    mutex2 = mutex;
                    Unit unit2 = Unit.INSTANCE;
                    mutex = mutex2;
                }
                return coroutine_suspended;
            }
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c0, code lost:
    
        if (zzB(r4, r8, r0) == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c0 -> B:38:0x00c3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzz(boolean z, Continuation continuation) {
        zzgbm zzgbmVar;
        zzgao zzgaoVar;
        Set set;
        zzgcx zzgcxVar;
        Iterator it;
        if (continuation instanceof zzgbm) {
            zzgbmVar = (zzgbm) continuation;
            int i = zzgbmVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgbmVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzgbmVar = new zzgbm(this, continuation);
            }
        }
        Object objWithContext = zzgbmVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgbmVar.zzf;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            zzgao zzgavVar = z ? new zzgav(this.zzc) : new zzgax(this.zzc);
            zzgbmVar.zza = zzgavVar;
            zzgbmVar.zzf = 1;
            Object objZzv = zzv(zzgbmVar);
            if (objZzv != coroutine_suspended) {
                zzgao zzgaoVar2 = zzgavVar;
                objWithContext = objZzv;
                zzgaoVar = zzgaoVar2;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            zzgaoVar = (zzgao) zzgbmVar.zza;
            ResultKt.throwOnFailure(objWithContext);
        } else if (i2 == 2) {
            zzgaoVar = (zzgao) zzgbmVar.zzc;
            set = (Set) zzgbmVar.zzb;
            zzgcxVar = (zzgao) zzgbmVar.zza;
            ResultKt.throwOnFailure(objWithContext);
            zzgaoVar.zze((Map) objWithContext);
            it = set.iterator();
            if (!it.hasNext()) {
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzgab zzgabVar = (zzgab) zzgbmVar.zzc;
            it = (Iterator) zzgbmVar.zzb;
            zzgcxVar = (zzgao) zzgbmVar.zza;
            ResultKt.throwOnFailure(objWithContext);
            zzgcxVar.zza().add(zzgabVar);
            if (!it.hasNext()) {
                return zzgcxVar;
            }
            zzgabVar = (zzgab) it.next();
            zzgbmVar.zza = zzgcxVar;
            zzgbmVar.zzb = it;
            zzgbmVar.zzc = zzgabVar;
            zzgbmVar.zzf = 3;
        }
        Set setEmptySet = (Set) objWithContext;
        if (setEmptySet == null) {
            setEmptySet = SetsKt.emptySet();
        }
        set = setEmptySet;
        zzgbmVar.zza = zzgaoVar;
        zzgbmVar.zzb = set;
        zzgbmVar.zzc = zzgaoVar;
        zzgbmVar.zzf = 2;
        objWithContext = BuildersKt.withContext(this.zzd, new zzgbg(this, null), zzgbmVar);
        if (objWithContext != coroutine_suspended) {
            zzgcxVar = zzgaoVar;
            zzgaoVar.zze((Map) objWithContext);
            it = set.iterator();
            if (!it.hasNext()) {
            }
        }
        return coroutine_suspended;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel
    public final ValueStream<AppMuteStates> getAppMuteStates() {
        return this.zzs;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel
    public final ValueStream<NotificationFilteringModel.MutingMode> getMutingMode() {
        return this.zzt;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel
    public final ValueStream<List<NotificationMuteState>> getNotificationMuteStates(NotificationFilteringModel.Filter filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        return zzcjo.zzc(FlowKt.onEach(new zzgbk(this.zzr, filter), new zzgbl(null)), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 0L, 0L, 3, null), this.zzc);
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel
    public final boolean isWorkProfileInstalled() {
        if (Build.VERSION.SDK_INT < 30) {
            return this.zzf.getUserProfiles().size() > 1;
        }
        List<UserHandle> userProfiles = this.zzf.getUserProfiles();
        Intrinsics.checkNotNullExpressionValue(userProfiles, "getUserProfiles(...)");
        List<UserHandle> list = userProfiles;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (UserHandle userHandle : list) {
            zzenj zzenjVar = this.zzl;
            Intrinsics.checkNotNull(userHandle);
            if (zzenjVar.zzb(userHandle)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel
    @Deprecated(message = "Use setNotificationMuteStates instead")
    public final SingleValueStream<Boolean> muteAppNotifications(App app) {
        Intrinsics.checkNotNullParameter(app, "app");
        return zzcjo.zza(BuildersKt__Builders_commonKt.async$default(this.zzn, null, null, new zzgbn(this, app, null), 3, null), EmptyCoroutineContext.INSTANCE);
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel
    public final SingleValueStream<SuccessOrFailure> setNotificationMuteStates(Iterable<? extends NotificationMuteState> states, boolean z) {
        Intrinsics.checkNotNullParameter(states, "states");
        return zzcjo.zza(BuildersKt__Builders_commonKt.async$default(this.zzn, null, null, new zzgbs(this, states, z, null), 3, null), EmptyCoroutineContext.INSTANCE);
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel
    @Deprecated(message = "Use setNotificationMuteStates instead")
    public final SingleValueStream<Boolean> unmuteAppNotifications(App app) {
        Intrinsics.checkNotNullParameter(app, "app");
        return zzcjo.zza(BuildersKt__Builders_commonKt.async$default(this.zzn, null, null, new zzgcg(this, app, null), 3, null), EmptyCoroutineContext.INSTANCE);
    }
}
