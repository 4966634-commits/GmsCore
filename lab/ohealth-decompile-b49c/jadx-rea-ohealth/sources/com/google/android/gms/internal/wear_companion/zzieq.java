package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import androidx.camera.video.AudioStats;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.watchfaces.WatchFaceFlavor;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProvider;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationSlot;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationType;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.BooleanStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.BooleanUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.CustomValueStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.CustomValueUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.DoubleRangeStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.DoubleRangeUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.LongRangeStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.LongRangeUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.StyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting;
import com.google.common.base.Optional;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.weatherservicesdk.model.SecureSettingsData;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes3.dex */
public final class zzieq implements LiveWatchFaceEditor {
    private static final long zzN;
    private static final long zzO;
    public static final zziea zza = new zziea(null);
    private List zzA;
    private final zzbpg zzB;
    private final Object zzC;

    @GuardedBy("styleCategoriesValueStreamLock")
    private final zzbpg zzD;
    private List zzE;
    private ConcurrentHashMap zzF;
    private final zzbpg zzG;
    private final zzbpg zzH;
    private final zzbpe zzI;
    private final zzbpe zzJ;
    private final Object zzK;
    private final AtomicInteger zzL;

    @GuardedBy("editLock")
    private zzidz zzM;
    private final zzdrl zzP;
    private final zziff zzb;
    private final Optional zzc;
    private final Optional zzd;
    private final String zze;
    private final zzibs zzf;
    private final Resources zzg;
    private final List zzh;
    private final zziiv zzi;
    private final zzijd zzj;
    private final zzbgf zzk;
    private final String[] zzl;
    private final CompletableJob zzm;
    private final CoroutineScope zzn;
    private CompletableJob zzo;
    private StreamDisposable zzp;
    private boolean zzq;
    private boolean zzr;
    private String zzs;
    private Integer zzt;
    private List zzu;
    private List zzv;
    private int zzw;
    private final Object zzx;

