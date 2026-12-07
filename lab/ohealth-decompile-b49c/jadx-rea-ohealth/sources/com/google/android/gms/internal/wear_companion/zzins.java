package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.protogen.App;
import com.google.android.libraries.wear.protogen.SettingSpec;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes3.dex */
public final class zzins implements a {
    private final zzinn zza;
    private final App zzb;
    private final com.google.android.libraries.wear.protogen.manager.local.a zzc;
    private final zziot zzd;

    public zzins(zzinn coroutineDispatcher, App hostApp, com.google.android.libraries.wear.protogen.manager.local.a localSettingManager, zziot remoteSettingManager) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(hostApp, "hostApp");
        Intrinsics.checkNotNullParameter(localSettingManager, "localSettingManager");
        Intrinsics.checkNotNullParameter(remoteSettingManager, "remoteSettingManager");
        this.zza = coroutineDispatcher;
        this.zzb = hostApp;
        this.zzc = localSettingManager;
        this.zzd = remoteSettingManager;
    }

    public static final /* synthetic */ Object zzi(zzins zzinsVar, SettingSpec settingSpec, String str, Continuation continuation) {
        return zzino.zza(settingSpec) ? zzinsVar.zzc.c(settingSpec, str, continuation) : zzinsVar.zzd.zzb(settingSpec, str, continuation);
    }

    private final SingleValueStream zzk(SettingSpec settingSpec, String str) {
        ImmutableList<App> readers = settingSpec.getReaders();
        App app = this.zzb;
        if (readers.contains(app)) {
            CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(this.zza.zza());
            zzbpe zzbpeVar = new zzbpe(null);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new zzinp(this, settingSpec, str, zzbpeVar, null), 3, null);
            return zzbpeVar.zzc();
        }
        StringBuilder sb = new StringBuilder(app.toString().length() + 54 + String.valueOf(settingSpec).length());
        sb.append("Illegal setting fetch: app=");
        sb.append(app);
        sb.append(" is not reader for setting=");
        sb.append(settingSpec);
        throw new IllegalStateException(sb.toString());
    }

    private final SingleValueStream zzl(SettingSpec settingSpec, String str, Object obj) {
        String str2 = zzint.zza;
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb = new StringBuilder(str.length() + 12 + String.valueOf(obj).length());
            sb.append("Setting ");
            sb.append(str);
            sb.append(" to ");
            sb.append(obj);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        ImmutableList<App> writers = settingSpec.getWriters();
        App app = this.zzb;
        if (writers.contains(app)) {
            CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(this.zza.zza());
            zzbpe zzbpeVar = new zzbpe(null);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new zzinq(this, settingSpec, str, obj, zzbpeVar, null), 3, null);
            return zzbpeVar.zzc();
        }
        StringBuilder sb2 = new StringBuilder(app.toString().length() + 54 + String.valueOf(settingSpec).length());
        sb2.append("Illegal setting fetch: app=");
        sb2.append(app);
        sb2.append(" is not writer for setting=");
        sb2.append(settingSpec);
        throw new IllegalStateException(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009e, code lost:
    
        if (r7.a(r9, r10, r0) == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzm(SettingSpec settingSpec, String str, Object obj, Continuation continuation) {
        zzinr zzinrVar;
        if (continuation instanceof zzinr) {
            zzinrVar = (zzinr) continuation;
            int i = zzinrVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzinrVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzinrVar = new zzinr(this, continuation);
            }
        }
        Object obj2 = zzinrVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzinrVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            if (zzino.zza(settingSpec)) {
                String str2 = zzint.zza;
                if (Log.isLoggable(str2, 4)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(obj).length());
                    sb.append("Setting local setting ");
                    sb.append(str);
                    sb.append(" to ");
                    sb.append(obj);
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str2, it.next());
                    }
                }
                com.google.android.libraries.wear.protogen.manager.local.a aVar = this.zzc;
                zzinrVar.zzc = 1;
            } else {
                String str3 = zzint.zza;
                if (Log.isLoggable(str3, 4)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(obj).length());
                    sb2.append("Setting remote setting ");
                    sb2.append(str);
                    sb2.append(" to ");
                    sb2.append(obj);
                    Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str3, it2.next());
                    }
                }
                zziot zziotVar = this.zzd;
                zzinrVar.zzc = 2;
                Object objZzc = zziotVar.zzc(settingSpec, str, obj, zzinrVar);
                if (objZzc != coroutine_suspended) {
                    return objZzc;
                }
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
            return obj2;
        }
        ResultKt.throwOnFailure(obj2);
        return SuccessOrFailure.SUCCESS;
    }

    private final ValueStream zzn(SettingSpec settingSpec, String str) {
        return zzino.zza(settingSpec) ? this.zzc.d(settingSpec, str) : this.zzd.zzd(settingSpec, str);
    }

    @Override // com.google.android.libraries.wear.protogen.manager.a
    public final SingleValueStream zza(SharedSetting setting, Object obj) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        return zzl(setting, setting.getPath(), obj);
    }

    @Override // com.google.android.libraries.wear.protogen.manager.a
    public final SingleValueStream zzb(SharedSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        return zzk(setting, setting.getPath());
    }

    @Override // com.google.android.libraries.wear.protogen.manager.a
    public final ValueStream zzc(SharedSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        return zzn(setting, setting.getPath());
    }

    @Override // com.google.android.libraries.wear.protogen.manager.a
    public final SingleValueStream zzd(WatchSpecificSetting setting, String watchNodeId, Object obj) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        Intrinsics.checkNotNullParameter(watchNodeId, "watchNodeId");
        String path = setting.getPath();
        StringBuilder sb = new StringBuilder(path.length() + 1 + String.valueOf(watchNodeId).length());
        sb.append(path);
        sb.append("/");
        sb.append(watchNodeId);
        return zzl(setting, sb.toString(), obj);
    }

    @Override // com.google.android.libraries.wear.protogen.manager.a
    public final SingleValueStream zze(WatchSpecificSetting setting, String watchNodeId) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        Intrinsics.checkNotNullParameter(watchNodeId, "watchNodeId");
        String path = setting.getPath();
        StringBuilder sb = new StringBuilder(path.length() + 1 + String.valueOf(watchNodeId).length());
        sb.append(path);
        sb.append("/");
        sb.append(watchNodeId);
        return zzk(setting, sb.toString());
    }

    @Override // com.google.android.libraries.wear.protogen.manager.a
    public final ValueStream zzf(WatchSpecificSetting setting, String watchNodeId) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        Intrinsics.checkNotNullParameter(watchNodeId, "watchNodeId");
        String path = setting.getPath();
        StringBuilder sb = new StringBuilder(path.length() + 1 + String.valueOf(watchNodeId).length());
        sb.append(path);
        sb.append("/");
        sb.append(watchNodeId);
        return zzn(setting, sb.toString());
    }

    @Override // com.google.android.libraries.wear.protogen.manager.a
    public final void zzg(ValueStream valueStream) {
        Intrinsics.checkNotNullParameter(valueStream, "valueStream");
        this.zzc.e(valueStream);
        this.zzd.zze(valueStream);
    }

    @Override // com.google.android.libraries.wear.protogen.manager.a
    public /* bridge */ /* synthetic */ Flow zzh(ValueStream valueStream) {
        return super.zzh(valueStream);
    }
}
