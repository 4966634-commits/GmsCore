package com.google.android.libraries.wear.companion.remoteintent.service;

import android.content.Intent;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.JobIntentService;
import com.google.android.gms.internal.wear_companion.zzagc;
import com.google.android.gms.internal.wear_companion.zzbib;
import com.google.android.gms.internal.wear_companion.zzbkz;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.gms.internal.wear_companion.zzbmi;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.TimeoutKt;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002?@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\b\u0010\tJ0\u0010\u0010\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b)\u0010\u0003\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/google/android/libraries/wear/companion/remoteintent/service/OpenRemoteIntentService;", "Landroidx/core/app/JobIntentService;", "<init>", "()V", "", "onCreate", "Landroid/content/Intent;", "intent", "onHandleWork", "(Landroid/content/Intent;)V", "", "", "nodeIds", "remoteIntent", "Landroid/os/ResultReceiver;", "resultReceiver", "startRemoteActivity", "(Ljava/util/Set;Landroid/content/Intent;Landroid/os/ResultReceiver;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nodeId", "Lcom/google/android/clockwork/api/common/remoteintent/RemoteIntentPayload;", "payload", "", "sendMessage", "(Ljava/lang/String;Lcom/google/android/clockwork/api/common/remoteintent/RemoteIntentPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "success", "sendResult", "(ZLandroid/os/ResultReceiver;)V", "Lcom/google/android/libraries/wear/common/communication/wearable/message/MessageClientSender;", "messageClientSender", "Lcom/google/android/libraries/wear/common/communication/wearable/message/MessageClientSender;", "getMessageClientSender", "()Lcom/google/android/libraries/wear/common/communication/wearable/message/MessageClientSender;", "setMessageClientSender", "(Lcom/google/android/libraries/wear/common/communication/wearable/message/MessageClientSender;)V", "Lcom/google/android/libraries/wear/common/communication/wearable/message/MessageClientReceiver;", "messageClientReceiver", "Lcom/google/android/libraries/wear/common/communication/wearable/message/MessageClientReceiver;", "getMessageClientReceiver", "()Lcom/google/android/libraries/wear/common/communication/wearable/message/MessageClientReceiver;", "setMessageClientReceiver", "(Lcom/google/android/libraries/wear/common/communication/wearable/message/MessageClientReceiver;)V", "getMessageClientReceiver$annotations", "Lcom/google/android/libraries/wear/common/coroutine/MainCoroutineDispatcher;", "mainCoroutineDispatcher", "Lcom/google/android/libraries/wear/common/coroutine/MainCoroutineDispatcher;", "getMainCoroutineDispatcher", "()Lcom/google/android/libraries/wear/common/coroutine/MainCoroutineDispatcher;", "setMainCoroutineDispatcher", "(Lcom/google/android/libraries/wear/common/coroutine/MainCoroutineDispatcher;)V", "Lcom/google/android/libraries/wear/common/communication/wearable/capability/CapabilityManager;", "capabilityManager", "Lcom/google/android/libraries/wear/common/communication/wearable/capability/CapabilityManager;", "getCapabilityManager", "()Lcom/google/android/libraries/wear/common/communication/wearable/capability/CapabilityManager;", "setCapabilityManager", "(Lcom/google/android/libraries/wear/common/communication/wearable/capability/CapabilityManager;)V", "Lcom/google/android/libraries/wear/companion/watch/WatchApi;", "watchApi", "Lcom/google/android/libraries/wear/companion/watch/WatchApi;", "getWatchApi", "()Lcom/google/android/libraries/wear/companion/watch/WatchApi;", "setWatchApi", "(Lcom/google/android/libraries/wear/companion/watch/WatchApi;)V", "Companion", "ServiceSubcomponent", "java.com.google.android.libraries.wear.companion.remoteintent.service_service"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class OpenRemoteIntentService extends JobIntentService {
    public static final zza zza = new zza(null);
    private static final String zzg;
    public zzbla zzb;
    public zzbkz zzc;
    public zzbmi zzd;
    public zzbib zze;
    public WatchApi zzf;

    static {
        String strZzb = zzbne.zzb("OpenRemoteIntentService");
        zzbni.zzb(strZzb);
        zzg = strZzb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00ea -> B:28:0x00ef). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(Set set, Intent intent, ResultReceiver resultReceiver, Continuation continuation) {
        zzh zzhVar;
        Iterator it;
        Collection collection;
        ResultReceiver resultReceiver2;
        Intent intent2;
        ResultReceiver resultReceiver3;
        if (continuation instanceof zzh) {
            zzhVar = (zzh) continuation;
            int i = zzhVar.zzh;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhVar.zzh = i - Integer.MIN_VALUE;
            } else {
                zzhVar = new zzh(this, continuation);
            }
        }
        Object obj = zzhVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhVar.zzh;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = zzg;
            if (Log.isLoggable(str, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(intent).length() + 25 + String.valueOf(set).length());
                sb.append("startRemoteActivity: ");
                sb.append(intent);
                sb.append(" on ");
                sb.append(set);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str, it2.next());
                }
            }
            Set set2 = set;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
            it = set2.iterator();
            collection = arrayList;
            resultReceiver2 = resultReceiver;
            intent2 = intent;
            if (it.hasNext()) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            resultReceiver3 = (ResultReceiver) zzhVar.zza;
            ResultKt.throwOnFailure(obj);
            Boolean bool = (Boolean) obj;
            zzh(bool == null ? bool.booleanValue() : false, resultReceiver3);
            return Unit.INSTANCE;
        }
        collection = (Collection) zzhVar.zze;
        it = (Iterator) zzhVar.zzd;
        Collection collection2 = (Collection) zzhVar.zzc;
        ResultReceiver resultReceiver4 = (ResultReceiver) zzhVar.zzb;
        Intent intent3 = (Intent) zzhVar.zza;
        ResultKt.throwOnFailure(obj);
        collection.add((Deferred) obj);
        collection = collection2;
        resultReceiver2 = resultReceiver4;
        intent2 = intent3;
        if (it.hasNext()) {
            String str2 = (String) it.next();
            CoroutineDispatcher coroutineDispatcherZza = zzb().zza();
            zzj zzjVar = new zzj(intent2, this, str2, null);
            zzhVar.zza = intent2;
            zzhVar.zzb = resultReceiver2;
            zzhVar.zzc = collection;
            zzhVar.zzd = it;
            zzhVar.zze = collection;
            zzhVar.zzh = 1;
            Object objWithContext = BuildersKt.withContext(coroutineDispatcherZza, zzjVar, zzhVar);
            if (objWithContext != coroutine_suspended) {
                resultReceiver4 = resultReceiver2;
                obj = objWithContext;
                intent3 = intent2;
                collection2 = collection;
                collection.add((Deferred) obj);
                collection = collection2;
                resultReceiver2 = resultReceiver4;
                intent2 = intent3;
                if (it.hasNext()) {
                    zzk zzkVar = new zzk((List) collection, null);
                    zzhVar.zza = resultReceiver2;
                    zzhVar.zzb = null;
                    zzhVar.zzc = null;
                    zzhVar.zzd = null;
                    zzhVar.zze = null;
                    zzhVar.zzh = 2;
                    Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(5000L, zzkVar, zzhVar);
                    if (objWithTimeoutOrNull != coroutine_suspended) {
                        ResultReceiver resultReceiver5 = resultReceiver2;
                        obj = objWithTimeoutOrNull;
                        resultReceiver3 = resultReceiver5;
                        Boolean bool2 = (Boolean) obj;
                        zzh(bool2 == null ? bool2.booleanValue() : false, resultReceiver3);
                        return Unit.INSTANCE;
                    }
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzg(String str, zzagc zzagcVar, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        zzg zzgVar = new zzg(str, this, cancellableContinuationImpl);
        cancellableContinuationImpl.invokeOnCancellation(new zze(this, zzgVar));
        zza().zza("/remote_intent/result", zzgVar);
        zzbla zzblaVar = this.zzb;
        if (zzblaVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageClientSender");
            zzblaVar = null;
        }
        byte[] bArrZza = zzagcVar.zza();
        Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
        zzbla.zzb(zzblaVar, str, "/remote_intent/rpc", bArrZza, null, 8, null).subscribe(new zzf(this, zzgVar, cancellableContinuationImpl, str));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    private final void zzh(boolean z, ResultReceiver resultReceiver) {
        String str = zzg;
        if (Log.isLoggable(str, 4)) {
            boolean z2 = resultReceiver != null;
            StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 42 + String.valueOf(z2).length());
            sb.append("sendResult success: ");
            sb.append(z);
            sb.append(", has resultReceiver: ");
            sb.append(z2);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (resultReceiver != null) {
            resultReceiver.send(!z ? 1 : 0, null);
        }
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public final void onCreate() {
        zzdss zzdssVar;
        super.onCreate();
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(OpenRemoteIntentService.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
    }

    @Override // androidx.core.app.JobIntentService
    @VisibleForTesting
    public final void onHandleWork(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intent intent2 = (Intent) intent.getParcelableExtra("com.google.android.wearable.intent.extra.INTENT");
        String stringExtra = intent.getStringExtra("com.google.android.wearable.intent.extra.NODE_ID");
        ResultReceiver resultReceiver = (ResultReceiver) intent.getParcelableExtra("com.google.android.wearable.intent.extra.RESULT_RECEIVER");
        if (stringExtra != null) {
            WatchApi watchApi = this.zzf;
            if (watchApi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("watchApi");
                watchApi = null;
            }
            Watch watchByPeerId = watchApi.getWatchByPeerId(stringExtra);
            if ((watchByPeerId != null ? watchByPeerId.getConnectionType() : null) == ConnectionType.RESTRICTED) {
                String str = zzg;
                if (Log.isLoggable(str, 6)) {
                    Iterator<String> it = StringsKt.chunked("Restricted connections do not handle remote intents, ignoring attempt to send remote intent to watch: ".concat(stringExtra), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next());
                    }
                }
                zzh(false, resultReceiver);
                return;
            }
        }
        if (!Intrinsics.areEqual(intent.getAction(), "com.google.android.wearable.intent.action.REMOTE_INTENT") || intent2 == null) {
            String str2 = zzg;
            if (Log.isLoggable(str2, 6)) {
                new StringBuilder(String.valueOf(intent).length() + 27);
                intent.toString();
                Iterator<String> it2 = StringsKt.chunked("Ignoring unexpected intent ".concat(String.valueOf(intent)), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next());
                }
            }
            zzh(false, resultReceiver);
            return;
        }
        if (!Intrinsics.areEqual(intent2.getAction(), "android.intent.action.VIEW")) {
            String str3 = zzg;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it3 = StringsKt.chunked("Only android.intent.action.VIEW action is currently supported for starting a remote activity", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str3, it3.next());
                }
            }
            zzh(false, resultReceiver);
            return;
        }
        if (intent2.getData() == null) {
            String str4 = zzg;
            if (Log.isLoggable(str4, 6)) {
                Iterator<String> it4 = StringsKt.chunked("Data Uri is required when starting a remote activity", 4064 - str4.length()).iterator();
                while (it4.hasNext()) {
                    Log.e(str4, it4.next());
                }
            }
            zzh(false, resultReceiver);
            return;
        }
        if (intent2.getCategories() == null || !intent2.getCategories().contains("android.intent.category.BROWSABLE")) {
            String str5 = zzg;
            if (Log.isLoggable(str5, 6)) {
                Iterator<String> it5 = StringsKt.chunked("The category android.intent.category.BROWSABLE is required when starting a remote activity", 4064 - str5.length()).iterator();
                while (it5.hasNext()) {
                    Log.e(str5, it5.next());
                }
            }
            zzh(false, resultReceiver);
            return;
        }
        Intent data = new Intent(intent2.getAction()).setData(intent2.getData());
        Intrinsics.checkNotNullExpressionValue(data, "setData(...)");
        Set<String> categories = intent2.getCategories();
        Intrinsics.checkNotNullExpressionValue(categories, "getCategories(...)");
        Iterator<T> it6 = categories.iterator();
        while (it6.hasNext()) {
            data.addCategory((String) it6.next());
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzb().zza()), null, null, new zzd(stringExtra, this, data, resultReceiver, null), 3, null);
    }

    public final zzbkz zza() {
        zzbkz zzbkzVar = this.zzc;
        if (zzbkzVar != null) {
            return zzbkzVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageClientReceiver");
        return null;
    }

    public final zzbmi zzb() {
        zzbmi zzbmiVar = this.zzd;
        if (zzbmiVar != null) {
            return zzbmiVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mainCoroutineDispatcher");
        return null;
    }
}
