package com.google.android.libraries.wear.companion.calling.service;

import android.content.ComponentName;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.telecom.Call;
import android.telecom.DisconnectCause;
import android.telecom.InCallService;
import android.telecom.PhoneAccountHandle;
import android.util.Log;
import androidx.annotation.MainThread;
import com.google.android.gms.internal.wear_companion.zzced;
import com.google.android.gms.internal.wear_companion.zzcee;
import com.google.android.gms.internal.wear_companion.zzceg;
import com.google.android.gms.internal.wear_companion.zzceh;
import com.google.android.gms.internal.wear_companion.zzcei;
import com.google.android.gms.internal.wear_companion.zzche;
import com.google.android.gms.internal.wear_companion.zzfq;
import com.google.android.gms.internal.wear_companion.zzfr;
import com.google.android.gms.internal.wear_companion.zzfy;
import com.google.android.gms.internal.wear_companion.zzga;
import com.google.android.gms.internal.wear_companion.zzgcu;
import com.google.android.gms.internal.wear_companion.zzgi;
import com.google.android.gms.internal.wear_companion.zzgj;
import com.google.android.gms.internal.wear_companion.zzgl;
import com.google.android.gms.internal.wear_companion.zzgo;
import com.google.android.gms.internal.wear_companion.zzgx;
import com.google.android.gms.internal.wear_companion.zzha;
import com.google.android.gms.internal.wear_companion.zzhg;
import com.google.android.gms.internal.wear_companion.zzhj;
import com.google.android.gms.internal.wear_companion.zzhk;
import com.google.android.gms.internal.wear_companion.zzjhx;
import com.google.android.gms.internal.wear_companion.zzjji;
import com.google.android.gms.internal.wear_companion.zzjjo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes4.dex */
public final class zzo implements zzced {
    public static final zzm zza = new zzm(null);
    private static final long zzn;
    private boolean zzb;
    private zzb zzc;
    private zzk zzd;
    private final zzgcu zze;
    private final InCallService zzf;
    private final String zzg;
    private final Channel zzh;
    private boolean zzi;
    private boolean zzj;
    private final CompletableJob zzk;
    private final CoroutineScope zzl;
    private final String zzm;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzn = DurationKt.toDuration(300, DurationUnit.MILLISECONDS);
    }

    public zzo(boolean z, zzb contactLookupResult, zzk telecomCall, zzgcu appsModel, InCallService inCallService, CoroutineDispatcher mainCoroutineDispatcher, String id) {
        PhoneAccountHandle accountHandle;
        ComponentName componentName;
        Intrinsics.checkNotNullParameter(contactLookupResult, "contactLookupResult");
        Intrinsics.checkNotNullParameter(telecomCall, "telecomCall");
        Intrinsics.checkNotNullParameter(appsModel, "appsModel");
        Intrinsics.checkNotNullParameter(inCallService, "inCallService");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(id, "id");
        this.zzb = true;
        this.zzc = contactLookupResult;
        this.zzd = telecomCall;
        this.zze = appsModel;
        this.zzf = inCallService;
        this.zzg = id;
        String packageName = null;
        this.zzh = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.zzk = completableJobSupervisorJob$default;
        this.zzl = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.plus(completableJobSupervisorJob$default));
        Call.Details detailsZzb = this.zzd.zzb();
        if (detailsZzb != null && (accountHandle = detailsZzb.getAccountHandle()) != null && (componentName = accountHandle.getComponentName()) != null) {
            packageName = componentName.getPackageName();
        }
        this.zzm = packageName == null ? "" : packageName;
    }

    private final byte[] zzu(Bundle bundle, boolean z) {
        byte[] bArrZzu;
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        try {
            try {
                bundle.writeToParcel(parcelObtain, 0);
                bArrZzu = parcelObtain.marshall();
            } catch (RuntimeException e) {
                if (z) {
                    this.zzv(bundle);
                    bArrZzu = this.zzu(bundle, false);
                } else {
                    String str = zzp.zza;
                    if (Log.isLoggable(str, 5)) {
                        StringBuilder sb = new StringBuilder(e.toString().length() + 25);
                        sb.append("Failed to parcel extras: ");
                        sb.append(e);
                        Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                        while (it.hasNext()) {
                            Log.w(str, it.next());
                        }
                    }
                    bArrZzu = null;
                }
            }
            return bArrZzu;
        } finally {
            parcelObtain.recycle();
        }
    }

    private final void zzv(Bundle bundle) {
        Iterator it = new HashSet(bundle.keySet()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String str = (String) it.next();
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                Bundle bundle2 = (Bundle) obj;
                zzv(bundle2);
                bundle.putBundle(str, bundle2);
            }
            if (obj instanceof Parcelable) {
                Parcel parcelObtain = Parcel.obtain();
                Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
                try {
                    try {
                        ((Parcelable) obj).writeToParcel(parcelObtain, 0);
                        parcelObtain.marshall();
                    } catch (RuntimeException unused) {
                        bundle.remove(str);
                        Unit unit = Unit.INSTANCE;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzced
    public final String zza() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzced
    public final zzhg zzb() {
        zzhg zzhgVarZzb;
        if (Build.VERSION.SDK_INT >= 31) {
            Call.Details detailsZzb = this.zzd.zzb();
            zzhgVarZzb = detailsZzb != null ? zzhg.zzb(detailsZzb.getState()) : null;
        } else {
            zzhgVarZzb = zzhg.zzb(this.zzd.zza());
        }
        return zzhgVarZzb == null ? zzhg.STATE_UNKNOWN : zzhgVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzced
    public final boolean zzc() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzced
    public final void zzd() {
        zzk zzkVar = this.zzd;
        Call.Details detailsZzb = zzkVar.zzb();
        zzkVar.zzj(detailsZzb != null ? detailsZzb.getVideoState() : 0);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzced
    public final void zze() {
        this.zzj = true;
        this.zzd.zze();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzced
    public final void zzf(boolean z) {
        this.zzf.setMuted(z);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzced
    public final void zzg(boolean z) {
        zzk zzkVar = this.zzd;
        if (z) {
            zzkVar.zzf();
        } else {
            zzkVar.zzg();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzced
    public final void zzh(char c) {
        Object objMo6364trySendJP2dKIU = this.zzh.mo6364trySendJP2dKIU(Character.valueOf(c));
        String str = zzp.zza;
        if (Log.isLoggable(str, 4)) {
            boolean zM6388isSuccessimpl = ChannelResult.m6388isSuccessimpl(objMo6364trySendJP2dKIU);
            StringBuilder sb = new StringBuilder(String.valueOf(zM6388isSuccessimpl).length() + 10);
            sb.append("sendDtmf: ");
            sb.append(zM6388isSuccessimpl);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzced
    public final void zzi(zzha rejectReason, String str) {
        Intrinsics.checkNotNullParameter(rejectReason, "rejectReason");
        zzk zzkVar = this.zzd;
        boolean z = false;
        if (str != null && str.length() != 0) {
            z = true;
        }
        zzkVar.zzk(z, str);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzced
    public final zzfr zzj(boolean z) {
        zzche zzcheVar;
        Bitmap bitmapZzb;
        zzjhx zzjhxVarZze;
        PhoneAccountHandle accountHandle;
        ComponentName componentName;
        String strZza;
        String contactDisplayName;
        Call.Details detailsZzb = this.zzd.zzb();
        if (detailsZzb == null) {
            String str = zzp.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed to get call details for call ".concat(String.valueOf(this.zzg)), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
            zzfr zzfrVarZzb = zzfr.zzb();
            Intrinsics.checkNotNullExpressionValue(zzfrVarZzb, "getDefaultInstance(...)");
            return zzfrVarZzb;
        }
        long creationTimeMillis = detailsZzb.getCreationTimeMillis();
        int i = Build.VERSION.SDK_INT;
        zzfy zzfyVarZzb = zzfy.zzb(detailsZzb.getCallDirection());
        if (zzfyVarZzb == null) {
            zzfyVarZzb = zzfy.DIRECTION_UNKNOWN;
        }
        zzga zzgaVarZza = zzga.zza.zza(zzfr.zza());
        zzgaVarZza.zzb(zzb());
        zzgaVarZza.zzc(this.zzg);
        zzgx zzgxVarZzb = zzgx.zzb(detailsZzb.getHandlePresentation());
        if (zzgxVarZzb == null) {
            zzgxVarZzb = zzgx.PRESENTATION_UNKNOWN;
        }
        zzgaVarZza.zze(zzgxVarZzb);
        zzgx zzgxVarZzb2 = zzgx.zzb(detailsZzb.getCallerDisplayNamePresentation());
        if (zzgxVarZzb2 == null) {
            zzgxVarZzb2 = zzgx.PRESENTATION_UNKNOWN;
        }
        zzgaVarZza.zzf(zzgxVarZzb2);
        zzgaVarZza.zzg(detailsZzb.getCallCapabilities());
        zzgaVarZza.zzh(detailsZzb.getCallProperties());
        zzgaVarZza.zzj(detailsZzb.getConnectTimeMillis());
        zzgaVarZza.zzk(detailsZzb.getVideoState());
        zzgaVarZza.zzl(creationTimeMillis);
        zzgaVarZza.zzm(zzfyVarZzb);
        zzgaVarZza.zzn(true);
        zzjji zzjjiVarZzas = zzgaVarZza.zza().zzas();
        Intrinsics.checkNotNullExpressionValue(zzjjiVarZzas, "toBuilder(...)");
        zzfq zzfqVar = (zzfq) zzjjiVarZzas;
        Uri handle = detailsZzb.getHandle();
        if (handle != null) {
            zzfqVar.zzc(handle.getSchemeSpecificPart());
        }
        DisconnectCause disconnectCause = detailsZzb.getDisconnectCause();
        if (disconnectCause != null) {
            zzgl zzglVarZza = zzgl.zza.zza(zzgj.zza());
            zzgo zzgoVarZzb = zzgo.zzb(disconnectCause.getCode());
            if (zzgoVarZzb == null) {
                zzgoVarZzb = zzgo.DISCONNECT_CODE_UNKNOWN;
            }
            zzglVarZza.zzb(zzgoVarZzb);
            zzjji zzjjiVarZzas2 = zzglVarZza.zza().zzas();
            Intrinsics.checkNotNullExpressionValue(zzjjiVarZzas2, "toBuilder(...)");
            zzgi zzgiVar = (zzgi) zzjjiVarZzas2;
            if (disconnectCause.getDescription() != null) {
                zzgiVar.zzc(disconnectCause.getDescription().toString());
            }
            if (disconnectCause.getLabel() != null) {
                zzgiVar.zzb(disconnectCause.getLabel().toString());
            }
            if (disconnectCause.getReason() != null) {
                zzgiVar.zzd(disconnectCause.getReason());
            }
            zzfqVar.zzi((zzgj) zzgiVar.zzR());
        }
        String callerDisplayName = detailsZzb.getCallerDisplayName();
        if (callerDisplayName != null) {
            zzfqVar.zze(callerDisplayName);
        }
        if (i >= 30 && (contactDisplayName = detailsZzb.getContactDisplayName()) != null) {
            zzfqVar.zzm(contactDisplayName);
        }
        zzceh zzcehVarZzc = this.zzc.zzc();
        if ((zzcehVarZzc instanceof zzceg) && (strZza = ((zzceg) zzcehVarZzc).zza()) != null && strZza.length() > 0) {
            zzfqVar.zzm(strZza);
        }
        if (z) {
            Call.Details detailsZzb2 = this.zzd.zzb();
            String packageName = (detailsZzb2 == null || (accountHandle = detailsZzb2.getAccountHandle()) == null || (componentName = accountHandle.getComponentName()) == null) ? null : componentName.getPackageName();
            if (packageName != null && !Intrinsics.areEqual(packageName, "com.android.phone")) {
                zzhj zzhjVarZza = zzhk.zza();
                Intrinsics.checkNotNullExpressionValue(zzhjVarZza, "newBuilder(...)");
                zzgcu zzgcuVar = this.zze;
                String strZzd = zzgcuVar.zzd(packageName, null);
                if (strZzd != null) {
                    zzhjVarZza.zza(strZzd);
                }
                Drawable drawableZzc = zzgcuVar.zzc(packageName, null);
                if (drawableZzc != null && (bitmapZzb = (zzcheVar = zzche.zza).zzb(drawableZzc, 100)) != null && (zzjhxVarZze = zzcheVar.zze(bitmapZzb, 100)) != null && ((zzfr) zzfqVar.zzR()).zzau() + zzjhxVarZze.zzc() < 102400) {
                    zzhjVarZza.zzb(zzjhxVarZze);
                }
                zzfqVar.zzp((zzhk) zzhjVarZza.zzR());
            }
        }
        if (this.zzb || z) {
            Bundle bundle = new Bundle();
            zzb zzbVar = this.zzc;
            zzcee zzceeVarZza = zzbVar.zza();
            if (zzceeVarZza != null) {
                bundle.putBoolean("com.wear.companion.CONTACT_LOOKUP_ENABLED", zzceeVarZza.zza());
                if (zzceeVarZza.zza()) {
                    bundle.putInt("com.wear.companion.CONTACT_LOOKUP_STATUS", zzcei.zza.zza());
                } else {
                    bundle.putInt("com.wear.companion.CONTACT_LOOKUP_STATUS", zzcei.zzc.zza());
                }
            }
            zzceh zzcehVarZzc2 = zzbVar.zzc();
            if (zzcehVarZzc2 != null) {
                bundle.putInt("com.wear.companion.CONTACT_LOOKUP_STATUS", zzcei.zzb.zza());
                if (zzcehVarZzc2 instanceof zzceg) {
                    zzceg zzcegVar = (zzceg) zzcehVarZzc2;
                    bundle.putString("com.wear.companion.CONTACT_DISPLAY_NAME", zzcegVar.zza());
                    bundle.putString("com.wear.companion.CONTACT_LABEL", zzcegVar.zzb());
                    bundle.putInt("com.wear.companion.CONTACT_TYPE", zzcegVar.zzc());
                }
            }
            byte[] bArrZzu = zzu(bundle, true);
            if (bundle.size() > 0 && bArrZzu != null) {
                zzfqVar.zzq(zzjhx.zzp(bArrZzu, 0, bArrZzu.length));
            }
        }
        zzjjo zzjjoVarZzR = zzfqVar.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzfr) zzjjoVarZzR;
    }

    public final void zzk(boolean z) {
        this.zzb = z;
    }

    public final void zzl(zzb zzbVar) {
        Intrinsics.checkNotNullParameter(zzbVar, "<set-?>");
        this.zzc = zzbVar;
    }

    public final zzk zzm() {
        return this.zzd;
    }

    public final void zzn(zzk zzkVar) {
        Intrinsics.checkNotNullParameter(zzkVar, "<set-?>");
        this.zzd = zzkVar;
    }

    public final void zzo() {
        FlowKt.launchIn(FlowKt.onEach(FlowKt.receiveAsFlow(this.zzh), new zzn(this, null)), this.zzl);
    }

    public final void zzp(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Bundle bundle = new Bundle();
        bundle.putString("com.android.companion.datatransfer.contextsync.extra.CALL_ID", id);
        this.zzd.zzl(bundle);
    }

    @MainThread
    public final boolean zzq() {
        return this.zzi;
    }

    @MainThread
    public final void zzr() {
        this.zzi = true;
    }

    public final void zzs() {
        this.zzh.cancel(new CancellationException("Call ended."));
    }
}
