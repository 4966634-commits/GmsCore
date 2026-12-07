package com.google.android.libraries.wear.companion.contacts.impl;

import android.content.ComponentName;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.ContactsContract;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import com.google.android.gms.internal.wear_companion.zzbee;
import com.google.android.gms.internal.wear_companion.zzbfb;
import com.google.android.gms.internal.wear_companion.zzbfg;
import com.google.android.gms.internal.wear_companion.zzbfl;
import com.google.android.gms.internal.wear_companion.zzbfq;
import com.google.android.gms.internal.wear_companion.zzbfr;
import com.google.android.gms.internal.wear_companion.zzbfx;
import com.google.android.gms.internal.wear_companion.zzbgv;
import com.google.android.gms.internal.wear_companion.zzbhg;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzche;
import com.google.android.gms.internal.wear_companion.zzcjc;
import com.google.android.gms.internal.wear_companion.zzcny;
import com.google.android.gms.internal.wear_companion.zzcnz;
import com.google.android.gms.internal.wear_companion.zzcxb;
import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zzcxd;
import com.google.android.gms.internal.wear_companion.zzcxe;
import com.google.android.gms.internal.wear_companion.zzcxf;
import com.google.android.gms.internal.wear_companion.zzcxv;
import com.google.android.gms.internal.wear_companion.zzcxw;
import com.google.android.gms.internal.wear_companion.zzcxx;
import com.google.android.gms.internal.wear_companion.zzcxz;
import com.google.android.gms.internal.wear_companion.zzcya;
import com.google.android.gms.internal.wear_companion.zzcyb;
import com.google.android.gms.internal.wear_companion.zzil;
import com.google.android.gms.internal.wear_companion.zzim;
import com.google.android.gms.internal.wear_companion.zzitw;
import com.google.android.gms.internal.wear_companion.zziu;
import com.google.android.gms.internal.wear_companion.zziuk;
import com.google.android.gms.internal.wear_companion.zziun;
import com.google.android.gms.internal.wear_companion.zziv;
import com.google.android.gms.internal.wear_companion.zziw;
import com.google.android.gms.internal.wear_companion.zzix;
import com.google.android.gms.internal.wear_companion.zziys;
import com.google.android.gms.internal.wear_companion.zzjj;
import com.google.android.gms.internal.wear_companion.zzjji;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.internal.wear_companion.zzjm;
import com.google.android.gms.internal.wear_companion.zzjn;
import com.google.android.gms.internal.wear_companion.zzjoj;
import com.google.android.gms.internal.wear_companion.zzjom;
import com.google.android.gms.internal.wear_companion.zzjop;
import com.google.android.gms.wearable.DataItem;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.init.configuration.ContactSyncConfiguration;
import com.google.common.collect.ImmutableSortedSet;
import com.google.common.collect.Maps;
import com.heytap.sporthealth.blib.Consistents;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes4.dex */
public final class zzck implements zzcxc {
    public static final zzbm zza = new zzbm(null);
    private static final ComponentName zzu = new ComponentName("com.google.android.gms", "com.google.android.gms.people.sync.focus.SyncHighResPhotoIntentOperation");
    private static final ImmutableSortedSet zzv;
    private static final String zzw;
    private final Context zzb;
    private final zzcjc zzc;
    private final zzcxw zzd;
    private final zzbfb zze;
    private final zzbfx zzf;
    private final zzcxx zzg;
    private final zzcs zzh;
    private final zzbpj zzi;
    private final zzcxz zzj;
    private final ContactSyncConfiguration zzk;
    private final zzcyb zzl;
    private final Mutex zzm;
    private boolean zzn;
    private boolean zzo;
    private final boolean zzp;
    private final Set zzq;
    private final Map zzr;
    private final Map zzs;
    private Set zzt;
    private final zzbhg zzx;

    static {
        ImmutableSortedSet immutableSortedSetOf = ImmutableSortedSet.of((Comparable) "vnd.android.cursor.item/vnd.com.whatsapp.profile", (Comparable) "vnd.android.cursor.item/vnd.com.tencent.mm.chatting.profile", (Comparable) "vnd.android.cursor.item/vnd.com.viber.voip.google_voice_message", (Comparable) "notapplicable", (Comparable) "vnd.android.cursor.item/vnd.org.telegram.messenger.android.profile", (Comparable) "vnd.android.cursor.item/vnd.ch.threema.app.profile", (Comparable[]) new String[0]);
        Intrinsics.checkNotNullExpressionValue(immutableSortedSetOf, "of(...)");
        zzv = immutableSortedSetOf;
        String strZzb = zzbne.zzb("ContactsSyncer");
        zzbni.zzb(strZzb);
        zzw = strZzb;
    }

