package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.database.ContentObserver;
import android.provider.Settings;
import android.util.Log;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzflz implements zzflu {
    public static final zzflv zza = new zzflv(null);
    private static final String zze;
    private final Context zzb;
    private final zzboq zzc;
    private final ContentObserver zzd;

    static {
        String strZzb = zzbne.zzb("LoggingConsentApi");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzflz(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzb = context;
        this.zzc = new zzboq(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzflx
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzflz.zzd(this.zza);
            }
        }, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzflw
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzflz.zze(this.zza);
            }
        }, Boolean.valueOf(zzh()));
        this.zzd = new zzfly(this);
    }

    public static /* synthetic */ Unit zzd(zzflz zzflzVar) {
        zzflzVar.zzf();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zze(zzflz zzflzVar) {
        zzflzVar.zzg();
        return Unit.INSTANCE;
    }

    private final void zzf() {
        String str = zze;
        if (Log.isLoggable(str, 3)) {
            Iterator<String> it = StringsKt.chunked("Start listening to phone's usage and diagnostic consent", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Context context = this.zzb;
        ContentObserver contentObserver = this.zzd;
        context.getContentResolver().registerContentObserver(Settings.Global.getUriFor("multi_cb"), true, contentObserver);
    }

    private final void zzg() {
        String str = zze;
        if (Log.isLoggable(str, 3)) {
            Iterator<String> it = StringsKt.chunked("Stop listening to phone's usage and diagnostic consent", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Context context = this.zzb;
        context.getContentResolver().unregisterContentObserver(this.zzd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzh() {
        try {
            return Settings.Global.getInt(this.zzb.getContentResolver(), "multi_cb") == 1;
        } catch (Settings.SettingNotFoundException unused) {
            String str = zze;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Phone usage and diagnostic consent does not exist!", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
            return false;
        }
    }
}
