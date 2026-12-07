package com.google.android.libraries.wear.companion.remoteintent.service;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.internal.wear_companion.zzafz;
import com.google.android.gms.internal.wear_companion.zzaga;
import com.google.android.gms.internal.wear_companion.zzagb;
import com.google.android.gms.internal.wear_companion.zzagc;
import com.google.android.gms.internal.wear_companion.zzagh;
import com.google.android.gms.wearable.DataMap;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzi extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Intent zzb;
    final /* synthetic */ OpenRemoteIntentService zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzi(Intent intent, OpenRemoteIntentService openRemoteIntentService, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = intent;
        this.zzc = openRemoteIntentService;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzi(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzi) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        Intent intent = this.zzb;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Uri data = intent.getData();
        String str = intent.getPackage();
        String type = intent.getType();
        Set<String> categories = intent.getCategories();
        Bundle extras = intent.getExtras();
        zzagb zzagbVarZzb = zzagc.zzb();
        zzagbVarZzb.zzc(intent.getAction());
        if (data != null) {
            zzagbVarZzb.zzd(data.toString());
        }
        if (str != null) {
            zzagbVarZzb.zze(str);
        }
        if (type != null) {
            zzagbVarZzb.zzf(type);
        }
        if (extras != null) {
            DataMap dataMapFromBundle = DataMap.fromBundle(extras);
            zzafz zzafzVarZzb = zzaga.zzb();
            zzafzVarZzb.zzb(dataMapFromBundle);
            zzagbVarZzb.zzg(zzafzVarZzb.zza());
        }
        if (categories != null) {
            DataMap dataMap = new DataMap();
            dataMap.putStringArray("categories", (String[]) categories.toArray(new String[0]));
            zzagbVarZzb.zzb(dataMap);
        }
        Intrinsics.checkNotNull(zzagbVarZzb);
        zzagbVarZzb.zzh(zzagh.ACTIVITY_THIRD_PARTY);
        OpenRemoteIntentService openRemoteIntentService = this.zzc;
        String str2 = this.zzd;
        zzagc zzagcVarZza = zzagbVarZzb.zza();
        Intrinsics.checkNotNullExpressionValue(zzagcVarZza, "build(...)");
        this.zza = 1;
        Object objZzg = openRemoteIntentService.zzg(str2, zzagcVarZza, this);
        return objZzg == coroutine_suspended ? coroutine_suspended : objZzg;
    }
}
