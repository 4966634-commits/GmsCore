package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.PlaybackState;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.common.collect.EvictingQueue;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes3.dex */
public final class zzdwk implements zzdbl, zzdxl {
    public static final zzdvs zza;
    private static final String zzu;
    private static final long zzv;
    private static final long zzw;
    private static final long zzx;
    private static final zzdzu zzy;
    private final zzgcu zzb;
    private final zzejt zzc;
    private final zzeag zzd;
    private final PackageManager zze;
    private final zzdyj zzf;
    private final zzdui zzg;
    private final CoroutineDispatcher zzh;
    private final CoroutineDispatcher zzi;
    private final Context zzj;
    private final zzekj zzk;
    private final MutableStateFlow zzl;
    private final StateFlow zzm;
    private final Flow zzn;
    private final CoroutineScope zzo;
    private final zzeke zzp;
    private zzdzu zzq;
    private Resources zzr;
    private List zzs;
    private final AtomicInteger zzt;
    private final zzbhg zzz;

    static {
        zzdvs zzdvsVar = new zzdvs(null);
        zza = zzdvsVar;
        String strZzb = zzbne.zzb("MediaControlProxy");
        zzbni.zzb(strZzb);
        zzu = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        zzv = Duration.m6224getInWholeMillisecondsimpl(DurationKt.toDuration(1000, durationUnit));
        zzw = DurationKt.toDuration(2000, durationUnit);
        zzx = DurationKt.toDuration(100, durationUnit);
        zzdxd zzdxdVarZzb = zzdvs.zzb(zzdvsVar, "");
        Bundle EMPTY = Bundle.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        long j = -1;
        zzy = new zzdzu(zzdxdVarZzb, null, false, 0L, 0L, null, null, null, false, false, false, null, false, false, null, null, EMPTY, 0L, 0L, 0.0f, j, j, null, null, false, 30343166, null);
    }

