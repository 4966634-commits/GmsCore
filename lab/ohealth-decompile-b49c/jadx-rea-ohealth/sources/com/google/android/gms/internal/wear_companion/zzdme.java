package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.oplus.aiunit.vision.qxe;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes3.dex */
public final class zzdme {
    public static final zzdlw zza = new zzdlw(null);
    private final zzdlv zzb;
    private zzdlx zzc;
    private final Mutex zzd;
    private final Mutex zze;
    private final AtomicReference zzf;
    private final AtomicInteger zzg;

    public zzdme(zzdlv odsaInitializer) {
        Intrinsics.checkNotNullParameter(odsaInitializer, "odsaInitializer");
        this.zzb = odsaInitializer;
        this.zzc = new zzdlx("", CollectionsKt.emptyList(), -1, -1);
        this.zzd = MutexKt.Mutex$default(false, 1, null);
        this.zze = MutexKt.Mutex$default(false, 1, null);
        this.zzf = new AtomicReference(null);
        this.zzg = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(zzdlx zzdlxVar, int i, Continuation continuation) {
        zzdmd zzdmdVar;
        int i2;
        zzdko zzdkoVar;
        String strZzb;
        if (continuation instanceof zzdmd) {
            zzdmdVar = (zzdmd) continuation;
            int i3 = zzdmdVar.zzd;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzdmdVar.zzd = i3 - Integer.MIN_VALUE;
            } else {
                zzdmdVar = new zzdmd(this, continuation);
            }
        }
        Object objZzl = zzdmdVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzdmdVar.zzd;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objZzl);
            Mutex mutex = this.zzd;
            zzdmdVar.zze = zzdlxVar;
            zzdmdVar.zza = i;
            zzdmdVar.zzd = 1;
            if (Mutex.DefaultImpls.lock$default(mutex, null, zzdmdVar, 1, null) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = zzdmdVar.zza;
            ResultKt.throwOnFailure(objZzl);
            zzdkoVar = zzdko.zza;
            if (!Intrinsics.areEqual((zzdkr) objZzl, zzdkoVar)) {
                String strZzb2 = zzdgx.zzb();
                if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 23);
                    sb.append("[monitor] abort locked ");
                    sb.append(i2);
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZzb2.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(strZzb2, it.next());
                    }
                }
                Mutex.DefaultImpls.unlock$default(this.zzd, null, 1, null);
            }
            strZzb = zzdgx.zzb();
            if (!zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 28);
                sb2.append("[monitor] start  ");
                sb2.append(i2);
                sb2.append(" under lock");
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - strZzb.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(strZzb, it2.next());
                }
            }
            return zzdkoVar;
        }
        i = zzdmdVar.zza;
        zzdlxVar = zzdmdVar.zze;
        ResultKt.throwOnFailure(objZzl);
        zzdmdVar.zze = null;
        zzdmdVar.zza = i;
        zzdmdVar.zzd = 2;
        objZzl = zzl(zzdlxVar, zzdmdVar);
        if (objZzl != coroutine_suspended) {
            i2 = i;
            zzdkoVar = zzdko.zza;
            if (!Intrinsics.areEqual((zzdkr) objZzl, zzdkoVar)) {
            }
            strZzb = zzdgx.zzb();
            if (!zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
            }
            return zzdkoVar;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f3, code lost:
    
        if (r10.lock(r9, r0) == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzk(Object obj, Continuation continuation) {
        zzdlz zzdlzVar;
        if (continuation instanceof zzdlz) {
            zzdlzVar = (zzdlz) continuation;
            int i = zzdlzVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdlzVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdlzVar = new zzdlz(this, continuation);
            }
        }
        Object obj2 = zzdlzVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdlzVar.zzc;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                Mutex mutex = this.zze;
                zzdlzVar.zzd = (zzdly) obj;
                zzdlzVar.zzc = 1;
                if (mutex.lock(obj, zzdlzVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = zzdlzVar.zzd;
                ResultKt.throwOnFailure(obj2);
                this = Unit.INSTANCE;
                return this;
            }
            obj = zzdlzVar.zzd;
            ResultKt.throwOnFailure(obj2);
            String strZzb = zzdgx.zzb();
            if (zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                Object obj3 = this.zzf.get();
                new StringBuilder(String.valueOf(obj3).length() + 27);
                Objects.toString(obj3);
                Iterator<String> it = StringsKt.chunked("[monitor] waiting for lock ".concat(String.valueOf(obj3)), 4064 - strZzb.length()).iterator();
                while (it.hasNext()) {
                    Log.d(strZzb, it.next());
                }
            }
            if (this.zzf.get() != null) {
                throw new IllegalStateException("Check failed.");
            }
            String strZzb2 = zzdgx.zzb();
            if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("[monitor] done waiting for lock", 4064 - strZzb2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(strZzb2, it2.next());
                }
            }
            Mutex mutex2 = this.zzd;
            zzdlzVar.zzd = (zzdly) obj;
            zzdlzVar.zzc = 2;
        } catch (Throwable th) {
            this.zze.unlock(obj);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzl(zzdlx zzdlxVar, Continuation continuation) {
        zzdma zzdmaVar;
        if (continuation instanceof zzdma) {
            zzdmaVar = (zzdma) continuation;
            int i = zzdmaVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdmaVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdmaVar = new zzdma(this, continuation);
            }
        }
        Object objZzn = zzdmaVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdmaVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzn);
            if (Intrinsics.areEqual(this.zzc, zzdlxVar)) {
                return zzdko.zza;
            }
            zzdlv zzdlvVar = this.zzb;
            String strZza = zzdlxVar.zza();
            int iZzb = zzdlxVar.zzb();
            zzdmaVar.zzd = zzdlxVar;
            zzdmaVar.zzc = 1;
            objZzn = zzdlvVar.zzn(strZza, iZzb, zzdmaVar);
            if (objZzn == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzdlxVar = zzdmaVar.zzd;
            ResultKt.throwOnFailure(objZzn);
        }
        zzdkr zzdkrVar = (zzdkr) objZzn;
        if (Intrinsics.areEqual(zzdkrVar, zzdko.zza)) {
            this.zzc = zzdlxVar;
        }
        return zzdkrVar;
    }

    public final void zza(zzdlx config, zzdkr result) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(result, "result");
        String strZzb = zzdgx.zzb();
        if (Log.isLoggable(strZzb, zzbne.zza() ? 3 : 4)) {
            StringBuilder sb = new StringBuilder(config.toString().length() + 35 + result.toString().length() + 24);
            sb.append("[monitor] init for ");
            sb.append(config);
            sb.append(" completed with ");
            sb.append(result);
            sb.append(" after ODSA op canceled.");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZzb.length()).iterator();
            while (it.hasNext()) {
                Log.d(strZzb, it.next());
            }
        }
        if (Intrinsics.areEqual(result, zzdko.zza)) {
            this.zzc = config;
        }
        Mutex.DefaultImpls.unlock$default(this.zzd, null, 1, null);
    }

    public final void zzb() {
        String strZzb = zzdgx.zzb();
        if (Log.isLoggable(strZzb, zzbne.zza() ? 3 : 4)) {
            int i = this.zzg.get();
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 19);
            sb.append("[monitor] complete ");
            sb.append(i);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZzb.length()).iterator();
            while (it.hasNext()) {
                Log.d(strZzb, it.next());
            }
        }
        zzd();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ba, code lost:
    
        if (r12 != r2) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.google.android.gms.internal.wear_companion.zzdme] */
    /* JADX WARN: Type inference failed for: r11v12, types: [com.google.android.gms.internal.wear_companion.zzdly] */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.google.android.gms.internal.wear_companion.zzdly] */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.google.android.gms.internal.wear_companion.zzdly, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(zzdlx zzdlxVar, Continuation continuation) {
        zzdmb zzdmbVar;
        zzdlx zzdlxVar2;
        zzdlx zzdlxVar3;
        if (continuation instanceof zzdmb) {
            zzdmbVar = (zzdmb) continuation;
            int i = zzdmbVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdmbVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdmbVar = new zzdmb(this, continuation);
            }
        }
        Object objZzl = zzdmbVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdmbVar.zzd;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objZzl);
                ?? zzdlyVar = new zzdly(zzdlxVar);
                zzdmbVar.zza = zzdlxVar;
                zzdmbVar.zze = zzdlyVar;
                zzdmbVar.zzd = 1;
                if (zzk(zzdlyVar, zzdmbVar) != coroutine_suspended) {
                    zzdlxVar2 = zzdlxVar;
                    zzdlxVar3 = zzdlyVar;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r11 = (zzdly) zzdmbVar.zza;
                ResultKt.throwOnFailure(objZzl);
                zzdlxVar = r11;
                if (Intrinsics.areEqual(objZzl, zzdko.zza)) {
                    this.zzf.set(zzdlxVar);
                    this.zzd.unlock(zzdlxVar);
                    return zzdlxVar;
                }
                this.zze.unlock(zzdlxVar);
                this.zzd.unlock(zzdlxVar);
                String strZzb = zzdgx.zzb();
                if (zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(zzdlxVar).length() + 21);
                    sb.append("[monitor] abort lock ");
                    sb.append(zzdlxVar);
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZzb.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(strZzb, it.next());
                    }
                }
                return null;
            }
            ?? r112 = zzdmbVar.zze;
            zzdlxVar2 = (zzdlx) zzdmbVar.zza;
            ResultKt.throwOnFailure(objZzl);
            zzdlxVar3 = r112;
            String strZzb2 = zzdgx.zzb();
            if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
                new StringBuilder(String.valueOf(zzdlxVar3).length() + 15);
                Objects.toString(zzdlxVar3);
                Iterator<String> it2 = StringsKt.chunked("[monitor] lock ".concat(String.valueOf(zzdlxVar3)), 4064 - strZzb2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(strZzb2, it2.next());
                }
            }
            zzdmbVar.zza = zzdlxVar3;
            zzdmbVar.zze = null;
            zzdmbVar.zzd = 2;
            objZzl = zzl(zzdlxVar2, zzdmbVar);
            zzdlxVar = zzdlxVar3;
        } catch (Exception e) {
            qxe.a(this.zzf, zzdlxVar, null);
            this.zze.unlock(zzdlxVar);
            String strZzb3 = zzdgx.zzb();
            if (zzbne.zza() ? Log.isLoggable(strZzb3, 3) : Log.isLoggable(strZzb3, 4)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(zzdlxVar).length() + 32 + e.toString().length());
                sb2.append("[monitor] aborting lock ");
                sb2.append(zzdlxVar);
                sb2.append(": catch ");
                sb2.append(e);
                Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - strZzb3.length()).iterator();
                while (it3.hasNext()) {
                    Log.d(strZzb3, it3.next());
                }
            }
            throw e;
        }
    }

    public final void zzd() {
        Mutex mutex = this.zzd;
        if (mutex.isLocked()) {
            String strZzb = zzdgx.zzb();
            if (zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                Iterator<String> it = StringsKt.chunked("[monitor] unlock operation mutex", 4064 - strZzb.length()).iterator();
                while (it.hasNext()) {
                    Log.d(strZzb, it.next());
                }
            }
            Mutex.DefaultImpls.unlock$default(mutex, null, 1, null);
            return;
        }
        String strZzb2 = zzdgx.zzb();
        if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("[monitor] try to unlock operation mutex but it is not locked.", 4064 - strZzb2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(strZzb2, it2.next());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x015f A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:14:0x0038, B:53:0x0155, B:55:0x015f, B:57:0x0169, B:60:0x0175, B:61:0x019c, B:63:0x01a2, B:64:0x01ac, B:58:0x016e), top: B:81:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(zzdlx zzdlxVar, zzdly zzdlyVar, Continuation continuation) {
        zzdmc zzdmcVar;
        int iIncrementAndGet;
        int i;
        String strZzb;
        zzdkr zzdkrVar;
        zzdlx zzdlxVar2 = zzdlxVar;
        if (continuation instanceof zzdmc) {
            zzdmcVar = (zzdmc) continuation;
            int i2 = zzdmcVar.zzd;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzdmcVar.zzd = i2 - Integer.MIN_VALUE;
            } else {
                zzdmcVar = new zzdmc(this, continuation);
            }
        }
        Object obj = zzdmcVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzdmcVar.zzd;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                AtomicInteger atomicInteger = this.zzg;
                AtomicReference atomicReference = this.zzf;
                iIncrementAndGet = atomicInteger.incrementAndGet();
                zzdly zzdlyVar2 = (zzdly) atomicReference.get();
                if (zzdlyVar == null || zzdlyVar != zzdlyVar2) {
                    if (zzdlyVar != null) {
                        String strZzb2 = zzdgx.zzb();
                        if (Log.isLoggable(strZzb2, 5)) {
                            StringBuilder sb = new StringBuilder(zzdlyVar.toString().length() + 42 + String.valueOf(zzdlxVar2).length() + 15 + String.valueOf(zzdlyVar2).length());
                            sb.append("ODSA operation with stale lock: ");
                            sb.append(zzdlyVar);
                            sb.append("; config: ");
                            sb.append(zzdlxVar2);
                            sb.append("; active lock: ");
                            sb.append(zzdlyVar2);
                            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZzb2.length()).iterator();
                            while (it.hasNext()) {
                                Log.w(strZzb2, it.next());
                            }
                        }
                    }
                    zzdmcVar.zze = zzdlxVar2;
                    zzdmcVar.zza = iIncrementAndGet;
                    zzdmcVar.zzd = 2;
                    if (zzk(null, zzdmcVar) != coroutine_suspended) {
                    }
                } else {
                    zzdmcVar.zzd = 1;
                    Object objZzj = zzj(zzdlxVar2, iIncrementAndGet, zzdmcVar);
                    if (objZzj != coroutine_suspended) {
                        return objZzj;
                    }
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = zzdmcVar.zza;
                try {
                    ResultKt.throwOnFailure(obj);
                    zzdkrVar = (zzdkr) obj;
                    if (!Intrinsics.areEqual(zzdkrVar, zzdko.zza)) {
                        String strZzb3 = zzdgx.zzb();
                        if (zzbne.zza() ? Log.isLoggable(strZzb3, 3) : Log.isLoggable(strZzb3, 4)) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 16);
                            sb2.append("[monitor] abort ");
                            sb2.append(i);
                            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - strZzb3.length()).iterator();
                            while (it2.hasNext()) {
                                Log.d(strZzb3, it2.next());
                            }
                        }
                        zzd();
                    }
                    return zzdkrVar;
                } catch (Throwable th) {
                    th = th;
                    strZzb = zzdgx.zzb();
                    if (!zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                    }
                    return zzdki.zza;
                }
            }
            int i4 = zzdmcVar.zza;
            zzdlx zzdlxVar3 = zzdmcVar.zze;
            ResultKt.throwOnFailure(obj);
            iIncrementAndGet = i4;
            zzdlxVar2 = zzdlxVar3;
            zzdmcVar.zze = null;
            zzdmcVar.zza = iIncrementAndGet;
            zzdmcVar.zzd = 3;
            Object objZzl = zzl(zzdlxVar2, zzdmcVar);
            if (objZzl != coroutine_suspended) {
                int i5 = iIncrementAndGet;
                obj = objZzl;
                i = i5;
                zzdkrVar = (zzdkr) obj;
                if (!Intrinsics.areEqual(zzdkrVar, zzdko.zza)) {
                }
                return zzdkrVar;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            i = iIncrementAndGet;
            strZzb = zzdgx.zzb();
            if (!zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(i).length() + 21 + th.toString().length());
                sb3.append("[monitor] aborting ");
                sb3.append(i);
                sb3.append(": ");
                sb3.append(th);
                Iterator<String> it3 = StringsKt.chunked(sb3.toString(), 4064 - strZzb.length()).iterator();
                while (it3.hasNext()) {
                    Log.d(strZzb, it3.next());
                }
            }
            return zzdki.zza;
        }
        Mutex.DefaultImpls.unlock$default(this.zze, null, 1, null);
        String strZzb4 = zzdgx.zzb();
        if (zzbne.zza() ? Log.isLoggable(strZzb4, 3) : Log.isLoggable(strZzb4, 4)) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(iIncrementAndGet).length() + 16);
            sb4.append("[monitor] start ");
            sb4.append(iIncrementAndGet);
            Iterator<String> it4 = StringsKt.chunked(sb4.toString(), 4064 - strZzb4.length()).iterator();
            while (it4.hasNext()) {
                Log.d(strZzb4, it4.next());
            }
        }
    }

    public final zzdkr zzi(zzdly lock) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        AtomicReference atomicReference = this.zzf;
        zzdly zzdlyVar = (zzdly) atomicReference.get();
        Mutex mutex = this.zze;
        if (mutex.isLocked() && lock == zzdlyVar && qxe.a(atomicReference, zzdlyVar, null)) {
            String strZzb = zzdgx.zzb();
            if (Log.isLoggable(strZzb, zzbne.zza() ? 3 : 4)) {
                new StringBuilder(String.valueOf(zzdlyVar).length() + 17);
                Objects.toString(zzdlyVar);
                Iterator<String> it = StringsKt.chunked("[monitor] unlock ".concat(String.valueOf(zzdlyVar)), 4064 - strZzb.length()).iterator();
                while (it.hasNext()) {
                    Log.d(strZzb, it.next());
                }
            }
            mutex.unlock(zzdlyVar);
            return zzdko.zza;
        }
        String strZzb2 = zzdgx.zzb();
        if (Log.isLoggable(strZzb2, 6)) {
            StringBuilder sb = new StringBuilder(lock.toString().length() + 58 + String.valueOf(zzdlyVar).length());
            sb.append("Invalid lock passed to OdsaMonitor.release: ");
            sb.append(lock);
            sb.append("; activeLock: ");
            sb.append(zzdlyVar);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - strZzb2.length()).iterator();
            while (it2.hasNext()) {
                Log.e(strZzb2, it2.next());
            }
        }
        return zzdki.zza;
    }
}
