package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.gms.wearable.DataMap;
import com.google.common.collect.Sets;
import com.heytap.sporthealth.blib.Consistents;
import java.time.Instant;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@WorkerThread
/* loaded from: classes3.dex */
public final class zzcdf implements zzcdk {
    private final Context zzb;
    private final zzcbk zzc;
    private final zzcdi zzd;
    private final zzcbw zze;
    private final zzcbw zzf;
    private final zzcbz zzg;
    private final zzcce zzh;
    private final zzbhg zzi;
    private final com.google.android.libraries.wear.companion.setup.status.impl.zzg zzj;

    public zzcdf(Context context, zzcbk calendarContentResolver, zzcdi calendarDataSyncer, zzcbw attendeeCursorProcessor, zzcbw reminderCursorProcessor, zzcbz permissibleCalendarEventCursorProcessor, zzbhg clock, com.google.android.libraries.wear.companion.setup.status.impl.zzg setupStatusModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(calendarContentResolver, "calendarContentResolver");
        Intrinsics.checkNotNullParameter(calendarDataSyncer, "calendarDataSyncer");
        Intrinsics.checkNotNullParameter(attendeeCursorProcessor, "attendeeCursorProcessor");
        Intrinsics.checkNotNullParameter(reminderCursorProcessor, "reminderCursorProcessor");
        Intrinsics.checkNotNullParameter(permissibleCalendarEventCursorProcessor, "permissibleCalendarEventCursorProcessor");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(setupStatusModel, "setupStatusModel");
        this.zzb = context;
        this.zzc = calendarContentResolver;
        this.zzd = calendarDataSyncer;
        this.zze = attendeeCursorProcessor;
        this.zzf = reminderCursorProcessor;
        this.zzg = permissibleCalendarEventCursorProcessor;
        this.zzi = clock;
        this.zzj = setupStatusModel;
        this.zzh = new zzcce(null, null, null, 7, null);
    }

