package com.google.android.gms.internal.wear_companion;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.common.collect.ImmutableMap;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzccd {
    public static final zzccd zza = new zzccd();
    private static final ImmutableMap zzb;
    private static final ImmutableMap zzc;
    private static final ImmutableMap zzd;

    static {
        ImmutableMap.b bVar = new ImmutableMap.b();
        zzccc zzcccVar = zzccc.zza;
        ImmutableMap.b bVarH = bVar.h("_id", zzcccVar).h("event_id", zzcccVar);
        zzccc zzcccVar2 = zzccc.zzc;
        ImmutableMap.b bVarH2 = bVarH.h(DBHealthReviewPlan.TITLE, zzcccVar2).h("begin", zzcccVar).h(TtmlNode.END, zzcccVar);
        zzccc zzcccVar3 = zzccc.zzb;
        ImmutableMap immutableMapD = bVarH2.h("allDay", zzcccVar3).h("description", zzcccVar2).h("eventLocation", zzcccVar2).h("eventColor", zzcccVar).h("calendar_color", zzcccVar).h("ownerAccount", zzcccVar2).h("visible", zzcccVar3).h("calendar_id", zzcccVar).h("selfAttendeeStatus", zzcccVar).d();
        Intrinsics.checkNotNullExpressionValue(immutableMapD, "buildOrThrow(...)");
        zzb = immutableMapD;
        ImmutableMap immutableMapD2 = new ImmutableMap.b().h("event_id", zzcccVar).h("minutes", zzcccVar).h(HttpHeaders.METHOD, zzcccVar).d();
        Intrinsics.checkNotNullExpressionValue(immutableMapD2, "buildOrThrow(...)");
        zzc = immutableMapD2;
        ImmutableMap immutableMapD3 = new ImmutableMap.b().h("event_id", zzcccVar).h("attendeeEmail", zzcccVar2).h("attendeeName", zzcccVar2).h("attendeeStatus", zzcccVar).h("attendeeRelationship", zzcccVar).d();
        Intrinsics.checkNotNullExpressionValue(immutableMapD3, "buildOrThrow(...)");
        zzd = immutableMapD3;
    }

    private zzccd() {
    }

    public final ImmutableMap zza() {
        return zzb;
    }

    public final ImmutableMap zzb() {
        return zzc;
    }

    public final ImmutableMap zzc() {
        return zzd;
    }
}