    public zzck(Context context, zzcjc sdkSharedPreferences, zzcxw contactDatabaseReader, zzbfb commonContactDbReader, zzbfx commonContactDbWriter, zzcxx contactsRepository, zzcs photoThumbnailer, zzbpj eventLogger, zzcxz contactsXmlParser, ContactSyncConfiguration contactSyncConfiguration, zzbhg clock, zzcyb watchSyncCapabilityChecker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkSharedPreferences, "sdkSharedPreferences");
        Intrinsics.checkNotNullParameter(contactDatabaseReader, "contactDatabaseReader");
        Intrinsics.checkNotNullParameter(commonContactDbReader, "commonContactDbReader");
        Intrinsics.checkNotNullParameter(commonContactDbWriter, "commonContactDbWriter");
        Intrinsics.checkNotNullParameter(contactsRepository, "contactsRepository");
        Intrinsics.checkNotNullParameter(photoThumbnailer, "photoThumbnailer");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(contactsXmlParser, "contactsXmlParser");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(watchSyncCapabilityChecker, "watchSyncCapabilityChecker");
        this.zzb = context;
        this.zzc = sdkSharedPreferences;
        this.zzd = contactDatabaseReader;
        this.zze = commonContactDbReader;
        this.zzf = commonContactDbWriter;
        this.zzg = contactsRepository;
        this.zzh = photoThumbnailer;
        this.zzi = eventLogger;
        this.zzj = contactsXmlParser;
        this.zzk = contactSyncConfiguration;
        this.zzx = clock;
        this.zzl = watchSyncCapabilityChecker;
        this.zzm = MutexKt.Mutex$default(false, 1, null);
        this.zzp = contactSyncConfiguration.getEnableTetheredTwoWaySync();
        this.zzq = new LinkedHashSet();
        this.zzr = new LinkedHashMap();
        this.zzs = new LinkedHashMap();
        this.zzt = CollectionsKt.toMutableSet(zzcjc.zzc(sdkSharedPreferences, "contacts_mime_types", null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0365, code lost:
    
        if (zzJ(r3) == r6) goto L153;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x028e A[Catch: all -> 0x0273, TRY_LEAVE, TryCatch #0 {all -> 0x0273, blocks: (B:96:0x026a, B:101:0x0276, B:106:0x028e, B:91:0x0252), top: B:157:0x0252 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02b3 A[Catch: all -> 0x006f, TryCatch #3 {all -> 0x006f, blocks: (B:22:0x006a, B:110:0x02ab, B:112:0x02b3, B:114:0x02bb, B:115:0x02e2, B:117:0x02e8, B:124:0x0331, B:118:0x02f2, B:120:0x02fa, B:121:0x0321, B:123:0x0327), top: B:162:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02f2 A[Catch: all -> 0x006f, TryCatch #3 {all -> 0x006f, blocks: (B:22:0x006a, B:110:0x02ab, B:112:0x02b3, B:114:0x02bb, B:115:0x02e2, B:117:0x02e8, B:124:0x0331, B:118:0x02f2, B:120:0x02fa, B:121:0x0321, B:123:0x0327), top: B:162:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0353 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0083 A[PHI: r1 r2 r7 r10
  0x0083: PHI (r1v20 int) = (r1v18 int), (r1v21 int) binds: [B:92:0x0262, B:28:0x0082] A[DONT_GENERATE, DONT_INLINE]
  0x0083: PHI (r2v38 kotlinx.coroutines.sync.Mutex) = (r2v36 kotlinx.coroutines.sync.Mutex), (r2v41 kotlinx.coroutines.sync.Mutex) binds: [B:92:0x0262, B:28:0x0082] A[DONT_GENERATE, DONT_INLINE]
  0x0083: PHI (r7v17 boolean) = (r7v15 boolean), (r7v22 boolean) binds: [B:92:0x0262, B:28:0x0082] A[DONT_GENERATE, DONT_INLINE]
  0x0083: PHI (r10v10 com.google.android.gms.internal.wear_companion.zzcxb) = 
  (r10v7 com.google.android.gms.internal.wear_companion.zzcxb)
  (r10v14 com.google.android.gms.internal.wear_companion.zzcxb)
 binds: [B:92:0x0262, B:28:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0177 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0268  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzD(boolean z, Continuation continuation) throws Throwable {
        zzcd zzcdVar;
        zzjom zzjomVar;
        long epochMilli;
        zzjoj zzjojVar;
        zzcxb zzcxbVar;
        zzcxb zzcxbVar2;
        zzcxb zzcxbVar3;
        zzcxb zzcxbVar4;
        String strJoinToString$default;
        Mutex mutex;
        boolean z2;
        int i;
        Mutex mutex2;
        zzcxb zzcxbVar5;
        Object objZzo;
        Mutex mutex3;
        int i2;
        zzcxb zzcxbVar6;
        String str;
        zziys zziysVarZzY;
        boolean z3 = z;
        if (continuation instanceof zzcd) {
            zzcdVar = (zzcd) continuation;
            int i3 = zzcdVar.zzh;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzcdVar.zzh = i3 - Integer.MIN_VALUE;
            } else {
                zzcdVar = new zzcd(this, continuation);
            }
        }
        Object objZzk = zzcdVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (zzcdVar.zzh) {
            case 0:
                ResultKt.throwOnFailure(objZzk);
                zzjomVar = z3 ? zzjom.SYNC_FULL : zzjom.SYNC_INCREMENTAL;
                epochMilli = Instant.now().toEpochMilli();
                zzjojVar = zzjoj.SYNC_STATUS_SUCCESS;
                zzcdVar.zzc = zzjomVar;
                zzcdVar.zzd = zzjojVar;
                zzcdVar.zza = z3;
                zzcdVar.zzb = epochMilli;
                zzcdVar.zzh = 1;
                objZzk = zzk(zzjomVar, zzcdVar);
                if (objZzk != coroutine_suspended) {
                    zzcxbVar = new zzcxb(epochMilli, zzjomVar, zzjojVar, (zzjop) objZzk, null, null);
                    if (zzX()) {
                        zzcxbVar.zze(zzjoj.SYNC_STATUS_PERMISSION_DENIED);
                        zzbpj.zzb(this.zzi, zzcny.zze, zzY(zzcxbVar), 0L, 4, null);
                        String str2 = zzw;
                        if (Log.isLoggable(str2, 5)) {
                            Iterator<String> it = StringsKt.chunked("No permission to read contacts.", 4064 - str2.length()).iterator();
                            while (it.hasNext()) {
                                Log.w(str2, it.next());
                            }
                        }
                        zzcxx zzcxxVar = this.zzg;
                        zzcdVar.zzc = zzcxbVar;
                        zzcdVar.zzd = null;
                        zzcdVar.zzh = 2;
                        if (zzcxxVar.zzk(zzcdVar) != coroutine_suspended) {
                            zzcxbVar2 = zzcxbVar;
                            zzcdVar.zzc = zzcxbVar2;
                            zzcdVar.zzh = 3;
                            if (zzI(zzcdVar) == coroutine_suspended) {
                                return zzcxbVar2;
                            }
                        }
                    } else {
                        if (this.zzk.getEnableVoipActionsSync()) {
                            zzbpj.zzd(this.zzi, zzcnz.zzb, this.zzt.size(), null, 0L, 12, null);
                        } else {
                            this.zzt = zzv;
                        }
                        Set set = this.zzt;
                        zzcdVar.zzc = zzcxbVar;
                        zzcdVar.zzd = null;
                        zzcdVar.zza = z3;
                        zzcdVar.zzh = 4;
                        objZzk = zzF(set, zzcdVar);
                        if (objZzk != coroutine_suspended) {
                            if (((Boolean) objZzk).booleanValue()) {
                                zzbpj.zzb(this.zzi, zzcny.zzc, zzY(zzcxbVar), 0L, 4, null);
                                zzcxbVar3 = zzcxbVar;
                                if (zzcxbVar3.zzb() == zzjom.SYNC_DATA_ITEM_OUT_OF_DATE_SYNC) {
                                }
                                mutex = this.zzm;
                                zzcdVar.zzc = zzcxbVar3;
                                zzcdVar.zzd = mutex;
                                zzcdVar.zza = z3;
                                zzcdVar.zze = i;
                                zzcdVar.zzh = 7;
                                if (mutex.lock(null, zzcdVar) != coroutine_suspended) {
                                }
                            } else {
                                if (z3) {
                                    zzcxbVar.zzc(zzjom.SYNC_UPGRADE_FULL);
                                } else {
                                    zzcxbVar.zzc(zzjom.SYNC_DATA_ITEM_OUT_OF_DATE_SYNC);
                                }
                                zzjom zzjomVarZzb = zzcxbVar.zzb();
                                zzcdVar.zzc = zzcxbVar;
                                zzcdVar.zzd = zzcxbVar;
                                zzcdVar.zza = z3;
                                zzcdVar.zzh = 5;
                                objZzk = zzk(zzjomVarZzb, zzcdVar);
                                if (objZzk != coroutine_suspended) {
                                    zzcxbVar4 = zzcxbVar;
                                    zzcxbVar.zzg((zzjop) objZzk);
                                    zzbpj.zzb(this.zzi, zzcny.zzb, zzY(zzcxbVar4), 0L, 4, null);
                                    strJoinToString$default = CollectionsKt.joinToString$default(this.zzt, Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null);
                                    zzcdVar.zzc = zzcxbVar4;
                                    zzcdVar.zzd = null;
                                    zzcdVar.zza = z3;
                                    zzcdVar.zzh = 6;
                                    if (zzH(strJoinToString$default, z3, zzcdVar) != coroutine_suspended) {
                                        zzcxbVar3 = zzcxbVar4;
                                        int i4 = zzcxbVar3.zzb() == zzjom.SYNC_DATA_ITEM_OUT_OF_DATE_SYNC ? 1 : 0;
                                        mutex = this.zzm;
                                        zzcdVar.zzc = zzcxbVar3;
                                        zzcdVar.zzd = mutex;
                                        zzcdVar.zza = z3;
                                        zzcdVar.zze = i4;
                                        zzcdVar.zzh = 7;
                                        if (mutex.lock(null, zzcdVar) != coroutine_suspended) {
                                            int i5 = i4;
                                            z2 = z3;
                                            i = i5;
                                            try {
                                                zzcdVar.zzc = zzcxbVar3;
                                                zzcdVar.zzd = mutex;
                                                zzcdVar.zza = z2;
                                                zzcdVar.zze = i;
                                                zzcdVar.zzh = 8;
                                                if (zzN(zzcxbVar3, zzcdVar) == coroutine_suspended) {
                                                    zzcxbVar5 = zzcxbVar3;
                                                    if (i != 0) {
                                                        zzcxx zzcxxVar2 = this.zzg;
                                                        Set set2 = this.zzq;
                                                        zzcdVar.zzc = zzcxbVar5;
                                                        zzcdVar.zzd = mutex;
                                                        zzcdVar.zze = i;
                                                        zzcdVar.zzh = 9;
                                                        objZzo = zzcxxVar2.zzo("/contacts3/contact/", set2, zzcdVar);
                                                        if (objZzo != coroutine_suspended) {
                                                            mutex3 = mutex;
                                                            objZzk = objZzo;
                                                            int iIntValue = ((Number) objZzk).intValue();
                                                            if (i == 0) {
                                                                String str3 = zzw;
                                                                if (Log.isLoggable(str3, 4)) {
                                                                    StringBuilder sb = new StringBuilder(String.valueOf(iIntValue).length() + 68);
                                                                    sb.append("DeleteNonExistingDataItems data item out-of-date sync numOfDeleted: ");
                                                                    sb.append(iIntValue);
                                                                    Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                                                                    while (it2.hasNext()) {
                                                                        Log.i(str3, it2.next());
                                                                    }
                                                                }
                                                            } else {
                                                                String str4 = zzw;
                                                                if (Log.isLoggable(str4, 4)) {
                                                                    StringBuilder sb2 = new StringBuilder(String.valueOf(iIntValue).length() + 54);
                                                                    sb2.append("DeleteNonExistingDataItems full sync v2 numOfDeleted: ");
                                                                    sb2.append(iIntValue);
                                                                    Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str4.length()).iterator();
                                                                    while (it3.hasNext()) {
                                                                        Log.i(str4, it3.next());
                                                                    }
                                                                }
                                                            }
                                                            this.zzq.clear();
                                                            this.zzi.zza(zzcny.zzi, zzY(zzcxbVar5), iIntValue);
                                                            i2 = i;
                                                            mutex2 = mutex3;
                                                        }
                                                    } else {
                                                        if (!z2) {
                                                            zzcdVar.zzc = zzcxbVar5;
                                                            zzcdVar.zzd = mutex;
                                                            zzcdVar.zze = 0;
                                                            zzcdVar.zzh = 10;
                                                            if (zzL(zzcxbVar5, zzcdVar) == coroutine_suspended) {
                                                            }
                                                        } else if (zzcxbVar5.zzf() == zzjop.SYNC_FULL_V2) {
                                                            zzcxx zzcxxVar22 = this.zzg;
                                                            Set set22 = this.zzq;
                                                            zzcdVar.zzc = zzcxbVar5;
                                                            zzcdVar.zzd = mutex;
                                                            zzcdVar.zze = i;
                                                            zzcdVar.zzh = 9;
                                                            objZzo = zzcxxVar22.zzo("/contacts3/contact/", set22, zzcdVar);
                                                            if (objZzo != coroutine_suspended) {
                                                            }
                                                        }
                                                        mutex2 = mutex;
                                                        i2 = i;
                                                    }
                                                    zzcxbVar6 = zzcxbVar5;
                                                    Unit unit = Unit.INSTANCE;
                                                    mutex2.unlock(null);
                                                    if (!(zzcxbVar6.zzb() == zzjom.SYNC_INCREMENTAL && i2 == 0) && this.zzn) {
                                                        zzcdVar.zzc = zzcxbVar6;
                                                        zzcdVar.zzd = null;
                                                        zzcdVar.zzh = 11;
                                                        break;
                                                    } else {
                                                        str = zzw;
                                                        if (!zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                                                            Iterator<String> it4 = StringsKt.chunked("Sync completed.", 4064 - str.length()).iterator();
                                                            while (it4.hasNext()) {
                                                                Log.d(str, it4.next());
                                                            }
                                                        }
                                                        zziysVarZzY = zzY(zzcxbVar6);
                                                        zzbpj.zzb(this.zzi, zzcny.zza, zziysVarZzY, 0L, 4, null);
                                                        zzcdVar.zzc = zzcxbVar6;
                                                        zzcdVar.zzd = null;
                                                        zzcdVar.zzh = 12;
                                                        if (zzE(zziysVarZzY, zzcxbVar6, zzcdVar) == coroutine_suspended) {
                                                            return zzcxbVar6;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                mutex2 = mutex;
                                                mutex2.unlock(null);
                                                throw th;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                epochMilli = zzcdVar.zzb;
                z3 = zzcdVar.zza;
                zzjojVar = (zzjoj) zzcdVar.zzd;
                zzjomVar = (zzjom) zzcdVar.zzc;
                ResultKt.throwOnFailure(objZzk);
                zzcxbVar = new zzcxb(epochMilli, zzjomVar, zzjojVar, (zzjop) objZzk, null, null);
                if (zzX()) {
                }
                return coroutine_suspended;
            case 2:
                zzcxbVar2 = (zzcxb) zzcdVar.zzc;
                ResultKt.throwOnFailure(objZzk);
                zzcdVar.zzc = zzcxbVar2;
                zzcdVar.zzh = 3;
                if (zzI(zzcdVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 3:
            case 12:
                zzcxb zzcxbVar7 = (zzcxb) zzcdVar.zzc;
                ResultKt.throwOnFailure(objZzk);
                return zzcxbVar7;
            case 4:
                z3 = zzcdVar.zza;
                zzcxb zzcxbVar8 = (zzcxb) zzcdVar.zzc;
                ResultKt.throwOnFailure(objZzk);
                zzcxbVar = zzcxbVar8;
                if (((Boolean) objZzk).booleanValue()) {
                }
                break;
            case 5:
                z3 = zzcdVar.zza;
                zzcxb zzcxbVar9 = (zzcxb) zzcdVar.zzd;
                zzcxbVar4 = (zzcxb) zzcdVar.zzc;
                ResultKt.throwOnFailure(objZzk);
                zzcxbVar = zzcxbVar9;
                zzcxbVar.zzg((zzjop) objZzk);
                zzbpj.zzb(this.zzi, zzcny.zzb, zzY(zzcxbVar4), 0L, 4, null);
                strJoinToString$default = CollectionsKt.joinToString$default(this.zzt, Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null);
                zzcdVar.zzc = zzcxbVar4;
                zzcdVar.zzd = null;
                zzcdVar.zza = z3;
                zzcdVar.zzh = 6;
                if (zzH(strJoinToString$default, z3, zzcdVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 6:
                z3 = zzcdVar.zza;
                zzcxb zzcxbVar10 = (zzcxb) zzcdVar.zzc;
                ResultKt.throwOnFailure(objZzk);
                zzcxbVar3 = zzcxbVar10;
                if (zzcxbVar3.zzb() == zzjom.SYNC_DATA_ITEM_OUT_OF_DATE_SYNC) {
                }
                mutex = this.zzm;
                zzcdVar.zzc = zzcxbVar3;
                zzcdVar.zzd = mutex;
                zzcdVar.zza = z3;
                zzcdVar.zze = i4;
                zzcdVar.zzh = 7;
                if (mutex.lock(null, zzcdVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 7:
                i = zzcdVar.zze;
                z2 = zzcdVar.zza;
                Mutex mutex4 = (Mutex) zzcdVar.zzd;
                zzcxbVar3 = (zzcxb) zzcdVar.zzc;
                ResultKt.throwOnFailure(objZzk);
                mutex = mutex4;
                zzcdVar.zzc = zzcxbVar3;
                zzcdVar.zzd = mutex;
                zzcdVar.zza = z2;
                zzcdVar.zze = i;
                zzcdVar.zzh = 8;
                if (zzN(zzcxbVar3, zzcdVar) == coroutine_suspended) {
                }
                return coroutine_suspended;
            case 8:
                i = zzcdVar.zze;
                z2 = zzcdVar.zza;
                Mutex mutex5 = (Mutex) zzcdVar.zzd;
                zzcxbVar3 = (zzcxb) zzcdVar.zzc;
                try {
                    ResultKt.throwOnFailure(objZzk);
                    mutex = mutex5;
                    zzcxbVar5 = zzcxbVar3;
                    if (i != 0) {
                    }
                    zzcxbVar6 = zzcxbVar5;
                    Unit unit2 = Unit.INSTANCE;
                    mutex2.unlock(null);
                    if (zzcxbVar6.zzb() == zzjom.SYNC_INCREMENTAL) {
                        zzcdVar.zzc = zzcxbVar6;
                        zzcdVar.zzd = null;
                        zzcdVar.zzh = 11;
                        break;
                    } else {
                        zzcdVar.zzc = zzcxbVar6;
                        zzcdVar.zzd = null;
                        zzcdVar.zzh = 11;
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2 = mutex5;
                    mutex2.unlock(null);
                    throw th;
                }
            case 9:
                i = zzcdVar.zze;
                mutex3 = (Mutex) zzcdVar.zzd;
                zzcxbVar5 = (zzcxb) zzcdVar.zzc;
                try {
                    ResultKt.throwOnFailure(objZzk);
                    int iIntValue2 = ((Number) objZzk).intValue();
                    if (i == 0) {
                    }
                    this.zzq.clear();
                    this.zzi.zza(zzcny.zzi, zzY(zzcxbVar5), iIntValue2);
                    i2 = i;
                    mutex2 = mutex3;
                    zzcxbVar6 = zzcxbVar5;
                    Unit unit22 = Unit.INSTANCE;
                    mutex2.unlock(null);
                    if (zzcxbVar6.zzb() == zzjom.SYNC_INCREMENTAL) {
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    th = th3;
                    mutex2 = mutex3;
                    mutex2.unlock(null);
                    throw th;
                }
            case 10:
                int i6 = zzcdVar.zze;
                mutex2 = (Mutex) zzcdVar.zzd;
                zzcxb zzcxbVar11 = (zzcxb) zzcdVar.zzc;
                try {
                    ResultKt.throwOnFailure(objZzk);
                    i2 = i6;
                    zzcxbVar6 = zzcxbVar11;
                    Unit unit222 = Unit.INSTANCE;
                    mutex2.unlock(null);
                    if (zzcxbVar6.zzb() == zzjom.SYNC_INCREMENTAL) {
                    }
                    return coroutine_suspended;
                } catch (Throwable th4) {
                    th = th4;
                    mutex2.unlock(null);
                    throw th;
                }
            case 11:
                zzcxbVar6 = (zzcxb) zzcdVar.zzc;
                ResultKt.throwOnFailure(objZzk);
                this.zzn = false;
                String str5 = zzw;
                if (Log.isLoggable(str5, 4)) {
                    Iterator<String> it5 = StringsKt.chunked("Updated companion info after syncing contacts.", 4064 - str5.length()).iterator();
                    while (it5.hasNext()) {
                        Log.i(str5, it5.next());
                    }
                }
                str = zzw;
                if (!zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                }
                zziysVarZzY = zzY(zzcxbVar6);
                zzbpj.zzb(this.zzi, zzcny.zza, zziysVarZzY, 0L, 4, null);
                zzcdVar.zzc = zzcxbVar6;
                zzcdVar.zzd = null;
                zzcdVar.zzh = 12;
                if (zzE(zziysVarZzY, zzcxbVar6, zzcdVar) == coroutine_suspended) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzE(zziys zziysVar, zzcxb zzcxbVar, Continuation continuation) {
        zzbt zzbtVar;
        zziys zziysVar2;
        String strZzb;
        Object objZze;
        zzcxb zzcxbVar2 = zzcxbVar;
        if (continuation instanceof zzbt) {
            zzbtVar = (zzbt) continuation;
            int i = zzbtVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbtVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbtVar = new zzbt(this, continuation);
            }
        }
        Object obj = zzbtVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbtVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long jZzg = this.zzd.zzg();
            String str = zzw;
            if (Log.isLoggable(str, 4)) {
                String strName = zzcxbVar2.zzb().name();
                StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 40 + String.valueOf(jZzg).length());
                sb.append("Raw contacts count after sync type: ");
                sb.append(strName);
                sb.append(" is ");
                sb.append(jZzg);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zziysVar2 = zziysVar;
            zzbpj.zzd(this.zzi, zzcnz.zzc, jZzg, zziysVar2, 0L, 8, null);
            strZzb = zza.zzb(zzcxbVar2);
            zzcxx zzcxxVar = this.zzg;
            zzbtVar.zzd = zziysVar2;
            zzbtVar.zze = zzcxbVar2;
            zzbtVar.zzf = strZzb;
            zzbtVar.zzc = 1;
            objZze = zzcxxVar.zze(strZzb, zzbtVar);
            if (objZze == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = zzbtVar.zzf;
            zzcxb zzcxbVar3 = zzbtVar.zze;
            zziys zziysVar3 = zzbtVar.zzd;
            ResultKt.throwOnFailure(obj);
            zziysVar2 = zziysVar3;
            objZze = obj;
            strZzb = str2;
            zzcxbVar2 = zzcxbVar3;
        }
        Integer num = (Integer) objZze;
        if (num != null) {
            int iIntValue = num.intValue();
            zzbpj.zzd(this.zzi, zzcnz.zzd, iIntValue, zziysVar2, 0L, 8, null);
            String str3 = zzw;
            if (Log.isLoggable(str3, 4)) {
                String strName2 = zzcxbVar2.zzb().name();
                StringBuilder sb2 = new StringBuilder(String.valueOf(strName2).length() + 38 + String.valueOf(iIntValue).length());
                sb2.append("Data items count after sync type: ");
                sb2.append(strName2);
                sb2.append(" is ");
                sb2.append(iIntValue);
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str3, it2.next());
                }
            }
        } else {
            String str4 = zzw;
            if (Log.isLoggable(str4, 5)) {
                String strName3 = zzcxbVar2.zzb().name();
                StringBuilder sb3 = new StringBuilder(String.valueOf(strName3).length() + 63 + String.valueOf(strZzb).length() + 1);
                sb3.append("Failed to fetch raw contacts count for sync type: ");
                sb3.append(strName3);
                sb3.append(" from prefix ");
                sb3.append(strZzb);
                sb3.append(".");
                Iterator<String> it3 = StringsKt.chunked(sb3.toString(), 4064 - str4.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str4, it3.next());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        if (r9 != r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzF(Set set, Continuation continuation) {
        zzbs zzbsVar;
        String str;
        if (continuation instanceof zzbs) {
            zzbsVar = (zzbs) continuation;
            int i = zzbsVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbsVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzbsVar = new zzbs(this, continuation);
            }
        }
        Object objZza = zzbsVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbsVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZza);
            zzcxx zzcxxVar = this.zzg;
            zzbsVar.zza = set;
            zzbsVar.zzd = 1;
            objZza = zzcxxVar.zza(zzbsVar);
            if (objZza != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZza);
            if (((Boolean) objZza).booleanValue()) {
                return Boxing.boxBoolean(false);
            }
            str = zzw;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Info data item out-of-date.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            return Boxing.boxBoolean(true);
        }
        set = (Set) zzbsVar.zza;
        ResultKt.throwOnFailure(objZza);
        zzix zzixVar = (zzix) objZza;
        if (zzixVar == null) {
            String str2 = zzw;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Info data is null.", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            return Boxing.boxBoolean(true);
        }
        if (zzixVar.zzd() == 7) {
            String strZze = zzixVar.zze();
            Intrinsics.checkNotNullExpressionValue(strZze, "getChatMimeTypes(...)");
            zzbsVar.zza = null;
            zzbsVar.zzd = 2;
            objZza = zzG(strZze, set, zzbsVar);
        }
        str = zzw;
        if (Log.isLoggable(str, 4)) {
        }
        return Boxing.boxBoolean(true);
    }

    private final Object zzG(String str, Set set, Continuation continuation) {
        if (str.length() == 0 && set.isEmpty()) {
            return Boxing.boxBoolean(true);
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != set.size()) {
            return Boxing.boxBoolean(false);
        }
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            if (!set.contains((String) it.next())) {
                return Boxing.boxBoolean(false);
            }
        }
        return Boxing.boxBoolean(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (zzI(r0) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        if (r5.zzb(r6, r0) != r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzH(String str, boolean z, Continuation continuation) {
        zzcj zzcjVar;
        if (continuation instanceof zzcj) {
            zzcjVar = (zzcj) continuation;
            int i = zzcjVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcjVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcjVar = new zzcj(this, continuation);
            }
        }
        Object obj = zzcjVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcjVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (z) {
                zziw zziwVarZzb = zzix.zzb();
                zziwVarZzb.zzb(7);
                zziwVarZzb.zzc(str);
                zzcxx zzcxxVar = this.zzg;
                zzix zzixVarZza = zziwVarZzb.zza();
                Intrinsics.checkNotNullExpressionValue(zzixVarZza, "build(...)");
                zzcjVar.zzd = null;
                zzcjVar.zzc = 2;
            } else {
                zzcjVar.zzd = str;
                zzcjVar.zzc = 1;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        str = zzcjVar.zzd;
        ResultKt.throwOnFailure(obj);
        if (this.zzk.getEnableVoipActionsSync()) {
            zzd();
        }
        zziw zziwVarZzb2 = zzix.zzb();
        zziwVarZzb2.zzb(7);
        zziwVarZzb2.zzc(str);
        zzcxx zzcxxVar2 = this.zzg;
        zzix zzixVarZza2 = zziwVarZzb2.zza();
        Intrinsics.checkNotNullExpressionValue(zzixVarZza2, "build(...)");
        zzcjVar.zzd = null;
        zzcjVar.zzc = 2;
    }

    private final Object zzI(Continuation continuation) {
        zzcjc zzcjcVar = this.zzc;
        zzcjcVar.zzi("most_recently_deleted_timestamp", 0L);
        zzcjcVar.zzi("most_recently_updated_timestamp", 0L);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007a, code lost:
    
        if (r6.zzc((com.google.android.gms.internal.wear_companion.zzim) r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzJ(Continuation continuation) {
        zzby zzbyVar;
        zzil zzilVarZza;
        if (continuation instanceof zzby) {
            zzbyVar = (zzby) continuation;
            int i = zzbyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbyVar = new zzby(this, continuation);
            }
        }
        Object obj = zzbyVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbyVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzilVarZza = zzim.zza();
            Intrinsics.checkNotNullExpressionValue(zzilVarZza, "newBuilder(...)");
            zzcxw zzcxwVar = this.zzd;
            zzilVarZza.zza(zzcxwVar.zzf());
            zzilVarZza.zzb(zzcxwVar.zzg());
            zzcxx zzcxxVar = this.zzg;
            zzbyVar.zzd = zzilVarZza;
            zzbyVar.zzc = 1;
            if (zzcxxVar.zzm("/contacts3/companion_info", zzbyVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        zzilVarZza = zzbyVar.zzd;
        ResultKt.throwOnFailure(obj);
        zzcxx zzcxxVar2 = this.zzg;
        zzjjo zzjjoVarZzR = zzilVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzbyVar.zzd = null;
        zzbyVar.zzc = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01a1, code lost:
    
        if (r0.zzf(r12, r2) == r3) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060 A[PHI: r1 r4 r5 r10 r11 r12
  0x0060: PHI (r1v7 java.lang.Object) = (r1v16 java.lang.Object), (r1v1 java.lang.Object) binds: [B:33:0x00ec, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x0060: PHI (r4v3 java.util.Map) = (r4v5 java.util.Map), (r4v19 java.util.Map) binds: [B:33:0x00ec, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x0060: PHI (r5v1 int) = (r5v10 int), (r5v0 int) binds: [B:33:0x00ec, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x0060: PHI (r10v3 java.lang.String) = (r10v6 java.lang.String), (r10v11 java.lang.String) binds: [B:33:0x00ec, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x0060: PHI (r11v1 java.util.Iterator) = (r11v3 java.util.Iterator), (r11v11 java.util.Iterator) binds: [B:33:0x00ec, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x0060: PHI (r12v1 java.util.ArrayList) = (r12v2 java.util.ArrayList), (r12v9 java.util.ArrayList) binds: [B:33:0x00ec, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8 A[PHI: r5 r11 r12
  0x00a8: PHI (r5v11 int) = (r5v0 int), (r5v1 int), (r5v17 int) binds: [B:25:0x0095, B:36:0x00f2, B:52:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x00a8: PHI (r11v4 java.util.Iterator) = (r11v0 java.util.Iterator), (r11v1 java.util.Iterator), (r11v5 java.util.Iterator) binds: [B:25:0x0095, B:36:0x00f2, B:52:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x00a8: PHI (r12v3 java.util.ArrayList) = (r12v0 java.util.ArrayList), (r12v1 java.util.ArrayList), (r12v4 java.util.ArrayList) binds: [B:25:0x0095, B:36:0x00f2, B:52:0x018c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00f2 -> B:26:0x00a8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0134 -> B:43:0x014f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0148 -> B:42:0x014a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzK(Continuation continuation) {
        zzch zzchVar;
        Iterator it;
        ArrayList arrayList;
        String str;
        Map map;
        String str2;
        zziv zzivVar;
        if (continuation instanceof zzch) {
            zzchVar = (zzch) continuation;
            int i = zzchVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzchVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzchVar = new zzch(this, continuation);
            }
        }
        Object objZzj = zzchVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzchVar.zzf;
        int i3 = 2;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzj);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Map map2 = this.zzr;
            synchronized (map2) {
                objectRef.element = MapsKt.toMap(map2, new LinkedHashMap());
                map2.clear();
                Unit unit = Unit.INSTANCE;
            }
            ArrayList arrayList2 = new ArrayList();
            it = ((Map) objectRef.element).entrySet().iterator();
            arrayList = arrayList2;
            if (!it.hasNext()) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            map = (Map) zzchVar.zzc;
            str = zzchVar.zzg;
            it = (Iterator) zzchVar.zzb;
            arrayList = (ArrayList) zzchVar.zza;
            ResultKt.throwOnFailure(objZzj);
            zzchVar.zza = arrayList;
            zzchVar.zzb = it;
            zzchVar.zzg = str;
            zzchVar.zzc = map;
            zzchVar.zzf = i3;
            objZzj = this.zzg.zzj((byte[]) objZzj, zzchVar);
            if (objZzj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 2) {
            map = (Map) zzchVar.zzc;
            str = zzchVar.zzg;
            it = (Iterator) zzchVar.zzb;
            arrayList = (ArrayList) zzchVar.zza;
            ResultKt.throwOnFailure(objZzj);
            String str3 = str;
            Map map3 = map;
            str2 = str3;
            zzivVar = (zziv) objZzj;
            if (zzivVar == null) {
            }
            return coroutine_suspended;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzj);
            return Unit.INSTANCE;
        }
        str2 = zzchVar.zzg;
        Iterator it2 = (Iterator) zzchVar.zzb;
        ArrayList arrayList3 = (ArrayList) zzchVar.zza;
        ResultKt.throwOnFailure(objZzj);
        arrayList3.clear();
        arrayList = arrayList3;
        it = it2;
        String str4 = zzw;
        if (!zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
            Iterator<String> it3 = StringsKt.chunked("Put contact for non starred contact ".concat(String.valueOf(str2)), 4064 - str4.length()).iterator();
            while (it3.hasNext()) {
                Log.d(str4, it3.next());
            }
        }
        i3 = 2;
        if (!it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            str = (String) entry.getKey();
            Map map4 = (Map) entry.getValue();
            zzcxx zzcxxVar = this.zzg;
            zzchVar.zza = arrayList;
            zzchVar.zzb = it;
            zzchVar.zzg = str;
            zzchVar.zzc = map4;
            zzchVar.zzf = 1;
            Object objZzh = zzcxxVar.zzh(str, zzchVar);
            if (objZzh != coroutine_suspended) {
                map = map4;
                objZzj = objZzh;
                zzchVar.zza = arrayList;
                zzchVar.zzb = it;
                zzchVar.zzg = str;
                zzchVar.zzc = map;
                zzchVar.zzf = i3;
                objZzj = this.zzg.zzj((byte[]) objZzj, zzchVar);
                if (objZzj != coroutine_suspended) {
                    String str32 = str;
                    Map map32 = map;
                    str2 = str32;
                    zzivVar = (zziv) objZzj;
                    if (zzivVar == null) {
                        zzjji zzjjiVarZzas = zzivVar.zzas();
                        Intrinsics.checkNotNullExpressionValue(zzjjiVarZzas, "toBuilder(...)");
                        zziu zziuVar = (zziu) zzjjiVarZzas;
                        zziuVar.zzd((((int) (zziuVar.zzc() & 4294967295L)) + 1) | (((int) (zzivVar.zzb() >>> 32)) << 32));
                        zzjjo zzjjoVarZzR = zziuVar.zzR();
                        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                        arrayList.add(new zzcxd(str2, (zziv) zzjjoVarZzR, map32));
                        if (arrayList.size() >= 50) {
                            zzcxx zzcxxVar2 = this.zzg;
                            zzchVar.zza = arrayList;
                            zzchVar.zzb = it;
                            zzchVar.zzg = str2;
                            zzchVar.zzc = null;
                            zzchVar.zzf = 3;
                            if (zzcxxVar2.zzf(arrayList, zzchVar) != coroutine_suspended) {
                                it2 = it;
                                arrayList3 = arrayList;
                                arrayList3.clear();
                                arrayList = arrayList3;
                                it = it2;
                            }
                        }
                        String str42 = zzw;
                        if (!zzbne.zza() ? Log.isLoggable(str42, 3) : Log.isLoggable(str42, 4)) {
                        }
                        i3 = 2;
                        if (!it.hasNext()) {
                            zzcxx zzcxxVar3 = this.zzg;
                            zzchVar.zza = null;
                            zzchVar.zzb = null;
                            zzchVar.zzg = null;
                            zzchVar.zzc = null;
                            zzchVar.zzf = 4;
                        }
                    } else if (!it.hasNext()) {
                    }
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzL(zzcxb zzcxbVar, Continuation continuation) {
        zzbz zzbzVar;
        long j;
        if (continuation instanceof zzbz) {
            zzbzVar = (zzbz) continuation;
            int i = zzbzVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbzVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzbzVar = new zzbz(this, continuation);
            }
        }
        Object objZzM = zzbzVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbzVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzM);
            long jZzh = this.zzc.zzh("most_recently_deleted_timestamp", 0L);
            zzbzVar.zza = jZzh;
            zzbzVar.zzd = 1;
            objZzM = zzM(jZzh, zzcxbVar, zzbzVar);
            if (objZzM == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jZzh;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = zzbzVar.zza;
            ResultKt.throwOnFailure(objZzM);
        }
        long jLongValue = ((Number) objZzM).longValue();
        if (jLongValue > j) {
            this.zzc.zzi("most_recently_deleted_timestamp", jLongValue);
        }
        return Unit.INSTANCE;
    }

    private final Object zzM(long j, zzcxb zzcxbVar, Continuation continuation) {
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = Long.MIN_VALUE;
        Object objZzb = this.zzd.zzb(j);
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str = zzw;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Error loading deleted contacts.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), exc);
                }
            }
            zzcxbVar.zze(zzjoj.SYNC_STATUS_ERROR_LOADING_DELETED_CONTACTS);
            return Boxing.boxLong(Long.MIN_VALUE);
        }
        zzcxv zzcxvVar = (zzcxv) objZzb;
        String str2 = zzw;
        if (Log.isLoggable(str2, 4)) {
            int iZzd = zzcxvVar.zzd();
            StringBuilder sb = new StringBuilder(String.valueOf(iZzd).length() + 40);
            sb.append("Found ");
            sb.append(iZzd);
            sb.append(" deleted contacts since last sync.");
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        if (!this.zzn && zzcxvVar.zzd() > 0) {
            this.zzn = true;
        }
        zzcxvVar.zzc(new zzca(this, longRef, zzcxbVar, null));
        return Boxing.boxLong(longRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzN(zzcxb zzcxbVar, Continuation continuation) {
        zzbv zzbvVar;
        long j;
        if (continuation instanceof zzbv) {
            zzbvVar = (zzbv) continuation;
            int i = zzbvVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbvVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzbvVar = new zzbv(this, continuation);
            }
        }
        Object objZzO = zzbvVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbvVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzO);
            long jZzh = zza.zza(zzcxbVar.zzb()) ? 0L : this.zzc.zzh("most_recently_updated_timestamp", 0L);
            zzbvVar.zza = jZzh;
            zzbvVar.zzd = 1;
            objZzO = zzO(jZzh, zzcxbVar, zzbvVar);
            if (objZzO == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jZzh;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = zzbvVar.zza;
            ResultKt.throwOnFailure(objZzO);
        }
        long jLongValue = ((Number) objZzO).longValue();
        if (jLongValue > j) {
            this.zzc.zzi("most_recently_updated_timestamp", jLongValue);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ce, code lost:
    
        if (r6.zzK(r0) == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzO(long j, zzcxb zzcxbVar, Continuation continuation) {
        zzbw zzbwVar;
        zzck zzckVar;
        Ref.LongRef longRef;
        if (continuation instanceof zzbw) {
            zzbwVar = (zzbw) continuation;
            int i = zzbwVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbwVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbwVar = new zzbw(this, continuation);
            }
        }
        Object obj = zzbwVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbwVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.element = Long.MIN_VALUE;
            Object objZzc = this.zzd.zzc(j);
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
            if (objM4798errorOrNullimpl != null) {
                zzcxbVar.zze(zzjoj.SYNC_STATUS_ERROR_LOADING_CHANGED_CONTACTS);
                return Boxing.boxLong(Long.MIN_VALUE);
            }
            zzcxv zzcxvVar = (zzcxv) objZzc;
            String str = zzw;
            if (Log.isLoggable(str, 4)) {
                int iZzd = zzcxvVar.zzd();
                StringBuilder sb = new StringBuilder(String.valueOf(iZzd).length() + 40);
                sb.append("Found ");
                sb.append(iZzd);
                sb.append(" changed contacts since last sync.");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            ArrayList arrayList = new ArrayList();
            zzckVar = this;
            zzcxvVar.zzc(new zzbx(zzckVar, zzcxbVar, arrayList, longRef2, null));
            zzcxx zzcxxVar = zzckVar.zzg;
            zzbwVar.zzd = longRef2;
            zzbwVar.zzc = 1;
            if (zzcxxVar.zzf(arrayList, zzbwVar) != coroutine_suspended) {
                longRef = longRef2;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef = zzbwVar.zzd;
            ResultKt.throwOnFailure(obj);
            return Boxing.boxLong(longRef.element);
        }
        Ref.LongRef longRef3 = zzbwVar.zzd;
        ResultKt.throwOnFailure(obj);
        zzckVar = this;
        longRef = longRef3;
        if (zzckVar.zzo) {
            zzbwVar.zzd = longRef;
            zzbwVar.zzc = 2;
        }
        return Boxing.boxLong(longRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x013f, code lost:
    
        if (r6.zzm(r1, r8) != r9) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x013f -> B:46:0x0141). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzP(zzcxf zzcxfVar, long j, zzcxb zzcxbVar, List list, Continuation continuation) {
        zzce zzceVar;
        boolean zZza;
        Object objZzd;
        zzcxf zzcxfVar2;
        int i;
        Object objZzd2;
        Set set;
        boolean z;
        Iterator it;
        int i2;
        long j2 = j;
        zzcxb zzcxbVar2 = zzcxbVar;
        List list2 = list;
        if (continuation instanceof zzce) {
            zzceVar = (zzce) continuation;
            int i3 = zzceVar.zzh;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzceVar.zzh = i3 - Integer.MIN_VALUE;
            } else {
                zzceVar = new zzce(this, continuation);
            }
        }
        zzce zzceVar2 = zzceVar;
        Object obj = zzceVar2.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzceVar2.zzh;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            zZza = zza.zza(zzcxbVar2.zzb());
            int i5 = (zZza && zzcxbVar2.zzf() == zzjop.SYNC_FULL_V2) ? 1 : 0;
            if (i5 != 0) {
                zzcxx zzcxxVar = this.zzg;
                zzceVar2.zza = zzcxfVar;
                zzceVar2.zzi = zzcxbVar2;
                zzceVar2.zzb = list2;
                zzceVar2.zzc = j2;
                zzceVar2.zzd = zZza;
                zzceVar2.zze = 1;
                zzceVar2.zzh = 1;
                objZzd2 = zzcxxVar.zzd(false, j2, zzceVar2);
                if (objZzd2 != coroutine_suspended) {
                    zzcxfVar2 = zzcxfVar;
                    i = i5;
                    set = (Set) objZzd2;
                }
            } else {
                zzcxx zzcxxVar2 = this.zzg;
                zzceVar2.zza = zzcxfVar;
                zzceVar2.zzi = zzcxbVar2;
                zzceVar2.zzb = list2;
                zzceVar2.zzc = j2;
                zzceVar2.zzd = zZza;
                zzceVar2.zze = 0;
                zzceVar2.zzh = 2;
                objZzd = zzcxxVar2.zzd(zZza, j2, zzceVar2);
                if (objZzd != coroutine_suspended) {
                    zzcxfVar2 = zzcxfVar;
                    i = i5;
                    set = (Set) objZzd;
                }
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            i = zzceVar2.zze;
            boolean z2 = zzceVar2.zzd;
            j2 = zzceVar2.zzc;
            list2 = (List) zzceVar2.zzb;
            zzcxb zzcxbVar3 = zzceVar2.zzi;
            zzcxfVar2 = (zzcxf) zzceVar2.zza;
            ResultKt.throwOnFailure(obj);
            zZza = z2;
            zzcxbVar2 = zzcxbVar3;
            objZzd2 = obj;
            set = (Set) objZzd2;
        } else if (i4 == 2) {
            i = zzceVar2.zze;
            boolean z3 = zzceVar2.zzd;
            j2 = zzceVar2.zzc;
            list2 = (List) zzceVar2.zzb;
            zzcxb zzcxbVar4 = zzceVar2.zzi;
            zzcxfVar2 = (zzcxf) zzceVar2.zza;
            ResultKt.throwOnFailure(obj);
            zZza = z3;
            zzcxbVar2 = zzcxbVar4;
            objZzd = obj;
            set = (Set) objZzd;
        } else {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = zzceVar2.zze;
            boolean z4 = zzceVar2.zzd;
            j2 = zzceVar2.zzc;
            it = (Iterator) zzceVar2.zza;
            ResultKt.throwOnFailure(obj);
            z = z4;
            this.zzn = true;
            if (it.hasNext()) {
                return Unit.INSTANCE;
            }
            long jLongValue = ((Number) it.next()).longValue();
            String strZzp = i2 != 0 ? this.zzg.zzp(false, j2, jLongValue) : this.zzg.zzp(z, j2, jLongValue);
            zzcxx zzcxxVar3 = this.zzg;
            zzceVar2.zza = it;
            zzceVar2.zzi = null;
            zzceVar2.zzb = null;
            zzceVar2.zzc = j2;
            zzceVar2.zzd = z;
            zzceVar2.zze = i2;
            zzceVar2.zzh = 3;
        }
        zzcxf zzcxfVar3 = zzcxfVar2;
        int i6 = i;
        z = zZza;
        List list3 = list2;
        zzcxb zzcxbVar5 = zzcxbVar2;
        Set set2 = set;
        Object objZza = this.zzd.zza(zzcxfVar3, j2);
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            IOException iOException = (IOException) objM4798errorOrNullimpl;
            String str = zzw;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Error loading raw contacts.", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str, it2.next(), iOException);
                }
            }
            zzcxbVar5.zze(zzjoj.SYNC_STATUS_ERROR_LOADING_RAW_CONTACTS);
            return Unit.INSTANCE;
        }
        ((zzcya) objZza).zzb(new zzcf(set2, this, j2, zzcxbVar5, list3, null));
        it = set2.iterator();
        i2 = i6;
        if (it.hasNext()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x05f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0759 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0576 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzQ(long j, long j2, boolean z, int i, int i2, String str, String str2, zzcxb zzcxbVar, List list, boolean z2, Continuation continuation) {
        zzcg zzcgVar;
        zziys zziysVarZzY;
        long j3;
        long j4;
        boolean z3;
        String strZzp;
        String str3;
        List list2;
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        Object obj;
        int i5;
        int i6;
        String str4;
        boolean z6;
        long j5;
        zzcxb zzcxbVar2;
        String str5;
        Object obj2;
        String str6;
        int i7;
        String str7;
        Object obj3;
        Object obj4;
        long j6;
        long j7;
        String str8;
        int i8;
        int i9;
        boolean z7;
        String str9;
        boolean z8;
        boolean z9;
        int i10;
        zziv zzivVar;
        long j8;
        String str10;
        int i11;
        boolean z10;
        boolean z11;
        Object obj5;
        boolean z12;
        Object obj6;
        int i12;
        String str11;
        long j9;
        int i13;
        int i14;
        String str12;
        zziv zzivVar2;
        int i15;
        long j10;
        boolean z13;
        zzck zzckVar;
        Uri uri;
        boolean z14;
        Object obj7;
        boolean z15;
        zziv zzivVar3;
        boolean z16;
        int i16;
        Object obj8;
        String str13;
        int i17;
        long j11;
        int i18;
        long j12;
        String str14;
        Object objZzj;
        Object obj9;
        long j13;
        int i19;
        Object obj10;
        Uri uri2;
        int i20;
        zziv zzivVar4;
        boolean z17;
        long j14;
        zzck zzckVar2;
        Object objZzg;
        Object obj11;
        String str15;
        int i21;
        String str16;
        long j15;
        boolean z18;
        int i22;
        boolean z19;
        long j16;
        boolean z20;
        String str17;
        String str18;
        int i23;
        zzcxb zzcxbVar3;
        boolean z21;
        boolean z22;
        boolean z23;
        zziu zziuVarZzR;
        long jZzb;
        boolean z24;
        int iZzi;
        String str19;
        zziv zzivVar5;
        int i24;
        boolean z25;
        Map mapZzU;
        zzcxd zzcxdVar;
        if (continuation instanceof zzcg) {
            zzcgVar = (zzcg) continuation;
            int i25 = zzcgVar.zzo;
            if ((i25 & Integer.MIN_VALUE) != 0) {
                zzcgVar.zzo = i25 - Integer.MIN_VALUE;
            } else {
                zzcgVar = new zzcg(this, continuation);
            }
        }
        zzcg zzcgVar2 = zzcgVar;
        Object obj12 = zzcgVar2.zzm;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i26 = zzcgVar2.zzo;
        if (i26 == 0) {
            ResultKt.throwOnFailure(obj12);
            zziysVarZzY = zzY(new zzcxb(zzcxbVar.zza(), zzcxbVar.zzb(), zzjoj.SYNC_STATUS_SUCCESS, zzcxbVar.zzf(), null, null));
            zzbpj.zzb(this.zzi, zzcny.zzg, zziysVarZzY, 0L, 4, null);
            boolean zZza = zza.zza(zzcxbVar.zzb());
            int i27 = (zZza && zzcxbVar.zzf() == zzjop.SYNC_FULL_V1) ? 1 : 0;
            boolean z26 = zZza && zzcxbVar.zzf() == zzjop.SYNC_FULL_V2;
            int i28 = zzcxbVar.zzb() == zzjom.SYNC_DATA_ITEM_OUT_OF_DATE_SYNC ? 1 : 0;
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 1 + String.valueOf(j2).length());
            sb.append(j);
            sb.append("/");
            sb.append(j2);
            String string = sb.toString();
            if (i28 != 0 || z26) {
                this.zzq.add(string);
            }
            if (z26) {
                strZzp = this.zzg.zzp(false, j, j2);
                j3 = j;
                j4 = j2;
                z3 = zZza;
            } else {
                j3 = j;
                j4 = j2;
                z3 = zZza;
                strZzp = this.zzg.zzp(z3, j3, j4);
            }
            zzcxx zzcxxVar = this.zzg;
            zzcgVar2.zzp = str;
            str3 = str2;
            zzcgVar2.zzq = str3;
            zzcgVar2.zzr = zzcxbVar;
            list2 = list;
            zzcgVar2.zzj = list2;
            zzcgVar2.zzs = zziysVarZzY;
            zzcgVar2.zzt = string;
            zzcgVar2.zzk = strZzp;
            zzcgVar2.zza = j3;
            zzcgVar2.zzb = j4;
            zzcgVar2.zzc = z;
            i3 = i;
            zzcgVar2.zzf = i3;
            zzcgVar2.zzg = i2;
            zzcgVar2.zzd = z2;
            zzcgVar2.zze = z3;
            zzcgVar2.zzh = i27;
            zzcgVar2.zzi = i28;
            boolean z27 = z3;
            zzcgVar2.zzo = 1;
            Object objZzh = zzcxxVar.zzh(strZzp, zzcgVar2);
            if (objZzh != coroutine_suspended) {
                z4 = z;
                i4 = i2;
                z5 = z2;
                obj = coroutine_suspended;
                i5 = i27;
                i6 = i28;
                str4 = string;
                z6 = z27;
                j5 = j;
                zzcxbVar2 = zzcxbVar;
                str5 = strZzp;
                obj2 = objZzh;
                str6 = str;
            }
            return coroutine_suspended;
        }
        if (i26 == 1) {
            obj2 = obj12;
            int i29 = zzcgVar2.zzi;
            int i30 = zzcgVar2.zzh;
            boolean z28 = zzcgVar2.zze;
            boolean z29 = zzcgVar2.zzd;
            int i31 = zzcgVar2.zzg;
            int i32 = zzcgVar2.zzf;
            z4 = zzcgVar2.zzc;
            long j17 = zzcgVar2.zzb;
            j5 = zzcgVar2.zza;
            String str20 = (String) zzcgVar2.zzk;
            String str21 = zzcgVar2.zzt;
            zziys zziysVar = zzcgVar2.zzs;
            List list3 = (List) zzcgVar2.zzj;
            zzcxb zzcxbVar4 = zzcgVar2.zzr;
            String str22 = zzcgVar2.zzq;
            String str23 = zzcgVar2.zzp;
            ResultKt.throwOnFailure(obj2);
            i6 = i29;
            i5 = i30;
            z6 = z28;
            z5 = z29;
            i4 = i31;
            i3 = i32;
            obj = coroutine_suspended;
            j4 = j17;
            str5 = str20;
            str4 = str21;
            zziysVarZzY = zziysVar;
            list2 = list3;
            zzcxbVar2 = zzcxbVar4;
            str3 = str22;
            str6 = str23;
        } else if (i26 == 2) {
            int i33 = zzcgVar2.zzi;
            int i34 = zzcgVar2.zzh;
            boolean z30 = zzcgVar2.zze;
            boolean z31 = zzcgVar2.zzd;
            int i35 = zzcgVar2.zzg;
            int i36 = zzcgVar2.zzf;
            boolean z32 = zzcgVar2.zzc;
            long j18 = zzcgVar2.zzb;
            long j19 = zzcgVar2.zza;
            String str24 = (String) zzcgVar2.zzk;
            String str25 = zzcgVar2.zzt;
            zziys zziysVar2 = zzcgVar2.zzs;
            List list4 = (List) zzcgVar2.zzj;
            zzcxb zzcxbVar5 = zzcgVar2.zzr;
            String str26 = zzcgVar2.zzq;
            String str27 = zzcgVar2.zzp;
            ResultKt.throwOnFailure(obj12);
            str8 = str27;
            j7 = j19;
            z8 = z32;
            i10 = i35;
            i9 = i34;
            obj3 = coroutine_suspended;
            str9 = str24;
            list2 = list4;
            z9 = z31;
            str7 = str25;
            obj4 = obj12;
            i8 = i33;
            str3 = str26;
            zziysVarZzY = zziysVar2;
            i7 = i36;
            j6 = j18;
            z7 = z30;
            zzcxbVar2 = zzcxbVar5;
            zzivVar = (zziv) obj4;
            if (zzivVar != null) {
                int i37 = i9;
                z10 = z7;
                zzckVar = this;
                Map map = zzckVar.zzs;
                boolean z33 = z9;
                if (map.containsKey(Boxing.boxLong(j6)) && (uri = (Uri) map.get(Boxing.boxLong(j6))) != null && uri.getPath() != null) {
                    zzcxx zzcxxVar2 = zzckVar.zzg;
                    zzcgVar2.zzp = str8;
                    zzcgVar2.zzq = str3;
                    zzcgVar2.zzr = zzcxbVar2;
                    zzcgVar2.zzj = list2;
                    zzcgVar2.zzs = zziysVarZzY;
                    zzcgVar2.zzt = str7;
                    zzcgVar2.zzk = str9;
                    String str28 = str8;
                    zzcgVar2.zzu = null;
                    zzcgVar2.zzl = uri;
                    zzcgVar2.zza = j7;
                    long j20 = j7;
                    zzcgVar2.zzb = j6;
                    zzcgVar2.zzc = z8;
                    zzcgVar2.zzf = i7;
                    zzcgVar2.zzg = i10;
                    zzcgVar2.zzd = z33;
                    zzcgVar2.zze = z10;
                    zzcgVar2.zzh = i37;
                    zzcgVar2.zzi = i8;
                    zzcgVar2.zzo = 3;
                    Object objZzi = zzcxxVar2.zzi(uri, zzcgVar2);
                    coroutine_suspended = obj3;
                    if (objZzi != coroutine_suspended) {
                        z14 = z33;
                        obj7 = coroutine_suspended;
                        z15 = z8;
                        zzivVar3 = zzivVar;
                        z16 = z10;
                        i16 = i7;
                        long j21 = j6;
                        obj8 = objZzi;
                        str13 = str28;
                        i17 = i37;
                        j11 = j20;
                        i18 = i10;
                        j12 = j21;
                        zzcgVar2.zzp = str13;
                        zzcgVar2.zzq = str3;
                        zzcgVar2.zzr = zzcxbVar2;
                        zzcgVar2.zzj = list2;
                        zzcgVar2.zzs = zziysVarZzY;
                        zzcgVar2.zzt = str7;
                        zzcgVar2.zzk = str9;
                        zzcgVar2.zzu = zzivVar3;
                        zzcgVar2.zzl = uri;
                        zzcgVar2.zza = j11;
                        zzcgVar2.zzb = j12;
                        str14 = str13;
                        zzcgVar2.zzc = z15;
                        zzcgVar2.zzf = i16;
                        zzcgVar2.zzg = i18;
                        zzcgVar2.zzd = z14;
                        zzcgVar2.zze = z16;
                        zzcgVar2.zzh = i17;
                        zzcgVar2.zzi = i8;
                        zzcgVar2.zzo = 4;
                        objZzj = zzckVar.zzg.zzj((byte[]) obj8, zzcgVar2);
                        obj9 = obj7;
                        if (objZzj != obj9) {
                        }
                    }
                    return coroutine_suspended;
                }
                j8 = j7;
                str10 = str8;
                obj5 = obj3;
                i11 = i37;
                z11 = z33;
            } else {
                j8 = j7;
                str10 = str8;
                i11 = i9;
                z10 = z7;
                z11 = z9;
                obj5 = obj3;
            }
            z12 = z11;
            obj6 = obj5;
            i12 = i8;
            str11 = str10;
            j9 = j8;
            i13 = i10;
            boolean z34 = z10;
            i14 = i11;
            str12 = str3;
            zzivVar2 = zzivVar;
            i15 = i7;
            j10 = j6;
            z13 = z34;
            zzckVar2 = this;
            zzcxx zzcxxVar3 = zzckVar2.zzg;
            zzcgVar2.zzp = str11;
            zzcgVar2.zzq = str12;
            zzcgVar2.zzr = zzcxbVar2;
            zzcgVar2.zzj = list2;
            zzcgVar2.zzs = zziysVarZzY;
            zzcgVar2.zzt = str9;
            zzcgVar2.zzk = zzivVar2;
            String str29 = str12;
            zzcgVar2.zzu = null;
            zzcgVar2.zzl = null;
            zzcgVar2.zza = j9;
            zzcgVar2.zzb = j10;
            zzcgVar2.zzc = z8;
            zzcgVar2.zzf = i15;
            zzcgVar2.zzg = i13;
            zzcgVar2.zzd = z12;
            boolean z35 = z13;
            zzcgVar2.zze = z35;
            zzcgVar2.zzh = i14;
            zzcgVar2.zzi = i12;
            zzcgVar2.zzo = 5;
            objZzg = zzcxxVar3.zzg(str9, zzcgVar2);
            obj11 = obj6;
            if (objZzg != obj11) {
            }
        } else {
            if (i26 != 3) {
                if (i26 == 4) {
                    int i38 = zzcgVar2.zzi;
                    i19 = zzcgVar2.zzh;
                    boolean z36 = zzcgVar2.zze;
                    boolean z37 = zzcgVar2.zzd;
                    int i39 = zzcgVar2.zzg;
                    i20 = zzcgVar2.zzf;
                    z17 = zzcgVar2.zzc;
                    long j22 = zzcgVar2.zzb;
                    long j23 = zzcgVar2.zza;
                    Uri uri3 = (Uri) zzcgVar2.zzl;
                    zzivVar4 = zzcgVar2.zzu;
                    String str30 = (String) zzcgVar2.zzk;
                    String str31 = zzcgVar2.zzt;
                    zziys zziysVar3 = zzcgVar2.zzs;
                    List list5 = (List) zzcgVar2.zzj;
                    zzcxb zzcxbVar6 = zzcgVar2.zzr;
                    String str32 = zzcgVar2.zzq;
                    String str33 = zzcgVar2.zzp;
                    ResultKt.throwOnFailure(obj12);
                    str14 = str33;
                    z16 = z36;
                    z14 = z37;
                    i18 = i39;
                    obj9 = coroutine_suspended;
                    j14 = j22;
                    j13 = j23;
                    uri2 = uri3;
                    obj10 = obj12;
                    i8 = i38;
                    str9 = str30;
                    str7 = str31;
                    zziysVarZzY = zziysVar3;
                    list2 = list5;
                    zzcxbVar2 = zzcxbVar6;
                    str3 = str32;
                    zziv zzivVar6 = (zziv) obj10;
                    zziu zziuVarZzm = zzivVar6 != null ? zziv.zzm() : (zziu) zzivVar6.zzas();
                    Intrinsics.checkNotNull(zziuVarZzm);
                    zziuVarZzm.zzl(str7);
                    zziuVarZzm.zzk(false);
                    String path = uri2.getPath();
                    Intrinsics.checkNotNull(path);
                    zzjjo zzjjoVarZzR = zziuVarZzm.zzR();
                    Uri uri4 = uri2;
                    Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                    list2.add(new zzcxd(path, (zziv) zzjjoVarZzR, MapsKt.emptyMap()));
                    str18 = zzw;
                    if (Log.isLoggable(str18, 4)) {
                        i23 = i19;
                    } else {
                        String path2 = uri4.getPath();
                        i23 = i19;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str7).length() + 35 + String.valueOf(path2).length());
                        sb2.append("Wrote phone source id ");
                        sb2.append(str7);
                        sb2.append(" to DataItem ");
                        sb2.append(path2);
                        Iterator<String> it = StringsKt.chunked(sb2.toString(), 4064 - str18.length()).iterator();
                        while (it.hasNext()) {
                            Log.i(str18, it.next());
                        }
                    }
                    obj6 = obj9;
                    z8 = z17;
                    str12 = str3;
                    str11 = str14;
                    j9 = j13;
                    zzivVar2 = zzivVar4;
                    j10 = j14;
                    i14 = i23;
                    z13 = z16;
                    i15 = i20;
                    z12 = z14;
                    i12 = i8;
                    i13 = i18;
                    zzckVar2 = this;
                    zzcxx zzcxxVar32 = zzckVar2.zzg;
                    zzcgVar2.zzp = str11;
                    zzcgVar2.zzq = str12;
                    zzcgVar2.zzr = zzcxbVar2;
                    zzcgVar2.zzj = list2;
                    zzcgVar2.zzs = zziysVarZzY;
                    zzcgVar2.zzt = str9;
                    zzcgVar2.zzk = zzivVar2;
                    String str292 = str12;
                    zzcgVar2.zzu = null;
                    zzcgVar2.zzl = null;
                    zzcgVar2.zza = j9;
                    zzcgVar2.zzb = j10;
                    zzcgVar2.zzc = z8;
                    zzcgVar2.zzf = i15;
                    zzcgVar2.zzg = i13;
                    zzcgVar2.zzd = z12;
                    boolean z352 = z13;
                    zzcgVar2.zze = z352;
                    zzcgVar2.zzh = i14;
                    zzcgVar2.zzi = i12;
                    zzcgVar2.zzo = 5;
                    objZzg = zzcxxVar32.zzg(str9, zzcgVar2);
                    obj11 = obj6;
                    if (objZzg != obj11) {
                        return obj11;
                    }
                    str15 = str11;
                    i21 = i15;
                    str16 = str292;
                    j15 = j9;
                    z18 = z12;
                    i22 = i13;
                    z19 = z352;
                    j16 = j10;
                    z20 = z8;
                    str17 = str9;
                    long j24 = j15;
                    int iIntValue = ((Number) objZzg).intValue();
                    if (!z18) {
                    }
                    if (!z19) {
                    }
                    zziuVarZzR = zzckVar2.zzR(z20, i21, str15, str16);
                    if (zzivVar2 == null) {
                    }
                    zziuVarZzR.zzd(jZzb);
                    ArrayList arrayList = new ArrayList();
                    long j25 = j16;
                    zzckVar2.zzT(j25, zziuVarZzR, arrayList, zzcxbVar3);
                    z24 = z18;
                    zzjjo zzjjoVarZzR2 = zziuVarZzR.zzR();
                    boolean z38 = z20;
                    Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR2, "build(...)");
                    iZzi = zzckVar2.zzi((zziv) zzjjoVarZzR2);
                    if (zzivVar2 != null) {
                    }
                    if (i14 != 0) {
                    }
                    str19 = zzw;
                    if (Log.isLoggable(str19, 4)) {
                    }
                    List list6 = list2;
                    zziuVarZzR.zzd((i22 << 32) | (((int) (zziuVarZzR.zzc() & 4294967295L)) + 1));
                    zziuVarZzR.zzj(iZzi);
                    if (zzivVar5 == null) {
                    }
                    if (z24) {
                    }
                    z25 = true;
                    mapZzU = zzckVar2.zzU(arrayList, z25);
                    if (z24) {
                    }
                    if (z24) {
                    }
                    if (mapZzU.isEmpty()) {
                    }
                    list6.add(zzcxdVar);
                    zzckVar2.zzn = true;
                    zzbpj.zzb(zzckVar2.zzi, zzcny.zzh, zziysVarZzY, 0L, 4, null);
                    return Unit.INSTANCE;
                }
                if (i26 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i40 = zzcgVar2.zzi;
                int i41 = zzcgVar2.zzh;
                z19 = zzcgVar2.zze;
                z18 = zzcgVar2.zzd;
                i22 = zzcgVar2.zzg;
                i21 = zzcgVar2.zzf;
                z20 = zzcgVar2.zzc;
                long j26 = zzcgVar2.zzb;
                long j27 = zzcgVar2.zza;
                zziv zzivVar7 = (zziv) zzcgVar2.zzk;
                String str34 = zzcgVar2.zzt;
                zziys zziysVar4 = zzcgVar2.zzs;
                List list7 = (List) zzcgVar2.zzj;
                zzcxb zzcxbVar7 = zzcgVar2.zzr;
                String str35 = zzcgVar2.zzq;
                str15 = zzcgVar2.zzp;
                ResultKt.throwOnFailure(obj12);
                i12 = i40;
                i14 = i41;
                zzcxbVar2 = zzcxbVar7;
                zzckVar2 = this;
                str16 = str35;
                objZzg = obj12;
                j16 = j26;
                list2 = list7;
                j15 = j27;
                zziysVarZzY = zziysVar4;
                str17 = str34;
                zzivVar2 = zzivVar7;
                long j242 = j15;
                int iIntValue2 = ((Number) objZzg).intValue();
                if (!z18) {
                    zzcxbVar3 = zzcxbVar2;
                    z21 = iIntValue2 < 2;
                    if (!z19 && i12 == 0 && !z21 && zzivVar2 != null) {
                        z22 = z21;
                        if (zzivVar2.zza() == z20 && zzivVar2.zze() == i21) {
                            z23 = z19;
                            if (((int) (zzivVar2.zzb() >>> 32)) == i22) {
                                zzbpj.zzb(zzckVar2.zzi, zzcny.zzf, zziysVarZzY, 0L, 4, null);
                                return Unit.INSTANCE;
                            }
                        }
                        zziuVarZzR = zzckVar2.zzR(z20, i21, str15, str16);
                        if (zzivVar2 == null) {
                            jZzb = zzivVar2.zzb();
                        } else {
                            jZzb = 0;
                            zzivVar2 = null;
                        }
                        zziuVarZzR.zzd(jZzb);
                        ArrayList arrayList2 = new ArrayList();
                        long j252 = j16;
                        zzckVar2.zzT(j252, zziuVarZzR, arrayList2, zzcxbVar3);
                        z24 = z18;
                        zzjjo zzjjoVarZzR22 = zziuVarZzR.zzR();
                        boolean z382 = z20;
                        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR22, "build(...)");
                        iZzi = zzckVar2.zzi((zziv) zzjjoVarZzR22);
                        int iZzi2 = zzivVar2 != null ? 0 : zzckVar2.zzi(zzivVar2);
                        if (i14 != 0 && !z22 && iZzi == iZzi2) {
                            zzbpj.zzb(zzckVar2.zzi, zzcny.zzj, zziysVarZzY, 0L, 4, null);
                            String str36 = zzw;
                            if (Log.isLoggable(str36, zzbne.zza() ? 3 : 4)) {
                                StringBuilder sb3 = new StringBuilder(String.valueOf(j242).length() + 39);
                                sb3.append("Contact ");
                                sb3.append(j242);
                                sb3.append(" hasn't changed. Skip updating.");
                                Iterator<String> it2 = StringsKt.chunked(sb3.toString(), 4064 - str36.length()).iterator();
                                while (it2.hasNext()) {
                                    Log.d(str36, it2.next());
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        str19 = zzw;
                        if (Log.isLoggable(str19, 4)) {
                            zzivVar5 = zzivVar2;
                        } else {
                            zzivVar5 = zzivVar2;
                            StringBuilder sb4 = new StringBuilder(String.valueOf(str17).length() + 19);
                            sb4.append("Updating contact: ");
                            sb4.append(str17);
                            sb4.append(".");
                            Iterator<String> it3 = StringsKt.chunked(sb4.toString(), 4064 - str19.length()).iterator();
                            while (it3.hasNext()) {
                                Log.i(str19, it3.next());
                            }
                        }
                        List list62 = list2;
                        zziuVarZzR.zzd((i22 << 32) | (((int) (zziuVarZzR.zzc() & 4294967295L)) + 1));
                        zziuVarZzR.zzj(iZzi);
                        boolean zZzk = zzivVar5 == null ? zzivVar5.zzk() : false;
                        if (z24) {
                            i24 = 2;
                            if (iIntValue2 != 2 && !zZzk) {
                                z25 = false;
                            }
                            mapZzU = zzckVar2.zzU(arrayList2, z25);
                            if (z24 && mapZzU.size() > 0 && mapZzU.size() < i24) {
                                if (Log.isLoggable(str19, 4)) {
                                    StringBuilder sb5 = new StringBuilder(String.valueOf(j252).length() + 37);
                                    sb5.append("Request high-res photo for contact: ");
                                    sb5.append(j252);
                                    sb5.append(".");
                                    Iterator<String> it4 = StringsKt.chunked(sb5.toString(), 4064 - str19.length()).iterator();
                                    while (it4.hasNext()) {
                                        Log.i(str19, it4.next());
                                    }
                                }
                                zzckVar2.zzV(str15, j252, zziysVarZzY);
                            }
                            if (z24) {
                                zziuVarZzR.zzm(true);
                            } else {
                                zziuVarZzR.zzm(zzivVar5 != null ? zzivVar5.zzk() : false);
                            }
                            if (mapZzU.isEmpty() || z382 || z23) {
                                zzjjo zzjjoVarZzR3 = zziuVarZzR.zzR();
                                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR3, "build(...)");
                                zzcxdVar = new zzcxd(str17, (zziv) zzjjoVarZzR3, mapZzU);
                            } else {
                                zzjjo zzjjoVarZzR4 = zziuVarZzR.zzR();
                                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR4, "build(...)");
                                zzcxdVar = new zzcxd(str17, (zziv) zzjjoVarZzR4, MapsKt.emptyMap());
                                if (zzckVar2.zzo) {
                                    Map map2 = zzckVar2.zzr;
                                    synchronized (map2) {
                                    }
                                }
                            }
                            list62.add(zzcxdVar);
                            zzckVar2.zzn = true;
                            zzbpj.zzb(zzckVar2.zzi, zzcny.zzh, zziysVarZzY, 0L, 4, null);
                            return Unit.INSTANCE;
                        }
                        i24 = 2;
                        z25 = true;
                        mapZzU = zzckVar2.zzU(arrayList2, z25);
                        if (z24) {
                            if (Log.isLoggable(str19, 4)) {
                            }
                            zzckVar2.zzV(str15, j252, zziysVarZzY);
                        }
                        if (z24) {
                        }
                        if (mapZzU.isEmpty()) {
                            zzjjo zzjjoVarZzR32 = zziuVarZzR.zzR();
                            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR32, "build(...)");
                            zzcxdVar = new zzcxd(str17, (zziv) zzjjoVarZzR32, mapZzU);
                        }
                        list62.add(zzcxdVar);
                        zzckVar2.zzn = true;
                        zzbpj.zzb(zzckVar2.zzi, zzcny.zzh, zziysVarZzY, 0L, 4, null);
                        return Unit.INSTANCE;
                    }
                    z22 = z21;
                    z23 = z19;
                    zziuVarZzR = zzckVar2.zzR(z20, i21, str15, str16);
                    if (zzivVar2 == null) {
                    }
                    zziuVarZzR.zzd(jZzb);
                    ArrayList arrayList22 = new ArrayList();
                    long j2522 = j16;
                    zzckVar2.zzT(j2522, zziuVarZzR, arrayList22, zzcxbVar3);
                    z24 = z18;
                    zzjjo zzjjoVarZzR222 = zziuVarZzR.zzR();
                    boolean z3822 = z20;
                    Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR222, "build(...)");
                    iZzi = zzckVar2.zzi((zziv) zzjjoVarZzR222);
                    if (zzivVar2 != null) {
                    }
                    if (i14 != 0) {
                    }
                    str19 = zzw;
                    if (Log.isLoggable(str19, 4)) {
                    }
                    List list622 = list2;
                    zziuVarZzR.zzd((i22 << 32) | (((int) (zziuVarZzR.zzc() & 4294967295L)) + 1));
                    zziuVarZzR.zzj(iZzi);
                    if (zzivVar5 == null) {
                    }
                    if (z24) {
                    }
                    z25 = true;
                    mapZzU = zzckVar2.zzU(arrayList22, z25);
                    if (z24) {
                    }
                    if (z24) {
                    }
                    if (mapZzU.isEmpty()) {
                    }
                    list622.add(zzcxdVar);
                    zzckVar2.zzn = true;
                    zzbpj.zzb(zzckVar2.zzi, zzcny.zzh, zziysVarZzY, 0L, 4, null);
                    return Unit.INSTANCE;
                }
                zzcxbVar3 = zzcxbVar2;
                if (!z19) {
                    z22 = z21;
                    z23 = z19;
                }
                zziuVarZzR = zzckVar2.zzR(z20, i21, str15, str16);
                if (zzivVar2 == null) {
                }
                zziuVarZzR.zzd(jZzb);
                ArrayList arrayList222 = new ArrayList();
                long j25222 = j16;
                zzckVar2.zzT(j25222, zziuVarZzR, arrayList222, zzcxbVar3);
                z24 = z18;
                zzjjo zzjjoVarZzR2222 = zziuVarZzR.zzR();
                boolean z38222 = z20;
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR2222, "build(...)");
                iZzi = zzckVar2.zzi((zziv) zzjjoVarZzR2222);
                if (zzivVar2 != null) {
                }
                if (i14 != 0) {
                }
                str19 = zzw;
                if (Log.isLoggable(str19, 4)) {
                }
                List list6222 = list2;
                zziuVarZzR.zzd((i22 << 32) | (((int) (zziuVarZzR.zzc() & 4294967295L)) + 1));
                zziuVarZzR.zzj(iZzi);
                if (zzivVar5 == null) {
                }
                if (z24) {
                }
                z25 = true;
                mapZzU = zzckVar2.zzU(arrayList222, z25);
                if (z24) {
                }
                if (z24) {
                }
                if (mapZzU.isEmpty()) {
                }
                list6222.add(zzcxdVar);
                zzckVar2.zzn = true;
                zzbpj.zzb(zzckVar2.zzi, zzcny.zzh, zziysVarZzY, 0L, 4, null);
                return Unit.INSTANCE;
            }
            int i42 = zzcgVar2.zzi;
            int i43 = zzcgVar2.zzh;
            boolean z39 = zzcgVar2.zze;
            boolean z40 = zzcgVar2.zzd;
            int i44 = zzcgVar2.zzg;
            int i45 = zzcgVar2.zzf;
            boolean z41 = zzcgVar2.zzc;
            long j28 = zzcgVar2.zzb;
            long j29 = zzcgVar2.zza;
            Uri uri5 = (Uri) zzcgVar2.zzl;
            zziv zzivVar8 = zzcgVar2.zzu;
            String str37 = (String) zzcgVar2.zzk;
            String str38 = zzcgVar2.zzt;
            zziys zziysVar5 = zzcgVar2.zzs;
            List list8 = (List) zzcgVar2.zzj;
            zzcxb zzcxbVar8 = zzcgVar2.zzr;
            String str39 = zzcgVar2.zzq;
            String str40 = zzcgVar2.zzp;
            ResultKt.throwOnFailure(obj12);
            i8 = i42;
            obj8 = obj12;
            i17 = i43;
            z16 = z39;
            z14 = z40;
            i18 = i44;
            i16 = i45;
            obj7 = coroutine_suspended;
            z15 = z41;
            j12 = j28;
            uri = uri5;
            zzivVar3 = zzivVar8;
            str7 = str38;
            zziysVarZzY = zziysVar5;
            list2 = list8;
            zzcxbVar2 = zzcxbVar8;
            str3 = str39;
            zzckVar = this;
            str13 = str40;
            j11 = j29;
            str9 = str37;
            zzcgVar2.zzp = str13;
            zzcgVar2.zzq = str3;
            zzcgVar2.zzr = zzcxbVar2;
            zzcgVar2.zzj = list2;
            zzcgVar2.zzs = zziysVarZzY;
            zzcgVar2.zzt = str7;
            zzcgVar2.zzk = str9;
            zzcgVar2.zzu = zzivVar3;
            zzcgVar2.zzl = uri;
            zzcgVar2.zza = j11;
            zzcgVar2.zzb = j12;
            str14 = str13;
            zzcgVar2.zzc = z15;
            zzcgVar2.zzf = i16;
            zzcgVar2.zzg = i18;
            zzcgVar2.zzd = z14;
            zzcgVar2.zze = z16;
            zzcgVar2.zzh = i17;
            zzcgVar2.zzi = i8;
            zzcgVar2.zzo = 4;
            objZzj = zzckVar.zzg.zzj((byte[]) obj8, zzcgVar2);
            obj9 = obj7;
            if (objZzj != obj9) {
                return obj9;
            }
            j13 = j11;
            i19 = i17;
            obj10 = objZzj;
            uri2 = uri;
            i20 = i16;
            long j30 = j12;
            zzivVar4 = zzivVar3;
            z17 = z15;
            j14 = j30;
            zziv zzivVar62 = (zziv) obj10;
            if (zzivVar62 != null) {
            }
            Intrinsics.checkNotNull(zziuVarZzm);
            zziuVarZzm.zzl(str7);
            zziuVarZzm.zzk(false);
            String path3 = uri2.getPath();
            Intrinsics.checkNotNull(path3);
            zzjjo zzjjoVarZzR5 = zziuVarZzm.zzR();
            Uri uri42 = uri2;
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR5, "build(...)");
            list2.add(new zzcxd(path3, (zziv) zzjjoVarZzR5, MapsKt.emptyMap()));
            str18 = zzw;
            if (Log.isLoggable(str18, 4)) {
            }
            obj6 = obj9;
            z8 = z17;
            str12 = str3;
            str11 = str14;
            j9 = j13;
            zzivVar2 = zzivVar4;
            j10 = j14;
            i14 = i23;
            z13 = z16;
            i15 = i20;
            z12 = z14;
            i12 = i8;
            i13 = i18;
            zzckVar2 = this;
            zzcxx zzcxxVar322 = zzckVar2.zzg;
            zzcgVar2.zzp = str11;
            zzcgVar2.zzq = str12;
            zzcgVar2.zzr = zzcxbVar2;
            zzcgVar2.zzj = list2;
            zzcgVar2.zzs = zziysVarZzY;
            zzcgVar2.zzt = str9;
            zzcgVar2.zzk = zzivVar2;
            String str2922 = str12;
            zzcgVar2.zzu = null;
            zzcgVar2.zzl = null;
            zzcgVar2.zza = j9;
            zzcgVar2.zzb = j10;
            zzcgVar2.zzc = z8;
            zzcgVar2.zzf = i15;
            zzcgVar2.zzg = i13;
            zzcgVar2.zzd = z12;
            boolean z3522 = z13;
            zzcgVar2.zze = z3522;
            zzcgVar2.zzh = i14;
            zzcgVar2.zzi = i12;
            zzcgVar2.zzo = 5;
            objZzg = zzcxxVar322.zzg(str9, zzcgVar2);
            obj11 = obj6;
            if (objZzg != obj11) {
            }
        }
        zzcxx zzcxxVar4 = this.zzg;
        byte[] bArr = (byte[]) obj2;
        zzcgVar2.zzp = str6;
        zzcgVar2.zzq = str3;
        zzcgVar2.zzr = zzcxbVar2;
        zzcgVar2.zzj = list2;
        zzcgVar2.zzs = zziysVarZzY;
        zzcgVar2.zzt = str4;
        zzcgVar2.zzk = str5;
        zzcgVar2.zza = j5;
        zzcgVar2.zzb = j4;
        zzcgVar2.zzc = z4;
        zzcgVar2.zzf = i3;
        String str41 = str6;
        zzcgVar2.zzg = i4;
        zzcgVar2.zzd = z5;
        zzcgVar2.zze = z6;
        zzcgVar2.zzh = i5;
        zzcgVar2.zzi = i6;
        zzcgVar2.zzo = 2;
        Object objZzj2 = zzcxxVar4.zzj(bArr, zzcgVar2);
        Object obj13 = obj;
        if (objZzj2 == obj13) {
            return obj13;
        }
        String str42 = str4;
        i7 = i3;
        str7 = str42;
        obj3 = obj13;
        obj4 = objZzj2;
        j6 = j4;
        j7 = j5;
        str8 = str41;
        i8 = i6;
        i9 = i5;
        z7 = z6;
        str9 = str5;
        z8 = z4;
        z9 = z5;
        i10 = i4;
        zzivVar = (zziv) obj4;
        if (zzivVar != null) {
        }
        z12 = z11;
        obj6 = obj5;
        i12 = i8;
        str11 = str10;
        j9 = j8;
        i13 = i10;
        boolean z342 = z10;
        i14 = i11;
        str12 = str3;
        zzivVar2 = zzivVar;
        i15 = i7;
        j10 = j6;
        z13 = z342;
        zzckVar2 = this;
        zzcxx zzcxxVar3222 = zzckVar2.zzg;
        zzcgVar2.zzp = str11;
        zzcgVar2.zzq = str12;
        zzcgVar2.zzr = zzcxbVar2;
        zzcgVar2.zzj = list2;
        zzcgVar2.zzs = zziysVarZzY;
        zzcgVar2.zzt = str9;
        zzcgVar2.zzk = zzivVar2;
        String str29222 = str12;
        zzcgVar2.zzu = null;
        zzcgVar2.zzl = null;
        zzcgVar2.zza = j9;
        zzcgVar2.zzb = j10;
        zzcgVar2.zzc = z8;
        zzcgVar2.zzf = i15;
        zzcgVar2.zzg = i13;
        zzcgVar2.zzd = z12;
        boolean z35222 = z13;
        zzcgVar2.zze = z35222;
        zzcgVar2.zzh = i14;
        zzcgVar2.zzi = i12;
        zzcgVar2.zzo = 5;
        objZzg = zzcxxVar3222.zzg(str9, zzcgVar2);
        obj11 = obj6;
        if (objZzg != obj11) {
        }
    }

    private final zziu zzR(boolean z, int i, String str, String str2) {
        zziu zziuVarZzm = zziv.zzm();
        Intrinsics.checkNotNullExpressionValue(zziuVarZzm, "newBuilder(...)");
        zziuVarZzm.zzb(z);
        zziuVarZzm.zzh(i);
        if (str2 != null && !StringsKt.isBlank(str2)) {
            zziuVarZzm.zzi(str2);
        }
        if (str != null && !StringsKt.isBlank(str)) {
            zziuVarZzm.zzg(str);
        }
        return zziuVarZzm;
    }

    private final zziv zzS(zziv zzivVar) {
        zziu zziuVarZzm = zziv.zzm();
        Intrinsics.checkNotNullExpressionValue(zziuVarZzm, "newBuilder(...)");
        zziuVarZzm.zzb(zzivVar.zza());
        zziuVarZzm.zzh(zzivVar.zze());
        zziuVarZzm.zzg(zzivVar.zzd());
        zziuVarZzm.zzi(zzivVar.zzg());
        ArrayList arrayList = new ArrayList();
        List listZzc = zzivVar.zzc();
        Intrinsics.checkNotNullExpressionValue(listZzc, "getDataRowsList(...)");
        for (zzjn zzjnVar : CollectionsKt.sortedWith(listZzc, new zzbq())) {
            if (zzjnVar.zza() == zzjm.PHOTO) {
                arrayList.add(zzjnVar);
            } else {
                zzjj zzjjVar = (zzjj) zzjnVar.zzas();
                zzjjVar.zzd();
                arrayList.add(zzjjVar.zzR());
            }
        }
        zziuVarZzm.zze(arrayList);
        zzjjo zzjjoVarZzR = zziuVarZzm.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zziv) zzjjoVarZzR;
    }

    private final void zzT(long j, zziu zziuVar, List list, zzcxb zzcxbVar) {
        ArrayList arrayList = new ArrayList();
        Object objZzd = this.zzd.zzd(j);
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzd);
        if (objM4798errorOrNullimpl == null) {
            ((zzcya) objZzd).zzb(new zzbp(this, zziuVar, list, arrayList, null));
            if (arrayList.isEmpty()) {
                return;
            }
            zziuVar.zzf();
            zziuVar.zze(arrayList);
            return;
        }
        IOException iOException = (IOException) objM4798errorOrNullimpl;
        String str = zzw;
        if (Log.isLoggable(str, 6)) {
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 27);
            sb.append("Fail to fetch raw contact: ");
            sb.append(j);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next(), iOException);
            }
        }
        zzcxbVar.zze(zzjoj.SYNC_STATUS_ERROR_FETCHING_RAW_CONTACTS_DATA_ROWS);
    }

    private final Map zzU(List list, boolean z) {
        int i = true == z ? 2 : 1;
        Map mapEmptyMap = MapsKt.emptyMap();
        int iMin = Math.min(list.size(), i);
        if (iMin > 0) {
            mapEmptyMap = Maps.q(iMin);
            Intrinsics.checkNotNullExpressionValue(mapEmptyMap, "newHashMapWithExpectedSize(...)");
            for (int i2 = 0; i2 < iMin; i2++) {
                mapEmptyMap.put(String.valueOf(i2), list.get(i2));
            }
        }
        return mapEmptyMap;
    }

    private final void zzV(String str, long j, zziys zziysVar) {
        if (str == null) {
            String str2 = zzw;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it = StringsKt.chunked("Account is null. Skip requesting high-res photo.", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str2, it.next());
                }
                return;
            }
            return;
        }
        if (StringsKt.endsWith$default(str, "com.google", false, 2, (Object) null)) {
            Uri uriWithAppendedId = ContentUris.withAppendedId(ContactsContract.RawContacts.CONTENT_URI, j);
            Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
            Intent intentAddFlags = new Intent().setAction("com.google.android.gms.people.sync.focus.SYNC_HIGH_RES_PHOTO").setComponent(zzu).setDataAndType(uriWithAppendedId, "vnd.android.cursor.item/raw_contact").addFlags(1);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
            try {
                String str3 = zzw;
                if (Log.isLoggable(str3, 4)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 55);
                    sb.append("Sending intent to sync high-res photo for raw contact: ");
                    sb.append(j);
                    Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str3, it2.next());
                    }
                }
                this.zzb.sendBroadcast(intentAddFlags);
                zzbpj.zzb(this.zzi, zzcny.zzv, zziysVar, 0L, 4, null);
            } catch (IllegalStateException e) {
                String str4 = zzw;
                if (Log.isLoggable(str4, 6)) {
                    Iterator<String> it3 = StringsKt.chunked("Failed to send intent to sync high-res photo.", 4064 - str4.length()).iterator();
                    while (it3.hasNext()) {
                        Log.e(str4, it3.next(), e);
                    }
                }
            } catch (SecurityException e2) {
                String str5 = zzw;
                if (Log.isLoggable(str5, 6)) {
                    Iterator<String> it4 = StringsKt.chunked("Failed to send intent to sync high-res photo.", 4064 - str5.length()).iterator();
                    while (it4.hasNext()) {
                        Log.e(str5, it4.next(), e2);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] zzW(long j) throws IOException {
        InputStream inputStreamZze = this.zzd.zze(j);
        byte[] bArr = null;
        try {
            try {
            } catch (IOException e) {
                String str = zzw;
                if (Log.isLoggable(str, 6)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 26);
                    sb.append("Error thumbnailing photo ");
                    sb.append(j);
                    sb.append(".");
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next(), e);
                    }
                }
            }
            if (inputStreamZze == null) {
                return null;
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamZze);
                if (bitmapDecodeStream == null) {
                    throw new IOException("Cannot decode bitmap from input stream");
                }
                Bitmap bitmapZza = zzche.zza.zza(bitmapDecodeStream, 512, true);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapZza.compress(zzcs.zza.zzb(), 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                CloseableKt.closeFinally(inputStreamZze, null);
                bArr = byteArray;
                return bArr;
            } finally {
            }
        } finally {
            inputStreamZze.close();
        }
    }

    private final boolean zzX() {
        try {
            return ContextCompat.checkSelfPermission(this.zzb, "android.permission.READ_CONTACTS") == 0;
        } catch (RuntimeException e) {
            String str = zzw;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Failed to check permission: READ_CONTACTS.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), e);
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zziys zzY(zzcxb zzcxbVar) {
        zziun zziunVarZzc = zziys.zzc();
        zzitw zzitwVarZza = zziuk.zza();
        zzitwVarZza.zza(zzcxbVar.zza());
        zzitwVarZza.zzb(zzcxbVar.zzb());
        zzitwVarZza.zzc(zzcxbVar.zzd());
        zzitwVarZza.zzd(zzcxbVar.zzf());
        zziunVarZzc.zze(zzitwVarZza);
        zzjjo zzjjoVarZzR = zziunVarZzc.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zziys) zzjjoVarZzR;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxc
    public final Object zza(Continuation continuation) {
        return zzD(false, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0137 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Continuation continuation) throws Throwable {
        zzbu zzbuVar;
        zzcxb zzcxbVar;
        Set set;
        Iterator it;
        Iterator it2;
        zzcxb zzcxbVar2;
        Iterator it3;
        if (continuation instanceof zzbu) {
            zzbuVar = (zzbu) continuation;
            int i = zzbuVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbuVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzbuVar = new zzbu(this, continuation);
            }
        }
        Object objZzD = zzbuVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbuVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzD);
            zzcxx zzcxxVar = this.zzg;
            zzbuVar.zze = 1;
            if (zzcxxVar.zzl(zzbuVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objZzD);
                zzcxb zzcxbVar3 = (zzcxb) objZzD;
                if (this.zzp) {
                    return zzcxbVar3;
                }
                zzcyb zzcybVar = this.zzl;
                zzbuVar.zzf = zzcxbVar3;
                zzbuVar.zze = 3;
                Object objZzc = zzcybVar.zzc(zzbuVar);
                if (objZzc != coroutine_suspended) {
                    zzcxbVar = zzcxbVar3;
                    objZzD = objZzc;
                    set = (Set) objZzD;
                    if (!set.isEmpty()) {
                    }
                    return zzcxbVar;
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                zzcxbVar = zzbuVar.zzf;
                ResultKt.throwOnFailure(objZzD);
                set = (Set) objZzD;
                if (!set.isEmpty()) {
                    it = set.iterator();
                    if (it.hasNext()) {
                    }
                }
                return zzcxbVar;
            }
            if (i2 == 4) {
                Iterator it4 = (Iterator) zzbuVar.zza;
                zzcxb zzcxbVar4 = zzbuVar.zzf;
                ResultKt.throwOnFailure(objZzD);
                zzcxbVar2 = zzcxbVar4;
                it2 = it4;
                it3 = ((List) objZzD).iterator();
            } else {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it3 = (Iterator) zzbuVar.zzb;
                it2 = (Iterator) zzbuVar.zza;
                zzcxbVar2 = zzbuVar.zzf;
                ResultKt.throwOnFailure(objZzD);
            }
            it = it2;
            while (it3.hasNext()) {
                DataItem dataItem = (DataItem) it3.next();
                zzjom zzjomVarZzb = zzcxbVar2.zzb();
                zzbuVar.zzf = zzcxbVar2;
                zzbuVar.zza = it;
                zzbuVar.zzb = it3;
                zzbuVar.zze = 5;
                if (zzf(dataItem, zzjomVarZzb, zzbuVar) == coroutine_suspended) {
                    break;
                }
            }
            zzcxbVar = zzcxbVar2;
            if (it.hasNext()) {
                String str = (String) it.next();
                String str2 = zzw;
                if (Log.isLoggable(str2, 4)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 45);
                    sb.append("Syncing contacts from watch node : ");
                    sb.append(str);
                    sb.append(" to phone.");
                    Iterator<String> it5 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                    while (it5.hasNext()) {
                        Log.i(str2, it5.next());
                    }
                }
                zzcxx zzcxxVar2 = this.zzg;
                zzbuVar.zzf = zzcxbVar;
                zzbuVar.zza = it;
                zzbuVar.zzb = null;
                zzbuVar.zze = 4;
                Object objZzr = zzcxxVar2.zzr(str, zzbuVar);
                if (objZzr != coroutine_suspended) {
                    it2 = it;
                    zzcxbVar2 = zzcxbVar;
                    it3 = ((List) objZzr).iterator();
                    it = it2;
                    while (it3.hasNext()) {
                    }
                    zzcxbVar = zzcxbVar2;
                    if (it.hasNext()) {
                    }
                }
                return coroutine_suspended;
            }
            return zzcxbVar;
        }
        ResultKt.throwOnFailure(objZzD);
        if (this.zzk.getEnableVoipActionsSync()) {
            zzd();
        }
        zzbuVar.zze = 2;
        objZzD = zzD(true, zzbuVar);
        if (objZzD != coroutine_suspended) {
            zzcxb zzcxbVar32 = (zzcxb) objZzD;
            if (this.zzp) {
            }
        }
        return coroutine_suspended;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxc
    public final void zzc(boolean z) {
        this.zzo = z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxc
    public final void zzd() {
        synchronized (this.zzt) {
            try {
                String str = zzw;
                if (Log.isLoggable(str, 4)) {
                    Iterator<String> it = StringsKt.chunked("Initializing 3p mime types.", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str, it.next());
                    }
                }
                zzcjc zzcjcVar = this.zzc;
                zzcjcVar.zze("contacts_mime_types");
                this.zzt.clear();
                this.zzt.addAll(this.zzj.zzb());
                zzbpj zzbpjVar = this.zzi;
                zzbpj.zzb(zzbpjVar, zzcny.zzt, null, 0L, 6, null);
                zzbpj.zzd(zzbpjVar, zzcnz.zza, this.zzt.size(), null, 0L, 12, null);
                zzcjcVar.zzd("contacts_mime_types", this.zzt);
                if (Log.isLoggable(str, 4)) {
                    int size = this.zzt.size();
                    StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 47);
                    sb.append("Added ");
                    sb.append(size);
                    sb.append(" 3p mime types to the shared preferences.");
                    Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str, it2.next());
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00af, code lost:
    
        if (r13.zzf(r0, r1) == r2) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r13v2, types: [T, com.google.android.gms.internal.wear_companion.zzjoj] */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.google.android.gms.internal.wear_companion.zzjoj] */
    @Override // com.google.android.gms.internal.wear_companion.zzcxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(long j, Continuation continuation) {
        zzcb zzcbVar;
        long epochMilli;
        zzjom zzjomVar;
        zzcya zzcyaVar;
        zzjoj zzjojVar;
        if (continuation instanceof zzcb) {
            zzcbVar = (zzcb) continuation;
            int i = zzcbVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcbVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzcbVar = new zzcb(this, continuation);
            }
        }
        Object obj = zzcbVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcbVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = zzjoj.SYNC_STATUS_SUCCESS;
            Object objZza = this.zzd.zza(zzcxf.zzc, j);
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
            if (objM4798errorOrNullimpl != null) {
                IOException iOException = (IOException) objM4798errorOrNullimpl;
                String str = zzw;
                if (Log.isLoggable(str, 6)) {
                    Iterator<String> it = StringsKt.chunked("Failed to load raw contacts when syncing high-res photo.", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next(), iOException);
                    }
                }
                objectRef.element = zzjoj.SYNC_STATUS_ERROR_LOADING_RAW_CONTACTS;
                return Unit.INSTANCE;
            }
            zzcya zzcyaVar2 = (zzcya) objZza;
            epochMilli = Instant.now().toEpochMilli();
            zzjom zzjomVar2 = zzjom.SYNC_HIGH_RES_PHOTO;
            zzjoj zzjojVar2 = (zzjoj) objectRef.element;
            zzcbVar.zza = zzcyaVar2;
            zzcbVar.zzf = zzjomVar2;
            zzcbVar.zzg = zzjojVar2;
            zzcbVar.zzb = epochMilli;
            zzcbVar.zze = 1;
            Object objZzk = zzk(zzjomVar2, zzcbVar);
            if (objZzk != coroutine_suspended) {
                zzjomVar = zzjomVar2;
                zzcyaVar = zzcyaVar2;
                zzjojVar = zzjojVar2;
                obj = objZzk;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        long j2 = zzcbVar.zzb;
        zzjoj zzjojVar3 = zzcbVar.zzg;
        zzjom zzjomVar3 = zzcbVar.zzf;
        zzcya zzcyaVar3 = (zzcya) zzcbVar.zza;
        ResultKt.throwOnFailure(obj);
        zzjojVar = zzjojVar3;
        zzcyaVar = zzcyaVar3;
        zzjomVar = zzjomVar3;
        epochMilli = j2;
        zzcxb zzcxbVar = new zzcxb(epochMilli, zzjomVar, zzjojVar, (zzjop) obj, null, null);
        ArrayList arrayList = new ArrayList();
        zzcyaVar.zzb(new zzcc(this, zzcxbVar, arrayList, null));
        zzcxx zzcxxVar = this.zzg;
        zzcbVar.zza = null;
        zzcbVar.zzf = null;
        zzcbVar.zzg = null;
        zzcbVar.zze = 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x035a, code lost:
    
        if (r0.zzm(r11, r2) == r3) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x04c3, code lost:
    
        if (r0.zzm(r11, r2) == r3) goto L163;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02bd  */
    @Override // com.google.android.gms.internal.wear_companion.zzcxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(DataItem dataItem, zzjom zzjomVar, Continuation continuation) throws IOException, NumberFormatException {
        zzci zzciVar;
        DataItem dataItem2;
        zzjom zzjomVar2;
        zziv zzivVar;
        String str;
        zzjom zzjomVar3;
        boolean z;
        int i;
        long j;
        zzjoj zzjojVar;
        DataItem dataItem3;
        if (continuation instanceof zzci) {
            zzciVar = (zzci) continuation;
            int i2 = zzciVar.zzh;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzciVar.zzh = i2 - Integer.MIN_VALUE;
            } else {
                zzciVar = new zzci(this, continuation);
            }
        }
        Object objZzj = zzciVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzciVar.zzh;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objZzj);
            if (!this.zzp) {
                String str2 = zzw;
                if (Log.isLoggable(str2, 4)) {
                    Iterator<String> it = StringsKt.chunked("Tethered two-way sync is disabled.", 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str2, it.next());
                    }
                }
                return Unit.INSTANCE;
            }
            String str3 = zzw;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Syncing watch changed contact.", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str3, it2.next());
                }
            }
            zzcxx zzcxxVar = this.zzg;
            byte[] data = dataItem.getData();
            dataItem2 = dataItem;
            zzciVar.zza = dataItem2;
            zzciVar.zzb = zzjomVar;
            zzciVar.zzh = 1;
            objZzj = zzcxxVar.zzj(data, zzciVar);
            if (objZzj != coroutine_suspended) {
                zzjomVar2 = zzjomVar;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    ResultKt.throwOnFailure(objZzj);
                    return Unit.INSTANCE;
                }
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objZzj);
                return Unit.INSTANCE;
            }
            long j2 = zzciVar.zze;
            i = zzciVar.zzd;
            z = zzciVar.zzc;
            zzjoj zzjojVar2 = zzciVar.zzk;
            zzjom zzjomVar4 = zzciVar.zzj;
            String str4 = zzciVar.zzi;
            zzivVar = (zziv) zzciVar.zzb;
            dataItem3 = (DataItem) zzciVar.zza;
            ResultKt.throwOnFailure(objZzj);
            str = str4;
            j = j2;
            zzjojVar = zzjojVar2;
            zzjomVar3 = zzjomVar4;
            zzcxb zzcxbVar = new zzcxb(j, zzjomVar3, zzjojVar, (zzjop) objZzj, null, null);
            if (z) {
                if (zzivVar.zzj()) {
                    zzbpj.zzb(this.zzi, zzcny.zzA, zzY(zzcxbVar), 0L, 4, null);
                } else {
                    zzbpj.zzb(this.zzi, zzcny.zzy, zzY(zzcxbVar), 0L, 4, null);
                }
                String str5 = str;
                String strSubstring = str5.substring(StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null) + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Object objZza = this.zzd.zza(zzcxf.zzc, Long.parseLong(strSubstring));
                Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
                if (objM4798errorOrNullimpl != null) {
                    IOException iOException = (IOException) objM4798errorOrNullimpl;
                    String str6 = zzw;
                    if (Log.isLoggable(str6, 6)) {
                        Iterator<String> it3 = StringsKt.chunked("Failed to load raw contacts when syncing watch changed contact.", 4064 - str6.length()).iterator();
                        while (it3.hasNext()) {
                            Log.e(str6, it3.next(), iOException);
                        }
                    }
                    return Unit.INSTANCE;
                }
                zzcya zzcyaVar = (zzcya) objZza;
                if (zzcyaVar.zza() == 0) {
                    String str7 = zzw;
                    if (Log.isLoggable(str7, 4)) {
                        Iterator<String> it4 = StringsKt.chunked("The raw contact does not exist in CP2 any more. Deleting the contact data item.", 4064 - str7.length()).iterator();
                        while (it4.hasNext()) {
                            Log.i(str7, it4.next());
                        }
                    }
                    zzcxx zzcxxVar2 = this.zzg;
                    zzciVar.zza = null;
                    zzciVar.zzb = null;
                    zzciVar.zzi = null;
                    zzciVar.zzj = null;
                    zzciVar.zzk = null;
                    zzciVar.zzh = 3;
                } else {
                    if (zzcyaVar.zza() > 1) {
                        String str8 = zzw;
                        if (Log.isLoggable(str8, 5)) {
                            Iterator<String> it5 = StringsKt.chunked("More than one raw contact found for the contact data item, skipping it.", 4064 - str8.length()).iterator();
                            while (it5.hasNext()) {
                                Log.w(str8, it5.next());
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    zzcxe zzcxeVar = (zzcxe) zzcyaVar.zzc(0);
                    zziu zziuVarZzR = zzR(zzcxeVar.zzb(), zzcxeVar.zzc(), zzj(zzcxeVar.zze(), zzcxeVar.zzf()), zzcxeVar.zzg());
                    ArrayList arrayList = new ArrayList();
                    zzbgv zzbgvVarZza = this.zze.zza(zzcxeVar.zza());
                    Intrinsics.checkNotNull(zzbgvVarZza);
                    int iZza = zzbgvVarZza.zza();
                    for (int i4 = 0; i4 < iZza; i4++) {
                        if (!(zzbgvVarZza.zzc(i4) instanceof zzbee)) {
                            Object objZzc = zzbgvVarZza.zzc(i4);
                            Intrinsics.checkNotNullExpressionValue(objZzc, "getRow(...)");
                            arrayList.add(objZzc);
                        }
                    }
                    zzbgvVarZza.zzb();
                    zzbfb.zzb(zziuVarZzR, arrayList, true, zzv);
                    zzjjo zzjjoVarZzR = zziuVarZzR.zzR();
                    Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                    if (zzi((zziv) zzjjoVarZzR) != i) {
                        String str9 = zzw;
                        if (Log.isLoggable(str9, 5)) {
                            Iterator<String> it6 = StringsKt.chunked("The contact 's content in phone has changed since last sync. Skipping it.", 4064 - str9.length()).iterator();
                            while (it6.hasNext()) {
                                Log.w(str9, it6.next());
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    if (zzivVar.zzj()) {
                        zzbfr zzbfrVar = new zzbfr(zzbfg.PHONE, zzbfl.DELETE);
                        zzbfrVar.zza(zzcxeVar.zza());
                        Intrinsics.checkNotNullExpressionValue(zzbfrVar, "setRawContactId(...)");
                        int iZza2 = this.zzf.zza(CollectionsKt.listOf(zzbfrVar.zzh()));
                        zzbpj.zzb(this.zzi, zzcny.zzB, zzY(zzcxbVar), 0L, 4, null);
                        String str10 = zzw;
                        if (Log.isLoggable(str10, 4)) {
                            StringBuilder sb = new StringBuilder(String.valueOf(iZza2).length() + 27);
                            sb.append("Deleted ");
                            sb.append(iZza2);
                            sb.append(" contacts from CP2.");
                            Iterator<String> it7 = StringsKt.chunked(sb.toString(), 4064 - str10.length()).iterator();
                            while (it7.hasNext()) {
                                Log.i(str10, it7.next());
                            }
                        }
                        zzcxx zzcxxVar3 = this.zzg;
                        zzciVar.zza = null;
                        zzciVar.zzb = null;
                        zzciVar.zzi = null;
                        zzciVar.zzj = null;
                        zzciVar.zzk = null;
                        zzciVar.zzh = 4;
                    } else {
                        zzbfr zzbfrVar2 = new zzbfr(zzbfg.PHONE, zzbfl.UPDATE);
                        zzbfrVar2.zza(zzcxeVar.zza());
                        zzbfrVar2.zzd(zzivVar.zza());
                        zzbfrVar2.zze(zzivVar.zze());
                        Intrinsics.checkNotNullExpressionValue(zzbfrVar2, "setPinned(...)");
                        List listZzc = zzivVar.zzc();
                        Intrinsics.checkNotNullExpressionValue(listZzc, "getDataRowsList(...)");
                        zzbfq.zza(zzbfrVar2, arrayList, (zzjn[]) listZzc.toArray(new zzjn[0]));
                        int iZza3 = this.zzf.zza(CollectionsKt.listOf(zzbfrVar2.zzh()));
                        zzbpj.zzb(this.zzi, zzcny.zzz, zzY(zzcxbVar), 0L, 4, null);
                        String str11 = zzw;
                        if (Log.isLoggable(str11, 4)) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(iZza3).length() + 25);
                            sb2.append("Updated ");
                            sb2.append(iZza3);
                            sb2.append(" contacts to CP2.");
                            Iterator<String> it8 = StringsKt.chunked(sb2.toString(), 4064 - str11.length()).iterator();
                            while (it8.hasNext()) {
                                Log.i(str11, it8.next());
                            }
                        }
                    }
                }
                return coroutine_suspended;
            }
            zzbpj zzbpjVar = this.zzi;
            zzbpj.zzb(zzbpjVar, zzcny.zzw, zzY(zzcxbVar), 0L, 4, null);
            String strZzd = zzivVar.zzd();
            Intrinsics.checkNotNullExpressionValue(strZzd, "getAccount(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) strZzd, new String[]{"/"}, false, 0, 6, (Object) null);
            String str12 = (String) listSplit$default.get(0);
            String str13 = (String) listSplit$default.get(1);
            zzbfr zzbfrVar3 = new zzbfr(zzbfg.PHONE, zzbfl.INSERT);
            zzbfrVar3.zzd(zzivVar.zza());
            zzbfrVar3.zze(zzivVar.zze());
            zzbfrVar3.zzc(str12);
            zzbfrVar3.zzb(str13);
            Intrinsics.checkNotNullExpressionValue(zzbfrVar3, "setAccountType(...)");
            List listEmptyList = CollectionsKt.emptyList();
            List listZzc2 = zzivVar.zzc();
            Intrinsics.checkNotNullExpressionValue(listZzc2, "getDataRowsList(...)");
            zzbfq.zza(zzbfrVar3, listEmptyList, (zzjn[]) listZzc2.toArray(new zzjn[0]));
            long jZzb = this.zzf.zzb(zzbfrVar3.zzh());
            Map map = this.zzs;
            Long lBoxLong = Boxing.boxLong(jZzb);
            Uri uri = dataItem3.getUri();
            Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
            map.put(lBoxLong, uri);
            zzbpj.zzb(zzbpjVar, zzcny.zzx, zzY(zzcxbVar), 0L, 4, null);
            String str14 = zzw;
            if (Log.isLoggable(str14, 4)) {
                Iterator<String> it9 = StringsKt.chunked("Inserted a contact to CP2.", 4064 - str14.length()).iterator();
                while (it9.hasNext()) {
                    Log.i(str14, it9.next());
                }
            }
            return Unit.INSTANCE;
        }
        zzjomVar2 = (zzjom) zzciVar.zzb;
        dataItem2 = (DataItem) zzciVar.zza;
        ResultKt.throwOnFailure(objZzj);
        zzivVar = (zziv) objZzj;
        if (zzivVar == null) {
            String str15 = zzw;
            if (Log.isLoggable(str15, 6)) {
                Iterator<String> it10 = StringsKt.chunked("Contact data item is null. Do nothing.", 4064 - str15.length()).iterator();
                while (it10.hasNext()) {
                    Log.e(str15, it10.next());
                }
            }
            return Unit.INSTANCE;
        }
        String path = dataItem2.getUri().getPath();
        if (path == null) {
            String str16 = zzw;
            if (Log.isLoggable(str16, 6)) {
                Iterator<String> it11 = StringsKt.chunked("Contact data item path is null. Do nothing.", 4064 - str16.length()).iterator();
                while (it11.hasNext()) {
                    Log.e(str16, it11.next());
                }
            }
            return Unit.INSTANCE;
        }
        if (!zzivVar.zzi()) {
            String str17 = zzw;
            if (Log.isLoggable(str17, 4)) {
                Iterator<String> it12 = StringsKt.chunked("Contact data item is not dirty, this is not a watch changed contact. Do nothing.", 4064 - str17.length()).iterator();
                while (it12.hasNext()) {
                    Log.i(str17, it12.next());
                }
            }
            return Unit.INSTANCE;
        }
        boolean zStartsWith$default = StringsKt.startsWith$default(path, "/contacts3/contact/watch_inserted/", false, 2, (Object) null);
        int iZzh = zzivVar.zzh();
        if (!zStartsWith$default && iZzh == 0) {
            String str18 = zzw;
            if (Log.isLoggable(str18, 6)) {
                Iterator<String> it13 = StringsKt.chunked("Contact data item has contentHashCode 0. Do nothing.", 4064 - str18.length()).iterator();
                while (it13.hasNext()) {
                    Log.e(str18, it13.next());
                }
            }
            return Unit.INSTANCE;
        }
        long epochMilli = Instant.now().toEpochMilli();
        zzjoj zzjojVar3 = zzjoj.SYNC_STATUS_SUCCESS;
        zzciVar.zza = dataItem2;
        zzciVar.zzb = zzivVar;
        zzciVar.zzi = path;
        zzciVar.zzj = zzjomVar2;
        zzciVar.zzk = zzjojVar3;
        zzciVar.zzc = zStartsWith$default;
        zzciVar.zzd = iZzh;
        zzciVar.zze = epochMilli;
        zzciVar.zzh = 2;
        Object objZzk = zzk(zzjomVar2, zzciVar);
        if (objZzk != coroutine_suspended) {
            str = path;
            zzjomVar3 = zzjomVar2;
            objZzj = objZzk;
            z = zStartsWith$default;
            i = iZzh;
            j = epochMilli;
            zzjojVar = zzjojVar3;
            dataItem3 = dataItem2;
            zzcxb zzcxbVar2 = new zzcxb(j, zzjomVar3, zzjojVar, (zzjop) objZzj, null, null);
            if (z) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public final boolean zzg() {
        return this.zzo;
    }

    public final Set zzh() {
        return this.zzt;
    }

    @VisibleForTesting
    public final int zzi(zziv contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        return Arrays.hashCode(zzS(contact).zzah());
    }

    public final String zzj(String str, String str2) {
        if (str2 == null || StringsKt.isBlank(str2)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzk(zzjom zzjomVar, Continuation continuation) {
        zzbr zzbrVar;
        if (continuation instanceof zzbr) {
            zzbrVar = (zzbr) continuation;
            int i = zzbrVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbrVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbrVar = new zzbr(this, continuation);
            }
        }
        Object objZzb = zzbrVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbrVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            int i3 = zzbn.zza[zzjomVar.ordinal()];
            if (i3 == 1) {
                return zzjop.SYNC_INCREMENTAL_V1;
            }
            if (i3 != 2 && i3 != 3) {
                return zzjop.SYNC_VERSION_UNSPECIFIED;
            }
            if (this.zzk.getEnableFullSyncV2()) {
                zzcyb zzcybVar = this.zzl;
                zzbrVar.zzc = 1;
                objZzb = zzcybVar.zzb(zzbrVar);
                if (objZzb == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return zzjop.SYNC_FULL_V1;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objZzb);
        if (((Boolean) objZzb).booleanValue()) {
            return zzjop.SYNC_FULL_V2;
        }
        return zzjop.SYNC_FULL_V1;
    }
}
