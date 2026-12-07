package com.google.android.gms.internal.wear_companion;

import android.app.PendingIntent;
import androidx.core.app.RemoteInput;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotificationAction;
import com.google.android.libraries.wear.companion.notification.parser.ParsedWatchIntent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfbj implements ParsedNotificationAction {
    private final CharSequence zza;
    private final PendingIntent zzb;
    private final String zzc;
    private final boolean zzd;
    private final List zze;
    private final List zzf;
    private final boolean zzg;
    private final zzfbo zzh;
    private final boolean zzi;

    public zzfbj(CharSequence title, PendingIntent intent, String intentId, boolean z, List remoteInputs, List backingRemoteInputs, boolean z2, zzfbo zzfboVar, boolean z3) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(intentId, "intentId");
        Intrinsics.checkNotNullParameter(remoteInputs, "remoteInputs");
        Intrinsics.checkNotNullParameter(backingRemoteInputs, "backingRemoteInputs");
        this.zza = title;
        this.zzb = intent;
        this.zzc = intentId;
        this.zzd = z;
        this.zze = remoteInputs;
        this.zzf = backingRemoteInputs;
        this.zzg = z2;
        this.zzh = zzfboVar;
        this.zzi = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfbj)) {
            return false;
        }
        zzfbj zzfbjVar = (zzfbj) obj;
        return Intrinsics.areEqual(this.zza, zzfbjVar.zza) && Intrinsics.areEqual(this.zzb, zzfbjVar.zzb) && Intrinsics.areEqual(this.zzc, zzfbjVar.zzc) && this.zzd == zzfbjVar.zzd && Intrinsics.areEqual(this.zze, zzfbjVar.zze) && Intrinsics.areEqual(this.zzf, zzfbjVar.zzf) && this.zzg == zzfbjVar.zzg && Intrinsics.areEqual(this.zzh, zzfbjVar.zzh) && this.zzi == zzfbjVar.zzi;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotificationAction
    public final boolean getAllowGeneratedReplies() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotificationAction
    public final List<RemoteInput> getBackingRemoteInputs() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotificationAction
    public final boolean getHintDisplayActionInline() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotificationAction
    public final PendingIntent getIntent() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotificationAction
    public final String getIntentId() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotificationAction
    public final List<zzfbn> getRemoteInputs() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotificationAction
    public final CharSequence getTitle() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotificationAction
    public final /* synthetic */ ParsedWatchIntent getWatchIntent() {
        return this.zzh;
    }

    public final int hashCode() {
        int iHashCode = (((((((((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + Boolean.hashCode(this.zzd)) * 31) + this.zze.hashCode()) * 31) + this.zzf.hashCode()) * 31) + Boolean.hashCode(this.zzg);
        zzfbo zzfboVar = this.zzh;
        return (((iHashCode * 31) + (zzfboVar == null ? 0 : zzfboVar.hashCode())) * 31) + Boolean.hashCode(this.zzi);
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotificationAction
    public final boolean isWatchContentIntent() {
        return this.zzi;
    }

    public final String toString() {
        CharSequence charSequence = this.zza;
        int length = charSequence.toString().length();
        PendingIntent pendingIntent = this.zzb;
        int length2 = pendingIntent.toString().length();
        String str = this.zzc;
        int length3 = String.valueOf(str).length();
        boolean z = this.zzd;
        int length4 = String.valueOf(z).length();
        List list = this.zze;
        int length5 = list.toString().length();
        List list2 = this.zzf;
        int length6 = String.valueOf(list2).length();
        boolean z2 = this.zzg;
        int length7 = String.valueOf(z2).length();
        zzfbo zzfboVar = this.zzh;
        int length8 = String.valueOf(zzfboVar).length();
        boolean z3 = this.zzi;
        StringBuilder sb = new StringBuilder(length + 44 + length2 + 11 + length3 + 24 + length4 + 15 + length5 + 22 + length6 + 26 + length7 + 14 + length8 + 23 + String.valueOf(z3).length() + 1);
        sb.append("ParsedNotificationActionImpl(title=");
        sb.append((Object) charSequence);
        sb.append(", intent=");
        sb.append(pendingIntent);
        sb.append(", intentId=");
        sb.append(str);
        sb.append(", allowGeneratedReplies=");
        sb.append(z);
        sb.append(", remoteInputs=");
        sb.append(list);
        sb.append(", backingRemoteInputs=");
        sb.append(list2);
        sb.append(", hintDisplayActionInline=");
        sb.append(z2);
        sb.append(", watchIntent=");
        sb.append(zzfboVar);
        sb.append(", isWatchContentIntent=");
        sb.append(z3);
        sb.append(")");
        return sb.toString();
    }

    public final zzaby zza() {
        zzabx zzabxVarZza = zzaby.zza();
        zzabxVarZza.zzb(zzetd.zza.zza(this.zza));
        zzabxVarZza.zzc(this.zzc);
        zzabxVarZza.zzd(this.zzd);
        List list = this.zze;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzfbn) it.next()).zza());
        }
        zzabxVarZza.zzh(arrayList);
        zzabxVarZza.zze(this.zzg);
        zzabxVarZza.zzf(this.zzi);
        zzfbo zzfboVar = this.zzh;
        if (zzfboVar != null) {
            zzabxVarZza.zzg(zzfboVar.zza());
        }
        zzaby zzabyVarZza = zzabxVarZza.zza();
        Intrinsics.checkNotNullExpressionValue(zzabyVarZza, "build(...)");
        return zzabyVarZza;
    }
}
