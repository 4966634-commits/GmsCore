package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzilg extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    int zzd;
    final /* synthetic */ List zze;
    final /* synthetic */ zzilr zzf;
    private /* synthetic */ Object zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzilg(List list, zzilr zzilrVar, Continuation continuation) {
        super(2, continuation);
        this.zze = list;
        this.zzf = zzilrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzilg zzilgVar = new zzilg(this.zze, this.zzf, continuation);
        zzilgVar.zzg = obj;
        return zzilgVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzilg) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00bb, code lost:
    
        if (r2 != r1) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0197  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0189 -> B:40:0x018a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        char c;
        Object objAwaitAll;
        Iterator it;
        Collection collection;
        zzilr zzilrVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzd;
        zzilx zzilxVar = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.zzg;
            List list = this.zze;
            zzilr zzilrVar2 = this.zzf;
            List<String> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (String str : list2) {
                String strZza = zzrb.zzb.zza();
                StringBuilder sb = new StringBuilder(strZza.length() + 1 + String.valueOf(str).length());
                sb.append(strZza);
                sb.append("/");
                sb.append(str);
                String string = sb.toString();
                zzrf zzrfVarZza = zzrk.zza();
                zzrg zzrgVarZza = zzrh.zza();
                zzrgVarZza.zza(str);
                zzrfVarZza.zzb(zzrgVarZza);
                zzjjo zzjjoVarZzR = zzrfVarZza.zzR();
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                zzilf zzilfVar = new zzilf(zzilrVar2, (zzrk) zzjjoVarZzR, string, null);
                ArrayList arrayList2 = arrayList;
                arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, zzilfVar, 3, null));
                arrayList = arrayList2;
            }
            c = 0;
            this.zzd = 1;
            objAwaitAll = AwaitKt.awaitAll(arrayList, this);
        } else if (i != 1) {
            collection = (Collection) this.zzc;
            it = (Iterator) this.zzb;
            Collection collection2 = (Collection) this.zza;
            zzilrVar = (zzilr) this.zzg;
            ResultKt.throwOnFailure(obj);
            Object objZzp = obj;
            c = 0;
            collection.add((byte[]) objZzp);
            collection = collection2;
            if (it.hasNext()) {
                Object zza = ((Result) it.next()).getZza();
                if (true == (zza instanceof com.google.android.libraries.wear.common.result.zza)) {
                    zza = null;
                }
                if (zza == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                this.zzg = zzilrVar;
                this.zza = collection;
                this.zzb = it;
                this.zzc = collection;
                this.zzd = 2;
                objZzp = zzilrVar.zzp((zzbjb) zza, this);
                if (objZzp != coroutine_suspended) {
                    collection2 = collection;
                    collection.add((byte[]) objZzp);
                    collection = collection2;
                    if (it.hasNext()) {
                        List list3 = (List) collection;
                        if (list3.contains(null)) {
                            String[] strArr = this.zzf.zzm;
                            if (Log.isLoggable(strArr[c], 6)) {
                                for (String str2 : StringsKt.chunked("Failed to fetch one or more raw system licenses. Failing.", (4063 - strArr[1].length()) - strArr[c].length())) {
                                    String str3 = strArr[1];
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                                    sb2.append(str3);
                                    sb2.append(" ");
                                    sb2.append(str2);
                                    Log.e(strArr[c], sb2.toString());
                                }
                            }
                            return null;
                        }
                        zzilr zzilrVar3 = this.zzf;
                        zzima zzimaVar = zzilrVar3.zzf;
                        if (zzimaVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("systemLicensesExtractor");
                            zzimaVar = null;
                        }
                        List<byte[]> list4 = list3;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                        for (byte[] bArr : list4) {
                            if (bArr == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            arrayList3.add(bArr);
                        }
                        List listZza = zzimaVar.zza(arrayList3);
                        zzilx zzilxVar2 = zzilrVar3.zzh;
                        if (zzilxVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("systemLicensesHtmlGenerator");
                        } else {
                            zzilxVar = zzilxVar2;
                        }
                        return zzilxVar.zza(listZza);
                    }
                }
                return coroutine_suspended;
            }
        } else {
            ResultKt.throwOnFailure(obj);
            objAwaitAll = obj;
            c = 0;
        }
        List list5 = (List) objAwaitAll;
        if (!(list5 instanceof Collection) || !list5.isEmpty()) {
            Iterator it2 = list5.iterator();
            while (it2.hasNext()) {
                if (Result.m4802isFailureimpl(((Result) it2.next()).getZza())) {
                    String[] strArr2 = this.zzf.zzm;
                    if (Log.isLoggable(strArr2[c], 6)) {
                        for (String str4 : StringsKt.chunked("Failed to fetch one or more system license data items. Failing.", (4063 - strArr2[1].length()) - strArr2[c].length())) {
                            String str5 = strArr2[1];
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                            sb3.append(str5);
                            sb3.append(" ");
                            sb3.append(str4);
                            Log.e(strArr2[c], sb3.toString());
                        }
                    }
                    return null;
                }
            }
        }
        zzilr zzilrVar4 = this.zzf;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
        it = list5.iterator();
        collection = arrayList4;
        zzilrVar = zzilrVar4;
        if (it.hasNext()) {
        }
    }
}
