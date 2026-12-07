package com.google.android.gms.internal.wear_companion;

import androidx.media3.session.CommandButton;
import androidx.media3.session.SessionCommand;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class zzeff implements zzejo {
    final /* synthetic */ CommandButton zza;
    final /* synthetic */ zzegc zzb;
    private final boolean zzc;
    private final String zzd;
    private final String zze;

    public zzeff(CommandButton commandButton, zzegc zzegcVar) {
        this.zza = commandButton;
        this.zzb = zzegcVar;
        this.zzc = commandButton.isEnabled;
        this.zzd = commandButton.displayName.toString();
        SessionCommand sessionCommand = commandButton.sessionCommand;
        this.zze = sessionCommand != null ? sessionCommand.customAction : null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejo
    public final Boolean zza() {
        return Boolean.valueOf(this.zzc);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejo
    public final String zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejo
    public final String zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejo
    public final Object zzd(Continuation continuation) {
        zzegc zzegcVar = this.zzb;
        CommandButton commandButton = this.zza;
        int i = commandButton.iconResId;
        String strZza = zzegcVar.zza();
        SessionCommand sessionCommand = commandButton.sessionCommand;
        String str = sessionCommand != null ? sessionCommand.customAction : null;
        int i2 = commandButton.iconResId;
        StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 12 + String.valueOf(str).length() + 1 + String.valueOf(i2).length());
        sb.append(strZza);
        sb.append("/actionIcon/");
        sb.append(str);
        sb.append("/");
        sb.append(i2);
        return zzegc.zzB(zzegcVar, i, sb.toString(), continuation);
    }
}
