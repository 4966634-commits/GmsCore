package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzeqh extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzeqi zzb;
    final /* synthetic */ CompletableJob zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeqh(zzeqi zzeqiVar, CompletableJob completableJob, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzeqiVar;
        this.zzc = completableJob;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzeqh zzeqhVar = new zzeqh(this.zzb, this.zzc, continuation);
        zzeqhVar.zzd = obj;
        return zzeqhVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeqh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        CoroutineScope coroutineScope2;
        CoroutineScope coroutineScope3;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope4 = (CoroutineScope) this.zzd;
            a aVar = this.zzb.zzc;
            SharedSetting SETTING_MUTED_APPS = com.google.android.clockwork.api.common.settings.zzat.zzc;
            Intrinsics.checkNotNullExpressionValue(SETTING_MUTED_APPS, "SETTING_MUTED_APPS");
            SingleValueStream singleValueStreamZzb = aVar.zzb(SETTING_MUTED_APPS);
            this.zzd = coroutineScope4;
            this.zza = 1;
            Object objAwait = singleValueStreamZzb.await(this);
            if (objAwait != coroutine_suspended) {
                coroutineScope = coroutineScope4;
                obj = objAwait;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            coroutineScope3 = (CoroutineScope) this.zzd;
            ResultKt.throwOnFailure(obj);
            str = zzeqi.zzi;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Initial fetch completed.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            coroutineScope2 = coroutineScope3;
            this.zzc.complete();
            zzeqi zzeqiVar = this.zzb;
            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new zzeqf(zzeqiVar, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new zzeqg(zzeqiVar, null), 3, null);
            return Unit.INSTANCE;
        }
        coroutineScope = (CoroutineScope) this.zzd;
        ResultKt.throwOnFailure(obj);
        SettingResult settingResult = (SettingResult) obj;
        if (settingResult.getIsError()) {
            String str2 = zzeqi.zzi;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it2 = StringsKt.chunked("Initial fetch completed with error.", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next());
                }
            }
            coroutineScope2 = coroutineScope;
            this.zzc.complete();
            zzeqi zzeqiVar2 = this.zzb;
            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new zzeqf(zzeqiVar2, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new zzeqg(zzeqiVar2, null), 3, null);
            return Unit.INSTANCE;
        }
        zzeqi zzeqiVar3 = this.zzb;
        com.google.android.clockwork.api.common.settings.zzaq zzaqVar = (com.google.android.clockwork.api.common.settings.zzaq) settingResult.getValue();
        this.zzd = coroutineScope;
        this.zza = 2;
        if (zzeqiVar3.zzs(zzaqVar, this) != coroutine_suspended) {
            coroutineScope3 = coroutineScope;
            str = zzeqi.zzi;
            if (Log.isLoggable(str, 4)) {
            }
            coroutineScope2 = coroutineScope3;
            this.zzc.complete();
            zzeqi zzeqiVar22 = this.zzb;
            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new zzeqf(zzeqiVar22, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new zzeqg(zzeqiVar22, null), 3, null);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
