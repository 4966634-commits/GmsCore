package com.google.android.libraries.wear.protogen.manager.local;

import android.util.Log;
import androidx.annotation.OpenForTesting;
import com.google.android.gms.internal.wear_companion.zzbji;
import com.google.android.gms.internal.wear_companion.zzbpg;
import com.google.android.gms.internal.wear_companion.zzinn;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.internal.wear_companion.zzq;
import com.google.android.gms.internal.wear_companion.zzr;
import com.google.android.gms.internal.wear_companion.zzt;
import com.google.android.gms.internal.wear_companion.zzv;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.protogen.SettingSpec;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.zze;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ihq;
import com.oplus.aiunit.vision.trq;
import com.oplus.aiunit.vision.urr;
import com.oplus.aiunit.vision.v1s;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;

@OpenForTesting
/* loaded from: classes4.dex */
public final class a {
    public final v1s a;
    public final zzinn b;
    public final zzbji c;
    public final ConcurrentHashMap d;

    public a(v1s settingDao, zzinn coroutineDispatcher, zzbji dataClientWriter) {
        Intrinsics.checkNotNullParameter(settingDao, "settingDao");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        this.a = settingDao;
        this.b = coroutineDispatcher;
        this.c = dataClientWriter;
        this.d = new ConcurrentHashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007f, code lost:
    
        if (r12.b(r1, r6) == r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b6, code lost:
    
        if (r12.a(r1, r6) == r0) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @OpenForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object b(a aVar, String str, Object obj, Continuation continuation) {
        zzd zzdVar;
        zzv zzvVar;
        Object obj2;
        if (continuation instanceof zzd) {
            zzdVar = (zzd) continuation;
            int i = zzdVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzdVar = new zzd(aVar, continuation);
            }
        }
        zzd zzdVar2 = zzdVar;
        Object objZzb = zzdVar2.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdVar2.zzf;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            if (obj instanceof Integer) {
                v1s v1sVar = aVar.a;
                trq trqVar = new trq(str, ((Number) obj).intValue());
                zzdVar2.zza = aVar;
                zzdVar2.zzb = str;
                zzdVar2.zzc = obj;
                zzdVar2.zzf = 1;
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new UnsupportedOperationException("Custom local settings are not supported");
                }
                v1s v1sVar2 = aVar.a;
                ihq ihqVar = new ihq(str, ((Boolean) obj).booleanValue());
                zzdVar2.zza = aVar;
                zzdVar2.zzb = str;
                zzdVar2.zzc = obj;
                zzdVar2.zzf = 2;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            obj = zzdVar2.zzc;
            str = (String) zzdVar2.zzb;
            aVar = (a) zzdVar2.zza;
            ResultKt.throwOnFailure(objZzb);
            zzt zztVarZzo = zzv.zzo();
            zztVarZzo.zza(((Number) obj).intValue());
            zzvVar = (zzv) zztVarZzo.zzR();
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = zzdVar2.zzb;
                str = (String) zzdVar2.zza;
                ResultKt.throwOnFailure(objZzb);
                if (!((SuccessOrFailure) objZzb).isSuccess()) {
                    String str2 = urr.a;
                    if (Log.isLoggable(str2, 5)) {
                        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 31 + String.valueOf(obj2).length() + 14);
                        sb.append("Failed to write LocalSetting[");
                        sb.append(str);
                        sb.append(Consistents.SPLIT_DOS);
                        sb.append(obj2);
                        sb.append("] as data item");
                        Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                        while (it.hasNext()) {
                            Log.w(str2, it.next());
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            obj = zzdVar2.zzc;
            str = (String) zzdVar2.zzb;
            aVar = (a) zzdVar2.zza;
            ResultKt.throwOnFailure(objZzb);
            zzt zztVarZzo2 = zzv.zzo();
            zztVarZzo2.zzb(((Boolean) obj).booleanValue());
            zzvVar = (zzv) zztVarZzo2.zzR();
        }
        Intrinsics.checkNotNull(zzvVar);
        zzq zzqVarZze = zzr.zze();
        zzqVarZze.zza(zzvVar);
        zzjjo zzjjoVarZzR = zzqVarZze.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzbji zzbjiVar = aVar.c;
        byte[] bArrZzah = ((zzr) zzjjoVarZzR).zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        zzdVar2.zza = str;
        zzdVar2.zzb = obj;
        zzdVar2.zzc = null;
        zzdVar2.zzf = 3;
        objZzb = zzbji.zzb(zzbjiVar, String.valueOf(str).concat("/local_setting"), bArrZzah, null, false, zzdVar2, 12, null);
        if (objZzb != coroutine_suspended) {
            obj2 = obj;
            if (!((SuccessOrFailure) objZzb).isSuccess()) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @OpenForTesting
    public final Object a(String str, Object obj, Continuation continuation) {
        return b(this, str, obj, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (r8 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0078, code lost:
    
        if (r8 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007a, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(SettingSpec settingSpec, String str, Continuation continuation) {
        zzc zzcVar;
        if (continuation instanceof zzc) {
            zzcVar = (zzc) continuation;
            int i = zzcVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcVar = new zzc(this, continuation);
            }
        }
        Object objZzc = zzcVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            Class payloadType = settingSpec.getPayloadType();
            if (Intrinsics.areEqual(payloadType, Integer.TYPE) || Intrinsics.areEqual(payloadType, Integer.class)) {
                v1s v1sVar = this.a;
                zzcVar.zzc = 1;
                objZzc = v1sVar.zzc(str, zzcVar);
            } else {
                if (!Intrinsics.areEqual(payloadType, Boolean.TYPE) && !Intrinsics.areEqual(payloadType, Boolean.class)) {
                    throw new UnsupportedOperationException("Custom local settings are not supported");
                }
                v1s v1sVar2 = this.a;
                zzcVar.zzc = 2;
                objZzc = v1sVar2.zza(str, zzcVar);
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzc);
        }
        return SettingResult.INSTANCE.of(zze.zzb, objZzc);
    }

    public final ValueStream d(SettingSpec setting, String path) {
        Flow flowZzd;
        Intrinsics.checkNotNullParameter(setting, "setting");
        Intrinsics.checkNotNullParameter(path, "path");
        zzbpg zzbpgVar = new zzbpg(null);
        ValueStream valueStreamZzc = zzbpgVar.zzc();
        Class payloadType = setting.getPayloadType();
        if (Intrinsics.areEqual(payloadType, Integer.TYPE) || Intrinsics.areEqual(payloadType, Integer.class)) {
            flowZzd = this.a.zzd(path);
            Intrinsics.checkNotNull(flowZzd, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of com.google.android.libraries.wear.protogen.manager.local.LocalSettingManager.subscribeTo?>");
        } else {
            if (!Intrinsics.areEqual(payloadType, Boolean.TYPE) && !Intrinsics.areEqual(payloadType, Boolean.class)) {
                throw new UnsupportedOperationException("Custom local settings are not supported");
            }
            flowZzd = this.a.zzb(path);
            Intrinsics.checkNotNull(flowZzd, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of com.google.android.libraries.wear.protogen.manager.local.LocalSettingManager.subscribeTo?>");
        }
        this.d.put(valueStreamZzc, BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.b.zza()), null, null, new zzf(flowZzd, zzbpgVar, null), 3, null));
        return valueStreamZzc;
    }

    public final void e(ValueStream valueStream) {
        Intrinsics.checkNotNullParameter(valueStream, "valueStream");
        Job job = (Job) this.d.remove(valueStream);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }
}
