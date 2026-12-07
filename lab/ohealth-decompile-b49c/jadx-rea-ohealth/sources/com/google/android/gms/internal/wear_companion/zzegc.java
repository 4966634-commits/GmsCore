package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import androidx.core.content.res.ResourcesCompat;
import androidx.media3.common.C;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.session.CommandButton;
import androidx.media3.session.MediaController;
import androidx.media3.session.SessionCommand;
import androidx.media3.session.SessionResult;
import com.google.common.collect.ImmutableList;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* loaded from: classes3.dex */
public final class zzegc implements zzejq {
    private static final long zzA;
    public static final zzefa zza = new zzefa(null);
    private static final String zzz;
    private final zzbhg zzB;
    private final String zzb;
    private final String zzc;
    private final MediaController zzd;
    private final zzeld zze;
    private final boolean zzf;
    private final CoroutineDispatcher zzg;
    private final Context zzh;
    private final zzeec zzi;
    private final zzejt zzj;
    private final zzekj zzk;
    private final zzehd zzl;
    private final CoroutineScope zzm;
    private final SharedFlow zzn;
    private final Flow zzo;
    private final String zzp;
    private final zzeez zzq;
    private final zzeez zzr;
    private final zzeej zzs;
    private final Lazy zzt;
    private final zzefp zzu;
    private final zzeej zzv;
    private zzjmq zzw;
    private zzjmq zzx;
    private final zzjmq zzy;

    static {
        String strZzb = zzbne.zzb("ControllerWrapper");
        zzbni.zzb(strZzb);
        zzz = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        zzA = DurationKt.toDuration(1, DurationUnit.SECONDS);
    }

