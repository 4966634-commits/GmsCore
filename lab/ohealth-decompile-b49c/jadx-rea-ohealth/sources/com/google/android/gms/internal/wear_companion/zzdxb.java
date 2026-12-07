package com.google.android.gms.internal.wear_companion;

import android.media.Rating;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import com.google.android.gms.wearable.DataMap;
import com.google.android.gms.wearable.MessageEvent;
import com.platform.account.webview.constant.Constants;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzdxb {
    public static final zzdwy zza = new zzdwy(null);
    private static final String zze;
    private final zzeag zzb;
    private final zzbkz zzc;
    private final zzdwk zzd;

    static {
        String strZzb = zzbne.zzb("MediaMessageListener");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzdxb(zzeag tokenBucket, zzbkz messageClientReceiver, zzdwk mediaControlProxy) {
        Intrinsics.checkNotNullParameter(tokenBucket, "tokenBucket");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(mediaControlProxy, "mediaControlProxy");
        this.zzb = tokenBucket;
        this.zzc = messageClientReceiver;
        this.zzd = mediaControlProxy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzd(MessageEvent messageEvent) {
        int i;
        String str = zze;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(messageEvent).length() + 18);
            Objects.toString(messageEvent);
            Iterator<String> it = StringsKt.chunked("onMessageReceived ".concat(String.valueOf(messageEvent)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (Intrinsics.areEqual(messageEvent.getPath(), "/mediacontrols/mediacontrols")) {
            zzrt zzrtVarZza = zzrt.zza(messageEvent.getData());
            String strZzb = zzrtVarZza.zzb();
            Intrinsics.checkNotNullExpressionValue(strZzb, "getCommand(...)");
            if (strZzb.length() > 0) {
                String strZzb2 = zzrtVarZza.zzb();
                if (Intrinsics.areEqual(strZzb2, "seek_forward")) {
                    zzg();
                } else if (Intrinsics.areEqual(strZzb2, "seek_back")) {
                    zzf();
                } else {
                    String strZzb3 = zzrtVarZza.zzb();
                    if (strZzb3 != null) {
                        switch (strZzb3.hashCode()) {
                            case -1273775369:
                                if (!strZzb3.equals("previous")) {
                                    i = 0;
                                    break;
                                } else {
                                    i = 88;
                                    break;
                                }
                            case -630366430:
                                if (strZzb3.equals("togglepause")) {
                                    i = 85;
                                    break;
                                }
                                break;
                            case 3377907:
                                if (strZzb3.equals(Constants.JS_VIP_NEXT_BTN_PRESS)) {
                                    i = 87;
                                    break;
                                }
                                break;
                            case 3443508:
                                if (strZzb3.equals("play")) {
                                    i = 126;
                                    break;
                                }
                                break;
                            case 3540994:
                                if (strZzb3.equals("stop")) {
                                    i = 86;
                                    break;
                                }
                                break;
                            case 106440182:
                                if (strZzb3.equals("pause")) {
                                    i = 127;
                                    break;
                                }
                                break;
                        }
                        zzekp zzekpVarZza = zza();
                        if (zzekpVarZza != null) {
                            zzekpVarZza.zzm(new KeyEvent(0, i));
                            zzekpVarZza.zzm(new KeyEvent(1, i));
                        }
                    }
                }
            }
            if (zzrtVarZza.zzi()) {
                zze(zzrtVarZza.zzj());
            }
            zzrz zzrzVarZzl = zzrtVarZza.zzl();
            Intrinsics.checkNotNullExpressionValue(zzrzVarZzl, "getRating(...)");
            if (zzrzVarZzl != zzrz.RATING_NULL) {
                zzh(zzrzVarZzl);
            }
            int iZzc = zzrtVarZza.zzc();
            if (iZzc == -1 || iZzc == 1) {
                zzi(iZzc);
            }
            if (zzrtVarZza.zzg()) {
                zzj(zzrtVarZza.zzh());
            }
            String strZzd = zzrtVarZza.zzd();
            if (strZzd != null && strZzd.length() != 0) {
                DataMap dataMapFromByteArray = DataMap.fromByteArray(zzrtVarZza.zzk().zza());
                zzk(strZzd, dataMapFromByteArray != null ? dataMapFromByteArray.toBundle() : null);
            }
            if (zzrtVarZza.zze()) {
                zzl(zzrtVarZza.zzf());
            }
            this.zzb.zzc();
        }
    }

    private final void zze(long j) {
        String str = zze;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 24);
            sb.append("seekInCurrentMediaItem: ");
            sb.append(j);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzekp zzekpVarZza = zza();
        if (zzekpVarZza != null) {
            zzekpVarZza.zzp().zzb(j);
        }
    }

    private final void zzf() {
        String str = zze;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("seekBack()", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzekp zzekpVarZza = zza();
        if (zzekpVarZza != null) {
            zzekpVarZza.zzp().zzc();
        }
    }

    private final void zzg() {
        String str = zze;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("seekForward()", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzekp zzekpVarZza = zza();
        if (zzekpVarZza != null) {
            zzekpVarZza.zzp().zzd();
        }
    }

    private final void zzh(zzrz zzrzVar) {
        Rating ratingNewThumbRating;
        int i = zzdwz.zza[zzrzVar.ordinal()];
        if (i == 1) {
            ratingNewThumbRating = Rating.newThumbRating(true);
        } else if (i == 2) {
            ratingNewThumbRating = Rating.newUnratedRating(2);
        } else {
            if (i != 3) {
                new StringBuilder(String.valueOf(zzrzVar).length() + 25);
                zzrzVar.toString();
                throw new IllegalArgumentException("Unexpected rating value: ".concat(String.valueOf(zzrzVar)));
            }
            ratingNewThumbRating = Rating.newThumbRating(false);
        }
        String str = zze;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(ratingNewThumbRating).length() + 11);
            Objects.toString(ratingNewThumbRating);
            Iterator<String> it = StringsKt.chunked("setRating: ".concat(String.valueOf(ratingNewThumbRating)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzekp zzekpVarZza = zza();
        if (zzekpVarZza != null) {
            zzelb zzelbVarZzp = zzekpVarZza.zzp();
            Intrinsics.checkNotNull(ratingNewThumbRating);
            zzelbVarZzp.zze(ratingNewThumbRating);
        }
    }

    private final void zzi(int i) {
        String str = zze;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 14);
            sb.append("adjustVolume: ");
            sb.append(i);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzekp zzekpVarZza = zza();
        if (zzekpVarZza != null) {
            zzekpVarZza.zzi(i, 1);
        }
    }

    private final void zzj(float f) {
        String str = zze;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(f).length() + 13);
            sb.append("setVolumeTo: ");
            sb.append(f);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzekp zzekpVarZza = zza();
        if (zzekpVarZza != null) {
            zzekpVarZza.zzj((int) (f * zzekpVarZza.zze().getMaxVolume()), 1);
        }
    }

    private final void zzk(String str, Bundle bundle) {
        String str2 = zze;
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 38 + String.valueOf(bundle).length());
            sb.append("sendCustomAction with action: ");
            sb.append(str);
            sb.append(", args: ");
            sb.append(bundle);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        zzekp zzekpVarZza = zza();
        if (zzekpVarZza != null) {
            zzekpVarZza.zzp().zzf(str, bundle);
        }
    }

    private final void zzl(long j) {
        String str = zze;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 16);
            sb.append("skipToQueueItem:");
            sb.append(j);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzekp zzekpVarZza = zza();
        if (zzekpVarZza != null) {
            zzekpVarZza.zzp().zza(j);
        }
    }

    public final zzekp zza() {
        return (zzekp) this.zzd.zzb().getValue();
    }

    public final Object zzb(Continuation continuation) {
        zzbkz zzbkzVar = this.zzc;
        Intrinsics.checkNotNullParameter(zzbkzVar, "<this>");
        Intrinsics.checkNotNullParameter("/mediacontrols/mediacontrols", "pathPrefix");
        Object objCollect = FlowKt.conflate(FlowKt.callbackFlow(new zzdzz(zzbkzVar, "/mediacontrols/mediacontrols", null))).collect(new zzdxa(this), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
