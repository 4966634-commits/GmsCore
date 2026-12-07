package com.google.android.gms.internal.wear_companion;

import android.content.ContentUris;
import android.net.Uri;
import android.provider.CalendarContract;
import com.oplus.aiunit.vision.jse;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcce {
    private final Uri zza;
    private final Uri zzb;
    private final Uri zzc;

    public zzcce() {
        this(null, null, null, 7, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcce)) {
            return false;
        }
        zzcce zzcceVar = (zzcce) obj;
        return Intrinsics.areEqual(this.zza, zzcceVar.zza) && Intrinsics.areEqual(this.zzb, zzcceVar.zzb) && Intrinsics.areEqual(this.zzc, zzcceVar.zzc);
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        Uri uri = this.zza;
        int length = String.valueOf(uri).length();
        Uri uri2 = this.zzb;
        int length2 = String.valueOf(uri2).length();
        Uri uri3 = this.zzc;
        StringBuilder sb = new StringBuilder(length + 40 + length2 + 15 + String.valueOf(uri3).length() + 1);
        sb.append("CalendarUri(instancesUri=");
        sb.append(uri);
        sb.append(", attendeesUri=");
        sb.append(uri2);
        sb.append(", remindersUri=");
        sb.append(uri3);
        sb.append(")");
        return sb.toString();
    }

    public final Uri zza() {
        return this.zzb;
    }

    public final Uri zzb() {
        return this.zzc;
    }

    public final Uri zzc(zzccg window) {
        Intrinsics.checkNotNullParameter(window, "window");
        long time = window.zza().getTime();
        long time2 = window.zzb().getTime();
        jse.p(time2 - time >= 0, "end cannot be before begin time", new Object[0]);
        Uri.Builder builderBuildUpon = this.zza.buildUpon();
        ContentUris.appendId(builderBuildUpon, time);
        ContentUris.appendId(builderBuildUpon, time2);
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public /* synthetic */ zzcce(Uri uri, Uri uri2, Uri uri3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Uri instancesUri = CalendarContract.Instances.CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(instancesUri, "CONTENT_URI");
        Uri attendeesUri = CalendarContract.Attendees.CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(attendeesUri, "CONTENT_URI");
        Uri remindersUri = CalendarContract.Reminders.CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(remindersUri, "CONTENT_URI");
        Intrinsics.checkNotNullParameter(instancesUri, "instancesUri");
        Intrinsics.checkNotNullParameter(attendeesUri, "attendeesUri");
        Intrinsics.checkNotNullParameter(remindersUri, "remindersUri");
        this.zza = instancesUri;
        this.zzb = attendeesUri;
        this.zzc = remindersUri;
    }
}