    public zzdwk(zzgcu appsModel, zzejt certificateHistorySupplier, zzbhg clock, zzeag tokenBucket, PackageManager packageManager, zzdyj mediaThemeRetriever, zzdui customActionsFactory, CoroutineDispatcher mainCoroutineDispatcher, CoroutineDispatcher backgroundCoroutineDispatcher, zzeku mediaRouter, zzekr mediaSessionManagerWrapper, Context context, zzekj mediaNotificationTracker) {
        Intrinsics.checkNotNullParameter(appsModel, "appsModel");
        Intrinsics.checkNotNullParameter(certificateHistorySupplier, "certificateHistorySupplier");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(tokenBucket, "tokenBucket");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(mediaThemeRetriever, "mediaThemeRetriever");
        Intrinsics.checkNotNullParameter(customActionsFactory, "customActionsFactory");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(backgroundCoroutineDispatcher, "backgroundCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(mediaRouter, "mediaRouter");
        Intrinsics.checkNotNullParameter(mediaSessionManagerWrapper, "mediaSessionManagerWrapper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaNotificationTracker, "mediaNotificationTracker");
        this.zzb = appsModel;
        this.zzc = certificateHistorySupplier;
        this.zzz = clock;
        this.zzd = tokenBucket;
        this.zze = packageManager;
        this.zzf = mediaThemeRetriever;
        this.zzg = customActionsFactory;
        this.zzh = mainCoroutineDispatcher;
        this.zzi = backgroundCoroutineDispatcher;
        this.zzj = context;
        this.zzk = mediaNotificationTracker;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.zzl = MutableStateFlow;
        this.zzm = FlowKt.asStateFlow(MutableStateFlow);
        zzdyg zzdygVar = zzdyg.zza;
        Intrinsics.checkNotNullParameter(mediaSessionManagerWrapper, "<this>");
        this.zzn = FlowKt.conflate(FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowKt.onCompletion(new zzdwj(FlowKt.distinctUntilChanged(FlowKt.merge(FlowKt.transformLatest(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.scan(FlowKt.transformLatest(FlowKt.conflate(FlowKt.onStart(FlowKt.callbackFlow(new zzdxy(mediaSessionManagerWrapper, null)), new zzdxz(mediaSessionManagerWrapper, null))), new zzdye(null)), null, new zzdyf(null))), new zzdvx(this, null)), new zzdwd(null, this, mediaRouter)))), this), new zzdwc(this, null)), mainCoroutineDispatcher)));
        this.zzo = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        this.zzp = new zzeke(10, clock);
        this.zzq = zzy;
        this.zzs = CollectionsKt.emptyList();
        this.zzt = new AtomicInteger();
    }

    private final Deferred zzA(int i) {
        return BuildersKt__Builders_commonKt.async$default(this.zzo, this.zzi, null, new zzdvw(this, i, null), 2, null);
    }

    private final zzdxd zzB(zzdzu zzdzuVar, MediaMetadata mediaMetadata) {
        int iZzf;
        int iZzf2;
        zzdxe zzdxeVarZzb = zzdxf.zza.zzb(mediaMetadata);
        String strZzb = zzdxeVarZzb.zzb();
        String strZza = zzdxeVarZzb.zza();
        Intrinsics.checkNotNullParameter(mediaMetadata, "<this>");
        Rating rating = mediaMetadata.getRating("android.media.metadata.USER_RATING");
        String mediaId = mediaMetadata.getDescription().getMediaId();
        Intrinsics.checkNotNullParameter(mediaMetadata, "<this>");
        String string = mediaMetadata.getString("android.media.metadata.MEDIA_URI");
        Intrinsics.checkNotNullParameter(mediaMetadata, "<this>");
        long j = mediaMetadata.getLong("android.media.metadata.DURATION");
        long j2 = -1;
        if (j <= 0) {
            j = -1;
        }
        zzdxd zzdxdVarZza = zzdzuVar.zza();
        long jZze = zzdxdVarZza.zze();
        if (!zza.zza(zzdzuVar, strZza, strZzb, mediaId, string)) {
            if (jZze == j) {
                iZzf = zzdxdVarZza.zzf();
                j2 = jZze;
                return new zzdxd(strZzb, strZza, rating, mediaId, j2, iZzf, string);
            }
            iZzf2 = zzdxdVarZza.zzf() + 1;
            if (iZzf2 > 4) {
                String str = zzu;
                if (Log.isLoggable(str, 4)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(iZzf2).length() + 42);
                    sb.append("Track duration changed ");
                    sb.append(iZzf2);
                    sb.append(" times. Sending -1.");
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str, it.next());
                    }
                }
            }
            iZzf = iZzf2;
            return new zzdxd(strZzb, strZza, rating, mediaId, j2, iZzf, string);
        }
        iZzf2 = 0;
        j2 = j;
        iZzf = iZzf2;
        return new zzdxd(strZzb, strZza, rating, mediaId, j2, iZzf, string);
    }

    public static final /* synthetic */ zzdxk zzl(zzdwk zzdwkVar, zzeas zzeasVar) {
        if (zzeasVar instanceof zzeak) {
            return zzdwkVar.zzq(((zzeak) zzeasVar).zza());
        }
        if (zzeasVar instanceof zzear) {
            return zzdwkVar.zzz("onVolumeChanged", zzdzu.zzz(zzdwkVar.zzq, null, null, false, 0L, 0L, null, null, null, false, false, false, ((zzear) zzeasVar).zza().zzg(), false, false, null, null, null, 0L, 0L, 0.0f, 0L, 0L, null, null, false, 33552383, null), zzdww.zzf, true);
        }
        if (zzeasVar instanceof zzeap) {
            zzduf zzdufVarZza = ((zzeap) zzeasVar).zza();
            return zzdwkVar.zzz("onPlaybackStateChanged", zzdwkVar.zzw(zzdufVarZza, zzdzu.zzz(zzdwkVar.zzq, null, null, false, 0L, 0L, null, null, null, false, false, false, zzdufVarZza.zzg(), false, false, null, null, null, 0L, 0L, 0.0f, 0L, 0L, null, null, false, 33552383, null)), zzdww.zzd, true);
        }
        if (zzeasVar instanceof zzeam) {
            zzduf zzdufVarZza2 = ((zzeam) zzeasVar).zza();
            return zzdwkVar.zzz("onExtrasChanged", zzdwkVar.zzy(zzdufVarZza2, zzdzu.zzz(zzdwkVar.zzq, null, null, false, 0L, 0L, null, null, null, false, false, false, zzdufVarZza2.zzg(), false, false, null, null, null, 0L, 0L, 0.0f, 0L, 0L, null, null, false, 33552383, null)), zzdww.zze, false);
        }
        if (zzeasVar instanceof zzeaq) {
            return zzdwkVar.zzu(((zzeaq) zzeasVar).zza());
        }
        if (zzeasVar instanceof zzean) {
            zzduf zzdufVarZza3 = ((zzean) zzeasVar).zza();
            return zzdwkVar.zzz("onMetadataChanged", zzdwkVar.zzx(zzdufVarZza3, zzdzu.zzz(zzdwkVar.zzq, null, null, false, 0L, 0L, null, null, null, false, false, false, zzdufVarZza3.zzg(), false, false, null, null, null, 0L, 0L, 0.0f, 0L, 0L, null, null, false, 33552383, null)), zzdww.zza, false);
        }
        if (zzeasVar instanceof zzeao) {
            zzeao zzeaoVar = (zzeao) zzeasVar;
            return zzdwkVar.zzt(zzeaoVar.zza(), zzeaoVar.zzb());
        }
        if (!Intrinsics.areEqual(zzeasVar, zzeal.zza)) {
            throw new NoWhenBranchMatchedException();
        }
        zzdwkVar.zzq = zzy;
        return zzdxi.zza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Duration zzp(Ref.BooleanRef booleanRef, zzdwk zzdwkVar, EvictingQueue evictingQueue, Unit it) {
        long jM6304getZEROUwyO8pc;
        Intrinsics.checkNotNullParameter(it, "it");
        if (booleanRef.element) {
            jM6304getZEROUwyO8pc = zzw;
        } else {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            evictingQueue.add(Long.valueOf(jElapsedRealtime));
            if (evictingQueue.remainingCapacity() == 0) {
                E ePeek = evictingQueue.peek();
                Intrinsics.checkNotNull(ePeek);
                if (jElapsedRealtime - ((Number) ePeek).longValue() < 60000) {
                    booleanRef.element = true;
                }
            }
            jM6304getZEROUwyO8pc = Duration.INSTANCE.m6304getZEROUwyO8pc();
        }
        return Duration.m6211boximpl(jM6304getZEROUwyO8pc);
    }

    private final zzdxj zzq(zzduf zzdufVar) {
        zzdzu zzdzuVarZzz;
        String strZza = zzdufVar.zza();
        zzeld zzeldVarZzb = zzdufVar.zzb();
        zzead zzeadVarZzf = this.zzq.zzf();
        boolean z = true;
        if (Intrinsics.areEqual(strZza, zzeadVarZzf != null ? zzeadVarZzf.zza() : null) && Intrinsics.areEqual(zzeldVarZzb, this.zzq.zzp())) {
            z = false;
        }
        if (z) {
            zzv();
        }
        zzeke zzekeVar = this.zzp;
        StringBuilder sb = new StringBuilder(strZza.length() + 26);
        sb.append("#onControllerChanged(pkg=");
        sb.append(strZza);
        sb.append(")");
        zzekeVar.zza(sb.toString());
        if (z) {
            zzdzuVarZzz = zzr(zzdufVar);
        } else {
            zzdzu zzdzuVar = this.zzq;
            List listZzc = zzdufVar.zzc();
            if (listZzc == null) {
                listZzc = CollectionsKt.emptyList();
            }
            zzdzuVarZzz = zzdzu.zzz(zzdzuVar, null, null, false, 0L, 0L, null, null, new zzdxh(listZzc), false, false, false, zzdufVar.zzg(), false, false, null, null, null, 0L, 0L, 0.0f, 0L, 0L, null, null, false, 33552255, null);
        }
        return zzz("onControllerChanged", zzy(zzdufVar, zzw(zzdufVar, zzx(zzdufVar, zzdzuVarZzz))), zzdww.zzg, false);
    }

    private final zzdzu zzr(zzduf zzdufVar) {
        zzgcu zzgcuVar = this.zzb;
        String strZza = zzdufVar.zza();
        String strZzd = zzgcuVar.zzd(strZza, null);
        List listZzd = zzd(strZza);
        zzdvs zzdvsVar = zza;
        boolean zZzg = zzdvsVar.zzg(this.zze, strZza);
        zzdyh zzdyhVarZza = this.zzf.zza(strZza);
        CoroutineDispatcher coroutineDispatcher = this.zzi;
        zzdvu zzdvuVar = new zzdvu(this, strZza, null);
        CoroutineScope coroutineScope = this.zzo;
        zzead zzeadVar = new zzead(strZza, strZzd, listZzd, zZzg, zzdyhVarZza, BuildersKt__Builders_commonKt.async$default(coroutineScope, coroutineDispatcher, null, zzdvuVar, 2, null), BuildersKt__Builders_commonKt.async$default(coroutineScope, coroutineDispatcher, null, new zzdvv(this, strZza, null), 2, null));
        zzeld zzeldVarZzb = zzdufVar.zzb();
        zzdzw zzdzwVarZzg = zzdufVar.zzg();
        zzdxd zzdxdVarZzb = zzdvs.zzb(zzdvsVar, "");
        List listZzc = zzdufVar.zzc();
        if (listZzc == null) {
            listZzc = CollectionsKt.emptyList();
        }
        zzdxh zzdxhVar = new zzdxh(listZzc);
        boolean zZzc = ((zzekh) this.zzk.zza().getValue()).zzc(zzdufVar.zza(), zzdufVar.zzb());
        Bundle EMPTY = Bundle.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        long j = -1;
        return new zzdzu(zzdxdVarZzb, null, false, 0L, 0L, zzeadVar, null, zzdxhVar, false, false, false, zzdzwVarZzg, false, false, null, zzeldVarZzb, EMPTY, 0L, 0L, 0.0f, j, j, null, null, zZzc, 13530974, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap zzs(Bitmap bitmap) {
        int iRoundToInt = MathKt.roundToInt(bitmap.getWidth() * 0.16666667f);
        int iRoundToInt2 = MathKt.roundToInt(bitmap.getHeight() * 0.16666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, iRoundToInt, iRoundToInt2, bitmap.getWidth() - (iRoundToInt + iRoundToInt), bitmap.getHeight() - (iRoundToInt2 + iRoundToInt2));
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    private final zzdxj zzt(zzduf zzdufVar, zzekh zzekhVar) throws PackageManager.NameNotFoundException {
        String strZza = zzdufVar.zza();
        boolean zZzc = zzekhVar.zzc(strZza, zzdufVar.zzb());
        Integer numZzd = zzekhVar.zzd(zzdufVar.zza(), zzdufVar.zzb());
        if (zZzc == this.zzq.zzy() && Intrinsics.areEqual(numZzd, this.zzq.zzw())) {
            return null;
        }
        Resources resourcesForApplication = this.zzr;
        if (resourcesForApplication == null) {
            try {
                resourcesForApplication = this.zze.getResourcesForApplication(strZza);
            } catch (PackageManager.NameNotFoundException e) {
                String str = zzu;
                if (Log.isLoggable(str, 6)) {
                    Iterator<String> it = StringsKt.chunked("onNotificationsChanged - error getting resources", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next(), e);
                    }
                }
                resourcesForApplication = null;
            }
        }
        this.zzr = resourcesForApplication;
        return zzz("onNotificationsChanged", zzdzu.zzz(this.zzq, null, null, false, 0L, 0L, null, null, null, false, false, false, null, false, false, null, null, null, 0L, 0L, 0.0f, 0L, 0L, numZzd, numZzd != null ? zzA(numZzd.intValue()) : null, zZzc, 4194303, null), zzdww.zzh, false);
    }

    private final zzdxj zzu(zzduf zzdufVar) {
        zzdzu zzdzuVarZzz = zzdzu.zzz(this.zzq, null, null, false, 0L, 0L, null, null, null, false, false, false, zzdufVar.zzg(), false, false, null, null, null, 0L, 0L, 0.0f, 0L, 0L, null, null, false, 33552383, null);
        List listZzc = zzdufVar.zzc();
        if (listZzc == null) {
            listZzc = CollectionsKt.emptyList();
        }
        return zzz("onQueueChanged", zzdzu.zzz(zzdzuVarZzz, null, null, false, 0L, 0L, null, null, new zzdxh(listZzc), false, false, false, null, false, false, null, null, null, 0L, 0L, 0.0f, 0L, 0L, null, null, false, 33554303, null), zzdww.zzc, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzv() {
        zzead zzeadVarZzf = this.zzq.zzf();
        String strZza = zzeadVarZzf != null ? zzeadVarZzf.zza() : null;
        zzeke zzekeVar = this.zzp;
        StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 17);
        sb.append("#resetProxy(pkg=");
        sb.append(strZza);
        sb.append(")");
        zzekeVar.zza(sb.toString());
        JobKt__JobKt.cancelChildren$default(this.zzo.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        this.zzr = null;
        this.zzs = CollectionsKt.emptyList();
        this.zzt.set(0);
        this.zzd.zzc();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0250  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final zzdzu zzw(zzduf zzdufVar, zzdzu zzdzuVar) throws PackageManager.NameNotFoundException {
        List listZzg;
        long j;
        float fZzt;
        long position;
        long j2;
        int state;
        boolean z;
        long j3;
        List<PlaybackState.CustomAction> customActions;
        PlaybackState playbackStateZzf = zzdufVar.zzf();
        List listEmptyList = (playbackStateZzf == null || (customActions = playbackStateZzf.getCustomActions()) == null) ? CollectionsKt.emptyList() : this.zzg.zza(customActions);
        if (Intrinsics.areEqual(listEmptyList, this.zzs)) {
            listZzg = zzdzuVar.zzg();
        } else {
            String str = zzu;
            if (Log.isLoggable(str, 4)) {
                List list = this.zzs;
                StringBuilder sb = new StringBuilder(String.valueOf(list).length() + 34 + String.valueOf(listEmptyList).length());
                sb.append("customAction changed, old: ");
                sb.append(list);
                sb.append(", new: ");
                sb.append(listEmptyList);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            this.zzs = listEmptyList;
            Resources resourcesForApplication = this.zzr;
            if (resourcesForApplication == null) {
                try {
                    resourcesForApplication = this.zze.getResourcesForApplication(zzdufVar.zza());
                } catch (PackageManager.NameNotFoundException e) {
                    String str2 = zzu;
                    if (Log.isLoggable(str2, 6)) {
                        Iterator<String> it2 = StringsKt.chunked("Error getting resources for custom actions", 4064 - str2.length()).iterator();
                        while (it2.hasNext()) {
                            Log.e(str2, it2.next(), e);
                        }
                    }
                    resourcesForApplication = null;
                }
            }
            this.zzr = resourcesForApplication;
            List<zzdug> list2 = listEmptyList;
            listZzg = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (zzdug zzdugVar : list2) {
                listZzg.add(new zzduh(zzdugVar.zza(), zzdugVar.zzb(), zzA(zzdugVar.zzc())));
            }
        }
        List list3 = listZzg;
        boolean zZzc = false;
        if (playbackStateZzf != null) {
            long lastPositionUpdateTime = playbackStateZzf.getLastPositionUpdateTime();
            long epochMilli = lastPositionUpdateTime != 0 ? (Instant.now().toEpochMilli() - SystemClock.elapsedRealtime()) + lastPositionUpdateTime : 0L;
            String str3 = zzu;
            if (Log.isLoggable(str3, 2)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(epochMilli).length() + 27);
                sb2.append("last position update time: ");
                sb2.append(epochMilli);
                Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.v(str3, it3.next());
                }
            }
            j = 0;
            if (playbackStateZzf.getState() == 3 && zzdzuVar.zzc() && playbackStateZzf.getPlaybackSpeed() != 0.0f && playbackStateZzf.getPosition() == 0) {
                this.zzt.incrementAndGet();
            } else {
                this.zzt.set(0);
            }
            if (this.zzt.get() >= 5) {
                if (Log.isLoggable(str3, 4)) {
                    Iterator<String> it4 = StringsKt.chunked("Disregarding 0 position update. Setting position to unknown.", 4064 - str3.length()).iterator();
                    while (it4.hasNext()) {
                        Log.i(str3, it4.next());
                    }
                }
            } else if (zzdzuVar.zza().zze() == -1) {
                if (Log.isLoggable(str3, 4)) {
                    Iterator<String> it5 = StringsKt.chunked("Invalid duration, setting position to unknown.", 4064 - str3.length()).iterator();
                    while (it5.hasNext()) {
                        Log.i(str3, it5.next());
                    }
                }
            } else if (playbackStateZzf.getState() != 3 || playbackStateZzf.getPlaybackSpeed() != 0.0f) {
                position = playbackStateZzf.getPosition();
                state = playbackStateZzf.getState();
                if (state != 3) {
                    zZzc = true;
                } else if (state == 4 || state == 5 || state == 6 || state == 9 || state == 10) {
                    zZzc = zzdzuVar.zzc();
                }
                z = zZzc;
                j3 = epochMilli;
                if (zza.zzf(zzdzuVar, position, j3, playbackStateZzf.getPlaybackSpeed(), z)) {
                    position = zzdzuVar.zzr();
                    long jZzs = zzdzuVar.zzs();
                    fZzt = zzdzuVar.zzt();
                    zZzc = zzdzuVar.zzc();
                    j2 = jZzs;
                } else {
                    fZzt = playbackStateZzf.getPlaybackSpeed();
                    j2 = j3;
                    zZzc = z;
                }
            } else if (Log.isLoggable(str3, 2)) {
                Iterator<String> it6 = StringsKt.chunked("Setting position to unknown because media is playing but playback speed equals 0.", 4064 - str3.length()).iterator();
                while (it6.hasNext()) {
                    Log.v(str3, it6.next());
                }
            }
            position = -1;
            state = playbackStateZzf.getState();
            if (state != 3) {
            }
            z = zZzc;
            j3 = epochMilli;
            if (zza.zzf(zzdzuVar, position, j3, playbackStateZzf.getPlaybackSpeed(), z)) {
            }
        } else {
            j = 0;
            fZzt = 1.0f;
            position = -1;
            j2 = -1;
        }
        return zzdzu.zzz(zzdzuVar, null, null, zZzc, playbackStateZzf != null ? playbackStateZzf.getActiveQueueItemId() : -1L, playbackStateZzf != null ? playbackStateZzf.getActions() : j, null, list3, null, false, false, false, null, false, false, null, null, null, position, j2, fZzt, 0L, 0L, null, null, false, 32636835, null);
    }

    private final zzdzu zzx(zzduf zzdufVar, zzdzu zzdzuVar) {
        long jZzr;
        long jZzs;
        Bitmap bitmapZza;
        zzdxd zzdxdVarZzb;
        long jZzr2;
        long jZzs2;
        MediaMetadata mediaMetadataZze = zzdufVar.zze();
        if (mediaMetadataZze == null) {
            String str = zzu;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("updateMetadata got null metadata", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzdvs zzdvsVar = zza;
            zzead zzeadVarZzf = zzdzuVar.zzf();
            bitmapZza = null;
            zzdxdVarZzb = zzdvs.zzb(zzdvsVar, zzeadVarZzf != null ? zzeadVarZzf.zzb() : null);
            jZzr2 = zzdzuVar.zzr();
            jZzs2 = zzdzuVar.zzs();
        } else {
            zzdxd zzdxdVarZzB = zzB(zzdzuVar, mediaMetadataZze);
            boolean zZza = zza.zza(zzdzuVar, zzdxdVarZzB.zzb(), zzdxdVarZzB.zza(), zzdxdVarZzB.zzd(), zzdxdVarZzB.zzg());
            String str2 = zzu;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(zZza).length() + 17);
                sb.append("hasTrackChanged: ");
                sb.append(zZza);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            if (zZza) {
                if (Log.isLoggable(str2, 4)) {
                    Iterator<String> it3 = StringsKt.chunked("Media track changed. Resetting position.", 4064 - str2.length()).iterator();
                    while (it3.hasNext()) {
                        Log.i(str2, it3.next());
                    }
                }
                this.zzt.set(0);
                jZzs = 0;
                jZzr = -1;
            } else {
                jZzr = zzdzuVar.zzr();
                jZzs = zzdzuVar.zzs();
            }
            bitmapZza = zzdxf.zza.zza(mediaMetadataZze);
            zzdxdVarZzb = zzdxdVarZzB;
            jZzr2 = jZzr;
            jZzs2 = jZzs;
        }
        return zzdzu.zzz(zzdzuVar, zzdxdVarZzb, bitmapZza, false, 0L, 0L, null, null, null, false, false, false, null, false, false, null, null, null, jZzr2, jZzs2, 0.0f, 0L, 0L, null, null, false, 33161212, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final zzdzu zzy(zzduf zzdufVar, zzdzu zzdzuVar) {
        boolean z;
        boolean z2;
        boolean z3;
        Bundle bundle;
        boolean z4;
        Bundle bundle2;
        String string;
        List<PlaybackState.CustomAction> customActions;
        Bundle bundleZzd = zzdufVar.zzd();
        boolean z5 = true;
        if (true != zza.zzh(bundleZzd)) {
            bundleZzd = null;
        }
        PlaybackState playbackStateZzf = zzdufVar.zzf();
        if (playbackStateZzf == null || (customActions = playbackStateZzf.getCustomActions()) == null) {
            z5 = false;
        } else {
            List<PlaybackState.CustomAction> list = customActions;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Bundle extras = ((PlaybackState.CustomAction) it.next()).getExtras();
                    if (extras != null && extras.containsKey("android.support.wearable.media.extra.CUSTOM_ACTION_SHOW_ON_WEAR")) {
                        break;
                    }
                }
                z5 = false;
            }
        }
        if (z5) {
            if (bundleZzd != null) {
                z = bundleZzd.getBoolean("android.support.wearable.media.extra.RESERVE_SLOT_SKIP_TO_PREVIOUS");
                z2 = z;
            }
            bundleZzd = null;
            z2 = false;
        } else {
            if (bundleZzd != null) {
                z = bundleZzd.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS");
                z2 = z;
            }
            bundleZzd = null;
            z2 = false;
        }
        if (z5) {
            if (bundleZzd != null) {
                z3 = bundleZzd.getBoolean("android.support.wearable.media.extra.RESERVE_SLOT_SKIP_TO_NEXT");
                z4 = z3;
                bundle = bundleZzd;
            }
            bundle = null;
            z4 = false;
        } else {
            if (bundleZzd != null) {
                z3 = bundleZzd.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT");
                z4 = z3;
                bundle = bundleZzd;
            }
            bundle = null;
            z4 = false;
        }
        if (bundle != null) {
            try {
                bundle2 = bundle.getBundle("wear_media_bundle");
                if (bundle2 == null) {
                    bundle2 = Bundle.EMPTY;
                }
            } catch (BadParcelableException e) {
                String str = zzu;
                if (Log.isLoggable(str, 6)) {
                    zzead zzeadVarZzf = zzdzuVar.zzf();
                    Iterator<String> it2 = StringsKt.chunked("Invalid bundle from package: ".concat(String.valueOf(zzeadVarZzf != null ? zzeadVarZzf.zza() : null)), 4064 - str.length()).iterator();
                    while (it2.hasNext()) {
                        Log.e(str, it2.next(), e);
                    }
                }
                bundle2 = Bundle.EMPTY;
            }
        } else {
            bundle2 = Bundle.EMPTY;
        }
        Bundle bundle3 = bundle2;
        boolean z6 = bundle != null ? bundle.getBoolean("android.support.wearable.media.extra.BACKGROUND_COLOR_FROM_THEME") : false;
        boolean z7 = bundle != null ? bundle.getBoolean("watch_app_auto_launch_enabled") : false;
        if (bundle == null || (string = bundle.getString("watch_app_auto_launch_extra")) == null) {
            string = "";
        }
        String str2 = string;
        Intrinsics.checkNotNull(bundle3);
        return zzdzu.zzz(zzdzuVar, null, null, false, 0L, 0L, null, null, null, z6, z2, z4, null, false, z7, str2, null, bundle3, 0L, 0L, 0.0f, 0L, 0L, null, null, false, 33462527, null);
    }

    private final zzdxj zzz(String str, zzdzu other, zzdww zzdwwVar, boolean z) {
        String str2;
        String str3;
        int i;
        zzdzu zzdzuVarZzz;
        if (Intrinsics.areEqual(this.zzq, other)) {
            String str4 = zzu;
            if (!Log.isLoggable(str4, 2)) {
                return null;
            }
            Iterator<String> it = StringsKt.chunked("Ignoring media update because the new version is identical. Reason: ".concat(str), 4064 - str4.length()).iterator();
            while (it.hasNext()) {
                Log.v(str4, it.next());
            }
            return null;
        }
        String str5 = zzu;
        if (Log.isLoggable(str5, 4)) {
            String strZzh = other.zzh();
            StringBuilder sb = new StringBuilder(str.length() + 49 + String.valueOf(strZzh).length());
            sb.append("Processing data item update. Reason: ");
            sb.append(str);
            sb.append(", newMedia: ");
            sb.append(strZzh);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str5.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str5, it2.next());
            }
        }
        if (Log.isLoggable(str5, 4)) {
            zzdzu zzdzuVar = this.zzq;
            Intrinsics.checkNotNullParameter(other, "other");
            StringBuilder sb2 = new StringBuilder();
            for (KProperty1 kProperty1 : (List) zzdzu.zzB.getValue()) {
                Object obj = kProperty1.get(zzdzuVar);
                Object obj2 = kProperty1.get(other);
                if (!Intrinsics.areEqual(obj, obj2)) {
                    if ((obj instanceof zzeaf) && (obj2 instanceof zzeaf)) {
                        String name = kProperty1.getName();
                        String strZzh2 = ((zzeaf) obj).zzh();
                        String strZzh3 = ((zzeaf) obj2).zzh();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(name).length() + 5 + String.valueOf(strZzh2).length() + 6 + String.valueOf(strZzh3).length() + 3);
                        sb3.append(name);
                        sb3.append("(old=");
                        sb3.append(strZzh2);
                        sb3.append(", new=");
                        sb3.append(strZzh3);
                        sb3.append("), ");
                        sb2.append(sb3.toString());
                    } else {
                        String name2 = kProperty1.getName();
                        StringBuilder sb4 = new StringBuilder(String.valueOf(name2).length() + 5 + String.valueOf(obj).length() + 6 + String.valueOf(obj2).length() + 3);
                        sb4.append(name2);
                        sb4.append("(old=");
                        sb4.append(obj);
                        sb4.append(", new=");
                        sb4.append(obj2);
                        sb4.append("), ");
                        sb2.append(sb4.toString());
                    }
                }
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Iterator<String> it3 = StringsKt.chunked("Media diff: ".concat(string), 4064 - str5.length()).iterator();
            while (it3.hasNext()) {
                Log.i(str5, it3.next());
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (z) {
            i = 4;
            str2 = str5;
            str3 = ", newMedia: ";
            zzdzuVarZzz = zzdzu.zzz(other, null, null, false, 0L, 0L, null, null, null, false, false, false, null, false, false, null, null, null, 0L, 0L, 0.0f, jElapsedRealtime, 0L, null, null, false, 32505855, null);
        } else {
            str2 = str5;
            str3 = ", newMedia: ";
            i = 4;
            zzdzuVarZzz = zzdzu.zzz(other, null, null, false, 0L, 0L, null, null, null, false, false, false, null, false, false, null, null, null, 0L, 0L, 0.0f, jElapsedRealtime, jElapsedRealtime, null, null, false, 30408703, null);
        }
        if (Log.isLoggable(str2, i)) {
            String strZzh4 = other.zzh();
            String strZzh5 = zzdzuVarZzz.zzh();
            StringBuilder sb5 = new StringBuilder(str.length() + 35 + String.valueOf(strZzh4).length() + 14 + String.valueOf(strZzh5).length());
            sb5.append("syncing media, Reason: ");
            sb5.append(str);
            sb5.append(str3);
            sb5.append(strZzh4);
            sb5.append(", finalMedia: ");
            sb5.append(strZzh5);
            Iterator<String> it4 = StringsKt.chunked(sb5.toString(), 4064 - str2.length()).iterator();
            while (it4.hasNext()) {
                Log.i(str2, it4.next());
            }
        }
        this.zzq = zzdzuVarZzz;
        return new zzdxj(zzdzuVarZzz, zzdwwVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0055, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        throw r1;
     */
    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("MediaControlProxy");
        writer.zzb(writer.zza() + 1);
        try {
            writer.println("State:");
            writer.zzb(writer.zza() + 1);
            writer.println(this.zzq);
            writer.zzb(writer.zza() - 1);
            writer.println("Bridged session history:");
            writer.zzb(writer.zza() + 1);
            this.zzp.zzb(writer);
            writer.zzb(writer.zza() - 1);
        } catch (Throwable th) {
            throw th;
        } finally {
        }
    }

    public final StateFlow zzb() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdxl
    public final Flow zzc() {
        return this.zzn;
    }

    @VisibleForTesting
    public final List zzd(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            return this.zzc.zza(packageName);
        } catch (PackageManager.NameNotFoundException e) {
            String str = zzu;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Could not get package certificate history hash bytes for ".concat(packageName), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next(), e);
                }
            }
            return CollectionsKt.emptyList();
        }
    }
}