    private final Object zzc(Continuation continuation) {
        String str = zzcdg.zza;
        if (Log.isLoggable(str, 3)) {
            Iterator<String> it = StringsKt.chunked("Fetching event instances.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzccg zzccgVarZza = zzccg.zza.zza(new Date(Instant.now().toEpochMilli()), 2);
        String str2 = zzcdg.zza;
        if (Log.isLoggable(str2, 3)) {
            new StringBuilder(zzccgVarZza.toString().length() + 26);
            zzccgVarZza.toString();
            Iterator<String> it2 = StringsKt.chunked("Fetch instances in window ".concat(zzccgVarZza.toString()), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        return zzcbk.zzb(this.zzc, this.zzh.zzc(zzccgVarZza), this.zzg, null, null, null, null, continuation, 60, null);
    }

    private final String zzd(String str, int i) {
        StringBuilder sb = new StringBuilder("event_id");
        sb.append(" IN (");
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(Consistents.SPLIT_DOS);
            }
            sb.append("?");
        }
        sb.append(")");
        String str2 = zzcdg.zza;
        if (Log.isLoggable(str2, 3)) {
            StringBuilder sb2 = new StringBuilder(sb.toString().length() + 26);
            sb2.append("selection query: ");
            sb2.append((Object) sb);
            sb2.append(" created.");
            Iterator<String> it = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.d(str2, it.next());
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x01b6, code lost:
    
        if (r17.zzd.zza(r4, r3, (java.util.Set) r1, r10) != r2) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01ec, code lost:
    
        if (zzb(r10) != r2) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.google.android.gms.internal.wear_companion.zzcdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Continuation continuation) {
        zzcde zzcdeVar;
        String[] strArr;
        Set set;
        Object objZzb;
        Set set2;
        Set set3;
        if (continuation instanceof zzcde) {
            zzcdeVar = (zzcde) continuation;
            int i = zzcdeVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcdeVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzcdeVar = new zzcde(this, continuation);
            }
        }
        zzcde zzcdeVar2 = zzcdeVar;
        Object objZzc = zzcdeVar2.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcdeVar2.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            if (this.zzb.checkSelfPermission("android.permission.READ_CALENDAR") != 0) {
                String str = zzcdg.zza;
                if (Log.isLoggable(str, 5)) {
                    Iterator<String> it = StringsKt.chunked("No permission granted to read calendar", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.w(str, it.next());
                    }
                }
                return Unit.INSTANCE;
            }
            if (zzgpu.zza(this.zzj.zzb()) == zzgpt.zza) {
                String str2 = zzcdg.zza;
                if (Log.isLoggable(str2, 5)) {
                    Iterator<String> it2 = StringsKt.chunked("Setup is currently active, not syncing events", 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.w(str2, it2.next());
                    }
                }
                return Unit.INSTANCE;
            }
            String str3 = zzcdg.zza;
            if (Log.isLoggable(str3, 3)) {
                Iterator<String> it3 = StringsKt.chunked("Fetching events from calendar provider.", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.d(str3, it3.next());
                }
            }
            zzcdeVar2.zze = 1;
            objZzc = zzc(zzcdeVar2);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objZzc);
        } else {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objZzc);
                return Unit.INSTANCE;
            }
            if (i2 == 3) {
                String[] strArr2 = (String[]) zzcdeVar2.zzb;
                Set set4 = (Set) zzcdeVar2.zza;
                ResultKt.throwOnFailure(objZzc);
                strArr = strArr2;
                set = set4;
                zzcbk zzcbkVar = this.zzc;
                zzcce zzcceVar = this.zzh;
                zzcbw zzcbwVar = this.zzf;
                Set set5 = (Set) objZzc;
                Uri uriZzb = zzcceVar.zzb();
                String strZzd = zzd("event_id", strArr.length);
                zzcdeVar2.zza = set;
                zzcdeVar2.zzb = set5;
                zzcdeVar2.zze = 4;
                Set set6 = set;
                objZzb = zzcbk.zzb(zzcbkVar, uriZzb, zzcbwVar, null, strZzd, strArr, null, zzcdeVar2, 36, null);
                if (objZzb != coroutine_suspended) {
                    set2 = set5;
                    objZzc = objZzb;
                    set3 = set6;
                    zzcdeVar2.zza = null;
                    zzcdeVar2.zzb = null;
                    zzcdeVar2.zze = 5;
                }
                return coroutine_suspended;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objZzc);
                return Unit.INSTANCE;
            }
            set2 = (Set) zzcdeVar2.zzb;
            set3 = (Set) zzcdeVar2.zza;
            ResultKt.throwOnFailure(objZzc);
            zzcdeVar2.zza = null;
            zzcdeVar2.zzb = null;
            zzcdeVar2.zze = 5;
        }
        Set set7 = (Set) objZzc;
        Set set8 = set7;
        if (set8 == null || set8.isEmpty()) {
            String str4 = zzcdg.zza;
            if (Log.isLoggable(str4, 3)) {
                Iterator<String> it4 = StringsKt.chunked("No instances, purging old data items.", 4064 - str4.length()).iterator();
                while (it4.hasNext()) {
                    Log.d(str4, it4.next());
                }
            }
            zzcdeVar2.zze = 2;
        } else {
            LinkedHashSet linkedHashSetK = Sets.k(set7.size());
            Intrinsics.checkNotNullExpressionValue(linkedHashSetK, "newLinkedHashSetWithExpectedSize(...)");
            Iterator it5 = set7.iterator();
            while (it5.hasNext()) {
                linkedHashSetK.add(String.valueOf(((DataMap) it5.next()).getLong("event_id")));
            }
            strArr = (String[]) linkedHashSetK.toArray(new String[0]);
            zzcbk zzcbkVar2 = this.zzc;
            zzcce zzcceVar2 = this.zzh;
            zzcbw zzcbwVar2 = this.zze;
            Uri uriZza = zzcceVar2.zza();
            String strZzd2 = zzd("event_id", strArr.length);
            zzcdeVar2.zza = set7;
            zzcdeVar2.zzb = strArr;
            zzcdeVar2.zze = 3;
            Object objZzb2 = zzcbk.zzb(zzcbkVar2, uriZza, zzcbwVar2, null, strZzd2, strArr, null, zzcdeVar2, 36, null);
            if (objZzb2 != coroutine_suspended) {
                set = set7;
                objZzc = objZzb2;
                zzcbk zzcbkVar3 = this.zzc;
                zzcce zzcceVar3 = this.zzh;
                zzcbw zzcbwVar3 = this.zzf;
                Set set52 = (Set) objZzc;
                Uri uriZzb2 = zzcceVar3.zzb();
                String strZzd3 = zzd("event_id", strArr.length);
                zzcdeVar2.zza = set;
                zzcdeVar2.zzb = set52;
                zzcdeVar2.zze = 4;
                Set set62 = set;
                objZzb = zzcbk.zzb(zzcbkVar3, uriZzb2, zzcbwVar3, null, strZzd3, strArr, null, zzcdeVar2, 36, null);
                if (objZzb != coroutine_suspended) {
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Continuation continuation) {
        zzcdd zzcddVar;
        if (continuation instanceof zzcdd) {
            zzcddVar = (zzcdd) continuation;
            int i = zzcddVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcddVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcddVar = new zzcdd(this, continuation);
            }
        }
        Object obj = zzcddVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcddVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzcdi zzcdiVar = this.zzd;
            zzcddVar.zzc = 1;
            if (zzcdiVar.zzb(zzcddVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = zzcdg.zza;
        if (Log.isLoggable(str, 3)) {
            Iterator<String> it = StringsKt.chunked("Calendar events deleted.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        return Unit.INSTANCE;
    }
}
