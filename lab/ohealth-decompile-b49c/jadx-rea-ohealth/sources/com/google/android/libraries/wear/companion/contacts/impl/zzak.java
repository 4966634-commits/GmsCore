package com.google.android.libraries.wear.companion.contacts.impl;

import android.net.Uri;
import android.util.ArraySet;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbja;
import com.google.android.gms.internal.wear_companion.zzbjb;
import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbjf;
import com.google.android.gms.internal.wear_companion.zzbjh;
import com.google.android.gms.internal.wear_companion.zzbji;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzcxd;
import com.google.android.gms.internal.wear_companion.zzcxx;
import com.google.android.gms.internal.wear_companion.zzim;
import com.google.android.gms.internal.wear_companion.zziv;
import com.google.android.gms.internal.wear_companion.zzix;
import com.google.android.gms.internal.wear_companion.zzjkj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzak implements zzcxx {
    public static final zzw zza = new zzw(null);
    private static final String zzd;
    private final zzbjd zzb;
    private final zzbji zzc;

    static {
        String strZzb = zzbne.zzb("ContactsRepository");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    public zzak(zzbjd dataClientReader, zzbji dataClientWriter) {
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        this.zzb = dataClientReader;
        this.zzc = dataClientWriter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String zzt(String str) {
        String strSubstring = str.substring(StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r7 != r1) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Continuation continuation) {
        zzah zzahVar;
        if (continuation instanceof zzah) {
            zzahVar = (zzah) continuation;
            int i = zzahVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzahVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzahVar = new zzah(this, continuation);
            }
        }
        Object objZzg = zzahVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzahVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzg);
            zzbjd zzbjdVar = this.zzb;
            zzahVar.zzc = 1;
            objZzg = zzbjdVar.zzg("/contacts3/info", zzahVar);
            if (objZzg != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzg);
            zzbjb zzbjbVar = (zzbjb) objZzg;
            if (zzbjbVar != null) {
                return zzix.zzc(zzbjbVar.zzb());
            }
            return null;
        }
        ResultKt.throwOnFailure(objZzg);
        zzai zzaiVar = new zzai(null);
        zzahVar.zzc = 2;
        objZzg = ((zzbja) objZzg).zzf(zzaiVar, zzahVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    public final Object zzb(zzix zzixVar, Continuation continuation) {
        byte[] bArrZza = zzixVar.zza();
        Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
        Object objZzb = zzbji.zzb(this.zzc, "/contacts3/info", bArrZza, null, false, continuation, 12, null);
        return objZzb == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzb : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    public final Object zzc(zzim zzimVar, Continuation continuation) {
        byte[] bArrZzah = zzimVar.zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        Object objZzb = zzbji.zzb(this.zzc, "/contacts3/companion_info", bArrZzah, null, false, continuation, 12, null);
        return objZzb == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzb : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzd(boolean z, long j, Continuation continuation) {
        zzae zzaeVar;
        ArraySet arraySet;
        if (continuation instanceof zzae) {
            zzaeVar = (zzae) continuation;
            int i = zzaeVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzaeVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzaeVar = new zzae(this, continuation);
            }
        }
        Object obj = zzaeVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzaeVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArraySet arraySet2 = new ArraySet();
            zzbjd zzbjdVar = this.zzb;
            String strZzq = zzq(z, j);
            zzaeVar.zzd = arraySet2;
            zzaeVar.zzc = 1;
            Object objZzd = zzbjdVar.zzd(strZzq, zzaeVar);
            if (objZzd != coroutine_suspended) {
                obj = objZzd;
                arraySet = arraySet2;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArraySet arraySet3 = zzaeVar.zzd;
            ResultKt.throwOnFailure(obj);
            return arraySet3;
        }
        arraySet = zzaeVar.zzd;
        ResultKt.throwOnFailure(obj);
        zzaf zzafVar = new zzaf(arraySet, this, null);
        zzaeVar.zzd = arraySet;
        zzaeVar.zzc = 2;
        return ((zzbja) obj).zzd(zzafVar, zzaeVar) == coroutine_suspended ? coroutine_suspended : arraySet;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(String str, Continuation continuation) {
        zzag zzagVar;
        if (continuation instanceof zzag) {
            zzagVar = (zzag) continuation;
            int i = zzagVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzagVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzagVar = new zzag(this, continuation);
            }
        }
        Object objZzd = zzagVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzagVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzd);
            zzbjd zzbjdVar = this.zzb;
            zzagVar.zzc = 1;
            objZzd = zzbjdVar.zzd(str, zzagVar);
            if (objZzd == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzd);
        }
        List listZzb = ((zzbja) objZzd).zzb();
        if (listZzb != null) {
            return Boxing.boxInt(listZzb.size());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(List list, Continuation continuation) {
        zzaj zzajVar;
        Iterator it;
        if (continuation instanceof zzaj) {
            zzajVar = (zzaj) continuation;
            int i = zzajVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzajVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzajVar = new zzaj(this, continuation);
            }
        }
        zzaj zzajVar2 = zzajVar;
        Object obj = zzajVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzajVar2.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (list.isEmpty()) {
                return Unit.INSTANCE;
            }
            it = list.iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) zzajVar2.zza;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            zzcxd zzcxdVar = (zzcxd) it.next();
            byte[] bArrZzah = zzcxdVar.zzb().zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            int length = bArrZzah.length + zzcxdVar.zza().length();
            Iterator it2 = zzcxdVar.zzc().values().iterator();
            int length2 = length + 100;
            while (it2.hasNext()) {
                length2 += ((byte[]) it2.next()).length;
            }
            String str = zzd;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                String strZza = zzcxdVar.zza();
                StringBuilder sb = new StringBuilder(String.valueOf(length2).length() + 32 + String.valueOf(strZza).length() + 1);
                sb.append("Writing approximately ");
                sb.append(length2);
                sb.append(" bytes to ");
                sb.append(strZza);
                sb.append(".");
                Iterator<String> it3 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it3.hasNext()) {
                    Log.d(str, it3.next());
                }
            }
            zzbji zzbjiVar = this.zzc;
            String strZza2 = zzcxdVar.zza();
            Map mapZzc = zzcxdVar.zzc();
            zzajVar2.zza = it;
            zzajVar2.zzd = 1;
            if (zzbji.zzb(zzbjiVar, strZza2, bArrZzah, mapZzc, false, zzajVar2, 8, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzg(String str, Continuation continuation) {
        zzz zzzVar;
        zzbjb zzbjbVar;
        Map mapZzc;
        if (continuation instanceof zzz) {
            zzzVar = (zzz) continuation;
            int i = zzzVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzzVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzzVar = new zzz(this, continuation);
            }
        }
        Object objZzg = zzzVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzzVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzg);
            zzbjd zzbjdVar = this.zzb;
            zzzVar.zzc = 1;
            objZzg = zzbjdVar.zzg(str, zzzVar);
            if (objZzg == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzg);
        }
        List listZzb = ((zzbja) objZzg).zzb();
        int size = 0;
        if (listZzb != null && (zzbjbVar = (zzbjb) CollectionsKt.getOrNull(listZzb, 0)) != null && (mapZzc = zzbjbVar.zzc()) != null) {
            size = mapZzc.size();
        }
        return Boxing.boxInt(size);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(String str, Continuation continuation) {
        zzac zzacVar;
        zzbjb zzbjbVar;
        if (continuation instanceof zzac) {
            zzacVar = (zzac) continuation;
            int i = zzacVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzacVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzacVar = new zzac(this, continuation);
            }
        }
        Object objZzg = zzacVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzacVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzg);
            zzbjd zzbjdVar = this.zzb;
            zzacVar.zzc = 1;
            objZzg = zzbjdVar.zzg(str, zzacVar);
            if (objZzg == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzg);
        }
        List listZzb = ((zzbja) objZzg).zzb();
        if (listZzb == null || (zzbjbVar = (zzbjb) CollectionsKt.getOrNull(listZzb, 0)) == null) {
            return null;
        }
        return zzbjbVar.zzb();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(Uri uri, Continuation continuation) {
        zzad zzadVar;
        zzbjb zzbjbVar;
        if (continuation instanceof zzad) {
            zzadVar = (zzad) continuation;
            int i = zzadVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzadVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzadVar = new zzad(this, continuation);
            }
        }
        Object objZzf = zzadVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzadVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzf);
            if (uri.getHost() == null || uri.getPath() == null) {
                return null;
            }
            zzbjd zzbjdVar = this.zzb;
            String host = uri.getHost();
            Intrinsics.checkNotNull(host);
            String path = uri.getPath();
            Intrinsics.checkNotNull(path);
            zzadVar.zzc = 1;
            objZzf = zzbjdVar.zzf(host, path, zzadVar);
            if (objZzf == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzf);
        }
        List listZzb = ((zzbja) objZzf).zzb();
        if (listZzb == null || (zzbjbVar = (zzbjb) CollectionsKt.getOrNull(listZzb, 0)) == null) {
            return null;
        }
        return zzbjbVar.zzb();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    public final Object zzj(byte[] bArr, Continuation continuation) {
        if (bArr != null) {
            try {
                return zziv.zzl(bArr);
            } catch (zzjkj e) {
                String str = zzd;
                if (Log.isLoggable(str, 6)) {
                    StringBuilder sb = new StringBuilder(bArr.toString().length() + 31);
                    sb.append("Unable to parse Contact from: ");
                    sb.append(bArr);
                    sb.append(".");
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next(), e);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    public final Object zzk(Continuation continuation) {
        Object objZzd = this.zzc.zzd(new zzbjf().zzc("/contacts3/"), continuation);
        return objZzd == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzd : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    public final Object zzl(Continuation continuation) {
        Object objZzd = this.zzc.zzd(new zzbjf().zzc("/contacts3/full_sync_contact/"), continuation);
        return objZzd == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzd : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    public final Object zzm(String str, Continuation continuation) {
        Object objZzd = this.zzc.zzd(new zzbjf().zzd(str), continuation);
        return objZzd == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzd : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    public final Object zzn(String str, Continuation continuation) {
        Object objZzd = this.zzc.zzd(new zzbjf().zzc(str), continuation);
        return objZzd == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzd : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.Set] */
    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzo(String str, Set set, Continuation continuation) {
        zzx zzxVar;
        LinkedHashSet linkedHashSet;
        Object objZzb;
        Set set2;
        Iterator it;
        if (continuation instanceof zzx) {
            zzxVar = (zzx) continuation;
            int i = zzxVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzxVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzxVar = new zzx(this, continuation);
            }
        }
        Object obj = zzxVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzxVar.zzf;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            linkedHashSet = new LinkedHashSet();
            zzbjd zzbjdVar = this.zzb;
            zzxVar.zza = str;
            zzxVar.zzb = set;
            zzxVar.zzc = linkedHashSet;
            zzxVar.zzf = 1;
            objZzb = zzbjdVar.zzb(str, zzxVar);
            if (objZzb != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                Set set3 = (Set) zzxVar.zza;
                ResultKt.throwOnFailure(obj);
                set2 = set3;
                it = set2.iterator();
                while (it.hasNext()) {
                }
                return Boxing.boxInt(set2.size());
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) zzxVar.zzb;
            set2 = (Set) zzxVar.zza;
            ResultKt.throwOnFailure(obj);
            while (it.hasNext()) {
                String str2 = (String) it.next();
                zzbji zzbjiVar = this.zzc;
                zzbjh zzbjhVarZzd = new zzbjf().zzd(str2);
                zzxVar.zza = set2;
                zzxVar.zzb = it;
                zzxVar.zzf = 3;
                if (zzbjiVar.zzd(zzbjhVarZzd, zzxVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxInt(set2.size());
        }
        ?? r9 = (Set) zzxVar.zzc;
        set = (Set) zzxVar.zzb;
        String str3 = (String) zzxVar.zza;
        ResultKt.throwOnFailure(obj);
        linkedHashSet = r9;
        str = str3;
        objZzb = obj;
        zzy zzyVar = new zzy(set, str, linkedHashSet, null);
        zzxVar.zza = linkedHashSet;
        zzxVar.zzb = null;
        zzxVar.zzc = null;
        zzxVar.zzf = 2;
        if (((zzbja) objZzb).zzd(zzyVar, zzxVar) != coroutine_suspended) {
            set2 = linkedHashSet;
            it = set2.iterator();
            while (it.hasNext()) {
            }
            return Boxing.boxInt(set2.size());
        }
        return coroutine_suspended;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    public final String zzp(boolean z, long j, long j2) {
        String strZzq = zzq(z, j);
        StringBuilder sb = new StringBuilder(strZzq.length() + String.valueOf(j2).length());
        sb.append(strZzq);
        sb.append(j2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    public final String zzq(boolean z, long j) {
        if (z) {
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 30);
            sb.append("/contacts3/full_sync_contact/");
            sb.append(j);
            sb.append("/");
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 20);
        sb2.append("/contacts3/contact/");
        sb2.append(j);
        sb2.append("/");
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcxx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzr(String str, Continuation continuation) {
        zzaa zzaaVar;
        List list;
        if (continuation instanceof zzaa) {
            zzaaVar = (zzaa) continuation;
            int i = zzaaVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzaaVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzaaVar = new zzaa(this, continuation);
            }
        }
        Object obj = zzaaVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzaaVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            zzbjd zzbjdVar = this.zzb;
            zzaaVar.zza = arrayList;
            zzaaVar.zzd = 1;
            Object objZzc = zzbjdVar.zzc(str, "/contacts3/contact/", zzaaVar);
            if (objZzc != coroutine_suspended) {
                obj = objZzc;
                list = arrayList;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list2 = (List) zzaaVar.zza;
            ResultKt.throwOnFailure(obj);
            return list2;
        }
        list = (List) zzaaVar.zza;
        ResultKt.throwOnFailure(obj);
        zzab zzabVar = new zzab(list, null);
        zzaaVar.zza = list;
        zzaaVar.zzd = 2;
        return ((zzbja) obj).zzc(zzabVar, zzaaVar) == coroutine_suspended ? coroutine_suspended : list;
    }
}
