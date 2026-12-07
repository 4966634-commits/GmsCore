package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.esim.service.EsimProfileHandlingService;
import com.google.android.libraries.wear.companion.proxy.service.WearProxyService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfni implements com.google.android.libraries.wear.companion.optin.permissions.zza {
    private static final zzfnb zzb = new zzfnb(null);
    private static final String zzi;
    public zzbpe zza;
    private final Context zzc;
    private final zzbpj zzd;
    private final zzdsw zze;
    private final zzfna zzf;
    private final List zzg;
    private final AtomicBoolean zzh;

    static {
        String strZzb = zzbne.zzb("PermissionManager");
        zzbni.zzb(strZzb);
        zzi = strZzb;
    }

    public zzfni(Context appContext, zzbpj eventLogger, zzdsw invisibleActivityProvider, zzfna permissionGroup) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        Intrinsics.checkNotNullParameter(permissionGroup, "permissionGroup");
        this.zzc = appContext;
        this.zzd = eventLogger;
        this.zze = invisibleActivityProvider;
        this.zzf = permissionGroup;
        this.zzg = permissionGroup.zza();
        this.zzh = new AtomicBoolean(false);
    }

    public static /* synthetic */ void zzj(zzfni zzfniVar, zzbpe zzbpeVar, ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(zzeVar, "<unused var>");
        List list = zzfniVar.zzg;
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (activity.shouldShowRequestPermissionRationale((String) it.next())) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        activity.finish();
        zzbpeVar.zzb(Boolean.valueOf(z));
        zzfniVar.zzh.set(false);
    }

    public static /* synthetic */ void zzk(final zzfni zzfniVar, final ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(registry, "registry");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ActivityResultLauncher activityResultLauncherZza = registry.zza("permission_key", activity, new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.google.android.gms.internal.wear_companion.zzfnf
            @Override // androidx.activity.result.ActivityResultCallback
            public final /* synthetic */ void onActivityResult(Object obj) {
                zzfni.zzn(booleanRef, activity, zzfniVar, (Map) obj);
            }
        });
        activity.getLifecycle().addObserver(new zzfnh(booleanRef, activity, zzfniVar));
        activityResultLauncherZza.launch(zzfniVar.zzg.toArray(new String[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzl(ComponentActivity componentActivity, zzfni zzfniVar, zzbpe zzbpeVar, ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        componentActivity.finish();
        boolean zZza = zzfniVar.zza();
        String str = zzi;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(zZza).length() + 33);
            sb.append("Permission granted from setting: ");
            sb.append(zZza);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str, it2.next());
            }
        }
        if (zzfniVar.zzf == zzfna.zzd && zZza) {
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(WearProxyService.zza.zza(zzfniVar.zzc, zzfniVar.zzd, zzcom.zzf));
            if (objM4798errorOrNullimpl != null) {
                Exception exc = (Exception) objM4798errorOrNullimpl;
                if (Log.isLoggable(str, 5)) {
                    Iterator<String> it3 = StringsKt.chunked("Failed to start proxy service!", 4064 - str.length()).iterator();
                    while (it3.hasNext()) {
                        Log.w(str, it3.next(), exc);
                    }
                }
            }
        } else if (Log.isLoggable(str, 5)) {
            Iterator<String> it4 = StringsKt.chunked("Not starting WearProxyService: permission not granted by system setting", 4064 - str.length()).iterator();
            while (it4.hasNext()) {
                Log.w(str, it4.next());
            }
        }
        zzbpeVar.zzb(Boolean.valueOf(zZza));
        zzfniVar.zzh.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzm(Ref.BooleanRef booleanRef, ComponentActivity componentActivity, zzfni zzfniVar, Map map) {
        if (booleanRef.element) {
            return;
        }
        boolean z = true;
        booleanRef.element = true;
        componentActivity.finish();
        if (map.isEmpty()) {
            z = false;
            break;
        }
        Collection collectionValues = map.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (!((Boolean) it.next()).booleanValue()) {
                    z = false;
                    break;
                }
            }
        }
        zzfna zzfnaVar = zzfniVar.zzf;
        if (zzfnaVar == zzfna.zzd && z) {
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(WearProxyService.zza.zza(zzfniVar.zzc, zzfniVar.zzd, zzcom.zzf));
            if (objM4798errorOrNullimpl != null) {
                Exception exc = (Exception) objM4798errorOrNullimpl;
                String str = zzi;
                if (Log.isLoggable(str, 5)) {
                    Iterator<String> it2 = StringsKt.chunked("Failed to start proxy service!", 4064 - str.length()).iterator();
                    while (it2.hasNext()) {
                        Log.w(str, it2.next(), exc);
                    }
                }
            }
        } else {
            String str2 = zzi;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it3 = StringsKt.chunked("Not starting WearProxyService: permission not granted", 4064 - str2.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str2, it3.next());
                }
            }
        }
        if (zzfnaVar == zzfna.zze) {
            EsimProfileHandlingService.zza.zza(zzfniVar.zzc);
        }
        zzfniVar.zze().zzb(Boolean.valueOf(z));
        zzfniVar.zzh.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzn(Ref.BooleanRef booleanRef, ComponentActivity componentActivity, zzfni zzfniVar, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = zzi;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Set setEntrySet = it.entrySet();
            new StringBuilder(String.valueOf(setEntrySet).length() + 27);
            Objects.toString(setEntrySet);
            Iterator<String> it2 = StringsKt.chunked("Permission request result: ".concat(String.valueOf(setEntrySet)), 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str, it2.next());
            }
        }
        zzm(booleanRef, componentActivity, zzfniVar, it);
    }

    @Override // com.google.android.libraries.wear.companion.optin.permissions.zza
    public final boolean zza() {
        Iterator it = this.zzg.iterator();
        if (!it.hasNext()) {
            return true;
        }
        String str = (String) it.next();
        int iCheckSelfPermission = this.zzc.checkSelfPermission(str);
        String str2 = zzi;
        if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 52 + String.valueOf(iCheckSelfPermission).length());
            sb.append("For permission ");
            sb.append(str);
            sb.append(", granted: true, existingPermission: ");
            sb.append(iCheckSelfPermission);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        return iCheckSelfPermission == 0;
    }

    @Override // com.google.android.libraries.wear.companion.optin.permissions.zza
    public final SingleValueStream zzb() {
        if (this.zzh.getAndSet(true)) {
            throw new IllegalStateException("Permission request is already in progress");
        }
        zzbpe zzbpeVar = new zzbpe(null);
        Intrinsics.checkNotNullParameter(zzbpeVar, "<set-?>");
        this.zza = zzbpeVar;
        this.zze.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzfnd
            @Override // com.google.android.gms.internal.wear_companion.zzdsv
            public final /* synthetic */ void zza(ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
                zzfni.zzk(this.zza, componentActivity, zzeVar);
            }
        });
        return zze().zzc();
    }

    @Override // com.google.android.libraries.wear.companion.optin.permissions.zza
    public final SingleValueStream zzc() {
        if (this.zzh.getAndSet(true)) {
            throw new IllegalStateException("Permission request is already in progress");
        }
        final zzbpe zzbpeVar = new zzbpe(null);
        this.zze.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzfng
            @Override // com.google.android.gms.internal.wear_companion.zzdsv
            public final /* synthetic */ void zza(ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
                zzfni.zzj(this.zza, zzbpeVar, componentActivity, zzeVar);
            }
        });
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.optin.permissions.zza
    public final SingleValueStream zzd() {
        if (this.zzh.getAndSet(true)) {
            throw new IllegalStateException("Permission request is already in progress");
        }
        final zzbpe zzbpeVar = new zzbpe(null);
        this.zze.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzfnc
            @Override // com.google.android.gms.internal.wear_companion.zzdsv
            public final /* synthetic */ void zza(final ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(registry, "registry");
                ActivityResultContracts.StartActivityForResult startActivityForResult = new ActivityResultContracts.StartActivityForResult();
                final zzfni zzfniVar = this.zza;
                final zzbpe zzbpeVar2 = zzbpeVar;
                ActivityResultLauncher activityResultLauncherZza = registry.zza("permission_key", activity, startActivityForResult, new ActivityResultCallback() { // from class: com.google.android.gms.internal.wear_companion.zzfne
                    @Override // androidx.activity.result.ActivityResultCallback
                    public final /* synthetic */ void onActivityResult(Object obj) {
                        zzfni.zzl(activity, zzfniVar, zzbpeVar2, (ActivityResult) obj);
                    }
                });
                Intent data = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", activity.getPackageName(), null));
                Intrinsics.checkNotNullExpressionValue(data, "setData(...)");
                activityResultLauncherZza.launch(data);
            }
        });
        return zzbpeVar.zzc();
    }

    public final zzbpe zze() {
        zzbpe zzbpeVar = this.zza;
        if (zzbpeVar != null) {
            return zzbpeVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionGrantedStreamSource");
        return null;
    }
}