    public /* synthetic */ zzegc(String str, String str2, MediaController mediaController, zzeld zzeldVar, boolean z, Flow flow, CoroutineDispatcher coroutineDispatcher, Context context, zzeec zzeecVar, zzejt zzejtVar, zzbhg zzbhgVar, zzekj zzekjVar, zzehd zzehdVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, mediaController, zzeldVar, z, flow, coroutineDispatcher, context, zzeecVar, zzejtVar, zzbhgVar, zzekjVar, zzehdVar);
    }

    public static final /* synthetic */ Object zzB(zzegc zzegcVar, int i, String str, Continuation continuation) {
        if (i == 0) {
            return null;
        }
        return zzegcVar.zzv.zza(i, new zzefn(zzegcVar, i, str, null), continuation);
    }

    private final Object zzM(Continuation continuation) {
        Integer numZzd = ((zzekh) this.zzk.zza().getValue()).zzd(this.zzb, this.zze);
        if (numZzd == null) {
            return null;
        }
        int iIntValue = numZzd.intValue();
        Object objZza = this.zzs.zza(iIntValue, new zzefo(this, iIntValue, null), continuation);
        return objZza == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZza : (zzedv) objZza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Drawable zzN(int i) {
        try {
            return ResourcesCompat.getDrawable(this.zzh.getPackageManager().getResourcesForApplication(this.zzb), i, null);
        } catch (PackageManager.NameNotFoundException e) {
            String str = zzz;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Unable to load resources for package ".concat(String.valueOf(this.zzb)), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), e);
                }
            }
            return null;
        } catch (Resources.NotFoundException e2) {
            String str2 = zzz;
            if (Log.isLoggable(str2, 5)) {
                String str3 = this.zzb;
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 37 + String.valueOf(str3).length());
                sb.append("Unable to load resource ");
                sb.append(i);
                sb.append(" for package ");
                sb.append(str3);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next(), e2);
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap zzO(Bitmap bitmap) {
        int iRoundToInt = MathKt.roundToInt(bitmap.getWidth() * 0.16666667f);
        int iRoundToInt2 = MathKt.roundToInt(bitmap.getHeight() * 0.16666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, iRoundToInt, iRoundToInt2, bitmap.getWidth() - (iRoundToInt + iRoundToInt), bitmap.getHeight() - (iRoundToInt2 + iRoundToInt2));
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zztk zzP(zzegc zzegcVar) {
        try {
            List listZza = zzegcVar.zzj.zza(zzegcVar.zzb);
            zztj builder = zztk.zzb();
            Intrinsics.checkNotNullParameter(builder, "builder");
            List listZza2 = builder.zza();
            Intrinsics.checkNotNullExpressionValue(listZza2, "getCertificateDigestsList(...)");
            zzjnj zzjnjVar = new zzjnj(listZza2);
            List<byte[]> list = listZza;
            ArrayList values = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (byte[] bArr : list) {
                zzjhx zzjhxVar = zzjhx.zzb;
                values.add(zzjhx.zzp(bArr, 0, bArr.length));
            }
            Intrinsics.checkNotNullParameter(zzjnjVar, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            builder.zzb(values);
            zzjjo zzjjoVarZzR = builder.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            return (zztk) zzjjoVarZzR;
        } catch (PackageManager.NameNotFoundException e) {
            String str = zzz;
            if (!Log.isLoggable(str, 6)) {
                return null;
            }
            Iterator<String> it = StringsKt.chunked("Unable to load certificate history for ".concat(String.valueOf(zzegcVar.zzb)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next(), e);
            }
            return null;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final zzehy zzK() {
        Player.Commands availableCommands = this.zzd.getAvailableCommands();
        return new zzehy(Boolean.valueOf(availableCommands.contains(1)), Boolean.valueOf(availableCommands.contains(5)), Boolean.valueOf(availableCommands.contains(6)), Boolean.valueOf(availableCommands.contains(7)), Boolean.valueOf(availableCommands.contains(8)), Boolean.valueOf(availableCommands.contains(9)), Boolean.valueOf(availableCommands.contains(11)), Boolean.valueOf(availableCommands.contains(12)), Boolean.valueOf(availableCommands.containsAny(25, 33)), Boolean.valueOf(availableCommands.containsAny(26, 34)));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final /* synthetic */ zzehs zzL() {
        return new zzehs(this.zzw, this.zzx, this.zzy);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final String zzb() {
        return this.zzc;
    }

    public final MediaController zzc() {
        return this.zzd;
    }

    public final Flow zzd() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final String zze() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Object zzf(Continuation continuation) {
        return this.zzq.zza(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzejq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzg(Continuation continuation) {
        zzefm zzefmVar;
        if (continuation instanceof zzefm) {
            zzefmVar = (zzefm) continuation;
            int i = zzefmVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzefmVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzefmVar = new zzefm(this, continuation);
            }
        }
        Object objZzM = zzefmVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzefmVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzM);
            zzefmVar.zzc = 1;
            objZzM = zzM(zzefmVar);
            if (objZzM != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzM);
            return objZzM;
        }
        ResultKt.throwOnFailure(objZzM);
        zzedv zzedvVar = (zzedv) objZzM;
        if (zzedvVar != null) {
            return zzedvVar;
        }
        zzeez zzeezVar = this.zzr;
        zzefmVar.zzc = 2;
        Object objZza = zzeezVar.zza(zzefmVar);
        return objZza == coroutine_suspended ? coroutine_suspended : objZza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final zztk zzh() {
        return (zztk) this.zzt.getValue();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final zzub zzi() {
        MediaController mediaController = this.zzd;
        if (!mediaController.isCommandAvailable(23)) {
            return null;
        }
        DeviceInfo deviceInfo = mediaController.getDeviceInfo();
        Intrinsics.checkNotNullExpressionValue(deviceInfo, "getDeviceInfo(...)");
        zzua builder = zzub.zza();
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.zza(deviceInfo.minVolume);
        builder.zzb(deviceInfo.maxVolume);
        builder.zzc(mediaController.getDeviceVolume());
        builder.zzd(mediaController.isDeviceMuted());
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzub) zzjjoVarZzR;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Boolean zzj() {
        return Boolean.valueOf(this.zzd.getPlayWhenReady());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final zzwr zzk() {
        int playbackState = this.zzd.getPlaybackState();
        return playbackState != 1 ? playbackState != 2 ? playbackState != 3 ? playbackState != 4 ? zzwr.STATE_UNSPECIFIED : zzwr.STATE_ENDED : zzwr.STATE_READY : zzwr.STATE_BUFFERING : zzwr.STATE_IDLE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final zzwo zzl() {
        zzjiq value;
        MediaController mediaController = this.zzd;
        if (!mediaController.isCommandAvailable(16)) {
            return null;
        }
        Long lValueOf = Long.valueOf(mediaController.getCurrentPosition());
        if (lValueOf.longValue() == C.TIME_UNSET) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return null;
        }
        long jLongValue = lValueOf.longValue();
        zzwn builder = zzwo.zzc();
        Intrinsics.checkNotNullParameter(builder, "builder");
        Duration.Companion companion = Duration.INSTANCE;
        if (zzjns.zza(Duration.m6227getInWholeSecondsimpl(DurationKt.toDuration(jLongValue, DurationUnit.MILLISECONDS)), 0)) {
            value = zzjns.zzc(jLongValue);
            Intrinsics.checkNotNull(value);
        } else {
            value = zzjns.zzc;
            Intrinsics.checkNotNull(value);
        }
        Intrinsics.checkNotNullParameter(value, "value");
        builder.zza(value);
        zzjmq value2 = zzjnu.zzb(Instant.now().toEpochMilli());
        Intrinsics.checkNotNullExpressionValue(value2, "fromMillis(...)");
        Intrinsics.checkNotNullParameter(value2, "value");
        builder.zzb(value2);
        zzjjo zzjjoVarZzR = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzwo) zzjjoVarZzR;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Float zzm() {
        return Float.valueOf(this.zzd.getPlaybackParameters().speed);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final zzwu zzn() {
        int i = this.zzd.getDeviceInfo().playbackType;
        return i != 0 ? i != 1 ? zzwu.PLAYBACK_TYPE_UNSPECIFIED : zzwu.PLAYBACK_TYPE_REMOTE : zzwu.PLAYBACK_TYPE_LOCAL;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Integer zzo() {
        MediaController mediaController = this.zzd;
        if (mediaController.isCommandAvailable(17)) {
            return Integer.valueOf(mediaController.getCurrentMediaItemIndex());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    @Override // com.google.android.gms.internal.wear_companion.zzejq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzejp zzp() {
        Long lValueOf;
        MediaController mediaController = this.zzd;
        Duration durationM6211boximpl = null;
        if (!mediaController.isCommandAvailable(18)) {
            return null;
        }
        MediaItem currentMediaItem = mediaController.isCommandAvailable(16) ? mediaController.getCurrentMediaItem() : null;
        if (mediaController.isCommandAvailable(16)) {
            lValueOf = Long.valueOf(mediaController.getDuration());
            long jLongValue = lValueOf.longValue();
            if (jLongValue == C.TIME_UNSET || jLongValue <= 0) {
                lValueOf = null;
            }
        }
        zzefp zzefpVar = this.zzu;
        MediaMetadata mediaMetadata = mediaController.getMediaMetadata();
        Intrinsics.checkNotNullExpressionValue(mediaMetadata, "getMediaMetadata(...)");
        MediaItem.RequestMetadata requestMetadata = currentMediaItem != null ? currentMediaItem.requestMetadata : null;
        zzeee zzeeeVar = new zzeee(mediaController.getMediaMetadata().artworkData, mediaController.getMediaMetadata().artworkUri);
        if (lValueOf != null) {
            Duration.Companion companion = Duration.INSTANCE;
            durationM6211boximpl = Duration.m6211boximpl(DurationKt.toDuration(lValueOf.longValue(), DurationUnit.MILLISECONDS));
        }
        return zzefpVar.zza(mediaMetadata, requestMetadata, zzeeeVar, durationM6211boximpl);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final List zzq() {
        MediaController mediaController = this.zzd;
        if (!mediaController.isCommandAvailable(17)) {
            return null;
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        Timeline currentTimeline = mediaController.getCurrentTimeline();
        Intrinsics.checkNotNullExpressionValue(currentTimeline, "getCurrentTimeline(...)");
        Timeline.Window window = new Timeline.Window();
        int windowCount = currentTimeline.getWindowCount();
        for (int i = 0; i < windowCount; i++) {
            currentTimeline.getWindow(i, window);
            listCreateListBuilder.add(new zzefv(window, this));
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final List zzr() {
        ImmutableList<CommandButton> customLayout = this.zzd.getCustomLayout();
        Intrinsics.checkNotNullExpressionValue(customLayout, "getCustomLayout(...)");
        ArrayList arrayList = new ArrayList();
        for (CommandButton commandButton : customLayout) {
            SessionCommand sessionCommand = commandButton.sessionCommand;
            if (sessionCommand != null && sessionCommand.commandCode == 0) {
                arrayList.add(commandButton);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new zzeff((CommandButton) it.next(), this));
        }
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x020a, code lost:
    
        if (r0 != r7) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0254, code lost:
    
        if (r0 != r7) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x006a, code lost:
    
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x006a, code lost:
    
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0126 -> B:48:0x0127). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x020e -> B:19:0x006a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0258 -> B:19:0x006a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzs(zzyd zzydVar, Continuation continuation) {
        zzefg zzefgVar;
        Iterator it;
        zzefg zzefgVar2;
        SessionCommand sessionCommand;
        if (continuation instanceof zzefg) {
            zzefgVar = (zzefg) continuation;
            int i = zzefgVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzefgVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzefgVar = new zzefg(this, continuation);
            }
        }
        Object objM6363withTimeoutOrNullKLykuaI = zzefgVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzefgVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            it = zzydVar.zzb().iterator();
            zzefgVar2 = zzefgVar;
            while (it.hasNext()) {
            }
            return Unit.INSTANCE;
        }
        if (i2 == 1) {
            Iterator it2 = (Iterator) zzefgVar.zza;
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            zzefgVar2 = zzefgVar;
            it = it2;
            if (((Player.Events) objM6363withTimeoutOrNullKLykuaI) == null) {
                String str = zzz;
                if (Log.isLoggable(str, 5)) {
                    Iterator<String> it3 = StringsKt.chunked("Timed out while waiting for command result.", 4064 - str.length()).iterator();
                    while (it3.hasNext()) {
                        Log.w(str, it3.next());
                    }
                    Unit unit = Unit.INSTANCE;
                } else {
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            while (it.hasNext()) {
            }
            return Unit.INSTANCE;
        }
        if (i2 == 2) {
            Iterator it4 = (Iterator) zzefgVar.zza;
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            zzefgVar2 = zzefgVar;
            it = it4;
            if (((Player.Events) objM6363withTimeoutOrNullKLykuaI) == null) {
                String str2 = zzz;
                if (Log.isLoggable(str2, 5)) {
                    Iterator<String> it5 = StringsKt.chunked("Timed out while waiting for command result.", 4064 - str2.length()).iterator();
                    while (it5.hasNext()) {
                        Log.w(str2, it5.next());
                    }
                    Unit unit3 = Unit.INSTANCE;
                } else {
                    Unit unit32 = Unit.INSTANCE;
                }
            }
            while (it.hasNext()) {
            }
            return Unit.INSTANCE;
        }
        if (i2 != 3) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        zzvl zzvlVar = zzefgVar.zze;
        Iterator it6 = (Iterator) zzefgVar.zza;
        ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
        zzefgVar2 = zzefgVar;
        it = it6;
        SessionResult sessionResult = (SessionResult) objM6363withTimeoutOrNullKLykuaI;
        String str3 = zzz;
        if (Log.isLoggable(str3, 4)) {
            String strZza = zzvlVar.zze().zza();
            StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 37 + String.valueOf(sessionResult).length());
            sb.append("Custom action ");
            sb.append(strZza);
            sb.append(" completed with status ");
            sb.append(sessionResult);
            Iterator<String> it7 = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
            while (it7.hasNext()) {
                Log.i(str3, it7.next());
            }
        }
        while (it.hasNext()) {
            zzvl zzvlVar2 = (zzvl) it.next();
            int iZzi = zzvlVar2.zzi();
            int[] iArr = zzefd.zza;
            int i3 = iZzi - 1;
            if (iZzi == 0) {
                throw null;
            }
            switch (iArr[i3]) {
                case 1:
                    this.zzd.setPlayWhenReady(zzvlVar2.zza().zza());
                case 2:
                    this.zzd.seekToNextMediaItem();
                    if (!this.zzf) {
                        long j = zzA;
                        zzefi zzefiVar = new zzefi(this, null);
                        zzefgVar2.zza = it;
                        zzefgVar2.zze = null;
                        zzefgVar2.zzd = 1;
                        objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzefiVar, zzefgVar2);
                        break;
                    }
                case 3:
                    this.zzd.seekToPreviousMediaItem();
                    if (!this.zzf) {
                        long j2 = zzA;
                        zzefk zzefkVar = new zzefk(this, null);
                        zzefgVar2.zza = it;
                        zzefgVar2.zze = null;
                        zzefgVar2.zzd = 2;
                        objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j2, zzefkVar, zzefgVar2);
                        break;
                    }
                case 4:
                    MediaController mediaController = this.zzd;
                    zzjiq zzjiqVarZza = zzvlVar2.zzb().zza();
                    Intrinsics.checkNotNullExpressionValue(zzjiqVarZza, "getPosition(...)");
                    Duration.Companion companion = Duration.INSTANCE;
                    mediaController.seekTo(Duration.m6224getInWholeMillisecondsimpl(Duration.m6242plusLRDsOJo(DurationKt.toDuration(zzjiqVarZza.zzc(), DurationUnit.SECONDS), DurationKt.toDuration(zzjiqVarZza.zzd(), DurationUnit.NANOSECONDS))));
                case 5:
                    this.zzd.seekForward();
                case 6:
                    this.zzd.seekBack();
                case 7:
                    this.zzd.setDeviceMuted(zzvlVar2.zzd().zza(), 1);
                case 8:
                    this.zzd.setDeviceVolume(zzvlVar2.zzc().zza(), 1);
                case 9:
                    this.zzd.increaseDeviceVolume(1);
                case 10:
                    this.zzd.decreaseDeviceVolume(1);
                case 11:
                    ImmutableList<CommandButton> customLayout = this.zzd.getCustomLayout();
                    Intrinsics.checkNotNullExpressionValue(customLayout, "getCustomLayout(...)");
                    Iterator<CommandButton> it8 = customLayout.iterator();
                    while (true) {
                        if (it8.hasNext()) {
                            sessionCommand = it8.next().sessionCommand;
                            if (sessionCommand == null || !Intrinsics.areEqual(sessionCommand.customAction, zzvlVar2.zze().zza())) {
                                sessionCommand = null;
                            }
                            if (sessionCommand != null) {
                            }
                        } else {
                            sessionCommand = null;
                        }
                    }
                    zzeel zzeelVar = zzeel.zza;
                    zzvh zzvhVarZzb = zzvlVar2.zze().zzb();
                    Intrinsics.checkNotNullExpressionValue(zzvhVarZzb, "getExtras(...)");
                    Bundle bundleZza = zzeelVar.zza(zzvhVarZzb);
                    Duration.Companion companion2 = Duration.INSTANCE;
                    long duration = DurationKt.toDuration(5, DurationUnit.SECONDS);
                    zzefl zzeflVar = new zzefl(sessionCommand, this, bundleZza, zzvlVar2, null);
                    zzefgVar2.zza = it;
                    zzefgVar2.zze = zzvlVar2;
                    zzefgVar2.zzd = 3;
                    objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(duration, zzeflVar, zzefgVar2);
                    if (objM6363withTimeoutOrNullKLykuaI != coroutine_suspended) {
                        zzvlVar = zzvlVar2;
                        SessionResult sessionResult2 = (SessionResult) objM6363withTimeoutOrNullKLykuaI;
                        String str32 = zzz;
                        if (Log.isLoggable(str32, 4)) {
                        }
                        while (it.hasNext()) {
                        }
                    }
                    return coroutine_suspended;
                case 12:
                    this.zzd.seekTo(zzvlVar2.zzg().zza(), 0L);
                case 13:
                    String str4 = zzz;
                    if (Log.isLoggable(str4, 5)) {
                        Iterator<String> it9 = StringsKt.chunked("Received command with no command option set", 4064 - str4.length()).iterator();
                        while (it9.hasNext()) {
                            Log.w(str4, it9.next());
                        }
                    }
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Boolean zzt() {
        return Boolean.valueOf(this.zzd.getSessionExtras().getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Boolean zzu() {
        return Boolean.valueOf(this.zzd.getSessionExtras().getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Boolean zzv() {
        return Boolean.valueOf(((zzekh) this.zzk.zza().getValue()).zzc(this.zzb, this.zze));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final zzvh zzw() {
        Bundle bundle = this.zzd.getSessionExtras().getBundle("wear_media_bundle");
        if (bundle != null) {
            return zzeel.zza.zzb(bundle);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final List zzx() {
        return this.zzl.zzb();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejq
    public final Boolean zzy() {
        return Boolean.valueOf(this.zzd.isPlaying());
    }

    public final void zzz() {
        String str = this.zzb;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 38);
        sb.append("ControllerWrapper#release called for ");
        sb.append(str);
        sb.append(".");
        CoroutineScopeKt.cancel(this.zzm, new CancellationException(sb.toString()));
    }

    private zzegc(String str, String str2, MediaController mediaController, zzeld zzeldVar, boolean z, Flow flow, CoroutineDispatcher coroutineDispatcher, Context context, zzeec zzeecVar, zzejt zzejtVar, zzbhg zzbhgVar, zzekj zzekjVar, zzehd zzehdVar) {
        ApplicationInfo applicationInfo;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = mediaController;
        this.zze = zzeldVar;
        this.zzf = z;
        this.zzg = coroutineDispatcher;
        this.zzh = context;
        this.zzi = zzeecVar;
        this.zzj = zzejtVar;
        this.zzB = zzbhgVar;
        this.zzk = zzekjVar;
        this.zzl = zzehdVar;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(coroutineDispatcher);
        this.zzm = CoroutineScope;
        SharedFlow sharedFlowShareIn = FlowKt.shareIn(FlowKt.callbackFlow(new zzefu(this, null)), CoroutineScope, SharingStarted.INSTANCE.getEagerly(), 0);
        this.zzn = sharedFlowShareIn;
        this.zzo = FlowKt.conflate(FlowKt.merge(new zzefy(sharedFlowShareIn), flow, new zzegb(zzehdVar.zza())));
        try {
            applicationInfo = context.getPackageManager().getPackageInfo(str, 0).applicationInfo;
        } catch (PackageManager.NameNotFoundException e) {
            String str3 = zzz;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it = StringsKt.chunked("Unable to load application icon for ".concat(String.valueOf(this.zzb)), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str3, it.next(), e);
                }
            }
        }
        String string = applicationInfo != null ? context.getPackageManager().getApplicationLabel(applicationInfo).toString() : null;
        this.zzp = string;
        this.zzq = new zzeez(new zzefe(this, null));
        this.zzr = new zzeez(new zzefr(this, null));
        this.zzs = new zzeej(1);
        this.zzt = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzefb
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzegc.zzP(this.zza);
            }
        });
        this.zzu = new zzefp(this);
        this.zzv = new zzeej(16);
        zzjmq zzjmqVarZzb = zzjnu.zzb(Instant.now().toEpochMilli());
        Intrinsics.checkNotNullExpressionValue(zzjmqVarZzb, "fromMillis(...)");
        this.zzy = zzjmqVarZzb;
    }
}
