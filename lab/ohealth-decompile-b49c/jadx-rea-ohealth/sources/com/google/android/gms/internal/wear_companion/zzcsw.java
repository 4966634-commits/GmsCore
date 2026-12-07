package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.companion.AssociationInfo;
import android.companion.AssociationRequest;
import android.companion.BluetoothDeviceFilter;
import android.companion.BluetoothLeDeviceFilter;
import android.companion.CompanionDeviceManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.MacAddress;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.RequiresApi;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
import com.google.android.libraries.wear.companion.discoveryfilter.DiscoveryFilter;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.p2r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes3.dex */
public final class zzcsw implements CdmAssociationManager {
    public static final zzcsi zza = new zzcsi(null);
    private static final String[] zzj = zzbni.zza(zzctd.zza(), "[AssociationManager]");
    private final zzcta zzb;
    private final zzdsw zzc;
    private final ConnectionClient zzd;
    private final zzbmi zze;
    private final BluetoothAdapter zzf;
    private final PackageManager zzg;
    private final Context zzh;
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zzi;

    public zzcsw(zzcta cdmWrapper, zzdsw invisibleActivityProvider, ConnectionClient connectionClient, zzbmi mainCoroutineDispatcher, BluetoothAdapter bluetoothAdapter, PackageManager packageManager, Context appContext, com.google.android.libraries.wear.companion.optin.permissions.zza bluetoothPermissionManager) {
        Intrinsics.checkNotNullParameter(cdmWrapper, "cdmWrapper");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(bluetoothAdapter, "bluetoothAdapter");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(bluetoothPermissionManager, "bluetoothPermissionManager");
        this.zzb = cdmWrapper;
        this.zzc = invisibleActivityProvider;
        this.zzd = connectionClient;
        this.zze = mainCoroutineDispatcher;
        this.zzf = bluetoothAdapter;
        this.zzg = packageManager;
        this.zzh = appContext;
        this.zzi = bluetoothPermissionManager;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r12.zzw(r0) == r1) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzi(zzcsw zzcswVar, Continuation continuation) {
        zzcso zzcsoVar;
        Object objZzc;
        zzcsw zzcswVar2;
        List list;
        Object objM4798errorOrNullimpl;
        List listEmptyList;
        String lowerCase;
        if (continuation instanceof zzcso) {
            zzcsoVar = (zzcso) continuation;
            int i = zzcsoVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcsoVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzcsoVar = new zzcso(zzcswVar, continuation);
            }
        }
        Object obj = zzcsoVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcsoVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (Build.VERSION.SDK_INT >= 33) {
                zzcsoVar.zzd = 1;
            } else {
                List listZzf = zzcswVar.zzb.zzf();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzf, 10));
                Iterator it = listZzf.iterator();
                while (it.hasNext()) {
                    String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    arrayList.add(lowerCase2);
                }
                nkm<ConnectionConfiguration[]> configs = zzcswVar.zzd.getConfigs();
                Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
                zzcsoVar.zze = zzcswVar;
                zzcsoVar.zza = arrayList;
                zzcsoVar.zzd = 2;
                objZzc = zzbiy.zzc(configs, zzcsoVar);
                if (objZzc != coroutine_suspended) {
                    zzcswVar2 = zzcswVar;
                    list = arrayList;
                    objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
                    if (objM4798errorOrNullimpl != null) {
                    }
                    if (Result.m4803isSuccessimpl(objZzc)) {
                    }
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        list = (List) zzcsoVar.zza;
        zzcswVar2 = zzcsoVar.zze;
        ResultKt.throwOnFailure(obj);
        objZzc = ((Result) obj).getZza();
        objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl != null) {
            String[] strArr = zzj;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Failed to retrieve connectionConfigs", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
        }
        if (Result.m4803isSuccessimpl(objZzc)) {
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objZzc;
            if (connectionConfigurationArr != null) {
                listEmptyList = new ArrayList();
                for (ConnectionConfiguration connectionConfiguration : connectionConfigurationArr) {
                    String address = connectionConfiguration.getAddress();
                    if (address != null) {
                        lowerCase = address.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    } else {
                        lowerCase = null;
                    }
                    if (lowerCase != null) {
                        listEmptyList.add(lowerCase);
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            ArrayList<String> arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (!listEmptyList.contains((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            String[] strArr2 = zzj;
            if (Log.isLoggable(strArr2[0], 4)) {
                int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                int size = arrayList2.size();
                StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 40 + arrayList2.toString().length());
                sb2.append("Identified ");
                sb2.append(size);
                sb2.append(" non-connected associations: ");
                sb2.append(arrayList2);
                for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                    String str4 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(str3);
                    Log.i(strArr2[0], sb3.toString());
                }
            }
            for (String str5 : arrayList2) {
                if (Log.isLoggable(strArr2[0], 4)) {
                    for (String str6 : StringsKt.chunked("Removing association for ".concat(String.valueOf(str5)), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str7 = strArr2[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                        sb4.append(str7);
                        sb4.append(" ");
                        sb4.append(str6);
                        Log.i(strArr2[0], sb4.toString());
                    }
                }
                zzcta zzctaVar = zzcswVar2.zzb;
                String upperCase = str5.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                zzctaVar.zzd(upperCase);
            }
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void zzs(Ref.BooleanRef booleanRef, CompletableJob completableJob, zzbpe zzbpeVar, ComponentActivity componentActivity) {
        if (booleanRef.element) {
            return;
        }
        booleanRef.element = true;
        Job.DefaultImpls.cancel$default((Job) completableJob, (CancellationException) null, 1, (Object) null);
        zzbpeVar.zzb(new com.google.android.libraries.wear.companion.companiondevicemanager.internal.zza(com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd.zzd));
        componentActivity.finish();
    }

    public static /* synthetic */ void zzt(final zzcsw zzcswVar, final zzbpe zzbpeVar, AssociationRequest associationRequest, final ComponentActivity activityForAssociate, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activityForAssociate, "activityForAssociate");
        Intrinsics.checkNotNullParameter(registry, "registry");
        ActivityResultLauncher activityResultLauncherZza = registry.zza("cdm_callback_result_key", activityForAssociate, new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: com.google.android.gms.internal.wear_companion.zzcsg
            @Override // androidx.activity.result.ActivityResultCallback
            public final /* synthetic */ void onActivityResult(Object obj) {
                zzcsw.zzu(this.zza, zzbpeVar, activityForAssociate, (ActivityResult) obj);
            }
        });
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        activityForAssociate.getOnBackPressedDispatcher().addCallback(new zzcsk(booleanRef, completableJobJob$default, zzbpeVar, activityForAssociate));
        activityForAssociate.getLifecycle().addObserver(new zzcsl(booleanRef, completableJobJob$default, zzbpeVar, activityForAssociate));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzcswVar.zze.zza()), completableJobJob$default, null, new zzcsn(zzbpeVar, activityForAssociate, zzcswVar, associationRequest, activityResultLauncherZza, null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void zzu(zzcsw zzcswVar, zzbpe zzbpeVar, ComponentActivity componentActivity, ActivityResult it) {
        String str;
        String address;
        SparseArray<byte[]> manufacturerSpecificData;
        Intrinsics.checkNotNullParameter(it, "it");
        Intent data = it.getData();
        T t = 0;
        t = 0;
        Parcelable parcelableExtra = data != null ? data.getParcelableExtra("android.companion.extra.DEVICE") : null;
        if (parcelableExtra instanceof BluetoothDevice) {
            address = ((BluetoothDevice) parcelableExtra).getAddress();
        } else {
            if (!(parcelableExtra instanceof ScanResult)) {
                str = null;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (parcelableExtra instanceof ScanResult) {
                    ScanRecord scanRecord = ((ScanResult) parcelableExtra).getScanRecord();
                    if (scanRecord != null && (manufacturerSpecificData = scanRecord.getManufacturerSpecificData()) != null) {
                        t = manufacturerSpecificData.get(224);
                    }
                    objectRef.element = t;
                }
                if (str == null) {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzcswVar.zze.zza()), null, null, new zzcst(zzcswVar, zzbpeVar, str, objectRef, null), 3, null);
                } else {
                    int resultCode = it.getResultCode();
                    zzbpeVar.zzb(new com.google.android.libraries.wear.companion.companiondevicemanager.internal.zza(resultCode != 0 ? resultCode != 1 ? resultCode != 2 ? com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd.zzb : com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd.zzf : com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd.zzc : com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd.zzd));
                }
                componentActivity.finish();
            }
            address = ((ScanResult) parcelableExtra).getDevice().getAddress();
        }
        str = address;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (parcelableExtra instanceof ScanResult) {
        }
        if (str == null) {
        }
        componentActivity.finish();
    }

    private final void zzv(AssociationRequest.Builder builder, ConnectionType connectionType) {
        int i = zzcsj.zza[connectionType.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (Build.VERSION.SDK_INT >= 31) {
            builder.setDeviceProfile("android.app.role.COMPANION_DEVICE_WATCH");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @RequiresApi(33)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzw(Continuation continuation) {
        zzcsp zzcspVar;
        Object objZzc;
        Collection collectionEmptyList;
        MacAddress macAddressFromString;
        if (continuation instanceof zzcsp) {
            zzcspVar = (zzcsp) continuation;
            int i = zzcspVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcspVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcspVar = new zzcsp(this, continuation);
            }
        }
        Object obj = zzcspVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcspVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<ConnectionConfiguration[]> configs = this.zzd.getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            zzcspVar.zzc = 1;
            objZzc = zzbiy.zzc(configs, zzcspVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl != null) {
            String[] strArr = zzj;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Failed to retrieve connectionConfigs", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
        }
        if (Result.m4803isSuccessimpl(objZzc)) {
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objZzc;
            if (connectionConfigurationArr != null) {
                ArrayList<String> arrayList = new ArrayList();
                for (ConnectionConfiguration connectionConfiguration : connectionConfigurationArr) {
                    String address = connectionConfiguration.getAddress();
                    if (address != null) {
                        arrayList.add(address);
                    }
                }
                collectionEmptyList = new ArrayList();
                for (String str3 : arrayList) {
                    try {
                        macAddressFromString = MacAddress.fromString(str3);
                    } catch (IllegalArgumentException e) {
                        String[] strArr2 = zzj;
                        if (Log.isLoggable(strArr2[0], 5)) {
                            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 22);
                            sb2.append("Invalid mac address: ");
                            sb2.append(str3);
                            sb2.append(".");
                            for (String str4 : StringsKt.chunked(sb2.toString(), length)) {
                                String str5 = strArr2[1];
                                StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                                sb3.append(str5);
                                sb3.append(" ");
                                sb3.append(str4);
                                Log.w(strArr2[0], sb3.toString(), e);
                            }
                        }
                        macAddressFromString = null;
                    }
                    if (macAddressFromString != null) {
                        collectionEmptyList.add(macAddressFromString);
                    }
                }
            } else {
                collectionEmptyList = CollectionsKt.emptyList();
            }
            zzcta zzctaVar = this.zzb;
            Iterator it = zzctaVar.zzg().iterator();
            while (it.hasNext()) {
                AssociationInfo associationInfoA = p2r.a(it.next());
                if (!CollectionsKt.contains(collectionEmptyList, associationInfoA.getDeviceMacAddress())) {
                    zzctaVar.zze(associationInfoA.getId());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzx(ComponentActivity componentActivity, AssociationRequest request, Continuation continuation) {
        zzcsq zzcsqVar;
        if (continuation instanceof zzcsq) {
            zzcsqVar = (zzcsq) continuation;
            int i = zzcsqVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcsqVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcsqVar = new zzcsq(this, continuation);
            }
        }
        Object objAwait = zzcsqVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcsqVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            zzcsr callback = new zzcsr(completableDeferredCompletableDeferred$default);
            int i3 = zzcta.zza;
            Intrinsics.checkNotNullParameter(componentActivity, "componentActivity");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Object systemService = componentActivity.getSystemService("companiondevice");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.companion.CompanionDeviceManager");
            ((CompanionDeviceManager) systemService).associate(request, callback, (Handler) null);
            zzcsqVar.zzc = 1;
            objAwait = completableDeferredCompletableDeferred$default.await(zzcsqVar);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        return ((Result) objAwait).getZza();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00e3 -> B:31:0x00e5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzy(Continuation continuation) {
        zzcsv zzcsvVar;
        int i;
        if (continuation instanceof zzcsv) {
            zzcsvVar = (zzcsv) continuation;
            int i2 = zzcsvVar.zzd;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzcsvVar.zzd = i2 - Integer.MIN_VALUE;
            } else {
                zzcsvVar = new zzcsv(this, continuation);
            }
        }
        Object obj = zzcsvVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzcsvVar.zzd;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.zzh.getApplicationInfo().targetSdkVersion >= 31 && Build.VERSION.SDK_INT == 33) {
                i = 0;
                if (i < 10) {
                }
            }
            return Unit.INSTANCE;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i = zzcsvVar.zza;
        ResultKt.throwOnFailure(obj);
        i++;
        if (i < 10 && !this.zzi.zza()) {
            String[] strArr = zzj;
            if (Log.isLoggable(strArr[0], 6)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 66);
                sb.append("Bluetooth connect permission not granted even after ");
                sb.append(i);
                sb.append(" second delay.");
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.e(strArr[0], sb2.toString());
                }
            }
            Duration.Companion companion = Duration.INSTANCE;
            long duration = DurationKt.toDuration(1, DurationUnit.SECONDS);
            zzcsvVar.zza = i;
            zzcsvVar.zzd = 1;
            if (DelayKt.m6353delayVtjQ1oo(duration, zzcsvVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i++;
            if (i < 10) {
                String[] strArr2 = zzj;
                if (Log.isLoggable(strArr2[0], 6)) {
                }
                Duration.Companion companion2 = Duration.INSTANCE;
                long duration2 = DurationKt.toDuration(1, DurationUnit.SECONDS);
                zzcsvVar.zza = i;
                zzcsvVar.zzd = 1;
                if (DelayKt.m6353delayVtjQ1oo(duration2, zzcsvVar) == coroutine_suspended) {
                }
                i++;
                if (i < 10) {
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final void zzz(final AssociationRequest associationRequest, final zzbpe zzbpeVar) {
        this.zzc.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzcsf
            @Override // com.google.android.gms.internal.wear_companion.zzdsv
            public final /* synthetic */ void zza(ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
                zzcsw.zzt(this.zza, zzbpeVar, associationRequest, componentActivity, zzeVar);
            }
        });
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager
    public final SingleValueStream zza(String deviceAddress, boolean z, ConnectionType connectionType) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(connectionType, "connectionType");
        if (deviceAddress.length() <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        zzbpe zzbpeVar = new zzbpe(null);
        if (!this.zzb.zzf().contains(deviceAddress)) {
            BluetoothDeviceFilter bluetoothDeviceFilterBuild = new BluetoothDeviceFilter.Builder().setAddress(deviceAddress).build();
            Intrinsics.checkNotNullExpressionValue(bluetoothDeviceFilterBuild, "build(...)");
            AssociationRequest.Builder builderAddDeviceFilter = new AssociationRequest.Builder().setSingleDevice(true).addDeviceFilter(bluetoothDeviceFilterBuild);
            if (z) {
                Intrinsics.checkNotNull(builderAddDeviceFilter);
                zzv(builderAddDeviceFilter, connectionType);
            }
            AssociationRequest associationRequestBuild = builderAddDeviceFilter.build();
            Intrinsics.checkNotNullExpressionValue(associationRequestBuild, "build(...)");
            zzz(associationRequestBuild, zzbpeVar);
            return zzbpeVar.zzc().map((Function1) zzcsh.zza);
        }
        String[] strArr = zzj;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Already associated.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return new zzbpe(com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd.zza).zzc();
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager
    public final SingleValueStream zzb(DiscoveryFilter discoveryFilter, boolean z, ConnectionType connectionType) {
        Intrinsics.checkNotNullParameter(connectionType, "connectionType");
        String[] strArr = zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Staring CDM discovery", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbpe zzbpeVar = new zzbpe(null);
        AssociationRequest.Builder builder = new AssociationRequest.Builder();
        zzcry zzcryVar = zzcry.zza;
        Iterator it = zzcryVar.zza(discoveryFilter, false).iterator();
        while (it.hasNext()) {
            builder.addDeviceFilter(new BluetoothLeDeviceFilter.Builder().setScanFilter((ScanFilter) it.next()).build());
        }
        Iterator it2 = zzcryVar.zza(discoveryFilter, true).iterator();
        while (it2.hasNext()) {
            builder.addDeviceFilter(new BluetoothLeDeviceFilter.Builder().setScanFilter((ScanFilter) it2.next()).build());
        }
        builder.addDeviceFilter(new BluetoothDeviceFilter.Builder().setAddress("").build());
        if (discoveryFilter != null && discoveryFilter.getIncludeWear2Devices()) {
            BluetoothLeDeviceFilter bluetoothLeDeviceFilterBuild = new BluetoothLeDeviceFilter.Builder().setScanFilter(zzcryVar.zzb(discoveryFilter, false)).build();
            Intrinsics.checkNotNullExpressionValue(bluetoothLeDeviceFilterBuild, "build(...)");
            builder.addDeviceFilter(bluetoothLeDeviceFilterBuild);
            BluetoothLeDeviceFilter bluetoothLeDeviceFilterBuild2 = new BluetoothLeDeviceFilter.Builder().setScanFilter(zzcryVar.zzb(discoveryFilter, true)).build();
            Intrinsics.checkNotNullExpressionValue(bluetoothLeDeviceFilterBuild2, "build(...)");
            builder.addDeviceFilter(bluetoothLeDeviceFilterBuild2);
            BluetoothLeDeviceFilter.Builder builder2 = new BluetoothLeDeviceFilter.Builder();
            ScanFilter.Builder builder3 = new ScanFilter.Builder();
            builder3.setManufacturerData(224, zzcrx.zzg(), zzcrx.zzh());
            if (discoveryFilter.getDeviceName() != null) {
                builder3.setDeviceName(discoveryFilter.getDeviceName());
            }
            ScanFilter scanFilterBuild = builder3.build();
            Intrinsics.checkNotNullExpressionValue(scanFilterBuild, "build(...)");
            BluetoothLeDeviceFilter bluetoothLeDeviceFilterBuild3 = builder2.setScanFilter(scanFilterBuild).build();
            Intrinsics.checkNotNullExpressionValue(bluetoothLeDeviceFilterBuild3, "build(...)");
            builder.addDeviceFilter(bluetoothLeDeviceFilterBuild3);
        }
        if (z) {
            zzv(builder, connectionType);
        }
        AssociationRequest associationRequestBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(associationRequestBuild, "build(...)");
        zzz(associationRequestBuild, zzbpeVar);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager
    public final SingleValueStream zzc(String deviceAddress) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        if (deviceAddress.length() <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        zzcta zzctaVar = this.zzb;
        if (zzctaVar.zzf().contains(deviceAddress)) {
            zzctaVar.zzd(deviceAddress);
            return new zzbpe(com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd.zza).zzc();
        }
        String[] strArr = zzj;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("Not currently associated", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
        return new zzbpe(com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd.zza).zzc();
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager
    public final boolean zzd(String deviceAddress) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        return this.zzb.zzf().contains(deviceAddress);
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager
    public final boolean zze() {
        return !this.zzb.zzf().isEmpty();
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager
    public final List zzf() {
        return this.zzb.zzf();
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager
    public final void zzg(String deviceAddress, boolean z) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze.zza()), null, null, new zzcsu(this, deviceAddress, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager
    public final Object zzh(Continuation continuation) {
        return zzi(this, continuation);
    }
}