    @GuardedBy("currentComplicationsSelectionLock")
    private Map zzy;
    private ConcurrentHashMap zzz;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        zzN = DurationKt.toDuration(30, durationUnit);
        zzO = DurationKt.toDuration(24, durationUnit);
    }

    public zzieq(zziff watchFace, Optional complicationInfoList, Optional styleOptions, String nodeId, zzibs watchFaceEditingSessionController, CoroutineDispatcher mainDispatcher, Resources resources, List complicationProviderApps, zzdrl featureFlags, zziiv watchFacesPhotosStorageManager, zzijd photoSyncManager, zzbgf crossStackLogger) {
        Intrinsics.checkNotNullParameter(watchFace, "watchFace");
        Intrinsics.checkNotNullParameter(complicationInfoList, "complicationInfoList");
        Intrinsics.checkNotNullParameter(styleOptions, "styleOptions");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(watchFaceEditingSessionController, "watchFaceEditingSessionController");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(complicationProviderApps, "complicationProviderApps");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(watchFacesPhotosStorageManager, "watchFacesPhotosStorageManager");
        Intrinsics.checkNotNullParameter(photoSyncManager, "photoSyncManager");
        Intrinsics.checkNotNullParameter(crossStackLogger, "crossStackLogger");
        this.zzb = watchFace;
        this.zzc = complicationInfoList;
        this.zzd = styleOptions;
        this.zze = nodeId;
        this.zzf = watchFaceEditingSessionController;
        this.zzg = resources;
        this.zzh = complicationProviderApps;
        this.zzP = featureFlags;
        this.zzi = watchFacesPhotosStorageManager;
        this.zzj = photoSyncManager;
        this.zzk = crossStackLogger;
        zzbnf zzbnfVar = zzbng.zza;
        String displayName = watchFace.getDisplayName();
        int favoriteId = watchFace.getFavoriteId();
        int length = String.valueOf(nodeId).length();
        StringBuilder sb = new StringBuilder(length + 3 + String.valueOf(displayName).length() + 1 + String.valueOf(favoriteId).length() + 1);
        sb.append("[");
        sb.append(nodeId);
        sb.append(SecureSettingsData.SEPARATOR);
        sb.append(displayName);
        sb.append("@");
        sb.append(favoriteId);
        sb.append("]");
        this.zzl = zzbnfVar.zza("LiveWatchFaceEditor", sb.toString());
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.zzm = completableJobJob$default;
        this.zzn = CoroutineScopeKt.CoroutineScope(mainDispatcher.plus(completableJobJob$default));
        this.zzo = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.zzt = Integer.MAX_VALUE;
        this.zzu = CollectionsKt.emptyList();
        this.zzv = CollectionsKt.emptyList();
        this.zzw = 100;
        this.zzx = new Object();
        this.zzz = new ConcurrentHashMap();
        List listSynchronizedList = Collections.synchronizedList(CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.zzA = listSynchronizedList;
        this.zzB = new zzbpg(null);
        this.zzC = new Object();
        this.zzD = new zzbpg(null);
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList2, "synchronizedList(...)");
        this.zzE = listSynchronizedList2;
        this.zzG = new zzbpg(LiveWatchFaceEditor.EditingState.CAN_EDIT);
        this.zzH = new zzbpg(null);
        this.zzI = new zzbpe(null);
        this.zzJ = new zzbpe(null);
        this.zzK = new Object();
        this.zzL = new AtomicInteger(0);
    }

    public static /* synthetic */ Unit zzF(zzieq zzieqVar, zzibf sessionMessage) {
        Intrinsics.checkNotNullParameter(sessionMessage, "sessionMessage");
        if (sessionMessage instanceof zzibd) {
            zzieqVar.zzJ(((zzibd) sessionMessage).zza());
        } else {
            if (!(sessionMessage instanceof zzibe)) {
                throw new NoWhenBranchMatchedException();
            }
            zzibe zzibeVar = (zzibe) sessionMessage;
            zzbgf zzbgfVar = zzieqVar.zzk;
            zzifh zzifhVar = zzifh.zzi;
            zzibs zzibsVar = zzieqVar.zzf;
            String str = zzieqVar.zze;
            zziff zziffVar = zzieqVar.zzb;
            String strZzi = zzibsVar.zzi();
            int favoriteId = zziffVar.getFavoriteId();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 19 + String.valueOf(favoriteId).length());
            sb.append("nodeId=");
            sb.append(str);
            sb.append(",favoriteId=");
            sb.append(favoriteId);
            zzbgfVar.zza(zzifhVar, strZzi, sb.toString());
            zzieqVar.zzA = zzibeVar.zzb();
            zzieqVar.zzL(zzibeVar.zza(), zzibeVar.zzd(), zzibeVar.zze());
            zzieqVar.zzt = zzibeVar.zzc();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzG(String str) {
        String[] strArr = this.zzl;
        int andIncrement = this.zzL.getAndIncrement();
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(andIncrement).length() + 31 + str.length() + 1);
            sb.append("Edit: committing PendingEdit(");
            sb.append(andIncrement);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(str);
            sb.append(")");
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.i(strArr[0], sb2.toString());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzn, this.zzo, null, new zzied(this, zzd(), zze(), andIncrement, str, null), 2, null);
    }

    private final SingleValueStream zzH(zzarp value, @ColorInt int i, @ColorInt int i2, Integer num, Integer num2) {
        zzbpe zzbpeVar = new zzbpe(null);
        zzasd builder = zzase.zza();
        Intrinsics.checkNotNullParameter(builder, "builder");
        zzart builder2 = zzaru.zza();
        Intrinsics.checkNotNullParameter(builder2, "builder");
        zzjjr value2 = zzjjr.zze(i);
        Intrinsics.checkNotNullExpressionValue(value2, "of(...)");
        Intrinsics.checkNotNullParameter(value2, "value");
        builder2.zzb(value2);
        zzjjr value3 = zzjjr.zze(i2);
        Intrinsics.checkNotNullExpressionValue(value3, "of(...)");
        Intrinsics.checkNotNullParameter(value3, "value");
        builder2.zzc(value3);
        Intrinsics.checkNotNullParameter(value, "value");
        builder2.zza(value);
        zzjjo zzjjoVarZzR = builder2.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzaru value4 = (zzaru) zzjjoVarZzR;
        Intrinsics.checkNotNullParameter(value4, "value");
        builder.zzb(value4);
        zzjjo zzjjoVarZzR2 = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR2, "build(...)");
        BuildersKt__Builders_commonKt.launch$default(this.zzn, null, null, new zziee(this, (zzase) zzjjoVarZzR2, num, num2, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    private final void zzI() {
        this.zzp = this.zzf.zzh().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzieb
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzieq.zzF(this.zza, (zzibf) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzJ(zzibc zzibcVar) {
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(zzibcVar).length() + 35);
            Objects.toString(zzibcVar);
            for (String str : StringsKt.chunked("Editing session ended with status: ".concat(String.valueOf(zzibcVar)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        this.zzG.zzb(LiveWatchFaceEditor.EditingState.CAN_EDIT);
        StreamDisposable streamDisposable = this.zzp;
        if (streamDisposable != null) {
            streamDisposable.dispose();
        }
    }

    private final UserStyleSetting zzK(UserStyleSetting userStyleSetting, StyleOption styleOption) {
        if (userStyleSetting instanceof zziet) {
            zziet zzietVar = (zziet) userStyleSetting;
            if (!CollectionsKt.contains(zzietVar.getOptions(), styleOption)) {
                throw new IllegalStateException("Invalid option selected for Boolean style");
            }
            Intrinsics.checkNotNull(styleOption, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.editor.styles.BooleanStyleOption");
            return zziet.zza(zzietVar, null, null, null, null, null, (BooleanStyleOption) styleOption, 31, null);
        }
        if (userStyleSetting instanceof zziev) {
            zziev zzievVar = (zziev) userStyleSetting;
            if (!CollectionsKt.contains(zzievVar.getOptions(), styleOption)) {
                throw new IllegalStateException("Invalid option selected for Complication style");
            }
            Intrinsics.checkNotNull(styleOption, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.editor.styles.impl.ComplicationsStyleOptionImpl");
            return zziev.zzb(zzievVar, null, null, null, null, null, (zzieu) styleOption, 31, null);
        }
        if (userStyleSetting instanceof zziez) {
            zziez zziezVar = (zziez) userStyleSetting;
            if (!CollectionsKt.contains(zziezVar.getOptions(), styleOption)) {
                throw new IllegalStateException("Invalid option selected for List style");
            }
            Intrinsics.checkNotNull(styleOption, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListStyleOption");
            return zziez.zza(zziezVar, null, null, null, null, null, (ListStyleOption) styleOption, 31, null);
        }
        if (userStyleSetting instanceof zziex) {
            Intrinsics.checkNotNull(styleOption, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.editor.styles.DoubleRangeStyleOption");
            return zziex.zza((zziex) userStyleSetting, null, null, null, null, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, null, (DoubleRangeStyleOption) styleOption, 255, null);
        }
        if (userStyleSetting instanceof zzifa) {
            Intrinsics.checkNotNull(styleOption, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.editor.styles.LongRangeStyleOption");
            return zzifa.zza((zzifa) userStyleSetting, null, null, null, null, 0L, 0L, 0L, null, (LongRangeStyleOption) styleOption, 255, null);
        }
        if (userStyleSetting instanceof zziew) {
            Intrinsics.checkNotNull(styleOption, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.editor.styles.CustomValueStyleOption");
            return zziew.zza((zziew) userStyleSetting, null, null, null, null, null, (CustomValueStyleOption) styleOption, 31, null);
        }
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 5)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(userStyleSetting).length() + 60);
            Objects.toString(userStyleSetting);
            for (String str : StringsKt.chunked("Update option: not updated - invalid type for style setting ".concat(String.valueOf(userStyleSetting)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
        return userStyleSetting;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x027b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzL(List list, Optional optional, Optional optional2) {
        char c;
        char c2;
        StyleOption longRangeStyleOption;
        String str;
        Optional optionalOr = optional.or(this.zzd);
        Intrinsics.checkNotNullExpressionValue(optionalOr, "or(...)");
        Optional optionalOr2 = optional2.or(this.zzc);
        Intrinsics.checkNotNullExpressionValue(optionalOr2, "or(...)");
        String[] strArr = this.zzl;
        char c3 = 0;
        String str2 = strArr[0];
        char c4 = 1;
        if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(optionalOr2).length() + 15);
            Objects.toString(optionalOr2);
            for (String str3 : StringsKt.chunked("Complications: ".concat(String.valueOf(optionalOr2)), length)) {
                String str4 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb.append(str4);
                sb.append(" ");
                sb.append(str3);
                Log.d(strArr[0], sb.toString());
            }
        }
        String str5 = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
            int length2 = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(optionalOr).length() + 8);
            Objects.toString(optionalOr);
            for (String str6 : StringsKt.chunked("Styles: ".concat(String.valueOf(optionalOr)), length2)) {
                String str7 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                sb2.append(str7);
                sb2.append(" ");
                sb2.append(str6);
                Log.d(strArr[0], sb2.toString());
            }
        }
        boolean zIsPresent = optionalOr.isPresent();
        boolean zIsPresent2 = optionalOr2.isPresent();
        if (!zIsPresent || !zIsPresent2) {
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str8 : StringsKt.chunked("Processing selected styles and complications failed. Ending session", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str9 = strArr[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                    sb3.append(str9);
                    sb3.append(" ");
                    sb3.append(str8);
                    Log.e(strArr[0], sb3.toString());
                }
            }
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            if (!zIsPresent) {
                listCreateListBuilder.add("NO_STYLE_OPTIONS");
            }
            if (!zIsPresent2) {
                listCreateListBuilder.add("NO_COMPLICATION_INFO_LIST");
            }
            List listBuild = CollectionsKt.build(listCreateListBuilder);
            zzbgf zzbgfVar = this.zzk;
            zzifh zzifhVar = zzifh.zzj;
            zzibs zzibsVar = this.zzf;
            String str10 = this.zze;
            zziff zziffVar = this.zzb;
            String strZzi = zzibsVar.zzi();
            int favoriteId = zziffVar.getFavoriteId();
            String strJoinToString$default = CollectionsKt.joinToString$default(listBuild, Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null);
            StringBuilder sb4 = new StringBuilder(String.valueOf(str10).length() + 19 + String.valueOf(favoriteId).length() + 7 + String.valueOf(strJoinToString$default).length());
            sb4.append("nodeId=");
            sb4.append(str10);
            sb4.append(",favoriteId=");
            sb4.append(favoriteId);
            sb4.append(",error=");
            sb4.append(strJoinToString$default);
            zzbgfVar.zza(zzifhVar, strZzi, sb4.toString());
            zzJ(zzibc.zza);
            return;
        }
        synchronized (this.zzx) {
            try {
                Object obj = optionalOr2.get();
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                Iterable iterable = (Iterable) obj;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterable, 10)), 16));
                for (Object obj2 : iterable) {
                    linkedHashMap.put(Integer.valueOf(((zzhu) obj2).zza().zzc()), obj2);
                }
                this.zzy = MapsKt.toMutableMap(linkedHashMap);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object obj3 = optionalOr.get();
        Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
        this.zzF = zzS((zzbaq) obj3);
        String[] strArr2 = this.zzl;
        String str11 = strArr2[0];
        if (zzbne.zza() ? Log.isLoggable(str11, 3) : Log.isLoggable(str11, 4)) {
            int length3 = (4063 - strArr2[1].length()) - strArr2[0].length();
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((UserStyleSetting) it.next()).getDisplayName());
            }
            new StringBuilder(arrayList.toString().length() + 32);
            arrayList.toString();
            for (String str12 : StringsKt.chunked("Style settings update received: ".concat(arrayList.toString()), length3)) {
                String str13 = strArr2[1];
                StringBuilder sb5 = new StringBuilder(String.valueOf(str13).length() + 1 + String.valueOf(str12).length());
                sb5.append(str13);
                sb5.append(" ");
                sb5.append(str12);
                Log.d(strArr2[0], sb5.toString());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        List list3 = list;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            str = strArr2[0];
            if (!zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            }
            this.zzI.zzb(LiveWatchFaceEditor.PhotoSupportType.SUPPORT_NONE);
        } else {
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                if (((UserStyleSetting) it2.next()) instanceof CustomValueUserStyleSetting) {
                    break;
                }
            }
            str = strArr2[0];
            if (!zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str14 : StringsKt.chunked("No CustomValueUserStyleSetting. photoSupportType=PhotoSupportType.SUPPORT_NONE", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str15 = strArr2[1];
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str15).length() + 1 + String.valueOf(str14).length());
                    sb6.append(str15);
                    sb6.append(" ");
                    sb6.append(str14);
                    Log.d(strArr2[0], sb6.toString());
                }
            }
            this.zzI.zzb(LiveWatchFaceEditor.PhotoSupportType.SUPPORT_NONE);
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            UserStyleSetting userStyleSetting = (UserStyleSetting) it3.next();
            ConcurrentHashMap concurrentHashMap = this.zzF;
            Object obj4 = null;
            if (concurrentHashMap == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedOptionsMap");
                concurrentHashMap = null;
            }
            if (concurrentHashMap.containsKey(userStyleSetting.getId())) {
                String str16 = strArr2[c3];
                if (zzbne.zza() ? Log.isLoggable(str16, 3) : Log.isLoggable(str16, 4)) {
                    for (String str17 : StringsKt.chunked("We have a selection for ".concat(String.valueOf(userStyleSetting.getId())), (4063 - strArr2[c4].length()) - strArr2[c3].length())) {
                        String str18 = strArr2[c4];
                        char c5 = c3;
                        StringBuilder sb7 = new StringBuilder(String.valueOf(str18).length() + 1 + String.valueOf(str17).length());
                        sb7.append(str18);
                        sb7.append(" ");
                        sb7.append(str17);
                        Log.d(strArr2[c5], sb7.toString());
                        c3 = c5;
                        c4 = c4;
                    }
                }
                c = c3;
                c2 = c4;
                ConcurrentHashMap concurrentHashMap2 = this.zzF;
                if (concurrentHashMap2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedOptionsMap");
                    concurrentHashMap2 = null;
                }
                Object obj5 = concurrentHashMap2.get(userStyleSetting.getId());
                Intrinsics.checkNotNull(obj5);
                byte[] bArr = (byte[]) obj5;
                if ((userStyleSetting instanceof BooleanUserStyleSetting) || (userStyleSetting instanceof ComplicationsUserStyleSetting) || (userStyleSetting instanceof ListUserStyleSetting)) {
                    Iterator<T> it4 = userStyleSetting.getOptions().iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        Object next = it4.next();
                        if (Arrays.equals(((StyleOption) next).getZzb(), bArr)) {
                            obj4 = next;
                            break;
                        }
                    }
                    longRangeStyleOption = (StyleOption) obj4;
                } else if (userStyleSetting instanceof CustomValueUserStyleSetting) {
                    zzO(bArr, userStyleSetting);
                    longRangeStyleOption = new CustomValueStyleOption(bArr);
                } else if (userStyleSetting instanceof DoubleRangeUserStyleSetting) {
                    longRangeStyleOption = new DoubleRangeStyleOption(ByteBuffer.wrap(bArr).getDouble());
                } else {
                    if (!(userStyleSetting instanceof LongRangeUserStyleSetting)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    longRangeStyleOption = new LongRangeStyleOption(ByteBuffer.wrap(bArr).getLong());
                }
                if (longRangeStyleOption != null) {
                    arrayList2.add(zzK(userStyleSetting, longRangeStyleOption));
                }
            } else {
                c = c3;
                c2 = c4;
                String str19 = strArr2[c];
                if (zzbne.zza() ? Log.isLoggable(str19, 3) : Log.isLoggable(str19, 4)) {
                    for (String str20 : StringsKt.chunked("We do not have a selection for ".concat(String.valueOf(userStyleSetting.getId())), (4063 - strArr2[c2].length()) - strArr2[c].length())) {
                        String str21 = strArr2[c2];
                        StringBuilder sb8 = new StringBuilder(String.valueOf(str21).length() + 1 + String.valueOf(str20).length());
                        sb8.append(str21);
                        sb8.append(" ");
                        sb8.append(str20);
                        Log.d(strArr2[c], sb8.toString());
                    }
                }
                arrayList2.add(userStyleSetting);
            }
            c3 = c;
            c4 = c2;
        }
        char c6 = c3;
        char c7 = c4;
        for (Object obj6 : arrayList2) {
            Intrinsics.checkNotNullExpressionValue(obj6, "next(...)");
            UserStyleSetting userStyleSetting2 = (UserStyleSetting) obj6;
            String str22 = strArr2[c6];
            if (zzbne.zza() ? Log.isLoggable(str22, 3) : Log.isLoggable(str22, 4)) {
                int length4 = (4063 - strArr2[c7].length()) - strArr2[c6].length();
                new StringBuilder(String.valueOf(userStyleSetting2).length() + 21);
                Objects.toString(userStyleSetting2);
                for (String str23 : StringsKt.chunked("Style settings item: ".concat(String.valueOf(userStyleSetting2)), length4)) {
                    String str24 = strArr2[c7];
                    StringBuilder sb9 = new StringBuilder(String.valueOf(str24).length() + 1 + String.valueOf(str23).length());
                    sb9.append(str24);
                    sb9.append(" ");
                    sb9.append(str23);
                    Log.d(strArr2[c6], sb9.toString());
                }
            }
            String str25 = strArr2[c6];
            if (zzbne.zza() ? Log.isLoggable(str25, 3) : Log.isLoggable(str25, 4)) {
                int length5 = (4063 - strArr2[c7].length()) - strArr2[c6].length();
                StyleOption currentOption = userStyleSetting2.getCurrentOption();
                new StringBuilder(String.valueOf(currentOption).length() + 11);
                Objects.toString(currentOption);
                for (String str26 : StringsKt.chunked("Selection: ".concat(String.valueOf(currentOption)), length5)) {
                    String str27 = strArr2[c7];
                    StringBuilder sb10 = new StringBuilder(String.valueOf(str27).length() + 1 + String.valueOf(str26).length());
                    sb10.append(str27);
                    sb10.append(" ");
                    sb10.append(str26);
                    Log.d(strArr2[c6], sb10.toString());
                }
            }
        }
        this.zzE = arrayList2;
        synchronized (this.zzC) {
            this.zzD.zzb(zzc(this.zzE));
        }
        zzM();
        this.zzG.zzb(LiveWatchFaceEditor.EditingState.IS_EDITING);
        zzbgf zzbgfVar2 = this.zzk;
        zzifh zzifhVar2 = zzifh.zzk;
        zzibs zzibsVar2 = this.zzf;
        String str28 = this.zze;
        zziff zziffVar2 = this.zzb;
        String strZzi2 = zzibsVar2.zzi();
        int favoriteId2 = zziffVar2.getFavoriteId();
        StringBuilder sb11 = new StringBuilder(String.valueOf(str28).length() + 19 + String.valueOf(favoriteId2).length());
        sb11.append("nodeId=");
        sb11.append(str28);
        sb11.append(",favoriteId=");
        sb11.append(favoriteId2);
        zzbgfVar2.zza(zzifhVar2, strZzi2, sb11.toString());
    }

    private final void zzM() {
        Object next;
        Iterator it;
        ArrayList arrayList;
        Object next2;
        ComplicationProvider complicationProvider;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        zzidu zziduVar;
        Object next3;
        Iterator it2 = zzc(this.zzE).iterator();
        String str6 = " - unknown type ";
        String str7 = " - could not find entry";
        String str8 = ", type=";
        String str9 = ", providerApp=";
        String str10 = "Complication: slotId=";
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((UserStyleSetting) next) instanceof zziev) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        zziev zzievVar = next instanceof zziev ? (zziev) next : null;
        synchronized (this.zzx) {
            try {
                EnumEntries<ComplicationType> entries = ComplicationType.getEntries();
                int i = 10;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries, 10)), 16));
                for (ComplicationType complicationType : entries) {
                    linkedHashMap.put(Integer.valueOf(complicationType.getZza()), complicationType);
                }
                List list = this.zzA;
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    zzidy zzidyVar = (zzidy) it3.next();
                    if (zzidyVar.zze()) {
                        str2 = str7;
                        str3 = str8;
                        str4 = str9;
                        it = it3;
                        arrayList = arrayList2;
                        zziduVar = null;
                        str = str6;
                        str5 = str10;
                    } else {
                        List list2 = this.zzh;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, i));
                        Iterator it4 = list2.iterator();
                        while (it4.hasNext()) {
                            zzidw zzidwVar = (zzidw) it4.next();
                            String strZza = zzidwVar.zza();
                            Iterator it5 = it3;
                            String strZzb = zzidwVar.zzb();
                            Iterator it6 = it4;
                            Drawable drawableZzc = zzidwVar.zzc();
                            List listZzd = zzidwVar.zzd();
                            ArrayList arrayList4 = arrayList2;
                            zziev zzievVar2 = zzievVar;
                            zzidy zzidyVar2 = zzidyVar;
                            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzd, 10));
                            Iterator it7 = listZzd.iterator();
                            while (it7.hasNext()) {
                                zzidv zzidvVar = (zzidv) it7.next();
                                arrayList5.add(new zzidt(zzidvVar.zza(), zzidvVar.zzb(), zzidvVar.zzc(), CollectionsKt.toList(CollectionsKt.intersect(zzidyVar2.zzc(), CollectionsKt.toSet(zzidvVar.zzd(this.zzb.zzd()))))));
                                it7 = it7;
                                str8 = str8;
                                str9 = str9;
                                str6 = str6;
                                str10 = str10;
                            }
                            String str11 = str6;
                            String str12 = str8;
                            String str13 = str9;
                            String str14 = str10;
                            ArrayList arrayList6 = new ArrayList();
                            for (Object obj : arrayList5) {
                                if (!((zzidt) obj).getSupportedTypes().isEmpty()) {
                                    arrayList6.add(obj);
                                }
                            }
                            arrayList3.add(new zzids(strZza, strZzb, drawableZzc, arrayList6));
                            it3 = it5;
                            it4 = it6;
                            arrayList2 = arrayList4;
                            zzievVar = zzievVar2;
                            zzidyVar = zzidyVar2;
                            str8 = str12;
                            str9 = str13;
                            str6 = str11;
                            str10 = str14;
                        }
                        String str15 = str6;
                        String str16 = str8;
                        String str17 = str9;
                        String str18 = str10;
                        zziev zzievVar3 = zzievVar;
                        it = it3;
                        arrayList = arrayList2;
                        zzidy zzidyVar3 = zzidyVar;
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj2 : arrayList3) {
                            if (!((zzids) obj2).getProviders().isEmpty()) {
                                arrayList7.add(obj2);
                            }
                        }
                        Map map = this.zzy;
                        if (map == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("currentComplicationsSelection");
                            map = null;
                        }
                        zzhu zzhuVar = (zzhu) map.get(Integer.valueOf(zzidyVar3.zza()));
                        if (zzhuVar == null) {
                            String[] strArr = this.zzl;
                            if (Log.isLoggable(strArr[0], 5)) {
                                int length = (4063 - strArr[1].length()) - strArr[0].length();
                                int iZza = zzidyVar3.zza();
                                StringBuilder sb = new StringBuilder(String.valueOf(iZza).length() + 60);
                                sb.append("Process complications: skipping slot ");
                                sb.append(iZza);
                                sb.append(str7);
                                for (String str19 : StringsKt.chunked(sb.toString(), length)) {
                                    String str20 = strArr[1];
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(str20).length() + 1 + String.valueOf(str19).length());
                                    sb2.append(str20);
                                    sb2.append(" ");
                                    sb2.append(str19);
                                    Log.w(strArr[0], sb2.toString());
                                }
                            }
                            str2 = str7;
                            zzievVar = zzievVar3;
                            str3 = str16;
                            str4 = str17;
                            str = str15;
                        } else {
                            Iterator it8 = arrayList7.iterator();
                            while (true) {
                                if (!it8.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it8.next();
                                List<ComplicationProvider> providers = ((zzids) next2).getProviders();
                                if (!(providers instanceof Collection) || !providers.isEmpty()) {
                                    Iterator<T> it9 = providers.iterator();
                                    while (it9.hasNext()) {
                                        if (Intrinsics.areEqual(((ComplicationProvider) it9.next()).getComponentName(), zzhuVar.zzb().zzc())) {
                                            break;
                                        }
                                    }
                                }
                            }
                            zzids zzidsVar = (zzids) next2;
                            if (zzidsVar != null) {
                                Iterator<T> it10 = zzidsVar.getProviders().iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        next3 = it10.next();
                                        if (Intrinsics.areEqual(((ComplicationProvider) next3).getComponentName(), zzhuVar.zzb().zzc())) {
                                            break;
                                        }
                                    } else {
                                        next3 = null;
                                        break;
                                    }
                                }
                                complicationProvider = (ComplicationProvider) next3;
                            } else {
                                complicationProvider = null;
                            }
                            int iZzc = zzhuVar.zzc().zzc();
                            ComplicationType complicationType2 = (ComplicationType) linkedHashMap.get(Integer.valueOf(iZzc));
                            if (complicationType2 == null) {
                                String[] strArr2 = this.zzl;
                                if (Log.isLoggable(strArr2[0], 5)) {
                                    int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                                    int iZza2 = zzidyVar3.zza();
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(iZza2).length() + 53 + String.valueOf(iZzc).length());
                                    sb3.append("Process complications: skipping slot ");
                                    sb3.append(iZza2);
                                    str = str15;
                                    sb3.append(str);
                                    sb3.append(iZzc);
                                    for (String str21 : StringsKt.chunked(sb3.toString(), length2)) {
                                        String str22 = strArr2[1];
                                        StringBuilder sb4 = new StringBuilder(String.valueOf(str22).length() + 1 + String.valueOf(str21).length());
                                        sb4.append(str22);
                                        sb4.append(" ");
                                        sb4.append(str21);
                                        Log.w(strArr2[0], sb4.toString());
                                    }
                                } else {
                                    str = str15;
                                }
                                str2 = str7;
                                zzievVar = zzievVar3;
                                str3 = str16;
                                str4 = str17;
                            } else {
                                str = str15;
                                String[] strArr3 = this.zzl;
                                String str23 = strArr3[0];
                                if (zzbne.zza() ? Log.isLoggable(str23, 3) : Log.isLoggable(str23, 4)) {
                                    int length3 = (4063 - strArr3[1].length()) - strArr3[0].length();
                                    int iZza3 = zzidyVar3.zza();
                                    String name = zzidsVar != null ? zzidsVar.getName() : null;
                                    String strName = complicationType2.name();
                                    str2 = str7;
                                    StringBuilder sb5 = new StringBuilder(String.valueOf(iZza3).length() + 35 + String.valueOf(name).length() + 7 + String.valueOf(strName).length());
                                    str5 = str18;
                                    sb5.append(str5);
                                    sb5.append(iZza3);
                                    str4 = str17;
                                    sb5.append(str4);
                                    sb5.append(name);
                                    str3 = str16;
                                    sb5.append(str3);
                                    sb5.append(strName);
                                    for (Iterator<String> it11 = StringsKt.chunked(sb5.toString(), length3).iterator(); it11.hasNext(); it11 = it11) {
                                        String next4 = it11.next();
                                        String str24 = strArr3[1];
                                        String[] strArr4 = strArr3;
                                        StringBuilder sb6 = new StringBuilder(String.valueOf(str24).length() + 1 + String.valueOf(next4).length());
                                        sb6.append(str24);
                                        sb6.append(" ");
                                        sb6.append(next4);
                                        Log.d(strArr4[0], sb6.toString());
                                        strArr3 = strArr4;
                                    }
                                } else {
                                    str2 = str7;
                                    str3 = str16;
                                    str4 = str17;
                                    str5 = str18;
                                }
                                Intrinsics.checkNotNull(zzidyVar3);
                                zzievVar = zzievVar3;
                                zziduVar = zzN(zzidyVar3, zzievVar) ? new zzidu(zzidyVar3.zza(), zzidyVar3.zzb(), arrayList7, new zzidr(zzidsVar, complicationProvider, complicationType2)) : null;
                            }
                        }
                        str5 = str18;
                    }
                    if (zziduVar != null) {
                        ArrayList arrayList8 = arrayList;
                        arrayList8.add(zziduVar);
                        arrayList2 = arrayList8;
                        str6 = str;
                        str10 = str5;
                        str9 = str4;
                        str8 = str3;
                        it3 = it;
                    } else {
                        str6 = str;
                        str10 = str5;
                        str9 = str4;
                        str8 = str3;
                        it3 = it;
                        arrayList2 = arrayList;
                    }
                    str7 = str2;
                    i = 10;
                }
                ArrayList arrayList9 = arrayList2;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList9, i)), 16));
                for (Object obj3 : arrayList9) {
                    linkedHashMap2.put(Integer.valueOf(((zzidu) obj3).getSlotId()), obj3);
                }
                this.zzz = new ConcurrentHashMap(MapsKt.toMutableMap(linkedHashMap2));
                this.zzB.zzb(arrayList9);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final boolean zzN(zzidy zzidyVar, zziev zzievVar) {
        zzieu zzieuVarZza;
        Object next;
        Boolean boolValueOf = null;
        if (zzievVar != null && (zzieuVarZza = zzievVar.zza()) != null) {
            Iterator it = zzieuVarZza.zza().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((zzifc) next).zza() == zzidyVar.zza()) {
                    break;
                }
            }
            zzifc zzifcVar = (zzifc) next;
            if (zzifcVar != null) {
                boolValueOf = Boolean.valueOf(zzifcVar.zzb());
            }
        }
        boolean zZzd = zzidyVar.zzd();
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int iZza = zzidyVar.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(iZza).length() + 44 + String.valueOf(boolValueOf).length() + 25 + String.valueOf(zZzd).length());
            sb.append("Complication slot with id=");
            sb.append(iZza);
            sb.append(" isOverlayEnabled=");
            sb.append(boolValueOf);
            sb.append(", isSlotInitiallyEnabled=");
            sb.append(zZzd);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        return boolValueOf != null ? boolValueOf.booleanValue() : zZzd;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor$PhotoSupportType] */
    private final void zzO(byte[] bArr, UserStyleSetting userStyleSetting) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = LiveWatchFaceEditor.PhotoSupportType.SUPPORT_NONE;
        try {
            BuildersKt__Builders_commonKt.launch$default(this.zzn, null, null, new zziei(this, zzaza.zzc(bArr), userStyleSetting, objectRef, null), 3, null);
        } catch (zzjkj unused) {
            String[] strArr = this.zzl;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Failed to parse LargeCustomValueUserStyleSettingPayload", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
            this.zzI.zzb(objectRef.element);
        }
    }

    private final zzbaq zzP() {
        zzbas zzbasVarZza = zzbas.zza.zza(zzbaq.zzb());
        zzjnk zzjnkVarZzb = zzbasVarZza.zzb();
        ConcurrentHashMap concurrentHashMap = this.zzF;
        if (concurrentHashMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedOptionsMap");
            concurrentHashMap = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(concurrentHashMap.size()));
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            Object key = entry.getKey();
            byte[] bArr = (byte[]) entry.getValue();
            zzjhx zzjhxVar = zzjhx.zzb;
            linkedHashMap.put(key, zzjhx.zzp(bArr, 0, bArr.length));
        }
        zzbasVarZza.zzc(zzjnkVarZzb, linkedHashMap);
        return zzbasVarZza.zza();
    }

    private final zzbaq zzQ() throws zzjkj {
        boolean z;
        ConcurrentHashMap concurrentHashMap;
        byte[] bArrZza;
        zzbpu zzbpuVarZzb;
        String[] strArr = this.zzl;
        int i = 0;
        String str = strArr[0];
        boolean z2 = true;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            for (String str2 : StringsKt.chunked("buildWatchFaceStylePhotos", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.d(strArr[0], sb.toString());
            }
        }
        ConcurrentHashMap concurrentHashMap2 = this.zzF;
        if (concurrentHashMap2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedOptionsMap");
            concurrentHashMap2 = null;
        }
        String str4 = this.zzs;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoLargeCustomValueUserStyleSettingId");
            str4 = null;
        }
        byte[] bArr = (byte[]) concurrentHashMap2.get(str4);
        if (bArr == null) {
            String str5 = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                for (String str6 : StringsKt.chunked("Invalid photo style setting ID, setting style without photos", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str7 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb2.append(str7);
                    sb2.append(" ");
                    sb2.append(str6);
                    Log.d(strArr[0], sb2.toString());
                }
            }
            return zzP();
        }
        zzaza zzazaVarZzc = zzaza.zzc(bArr);
        Intrinsics.checkNotNullExpressionValue(zzazaVarZzc, "parseFrom(...)");
        List list = this.zzu;
        ArrayList values = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (true) {
            z = z2;
            if (!it.hasNext()) {
                break;
            }
            zzhyu zzhyuVar = (zzhyu) it.next();
            zzbal builder = zzbam.zza();
            Intrinsics.checkNotNullParameter(builder, "builder");
            String value = zzhyuVar.zza();
            Intrinsics.checkNotNullParameter(value, "value");
            builder.zza(value);
            zzjjo zzjjoVarZzR = builder.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            values.add((zzbam) zzjjoVarZzR);
            z2 = z ? 1 : 0;
        }
        ConcurrentHashMap concurrentHashMap3 = this.zzF;
        if (concurrentHashMap3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedOptionsMap");
            concurrentHashMap3 = null;
        }
        String str8 = this.zzs;
        if (str8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoLargeCustomValueUserStyleSettingId");
            str8 = null;
        }
        zzayz builder2 = zzaza.zzd();
        Intrinsics.checkNotNullParameter(builder2, "builder");
        zzazu zzazuVarZzb = zzazaVarZzc.zzb();
        Intrinsics.checkNotNullExpressionValue(zzazuVarZzb, "getPhotoSetting(...)");
        zzazt builder3 = (zzazt) zzazuVarZzb.zzas();
        Intrinsics.checkNotNullParameter(builder3, "builder");
        if (this.zzr) {
            Intrinsics.checkNotNullParameter(zzazw.zza(builder3), "<this>");
            builder3.zzc();
            Intrinsics.checkNotNullParameter(zzazw.zza(builder3), "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            builder3.zzb(values);
            String str9 = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str9, 3) : Log.isLoggable(str9, 4)) {
                for (String str10 : StringsKt.chunked("Entered photo config screen, retrieving first preview if present", (4063 - strArr[z ? 1 : 0].length()) - strArr[0].length())) {
                    String str11 = strArr[z ? 1 : 0];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                    sb3.append(str11);
                    sb3.append(" ");
                    sb3.append(str10);
                    Log.d(strArr[0], sb3.toString());
                }
            }
            zzhyu zzhyuVar2 = (zzhyu) CollectionsKt.firstOrNull(this.zzu);
            if (zzhyuVar2 == null || (zzbpuVarZzb = zzhyuVar2.zzb()) == null || (bArrZza = zzbpuVarZzb.zza()) == null) {
                bArrZza = new byte[0];
            }
            zzjhx value2 = zzjhx.zzp(bArrZza, 0, bArrZza.length);
            Intrinsics.checkNotNullExpressionValue(value2, "copyFrom(...)");
            Intrinsics.checkNotNullParameter(value2, "value");
            builder3.zze(value2);
        }
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[z ? 1 : 0].length()) - strArr[0].length();
            zzjhx zzjhxVarZzd = builder3.zzd();
            Intrinsics.checkNotNullExpressionValue(zzjhxVarZzd, "getPreviewImage(...)");
            int iZzc = zzjhxVarZzd.zzc();
            List list2 = this.zzu;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(((zzhyu) it2.next()).zza());
            }
            StringBuilder sb4 = new StringBuilder(String.valueOf(iZzc).length() + 31 + arrayList.toString().length() + 1);
            sb4.append("previewImage.size=");
            sb4.append(iZzc);
            sb4.append(", photosList=");
            sb4.append(arrayList);
            sb4.append(" ");
            for (String str12 : StringsKt.chunked(sb4.toString(), length)) {
                String str13 = strArr[z ? 1 : 0];
                int i2 = i;
                StringBuilder sb5 = new StringBuilder(String.valueOf(str13).length() + 1 + String.valueOf(str12).length());
                sb5.append(str13);
                sb5.append(" ");
                sb5.append(str12);
                Log.d(strArr[i2], sb5.toString());
                i = i2;
            }
        }
        int i3 = i;
        zzjjo zzjjoVarZzR2 = builder3.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR2, "build(...)");
        zzazu value3 = (zzazu) zzjjoVarZzR2;
        Intrinsics.checkNotNullParameter(value3, "value");
        builder2.zza(value3);
        zzjjo zzjjoVarZzR3 = builder2.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR3, "build(...)");
        concurrentHashMap3.put(str8, ((zzaza) zzjjoVarZzR3).zzah());
        zzbas zzbasVarZza = zzbas.zza.zza(zzbaq.zzb());
        zzjnk zzjnkVarZzb = zzbasVarZza.zzb();
        ConcurrentHashMap concurrentHashMap4 = this.zzF;
        if (concurrentHashMap4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedOptionsMap");
            concurrentHashMap = null;
        } else {
            concurrentHashMap = concurrentHashMap4;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(concurrentHashMap.size()));
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            Object key = entry.getKey();
            byte[] bArr2 = (byte[]) entry.getValue();
            zzjhx zzjhxVar = zzjhx.zzb;
            linkedHashMap.put(key, zzjhx.zzp(bArr2, i3, bArr2.length));
        }
        zzbasVarZza.zzc(zzjnkVarZzb, linkedHashMap);
        return zzbasVarZza.zza();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzR(zzbaq zzbaqVar, List list) {
        if (zzbaqVar == null) {
            String[] strArr = this.zzl;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("Skipping setting watchFaceStyle - watchFaceStyle=null.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[0], sb.toString());
                }
            }
        } else {
            this.zzF = zzS(zzbaqVar);
        }
        synchronized (this.zzx) {
            try {
                if (list == null) {
                    String[] strArr2 = this.zzl;
                    String str4 = strArr2[0];
                    if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                        for (String str5 : StringsKt.chunked("Skipping setting complications - complications=null.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                            String str6 = strArr2[1];
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                            sb2.append(str6);
                            sb2.append(" ");
                            sb2.append(str5);
                            Log.d(strArr2[0], sb2.toString());
                        }
                    }
                } else {
                    List list2 = list;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                    for (Object obj : list2) {
                        linkedHashMap.put(Integer.valueOf(((zzhu) obj).zza().zzc()), obj);
                    }
                    this.zzy = MapsKt.toMutableMap(linkedHashMap);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final ConcurrentHashMap zzS(zzbaq zzbaqVar) {
        Map mapZza = zzbaqVar.zza();
        Intrinsics.checkNotNull(mapZza);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(mapZza.size());
        for (Map.Entry entry : mapZza.entrySet()) {
            concurrentHashMap.put(entry.getKey(), ((zzjhx) entry.getValue()).zzs());
        }
        return concurrentHashMap;
    }

    private final zzaso zzT(LiveWatchFaceEditor.PreviewCompressionType previewCompressionType) {
        int i = zziec.zza[previewCompressionType.ordinal()];
        if (i == 1) {
            return zzaso.SCREENSHOT_COMPRESSION_TYPE_WEBP_LOSSLESS;
        }
        if (i == 2) {
            return zzaso.SCREENSHOT_COMPRESSION_TYPE_WEBP_LOSSY;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void zzU() {
        List list = this.zzu;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzhyu) it.next()).zza());
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzn, null, null, new zziep(this, arrayList, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0227, code lost:
    
        if (r2 != r4) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02b8 A[PHI: r1 r5 r16 r21
  0x02b8: PHI (r1v6 java.lang.String) = (r1v3 java.lang.String), (r1v7 java.lang.String) binds: [B:53:0x020a, B:57:0x022f] A[DONT_GENERATE, DONT_INLINE]
  0x02b8: PHI (r5v10 java.util.List) = (r5v7 java.util.List), (r5v11 java.util.List) binds: [B:53:0x020a, B:57:0x022f] A[DONT_GENERATE, DONT_INLINE]
  0x02b8: PHI (r16v4 char) = (r16v2 char), (r16v5 char) binds: [B:53:0x020a, B:57:0x022f] A[DONT_GENERATE, DONT_INLINE]
  0x02b8: PHI (r21v5 char) = (r21v3 char), (r21v6 char) binds: [B:53:0x020a, B:57:0x022f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzV(List list, String str, Continuation continuation) {
        zzieg zziegVar;
        char c;
        List list2;
        List list3;
        char c2;
        List listEmptyList;
        List list4;
        String str2;
        List list5;
        String[] strArr;
        int i;
        List list6;
        String[] strArr2;
        SuccessOrFailure successOrFailure;
        String str3 = str;
        if (continuation instanceof zzieg) {
            zziegVar = (zzieg) continuation;
            int i2 = zziegVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zziegVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zziegVar = new zzieg(this, continuation);
            }
        }
        Object objZze = zziegVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zziegVar.zze;
        if (i3 == 0) {
            c = 0;
            ResultKt.throwOnFailure(objZze);
            if (this.zzq) {
                zziiv zziivVar = this.zzi;
                String str4 = this.zze;
                int favoriteId = this.zzb.getFavoriteId();
                zziegVar.zza = list;
                zziegVar.zzf = str3;
                zziegVar.zze = 1;
                objZze = zziivVar.zze(str4, favoriteId, zziegVar);
                if (objZze != coroutine_suspended) {
                    list2 = list;
                }
                return coroutine_suspended;
            }
            String[] strArr3 = this.zzl;
            if (Log.isLoggable(strArr3[0], 4)) {
                for (String str5 : StringsKt.chunked("Stop edit: session saved and ended successfully", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str6 = strArr3[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb.append(str6);
                    sb.append(" ");
                    sb.append(str5);
                    Log.i(strArr3[0], sb.toString());
                }
            }
            zzbgf zzbgfVar = this.zzk;
            zzifh zzifhVar = zzifh.zzh;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str7 = String.format("nodeId=%s,favoriteId=%s", Arrays.copyOf(new Object[]{this.zze, Boxing.boxInt(this.zzb.getFavoriteId())}, 2));
            Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
            zzbgfVar.zza(zzifhVar, str3, str7);
            return SuccessOrFailure.SUCCESS;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                list5 = (List) zziegVar.zzb;
                str2 = zziegVar.zzf;
                c = 0;
                list4 = (List) zziegVar.zza;
                ResultKt.throwOnFailure(objZze);
                c2 = 1;
                listEmptyList = (List) objZze;
                list3 = list5;
                str3 = str2;
                list2 = list4;
                strArr = this.zzl;
                if (Log.isLoggable(strArr[c], 4)) {
                    int length = (4063 - strArr[c2].length()) - strArr[c].length();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(list3).length() + 42 + String.valueOf(listEmptyList).length());
                    sb2.append("currentPhotosForFavorite=");
                    sb2.append(list3);
                    sb2.append(", photosToDelete=");
                    sb2.append(listEmptyList);
                    for (String str8 : StringsKt.chunked(sb2.toString(), length)) {
                        String str9 = strArr[c2];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                        sb3.append(str9);
                        sb3.append(" ");
                        sb3.append(str8);
                        Log.i(strArr[c], sb3.toString());
                    }
                }
                if (listEmptyList.isEmpty()) {
                    if (!list2.isEmpty()) {
                    }
                    zzbgf zzbgfVar2 = this.zzk;
                    zzifh zzifhVar2 = zzifh.zzh;
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String str10 = String.format("nodeId=%s,favoriteId=%s", Arrays.copyOf(new Object[]{this.zze, Boxing.boxInt(this.zzb.getFavoriteId())}, 2));
                    Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                    zzbgfVar2.zza(zzifhVar2, str3, str10);
                    return SuccessOrFailure.SUCCESS;
                }
                zziiv zziivVar2 = this.zzi;
                String str11 = this.zze;
                Integer numBoxInt = Boxing.boxInt(this.zzb.getFavoriteId());
                zziegVar.zza = list2;
                zziegVar.zzf = str3;
                zziegVar.zzb = null;
                zziegVar.zze = 3;
                objZze = zziivVar2.zzc(str11, numBoxInt, listEmptyList, zziegVar);
                return coroutine_suspended;
            }
            if (i3 == 3) {
                str3 = zziegVar.zzf;
                list2 = (List) zziegVar.zza;
                ResultKt.throwOnFailure(objZze);
                c2 = 1;
                c = 0;
                SuccessOrFailure successOrFailure2 = (SuccessOrFailure) objZze;
                if (!successOrFailure2.isSuccess()) {
                    String[] strArr4 = this.zzl;
                    if (Log.isLoggable(strArr4[c], 6)) {
                        for (String str12 : StringsKt.chunked("Failure in deleting photos on session committed", (4063 - strArr4[c2].length()) - strArr4[c].length())) {
                            String str13 = strArr4[c2];
                            StringBuilder sb4 = new StringBuilder(String.valueOf(str13).length() + 1 + String.valueOf(str12).length());
                            sb4.append(str13);
                            sb4.append(" ");
                            sb4.append(str12);
                            Log.e(strArr4[c], sb4.toString());
                        }
                    }
                    zzbgf zzbgfVar3 = this.zzk;
                    zzifh zzifhVar3 = zzifh.zzg;
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                    String str14 = String.format("nodeId=%s,favoriteId=%s,error=DeletePhotosResult.%s", Arrays.copyOf(new Object[]{this.zze, Boxing.boxInt(this.zzb.getFavoriteId()), successOrFailure2}, 3));
                    Intrinsics.checkNotNullExpressionValue(str14, "format(...)");
                    zzbgfVar3.zza(zzifhVar3, str3, str14);
                    return SuccessOrFailure.FAILURE;
                }
                if (!list2.isEmpty()) {
                    zziiv zziivVar3 = this.zzi;
                    String str15 = this.zze;
                    int favoriteId2 = this.zzb.getFavoriteId();
                    zziegVar.zza = list2;
                    zziegVar.zzf = str3;
                    zziegVar.zzb = null;
                    i = 4;
                    zziegVar.zze = 4;
                    objZze = zziivVar3.zza(list2, str15, favoriteId2, zziegVar);
                    if (objZze != coroutine_suspended) {
                        list6 = list2;
                        strArr2 = this.zzl;
                        successOrFailure = (SuccessOrFailure) objZze;
                        if (Log.isLoggable(strArr2[c], i)) {
                        }
                        if (!successOrFailure.isSuccess()) {
                        }
                    }
                    return coroutine_suspended;
                }
                zzbgf zzbgfVar22 = this.zzk;
                zzifh zzifhVar22 = zzifh.zzh;
                StringCompanionObject stringCompanionObject22 = StringCompanionObject.INSTANCE;
                String str102 = String.format("nodeId=%s,favoriteId=%s", Arrays.copyOf(new Object[]{this.zze, Boxing.boxInt(this.zzb.getFavoriteId())}, 2));
                Intrinsics.checkNotNullExpressionValue(str102, "format(...)");
                zzbgfVar22.zza(zzifhVar22, str3, str102);
                return SuccessOrFailure.SUCCESS;
            }
            if (i3 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = zziegVar.zzf;
            list6 = (List) zziegVar.zza;
            ResultKt.throwOnFailure(objZze);
            i = 4;
            c2 = 1;
            c = 0;
            strArr2 = this.zzl;
            successOrFailure = (SuccessOrFailure) objZze;
            if (Log.isLoggable(strArr2[c], i)) {
                int length2 = (4063 - strArr2[c2].length()) - strArr2[c].length();
                int size = list6.size();
                StringBuilder sb5 = new StringBuilder(String.valueOf(size).length() + 29);
                sb5.append("Saving ");
                sb5.append(size);
                sb5.append(" photos on end session");
                for (String str16 : StringsKt.chunked(sb5.toString(), length2)) {
                    String str17 = strArr2[c2];
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str17).length() + 1 + String.valueOf(str16).length());
                    sb6.append(str17);
                    sb6.append(" ");
                    sb6.append(str16);
                    Log.i(strArr2[c], sb6.toString());
                }
            }
            if (!successOrFailure.isSuccess()) {
                if (Log.isLoggable(strArr2[c], 6)) {
                    for (String str18 : StringsKt.chunked("Failure in saving photos on session committed", (4063 - strArr2[c2].length()) - strArr2[c].length())) {
                        String str19 = strArr2[c2];
                        StringBuilder sb7 = new StringBuilder(String.valueOf(str19).length() + 1 + String.valueOf(str18).length());
                        sb7.append(str19);
                        sb7.append(" ");
                        sb7.append(str18);
                        Log.e(strArr2[c], sb7.toString());
                    }
                }
                zzbgf zzbgfVar4 = this.zzk;
                zzifh zzifhVar4 = zzifh.zzg;
                StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                String str20 = String.format("nodeId=%s,favoriteId=%s,error=SavePhotosResult.%s", Arrays.copyOf(new Object[]{this.zze, Boxing.boxInt(this.zzb.getFavoriteId()), successOrFailure}, 3));
                Intrinsics.checkNotNullExpressionValue(str20, "format(...)");
                zzbgfVar4.zza(zzifhVar4, str3, str20);
                return SuccessOrFailure.FAILURE;
            }
            zzbgf zzbgfVar222 = this.zzk;
            zzifh zzifhVar222 = zzifh.zzh;
            StringCompanionObject stringCompanionObject222 = StringCompanionObject.INSTANCE;
            String str1022 = String.format("nodeId=%s,favoriteId=%s", Arrays.copyOf(new Object[]{this.zze, Boxing.boxInt(this.zzb.getFavoriteId())}, 2));
            Intrinsics.checkNotNullExpressionValue(str1022, "format(...)");
            zzbgfVar222.zza(zzifhVar222, str3, str1022);
            return SuccessOrFailure.SUCCESS;
        }
        c = 0;
        str3 = zziegVar.zzf;
        list2 = (List) zziegVar.zza;
        ResultKt.throwOnFailure(objZze);
        list3 = (List) objZze;
        if (!this.zzr) {
            c2 = 1;
            listEmptyList = CollectionsKt.emptyList();
            strArr = this.zzl;
            if (Log.isLoggable(strArr[c], 4)) {
            }
            if (listEmptyList.isEmpty()) {
            }
            return coroutine_suspended;
        }
        zziiv zziivVar4 = this.zzi;
        List list7 = this.zzu;
        c2 = 1;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
        Iterator it = list7.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzhyu) it.next()).zza());
        }
        zziegVar.zza = list2;
        zziegVar.zzf = str3;
        zziegVar.zzb = list3;
        zziegVar.zze = 2;
        Object objZzf = zziivVar4.zzf(list3, arrayList, zziegVar);
        if (objZzf != coroutine_suspended) {
            list4 = list2;
            str2 = str3;
            list5 = list3;
            objZze = objZzf;
            listEmptyList = (List) objZze;
            list3 = list5;
            str3 = str2;
            list2 = list4;
            strArr = this.zzl;
            if (Log.isLoggable(strArr[c], 4)) {
            }
            if (listEmptyList.isEmpty()) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzW(Continuation continuation) {
        zzief zziefVar;
        if (continuation instanceof zzief) {
            zziefVar = (zzief) continuation;
            int i = zziefVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziefVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zziefVar = new zzief(this, continuation);
            }
        }
        Object objAwait = zziefVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zziefVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            SingleValueStream<Optional<Drawable>> singleValueStream = this.zzb.getRecyclablePreview().get();
            zziefVar.zzc = 1;
            objAwait = singleValueStream.await(zziefVar);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        Drawable drawable = (Drawable) ((Optional) objAwait).orNull();
        if (drawable != null) {
            zzbgf zzbgfVar = this.zzk;
            zzifh zzifhVar = zzifh.zze;
            zzibs zzibsVar = this.zzf;
            String str = this.zze;
            zziff zziffVar = this.zzb;
            String strZzi = zzibsVar.zzi();
            int favoriteId = zziffVar.getFavoriteId();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 19 + String.valueOf(favoriteId).length() + 25);
            sb.append("nodeId=");
            sb.append(str);
            sb.append(",favoriteId=");
            sb.append(favoriteId);
            sb.append(",method=recyclablePreview");
            zzbgfVar.zza(zzifhVar, strZzi, sb.toString());
            this.zzH.zzb(drawable);
        } else {
            zzbgf zzbgfVar2 = this.zzk;
            zzifh zzifhVar2 = zzifh.zze;
            zzibs zzibsVar2 = this.zzf;
            String str2 = this.zze;
            zziff zziffVar2 = this.zzb;
            String strZzi2 = zzibsVar2.zzi();
            int favoriteId2 = zziffVar2.getFavoriteId();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 19 + String.valueOf(favoriteId2).length() + 32);
            sb2.append("nodeId=");
            sb2.append(str2);
            sb2.append(",favoriteId=");
            sb2.append(favoriteId2);
            sb2.append(",method=requestScreenshotPreview");
            zzbgfVar2.zza(zzifhVar2, strZzi2, sb2.toString());
            zzG("session start");
        }
        return Unit.INSTANCE;
    }

    private final void zzX() {
        List<WatchFaceFlavor> flavors = this.zzb.getFlavors();
        if (!flavors.isEmpty()) {
            this.zzJ.zzb(flavors);
            return;
        }
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("No watch face flavors for watch face.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ zzaty zzr(zzieq zzieqVar, zzidz zzidzVar) {
        zzjhx value;
        zzidz zzidzVar2;
        zzatx builder = zzaty.zzc();
        Intrinsics.checkNotNullParameter(builder, "builder");
        zziff zziffVar = zzieqVar.zzb;
        zzjjr value2 = zzjjr.zze(zziffVar.getFavoriteId());
        Intrinsics.checkNotNullExpressionValue(value2, "of(...)");
        Intrinsics.checkNotNullParameter(value2, "value");
        builder.zza(value2);
        zzjml value3 = zzjml.zze(new ComponentName(zziffVar.getPackageName(), zziffVar.getClassName()).flattenToString());
        Intrinsics.checkNotNullExpressionValue(value3, "of(...)");
        Intrinsics.checkNotNullParameter(value3, "value");
        builder.zzb(value3);
        zzbaq value4 = zzidzVar.zzb();
        Intrinsics.checkNotNullParameter(value4, "value");
        builder.zzc(value4);
        List listZzd = builder.zzd();
        Intrinsics.checkNotNullExpressionValue(listZzd, "getComplicationInfosList(...)");
        zzjnj zzjnjVar = new zzjnj(listZzd);
        List values = zzidzVar.zzc();
        Intrinsics.checkNotNullParameter(zzjnjVar, "<this>");
        Intrinsics.checkNotNullParameter(values, "values");
        builder.zze(values);
        if (zziffVar.zza().contains(zzaqu.zzc.zza())) {
            synchronized (zzieqVar.zzK) {
                zzidzVar2 = zzieqVar.zzM;
            }
            if (zzidzVar2 != null) {
                value = zzjhx.zzb;
                Intrinsics.checkNotNull(value);
            } else {
                value = zzche.zza.zze(zzidzVar.zzd(), zzieqVar.zzw);
            }
        }
        Intrinsics.checkNotNullParameter(value, "value");
        builder.zzf(value);
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzaty) zzjjoVarZzR;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    public final SingleValueStream<Optional<Drawable>> getComplicationHighlight(ComplicationSlot slot, @ColorInt int i, @ColorInt int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int slotId = slot.getSlotId();
            StringBuilder sb = new StringBuilder(String.valueOf(slotId).length() + 43);
            sb.append("Requesting highlight for complication slot ");
            sb.append(slotId);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        zzarr zzarrVarZza = zzarr.zza.zza(zzarp.zza());
        zzarl builder = zzarm.zza();
        Intrinsics.checkNotNullParameter(builder, "builder");
        zzjjr value = zzjjr.zze(slot.getSlotId());
        Intrinsics.checkNotNullExpressionValue(value, "of(...)");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.zza(value);
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzarrVarZza.zzb((zzarm) zzjjoVarZzR);
        return zzH(zzarrVarZza.zza(), i, i2, Integer.valueOf(i3), Integer.valueOf(i4));
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    public final ValueStream<List<ComplicationSlot>> getComplicationSlots() {
        return this.zzB.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    public final ValueStream<LiveWatchFaceEditor.EditingState> getEditingState() {
        return this.zzG.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    public final SingleValueStream<List<WatchFaceFlavor>> getFlavors() {
        return this.zzJ.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    public final SingleValueStream<LiveWatchFaceEditor.PhotoSupportType> getPhotoSupportType() {
        return this.zzI.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    public final ValueStream<Drawable> getPreview() {
        return this.zzH.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    public final SingleValueStream<Optional<Drawable>> getStyleHighlight(UserStyleSetting setting, int i, int i2) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Requesting highlight for style ".concat(String.valueOf(setting.getId())), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzarr zzarrVarZza = zzarr.zza.zza(zzarp.zza());
        zzarn builder = zzaro.zza();
        Intrinsics.checkNotNullParameter(builder, "builder");
        zzjml value = zzjml.zze(setting.getId());
        Intrinsics.checkNotNullExpressionValue(value, "of(...)");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.zza(value);
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzarrVarZza.zzc((zzaro) zzjjoVarZzR);
        return zzH(zzarrVarZza.zza(), i, i2, null, null);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    @GuardedBy("styleCategoriesValueStreamLock")
    public final ValueStream<List<UserStyleSetting>> getUserStyleSettings() {
        return this.zzD.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    public final void removeComplication(ComplicationSlot slot) {
        ComplicationType complicationType;
        Intrinsics.checkNotNullParameter(slot, "slot");
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int slotId = slot.getSlotId();
            StringBuilder sb = new StringBuilder(String.valueOf(slotId).length() + 35);
            sb.append("Remove complication: removing slot ");
            sb.append(slotId);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        synchronized (this.zzx) {
            try {
                Map map = this.zzy;
                if (map == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentComplicationsSelection");
                    map = null;
                }
                Integer numValueOf = Integer.valueOf(slot.getSlotId());
                zzhw zzhwVarZza = zzhw.zza.zza(zzhu.zzd());
                zzjjr zzjjrVarZze = zzjjr.zze(slot.getSlotId());
                Intrinsics.checkNotNullExpressionValue(zzjjrVarZze, "of(...)");
                zzhwVarZza.zzb(zzjjrVarZze);
                complicationType = ComplicationType.TYPE_EMPTY;
                zzjjr zzjjrVarZze2 = zzjjr.zze(complicationType.getZza());
                Intrinsics.checkNotNullExpressionValue(zzjjrVarZze2, "of(...)");
                zzhwVarZza.zzd(zzjjrVarZze2);
                map.put(numValueOf, zzhwVarZza.zza());
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.zzz.put(Integer.valueOf(slot.getSlotId()), new zzidu(slot.getSlotId(), slot.getBounds(), slot.getProviderApps(), new zzidr(null, null, complicationType)));
        zzbpg zzbpgVar = this.zzB;
        Collection collectionValues = this.zzz.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        zzbpgVar.zzb(CollectionsKt.toList(collectionValues));
        zzG("complication removed");
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    public final SingleValueStream<SuccessOrFailure> resumeEditing(String sessionToken, int i, LiveWatchFaceEditor.PreviewCompressionType compressionType, int i2) {
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(compressionType, "compressionType");
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 35);
            sb.append("Resume edit: starting, previewSize=");
            sb.append(i);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        zzbpe zzbpeVar = new zzbpe(null);
        zzaso zzasoVarZzT = zzT(compressionType);
        this.zzw = i2;
        Job.DefaultImpls.cancel$default((Job) this.zzo, (CancellationException) null, 1, (Object) null);
        this.zzo = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        zzI();
        BuildersKt__Builders_commonKt.launch$default(this.zzn, null, null, new zziek(this, zzbpeVar, sessionToken, i, zzasoVarZzT, i2, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    public final void setComplication(ComplicationSlot slot, ComplicationProvider provider) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(provider, "provider");
        ComplicationType complicationType = (ComplicationType) CollectionsKt.firstOrNull((List) provider.getSupportedTypes());
        if (complicationType != null) {
            setComplication(slot, provider, complicationType);
            return;
        }
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 5)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String name = provider.getName();
            int slotId = slot.getSlotId();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 58 + String.valueOf(slotId).length());
            sb.append("Set complication: not set - no type for provider ");
            sb.append(name);
            sb.append(" in slot ");
            sb.append(slotId);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.w(strArr[0], sb2.toString());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    public final void setFlavor(String flavorId) {
        List listZzb;
        Intrinsics.checkNotNullParameter(flavorId, "flavorId");
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Setting watch face with flavorId: ".concat(String.valueOf(flavorId)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzhyt zzhytVarZzb = this.zzb.zzb();
        zzhys zzhysVar = null;
        if (zzhytVarZzb != null && (listZzb = zzhytVarZzb.zzb()) != null) {
            Iterator it = listZzb.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((zzhys) next).zza(), flavorId)) {
                    zzhysVar = next;
                    break;
                }
            }
            zzhysVar = zzhysVar;
        }
        if (zzhysVar == null) {
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str3 : StringsKt.chunked("Cannot set flavor - no flavor associated with flavorId: ".concat(String.valueOf(flavorId)), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str4 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.e(strArr[0], sb2.toString());
                }
                return;
            }
            return;
        }
        zzbaq zzbaqVarZzd = zzhysVar.zzd();
        List listZze = zzhysVar.zze();
        if (zzbaqVarZzd != null || listZze != null) {
            zzR(zzbaqVarZzd, listZze);
            zzG("flavor set");
            return;
        }
        if (Log.isLoggable(strArr[0], 6)) {
            for (String str5 : StringsKt.chunked("Cannot set flavor when style and complication are null.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str6 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb3.append(str6);
                sb3.append(" ");
                sb3.append(str5);
                Log.e(strArr[0], sb3.toString());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0135  */
    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setStyle(UserStyleSetting setting, StyleOption option) {
        ConcurrentHashMap concurrentHashMap;
        Object next;
        StyleOption styleOption;
        Intrinsics.checkNotNullParameter(setting, "setting");
        Intrinsics.checkNotNullParameter(option, "option");
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String displayName = setting.getDisplayName();
            String string = Arrays.toString(option.getZzb());
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            StringBuilder sb = new StringBuilder(String.valueOf(displayName).length() + 32 + String.valueOf(string).length());
            sb.append("Set style: setting ");
            sb.append(displayName);
            sb.append(" - option id ");
            sb.append(string);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        Iterator it = this.zzE.iterator();
        while (true) {
            concurrentHashMap = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((UserStyleSetting) next).getId(), setting.getId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        UserStyleSetting userStyleSetting = (UserStyleSetting) next;
        if (userStyleSetting == null) {
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str3 : StringsKt.chunked("Set style: failed - setting not found", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str4 = strArr[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(str3);
                    Log.w(strArr[0], sb3.toString());
                }
                return;
            }
            return;
        }
        if (setting instanceof BooleanUserStyleSetting) {
            styleOption = option instanceof BooleanStyleOption ? (BooleanStyleOption) option : null;
        } else if (setting instanceof ComplicationsUserStyleSetting) {
            if (option instanceof ComplicationsStyleOption) {
                styleOption = (ComplicationsStyleOption) option;
            }
        } else if (setting instanceof DoubleRangeUserStyleSetting) {
            if (option instanceof DoubleRangeStyleOption) {
                styleOption = (DoubleRangeStyleOption) option;
            }
        } else if (setting instanceof ListUserStyleSetting) {
            if (option instanceof ListStyleOption) {
                styleOption = (ListStyleOption) option;
            }
        } else if (!(setting instanceof LongRangeUserStyleSetting)) {
            if (!(setting instanceof CustomValueUserStyleSetting)) {
                throw new NoWhenBranchMatchedException();
            }
            if (option instanceof CustomValueStyleOption) {
                styleOption = (CustomValueStyleOption) option;
            }
        } else if (option instanceof LongRangeStyleOption) {
            styleOption = (LongRangeStyleOption) option;
        }
        if (styleOption != null) {
            int iIndexOf = this.zzE.indexOf(userStyleSetting);
            this.zzE.remove(iIndexOf);
            this.zzE.add(iIndexOf, zzK(userStyleSetting, option));
            ConcurrentHashMap concurrentHashMap2 = this.zzF;
            if (concurrentHashMap2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedOptionsMap");
            } else {
                concurrentHashMap = concurrentHashMap2;
            }
            concurrentHashMap.put(setting.getId(), option.getZzb());
            synchronized (this.zzC) {
                this.zzD.zzb(zzc(this.zzE));
                Unit unit = Unit.INSTANCE;
            }
            if (((option instanceof zziey) && !((zziey) option).zza().isEmpty()) || (setting instanceof ComplicationsUserStyleSetting)) {
                zzM();
            }
            zzG("style set");
            return;
        }
        if (Log.isLoggable(strArr[0], 5)) {
            int length2 = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb4 = new StringBuilder(String.valueOf(option).length() + 46 + String.valueOf(setting).length());
            sb4.append("Set style: failed - ");
            sb4.append(option);
            sb4.append(" is of the wrong type for ");
            sb4.append(setting);
            for (String str5 : StringsKt.chunked(sb4.toString(), length2)) {
                String str6 = strArr[1];
                StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb5.append(str6);
                sb5.append(" ");
                sb5.append(str5);
                Log.w(strArr[0], sb5.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    public final SingleValueStream<SuccessOrFailure> startEditing(int i, LiveWatchFaceEditor.PreviewCompressionType compressionType, int i2) {
        Intrinsics.checkNotNullParameter(compressionType, "compressionType");
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 34);
            sb.append("Start edit: starting, previewSize=");
            sb.append(i);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        zzbgf zzbgfVar = this.zzk;
        zzifh zzifhVar = zzifh.zza;
        zzibs zzibsVar = this.zzf;
        String str3 = this.zze;
        zziff zziffVar = this.zzb;
        String strZzi = zzibsVar.zzi();
        int favoriteId = zziffVar.getFavoriteId();
        StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 19 + String.valueOf(favoriteId).length());
        sb3.append("nodeId=");
        sb3.append(str3);
        sb3.append(",favoriteId=");
        sb3.append(favoriteId);
        zzbgfVar.zza(zzifhVar, strZzi, sb3.toString());
        zzbpe zzbpeVar = new zzbpe(null);
        zzaso zzasoVarZzT = zzT(compressionType);
        this.zzw = i2;
        zzX();
        Job.DefaultImpls.cancel$default((Job) this.zzo, (CancellationException) null, 1, (Object) null);
        this.zzo = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        zzI();
        BuildersKt__Builders_commonKt.launch$default(this.zzn, null, null, new zziem(this, zzbpeVar, i, zzasoVarZzT, i2, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    public final SingleValueStream<SuccessOrFailure> stopEditing(boolean z) {
        String[] strArr = this.zzl;
        String strZzi = this.zzf.zzi();
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 26);
            sb.append("Stop edit: stopping, save=");
            sb.append(z);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        zzbgf zzbgfVar = this.zzk;
        zzifh zzifhVar = zzifh.zzf;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = this.zze;
        zziff zziffVar = this.zzb;
        String str4 = String.format("nodeId=%s,favoriteId=%s", Arrays.copyOf(new Object[]{str3, Integer.valueOf(zziffVar.getFavoriteId())}, 2));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        zzbgfVar.zza(zzifhVar, strZzi, str4);
        CompletableJob completableJob = this.zzo;
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzn, null, null, new zzieo(z, this, completableJob, strZzi, zzbpeVar, null), 3, null);
        zziffVar.zzc(null);
        return zzbpeVar.zzc();
    }

    public final Integer zza() {
        return this.zzt;
    }

    public final void zzb(List newPhotosList) {
        Intrinsics.checkNotNullParameter(newPhotosList, "newPhotosList");
        this.zzr = true;
        this.zzu = newPhotosList;
        zzU();
        zzG("photo list set");
    }

    @VisibleForTesting
    public final List zzc(List currentUserStyleSettingsList) {
        Intrinsics.checkNotNullParameter(currentUserStyleSettingsList, "currentUserStyleSettingsList");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        List<UserStyleSetting> list = currentUserStyleSettingsList;
        for (UserStyleSetting userStyleSetting : list) {
            if (userStyleSetting instanceof ListUserStyleSetting) {
                ListUserStyleSetting listUserStyleSetting = (ListUserStyleSetting) userStyleSetting;
                for (ListStyleOption listStyleOption : listUserStyleSetting.getOptions()) {
                    if (Arrays.equals(listStyleOption.getZzb(), listUserStyleSetting.getCurrentOption().getZzb())) {
                        Intrinsics.checkNotNull(listStyleOption, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.editor.styles.impl.ListStyleOptionImpl");
                        linkedHashSet.addAll(((zziey) listStyleOption).zza());
                    } else {
                        Intrinsics.checkNotNull(listStyleOption, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.editor.styles.impl.ListStyleOptionImpl");
                        linkedHashSet2.addAll(((zziey) listStyleOption).zza());
                    }
                }
            }
        }
        linkedHashSet2.removeAll(linkedHashSet);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (!linkedHashSet2.contains(Integer.valueOf(i))) {
                arrayList.add(obj);
            }
            i = i2;
        }
        return arrayList;
    }

    @VisibleForTesting
    public final zzbaq zzd() {
        return this.zzq ? zzQ() : zzP();
    }

    @VisibleForTesting
    public final List zze() {
        List list;
        synchronized (this.zzx) {
            try {
                Map map = this.zzy;
                if (map == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentComplicationsSelection");
                    map = null;
                }
                list = CollectionsKt.toList(map.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return list;
    }

    @VisibleForTesting
    public final List zzf() {
        zzaum zzaumVar;
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("buildPhotoListForEndSessionRequest", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        if (!this.zzq) {
            return CollectionsKt.emptyList();
        }
        List<zzhyu> list = this.zzu;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (zzhyu zzhyuVar : list) {
            Pair pair = TuplesKt.to(zzhyuVar.zza(), zzhyuVar.zzb().zza());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        List<String> list2 = this.zzv;
        ArrayList arrayList = new ArrayList();
        for (String value : list2) {
            byte[] bArr = (byte[]) linkedHashMap.get(value);
            if (bArr != null) {
                zzaul builder = zzaum.zzc();
                Intrinsics.checkNotNullParameter(builder, "builder");
                Intrinsics.checkNotNullParameter(value, "value");
                builder.zza(value);
                zzjhx value2 = zzjhx.zzp(bArr, 0, bArr.length);
                Intrinsics.checkNotNullExpressionValue(value2, "copyFrom(...)");
                Intrinsics.checkNotNullParameter(value2, "value");
                builder.zzb(value2);
                zzjjo zzjjoVarZzR = builder.zzR();
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                zzaumVar = (zzaum) zzjjoVarZzR;
            } else {
                zzaumVar = null;
            }
            if (zzaumVar != null) {
                arrayList.add(zzaumVar);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor
    public final void setComplication(ComplicationSlot slot, ComplicationProvider provider, ComplicationType type) {
        Map map;
        Object next;
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(type, "type");
        String[] strArr = this.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int slotId = slot.getSlotId();
            String name = provider.getName();
            StringBuilder sb = new StringBuilder(String.valueOf(slotId).length() + 43 + String.valueOf(name).length() + 7 + String.valueOf(type).length());
            sb.append("Set complication: setting slot ");
            sb.append(slotId);
            sb.append(" - provider=");
            sb.append(name);
            sb.append(", type=");
            sb.append(type);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        Iterator it = this.zzh.iterator();
        loop1: while (true) {
            map = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            List listZzd = ((zzidw) next).zzd();
            if (!(listZzd instanceof Collection) || !listZzd.isEmpty()) {
                Iterator it2 = listZzd.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(((zzidv) it2.next()).zza(), provider.getComponentName())) {
                        break loop1;
                    }
                }
            }
        }
        zzidw zzidwVar = (zzidw) next;
        if (zzidwVar == null) {
            if (Log.isLoggable(strArr[0], 6)) {
                int length2 = (4063 - strArr[1].length()) - strArr[0].length();
                String componentName = provider.getComponentName();
                StringBuilder sb3 = new StringBuilder(String.valueOf(componentName).length() + 86);
                sb3.append("Set complication: failed - could not find provider app for ");
                sb3.append(componentName);
                sb3.append(". This should never happen.");
                for (String str3 : StringsKt.chunked(sb3.toString(), length2)) {
                    String str4 = strArr[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb4.append(str4);
                    sb4.append(" ");
                    sb4.append(str3);
                    Log.e(strArr[0], sb4.toString());
                }
                return;
            }
            return;
        }
        synchronized (this.zzx) {
            try {
                Map map2 = this.zzy;
                if (map2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentComplicationsSelection");
                } else {
                    map = map2;
                }
                Integer numValueOf = Integer.valueOf(slot.getSlotId());
                zzhw zzhwVarZza = zzhw.zza.zza(zzhu.zzd());
                zzjjr zzjjrVarZze = zzjjr.zze(slot.getSlotId());
                Intrinsics.checkNotNullExpressionValue(zzjjrVarZze, "of(...)");
                zzhwVarZza.zzb(zzjjrVarZze);
                zzjjr zzjjrVarZze2 = zzjjr.zze(type.getZza());
                Intrinsics.checkNotNullExpressionValue(zzjjrVarZze2, "of(...)");
                zzhwVarZza.zzd(zzjjrVarZze2);
                zzjml zzjmlVarZze = zzjml.zze(provider.getComponentName());
                Intrinsics.checkNotNullExpressionValue(zzjmlVarZze, "of(...)");
                zzhwVarZza.zzc(zzjmlVarZze);
                map.put(numValueOf, zzhwVarZza.zza());
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.zzz.put(Integer.valueOf(slot.getSlotId()), new zzidu(slot.getSlotId(), slot.getBounds(), slot.getProviderApps(), new zzidr(zzier.zza(zzidwVar, this.zzb), provider, type)));
        zzbpg zzbpgVar = this.zzB;
        Collection collectionValues = this.zzz.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        zzbpgVar.zzb(CollectionsKt.toList(collectionValues));
        zzG("complication set");
    }
}
