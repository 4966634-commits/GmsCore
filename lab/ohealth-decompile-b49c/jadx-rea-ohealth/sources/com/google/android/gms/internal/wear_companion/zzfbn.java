package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;
import com.google.android.libraries.wear.companion.notification.parser.ParsedRemoteInput;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfbn implements ParsedRemoteInput {
    public static final zzfbm zza = new zzfbm(null);
    private final String zzb;
    private final CharSequence zzc;
    private final List zzd;
    private final boolean zze;

    public zzfbn(String resultKey, CharSequence charSequence, List choices, boolean z) {
        Intrinsics.checkNotNullParameter(resultKey, "resultKey");
        Intrinsics.checkNotNullParameter(choices, "choices");
        this.zzb = resultKey;
        this.zzc = charSequence;
        this.zzd = choices;
        this.zze = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfbn)) {
            return false;
        }
        zzfbn zzfbnVar = (zzfbn) obj;
        return Intrinsics.areEqual(this.zzb, zzfbnVar.zzb) && Intrinsics.areEqual(this.zzc, zzfbnVar.zzc) && Intrinsics.areEqual(this.zzd, zzfbnVar.zzd) && this.zze == zzfbnVar.zze;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedRemoteInput
    public final boolean getAllowFreeFormInput() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedRemoteInput
    public final List<CharSequence> getChoices() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedRemoteInput
    public final CharSequence getLabel() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedRemoteInput
    public final String getResultKey() {
        return this.zzb;
    }

    public final int hashCode() {
        int iHashCode = this.zzb.hashCode() * 31;
        CharSequence charSequence = this.zzc;
        return ((((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + this.zzd.hashCode()) * 31) + Boolean.hashCode(this.zze);
    }

    public final String toString() {
        String str = this.zzb;
        int length = String.valueOf(str).length();
        CharSequence charSequence = this.zzc;
        int length2 = String.valueOf(charSequence).length();
        List list = this.zzd;
        int length3 = String.valueOf(list).length();
        boolean z = this.zze;
        StringBuilder sb = new StringBuilder(length + 40 + length2 + 10 + length3 + 21 + String.valueOf(z).length() + 1);
        sb.append("ParsedRemoteInputImpl(resultKey=");
        sb.append(str);
        sb.append(", label=");
        sb.append((Object) charSequence);
        sb.append(", choices=");
        sb.append(list);
        sb.append(", allowFreeFormInput=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public final zzadi zza() {
        DataMap dataMap = new DataMap();
        List list = this.zzd;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(zzetd.zza.zza((CharSequence) it.next()));
        }
        dataMap.putStringArray("choices_html", (String[]) arrayList.toArray(new String[0]));
        String str = this.zzb;
        zzadh zzadhVarZza = zzadi.zza();
        zzadhVarZza.zzc(str);
        zzadhVarZza.zze(this.zze);
        zzadhVarZza.zzb(dataMap);
        CharSequence charSequence = this.zzc;
        if (charSequence != null) {
            zzadhVarZza.zzd(zzetd.zza.zza(charSequence));
        }
        zzadi zzadiVarZza = zzadhVarZza.zza();
        Intrinsics.checkNotNullExpressionValue(zzadiVarZza, "build(...)");
        return zzadiVarZza;
    }
}
