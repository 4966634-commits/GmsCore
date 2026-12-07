package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.libraries.wear.protogen.SettingSpec;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zziok extends zzbir {
    private static final zzioi zza = new zzioi(null);
    private static final String zzj;
    private final SettingSpec zzb;
    private final String zzc;
    private final zzblv zzd;
    private final zzbjj zze;
    private long zzf;
    private Object zzg;
    private final zzbpg zzh;
    private final CoroutineScope zzi;

    static {
        String strZzb = zzbne.zzb("DataEventListener");
        zzbni.zzb(strZzb);
        zzj = strZzb;
    }

    public zziok(SettingSpec settingSpec, String path, zzblv localNodeIdProvider, zzbjj registerableDataClient, long j, Object obj, zzbpg settingValueStreamSource, zzinn coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(settingSpec, "settingSpec");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(localNodeIdProvider, "localNodeIdProvider");
        Intrinsics.checkNotNullParameter(registerableDataClient, "registerableDataClient");
        Intrinsics.checkNotNullParameter(settingValueStreamSource, "settingValueStreamSource");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.zzb = settingSpec;
        this.zzc = path;
        this.zzd = localNodeIdProvider;
        this.zze = registerableDataClient;
        this.zzf = j;
        this.zzg = obj;
        this.zzh = settingValueStreamSource;
        this.zzi = CoroutineScopeKt.CoroutineScope(coroutineDispatcher.zza());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) throws zzjkj {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        if (dataEvent.getType() == 2) {
            String str = zzj;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Data item delete received. Ignoring.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        byte[] data = dataEvent.getDataItem().getData();
        if (data == null) {
            String str2 = zzj;
            if (Log.isLoggable(str2, 5)) {
                String path = dataEvent.getDataItem().getUri().getPath();
                String str3 = this.zzc;
                StringBuilder sb = new StringBuilder(String.valueOf(path).length() + 42 + String.valueOf(str3).length() + 12);
                sb.append("Received null data item at ");
                sb.append(path);
                sb.append(" (listening to ");
                sb.append(str3);
                sb.append(")! Ignoring.");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next());
                }
                return;
            }
            return;
        }
        zzr zzrVarZzd = zzr.zzd(data);
        Intrinsics.checkNotNullExpressionValue(zzrVarZzd, "parseFrom(...)");
        long jZzc = zzrVarZzd.zzc();
        if (this.zzf < jZzc) {
            Object objZza = zziov.zza(zzrVarZzd, this.zzb);
            if (objZza == null) {
                String str4 = zzj;
                if (Log.isLoggable(str4, 5)) {
                    Iterator<String> it3 = StringsKt.chunked("setting value is null", 4064 - str4.length()).iterator();
                    while (it3.hasNext()) {
                        Log.w(str4, it3.next());
                    }
                }
            } else if (Intrinsics.areEqual(objZza, this.zzg)) {
                String str5 = zzj;
                if (Log.isLoggable(str5, zzbne.zza() ? 3 : 4)) {
                    Iterator<String> it4 = StringsKt.chunked("setting value unchanged; event will not propagate", 4064 - str5.length()).iterator();
                    while (it4.hasNext()) {
                        Log.d(str5, it4.next());
                    }
                    return;
                }
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(this.zzi, null, null, new zzioj(objZza, this, dataEvent.getDataItem().getUri().getHost(), null), 3, null);
            this.zzf = jZzc;
            this.zzg = objZza;
        }
    }

    public final nkm zzc() {
        return this.zze.zzc("*", this.zzc, this);
    }

    public final void zzd() {
        this.zze.zzf("*", this.zzc, this);
    }
}
