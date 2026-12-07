package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.util.Log;
import com.google.android.gms.wearable.MessageOptions;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzdvc extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ Ref.ObjectRef zzd;
    final /* synthetic */ Ref.ObjectRef zze;
    final /* synthetic */ zzdvn zzf;
    final /* synthetic */ Ref.ObjectRef zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdvc(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, zzdvn zzdvnVar, Ref.ObjectRef objectRef3, Continuation continuation) {
        super(2, continuation);
        this.zzd = objectRef;
        this.zze = objectRef2;
        this.zzf = zzdvnVar;
        this.zzg = objectRef3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdvc zzdvcVar = new zzdvc(this.zzd, this.zze, this.zzf, this.zzg, continuation);
        zzdvcVar.zzc = obj;
        return zzdvcVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdvc) create((zzdxk) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0268, code lost:
    
        if (r0.zzm(r17) == r7) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0225, code lost:
    
        if (kotlinx.coroutines.DelayKt.m6353delayVtjQ1oo(r2, r17) != r7) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0243, code lost:
    
        if (r1.zzn(r2, r3, r17) != r7) goto L99;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01fe  */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v25, types: [T, java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzdww zzdwwVarZzb;
        zzduh zzduhVar;
        Object objZzo;
        zzdxk zzdxkVar;
        List list;
        zzdxk zzdxkVar2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzdxk zzdxkVar3 = (zzdxk) this.zzc;
            if (zzdxkVar3 instanceof zzdxj) {
                String str = zzdvn.zzh;
                if (Log.isLoggable(str, 4)) {
                    zzdww zzdwwVarZzb2 = ((zzdxj) zzdxkVar3).zzb();
                    StringBuilder sb = new StringBuilder(String.valueOf(zzdwwVarZzb2).length() + 38);
                    sb.append("Processing sync data request of type ");
                    sb.append(zzdwwVarZzb2);
                    sb.append(".");
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str, it.next());
                    }
                }
                Ref.ObjectRef objectRef = this.zzd;
                zzduy zzduyVar = (zzduy) objectRef.element;
                Bitmap bitmapZza = zzduyVar != null ? zzduyVar.zza() : null;
                zzdxj zzdxjVar = (zzdxj) zzdxkVar3;
                Bitmap bitmapZzb = zzdxjVar.zza().zzb();
                boolean z = false;
                boolean z2 = !(bitmapZza == null && bitmapZzb == null) && (bitmapZza == null || bitmapZzb == null || !bitmapZza.sameAs(bitmapZzb));
                String str2 = zzdvn.zzh;
                if (Log.isLoggable(str2, 4)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(z2).length() + 19);
                    sb2.append("hasArtworkChanged: ");
                    sb2.append(z2);
                    Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str2, it2.next());
                    }
                }
                if (z2) {
                    zzduy zzduyVar2 = (zzduy) objectRef.element;
                    if (zzduyVar2 != null) {
                        zzduyVar2.zzd();
                    }
                    Bitmap bitmapZzb2 = zzdxjVar.zza().zzb();
                    objectRef.element = bitmapZzb2 != null ? zzdvn.zzh(this.zzf, bitmapZzb2) : 0;
                }
                boolean zAreEqual = Intrinsics.areEqual(objectRef.element, this.zze.element);
                boolean z3 = !zAreEqual;
                zzdwwVarZzb = !zAreEqual ? zzdww.zzb : zzdxjVar.zzb();
                List list2 = (List) this.zzg.element;
                List listZzg = zzdxjVar.zza().zzg();
                List list3 = list2;
                if (list3 == null || list3.isEmpty() || (list = listZzg) == null || list.isEmpty() || list2.size() != listZzg.size()) {
                    zzduhVar = null;
                } else {
                    Iterator it3 = listZzg.iterator();
                    Object obj2 = null;
                    while (true) {
                        if (it3.hasNext()) {
                            Object next = it3.next();
                            zzduh zzduhVar2 = (zzduh) next;
                            List<zzduh> list4 = list2;
                            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                for (zzduh zzduhVar3 : list4) {
                                    if (!Intrinsics.areEqual(zzduhVar2.zzb(), zzduhVar3.zzb()) || !Intrinsics.areEqual(zzduhVar2.zza(), zzduhVar3.zza())) {
                                    }
                                }
                            }
                            if (z) {
                                break;
                            }
                            obj2 = next;
                            z = true;
                        } else if (!z) {
                            break;
                        }
                    }
                    obj2 = null;
                    zzduhVar = (zzduh) obj2;
                }
                zzdzu zzdzuVarZza = zzdxjVar.zza();
                zzduy zzduyVar3 = (zzduy) objectRef.element;
                MessageOptions messageOptionsZzb = zzdwwVarZzb.zzb();
                zzdvn zzdvnVar = this.zzf;
                this.zzc = zzdxkVar3;
                this.zza = zzdwwVarZzb;
                this.zzb = 1;
                objZzo = zzdvnVar.zzo(zzdzuVarZza, z3, messageOptionsZzb, zzduyVar3, zzduhVar, this);
                if (objZzo != coroutine_suspended) {
                    zzdxkVar = zzdxkVar3;
                    if (((Boolean) objZzo).booleanValue()) {
                    }
                    zzdxkVar2 = zzdxkVar;
                    zzdvn zzdvnVar2 = this.zzf;
                    zzdzu zzdzuVarZza2 = ((zzdxj) zzdxkVar2).zza();
                    zzduy zzduyVar4 = (zzduy) this.zzd.element;
                    this.zzc = zzdxkVar2;
                    this.zza = null;
                    this.zzb = 3;
                }
            } else {
                if (!(zzdxkVar3 instanceof zzdxi)) {
                    throw new NoWhenBranchMatchedException();
                }
                zzdvn zzdvnVar3 = this.zzf;
                this.zzb = 4;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            zzdww zzdwwVar = (zzdww) this.zza;
            zzdxkVar = (zzdxk) this.zzc;
            ResultKt.throwOnFailure(obj);
            zzdwwVarZzb = zzdwwVar;
            objZzo = obj;
            if (((Boolean) objZzo).booleanValue()) {
                this.zze.element = this.zzd.element;
                this.zzg.element = ((zzdxj) zzdxkVar).zza().zzg();
                long jZza = zzdwwVarZzb.zza();
                this.zzc = zzdxkVar;
                this.zza = null;
                this.zzb = 2;
            }
            zzdxkVar2 = zzdxkVar;
            zzdvn zzdvnVar22 = this.zzf;
            zzdzu zzdzuVarZza22 = ((zzdxj) zzdxkVar2).zza();
            zzduy zzduyVar42 = (zzduy) this.zzd.element;
            this.zzc = zzdxkVar2;
            this.zza = null;
            this.zzb = 3;
        } else if (i == 2) {
            zzdxkVar2 = (zzdxk) this.zzc;
            ResultKt.throwOnFailure(obj);
            zzdvn zzdvnVar222 = this.zzf;
            zzdzu zzdzuVarZza222 = ((zzdxj) zzdxkVar2).zza();
            zzduy zzduyVar422 = (zzduy) this.zzd.element;
            this.zzc = zzdxkVar2;
            this.zza = null;
            this.zzb = 3;
        } else if (i != 3) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = this.zzd;
            zzduy zzduyVar5 = (zzduy) objectRef2.element;
            if (zzduyVar5 != null) {
                zzduyVar5.zzd();
            }
            objectRef2.element = null;
            this.zze.element = null;
        } else {
            zzdxkVar2 = (zzdxk) this.zzc;
            ResultKt.throwOnFailure(obj);
            this.zze.element = this.zzd.element;
            this.zzg.element = ((zzdxj) zzdxkVar2).zza().zzg();
        }
        return Unit.INSTANCE;
    }
}
