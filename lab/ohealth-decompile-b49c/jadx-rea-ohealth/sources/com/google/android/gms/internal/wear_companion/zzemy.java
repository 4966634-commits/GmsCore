package com.google.android.gms.internal.wear_companion;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import com.oplus.aiunit.vision.ig5;
import com.oplus.aiunit.vision.rbr;
import com.oplus.aiunit.vision.uf5;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
public final class zzemy extends MediaRouter2$TransferCallback {
    final /* synthetic */ CancellableContinuation zza;
    final /* synthetic */ zzenb zzb;
    final /* synthetic */ Ref.ObjectRef zzc;
    final /* synthetic */ Ref.ObjectRef zzd;
    final /* synthetic */ MediaRoute2Info zze;

    public zzemy(CancellableContinuation cancellableContinuation, zzenb zzenbVar, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, MediaRoute2Info mediaRoute2Info) {
        this.zza = cancellableContinuation;
        this.zzb = zzenbVar;
        this.zzc = objectRef;
        this.zzd = objectRef2;
        this.zze = mediaRoute2Info;
    }

    public final void onTransfer(MediaRouter2.RoutingController oldController, MediaRouter2.RoutingController newController) {
        Intrinsics.checkNotNullParameter(oldController, "oldController");
        Intrinsics.checkNotNullParameter(newController, "newController");
        CancellableContinuation cancellableContinuation = this.zza;
        if (cancellableContinuation.isActive()) {
            zzenb zzenbVar = this.zzb;
            List listZzd = zzenbVar.zzd();
            MediaRoute2Info mediaRoute2Info = this.zze;
            if ((listZzd instanceof Collection) && listZzd.isEmpty()) {
                return;
            }
            Iterator it = listZzd.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(ig5.a(it.next()).getId(), mediaRoute2Info.getId())) {
                    zzenb.zzq(zzenbVar, rbr.a(this.zzc.element), uf5.a(this.zzd.element));
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
                    return;
                }
            }
        }
    }

    public final void onTransferFailure(MediaRoute2Info requestedRoute) {
        Intrinsics.checkNotNullParameter(requestedRoute, "requestedRoute");
        CancellableContinuation cancellableContinuation = this.zza;
        if (cancellableContinuation.isActive()) {
            zzenb.zzq(this.zzb, rbr.a(this.zzc.element), uf5.a(this.zzd.element));
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
        }
    }
}
