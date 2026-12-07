package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import com.google.android.libraries.wear.companion.init.configuration.MemoryOptimizationConfiguration;
import com.google.android.libraries.wear.companion.settings.notifications.App;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationPermissionStateType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes3.dex */
public final class zzgeh implements zzgcz {
    private final Context zza;
    private final zzbjd zzb;
    private final zzbjj zzc;
    private final CoroutineDispatcher zzd;
    private final MemoryOptimizationConfiguration zze;
    private final CoroutineScope zzf;
    private final zzgeg zzg;
    private final MutableSharedFlow zzh;

    public zzgeh(Context context, zzbjd dataClientReader, zzbjj liveListenerDataClient, CoroutineDispatcher mainDispatcher, MemoryOptimizationConfiguration memoryOptimizationConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(liveListenerDataClient, "liveListenerDataClient");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(memoryOptimizationConfiguration, "memoryOptimizationConfiguration");
        this.zza = context;
        this.zzb = dataClientReader;
        this.zzc = liveListenerDataClient;
        this.zzd = mainDispatcher;
        this.zze = memoryOptimizationConfiguration;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(mainDispatcher);
        this.zzf = CoroutineScope;
        this.zzg = new zzgeg(this);
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new zzgec(mutableSharedFlowMutableSharedFlow$default.getSubscriptionCount())), new zzgdz(this, null)), CoroutineScope);
        this.zzh = mutableSharedFlowMutableSharedFlow$default;
    }

    public static /* synthetic */ Drawable zzj(byte[] bArr, zzgeh zzgehVar) {
        if (bArr == null) {
            return null;
        }
        Context context = zzgehVar.zza;
        zzche zzcheVar = zzche.zza;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return zzcheVar.zzg(bArr, resources);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzk() {
        String str = zzgei.zzb;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Subscribed. Registering listener.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zzc.zza("*", zzgei.zza, this.zzg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzl() {
        String str = zzgei.zzb;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("No subscribers. Unregistering listener.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zzc.zzf("*", zzgei.zza, this.zzg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
    
        if (r1 != r3) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.google.android.libraries.wear.companion.common.images.RecyclableDrawable] */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzm(zzcd zzcdVar, Map map, Continuation continuation) throws IOException {
        zzged zzgedVar;
        zzcd zzcdVar2;
        final byte[] bArr;
        int i;
        NotificationPermissionStateType notificationPermissionStateType;
        String str;
        Drawable drawable;
        String str2;
        AppType appType;
        zzciu zzciuVar;
        if (continuation instanceof zzged) {
            zzgedVar = (zzged) continuation;
            int i2 = zzgedVar.zzf;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzgedVar.zzf = i2 - Integer.MIN_VALUE;
            } else {
                zzgedVar = new zzged(this, continuation);
            }
        }
        Object objZzb = zzgedVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzgedVar.zzf;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objZzb);
            zzbjc zzbjcVar = (zzbjc) map.get(zzcdVar.zzc());
            if (zzbjcVar == null) {
                zzcdVar2 = zzcdVar;
                bArr = null;
                Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgdt
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        return zzgeh.zzj(bArr, this);
                    }
                };
                Drawable drawable2 = this.zze.getOptimizeNotificationAppIcons() ? null : (Drawable) function0.invoke();
                String strZzb = zzcdVar2.zzb();
                Intrinsics.checkNotNullExpressionValue(strZzb, "getAppName(...)");
                String strZza = zzcdVar2.zza();
                Intrinsics.checkNotNullExpressionValue(strZza, "getPackageName(...)");
                AppType appType2 = AppType.WATCH;
                zzciu zzciuVar2 = new zzciu(new zzgee(function0), this.zzd);
                zzcc zzccVarZze = zzcdVar2.zze();
                Intrinsics.checkNotNullExpressionValue(zzccVarZze, "getNotificationPermissionDefaultState(...)");
                zzgedVar.zza = strZzb;
                zzgedVar.zzg = strZza;
                zzgedVar.zzb = drawable2;
                zzgedVar.zzh = appType2;
                zzgedVar.zzc = zzciuVar2;
                zzgedVar.zzf = 2;
                i = zzgdu.zza[zzccVarZze.ordinal()];
                if (i != 1) {
                    notificationPermissionStateType = NotificationPermissionStateType.UNKNOWN;
                } else if (i == 2) {
                    notificationPermissionStateType = NotificationPermissionStateType.FIXED_DENIED;
                } else if (i == 3) {
                    notificationPermissionStateType = NotificationPermissionStateType.FIXED_GRANTED;
                } else if (i == 4) {
                    notificationPermissionStateType = NotificationPermissionStateType.MUTABLE_DENIED;
                } else {
                    if (i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    notificationPermissionStateType = NotificationPermissionStateType.MUTABLE_GRANTED;
                }
                if (notificationPermissionStateType != coroutine_suspended) {
                    str = strZzb;
                    drawable = drawable2;
                    str2 = strZza;
                    appType = appType2;
                    zzciuVar = zzciuVar2;
                    objZzb = notificationPermissionStateType;
                    return new App(str, str2, drawable, appType, zzciuVar, (NotificationPermissionStateType) objZzb);
                }
                return coroutine_suspended;
            }
            zzcdVar2 = zzcdVar;
            zzgedVar.zza = zzcdVar2;
            zzgedVar.zzf = 1;
            objZzb = zzbjcVar.zzb(zzgedVar);
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r02 = (RecyclableDrawable) zzgedVar.zzc;
                AppType appType3 = zzgedVar.zzh;
                Drawable drawable3 = (Drawable) zzgedVar.zzb;
                String str3 = zzgedVar.zzg;
                String str4 = (String) zzgedVar.zza;
                ResultKt.throwOnFailure(objZzb);
                zzciuVar = r02;
                str = str4;
                appType = appType3;
                drawable = drawable3;
                str2 = str3;
                return new App(str, str2, drawable, appType, zzciuVar, (NotificationPermissionStateType) objZzb);
            }
            zzcdVar2 = (zzcd) zzgedVar.zza;
            ResultKt.throwOnFailure(objZzb);
        }
        bArr = (byte[]) objZzb;
        Function0 function02 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgdt
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzgeh.zzj(bArr, this);
            }
        };
        if (this.zze.getOptimizeNotificationAppIcons()) {
        }
        String strZzb2 = zzcdVar2.zzb();
        Intrinsics.checkNotNullExpressionValue(strZzb2, "getAppName(...)");
        String strZza2 = zzcdVar2.zza();
        Intrinsics.checkNotNullExpressionValue(strZza2, "getPackageName(...)");
        AppType appType22 = AppType.WATCH;
        zzciu zzciuVar22 = new zzciu(new zzgee(function02), this.zzd);
        zzcc zzccVarZze2 = zzcdVar2.zze();
        Intrinsics.checkNotNullExpressionValue(zzccVarZze2, "getNotificationPermissionDefaultState(...)");
        zzgedVar.zza = strZzb2;
        zzgedVar.zzg = strZza2;
        zzgedVar.zzb = drawable2;
        zzgedVar.zzh = appType22;
        zzgedVar.zzc = zzciuVar22;
        zzgedVar.zzf = 2;
        i = zzgdu.zza[zzccVarZze2.ordinal()];
        if (i != 1) {
        }
        if (notificationPermissionStateType != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcz
    @WorkerThread
    public final App zza(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return (App) BuildersKt__BuildersKt.runBlocking$default(null, new zzgdw(packageName, this, null), 1, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcz
    @WorkerThread
    public final List zzb() throws InterruptedException {
        ArrayList arrayList = new ArrayList();
        BuildersKt__BuildersKt.runBlocking$default(null, new zzgdy(this, arrayList, null), 1, null);
        return arrayList;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcz
    public final /* synthetic */ Flow zzc() {
        return this.zzh;
    }

    public final MutableSharedFlow zzd() {
        return this.zzh;
    }
}
