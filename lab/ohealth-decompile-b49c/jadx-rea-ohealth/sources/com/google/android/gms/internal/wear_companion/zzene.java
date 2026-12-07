package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
import android.media.MediaRouter2$RouteCallback;
import android.media.MediaRouter2$TransferCallback;
import android.media.RouteDiscoveryPreference;
import android.media.RouteListingPreference;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.hdr;
import com.oplus.aiunit.vision.yf5;
import com.oplus.aiunit.vision.zf5;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

@RequiresApi(35)
/* loaded from: classes3.dex */
public final class zzene extends zzenb {
    public static final /* synthetic */ int zza = 0;
    private static final zzenc zzb = new zzenc(null);
    private static final RouteDiscoveryPreference zzf;
    private final Context zzc;
    private final CoroutineDispatcher zzd;
    private final MediaRouter2 zze;

    static {
        zf5.a();
        RouteDiscoveryPreference routeDiscoveryPreferenceBuild = yf5.a(CollectionsKt.emptyList(), false).build();
        Intrinsics.checkNotNullExpressionValue(routeDiscoveryPreferenceBuild, "build(...)");
        zzf = routeDiscoveryPreferenceBuild;
    }

    public zzene(String clientPackageName, final Function0 onInstanceInvalidatedListener, Context context, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(clientPackageName, "clientPackageName");
        Intrinsics.checkNotNullParameter(onInstanceInvalidatedListener, "onInstanceInvalidatedListener");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zzc = context;
        this.zzd = mainDispatcher;
        MediaRouter2 mediaRouter2 = MediaRouter2.getInstance(context, clientPackageName, ExecutorsKt.asExecutor(mainDispatcher), new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzend
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                int i = zzene.zza;
                onInstanceInvalidatedListener.invoke();
            }
        });
        Intrinsics.checkNotNullExpressionValue(mediaRouter2, "getInstance(...)");
        this.zze = mediaRouter2;
    }

    private final MediaRouter2.RoutingController zzr() {
        List controllers = this.zze.getControllers();
        Intrinsics.checkNotNullExpressionValue(controllers, "getControllers(...)");
        return hdr.a(CollectionsKt.lastOrNull(controllers));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenb
    public final List zzd() {
        List selectedRoutes;
        MediaRouter2.RoutingController routingControllerZzr = zzr();
        return (routingControllerZzr == null || (selectedRoutes = routingControllerZzr.getSelectedRoutes()) == null) ? CollectionsKt.emptyList() : selectedRoutes;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenb
    public final void zze(MediaRoute2Info route) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.zze.transferTo(route);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenb
    public final void zzf(MediaRouter2$TransferCallback transferCallback) {
        Intrinsics.checkNotNullParameter(transferCallback, "transferCallback");
        this.zze.registerTransferCallback(ExecutorsKt.asExecutor(this.zzd), transferCallback);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenb
    public final void zzg(MediaRouter2$TransferCallback transferCallback) {
        Intrinsics.checkNotNullParameter(transferCallback, "transferCallback");
        this.zze.unregisterTransferCallback(transferCallback);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenb
    public final void zzh(MediaRouter2$ControllerCallback controllerCallback) {
        Intrinsics.checkNotNullParameter(controllerCallback, "controllerCallback");
        this.zze.registerControllerCallback(ExecutorsKt.asExecutor(this.zzd), controllerCallback);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenb
    public final void zzi(MediaRouter2$ControllerCallback controllerCallback) {
        Intrinsics.checkNotNullParameter(controllerCallback, "controllerCallback");
        this.zze.unregisterControllerCallback(controllerCallback);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenb
    public final List zzj() {
        List transferableRoutes;
        List controllers = this.zze.getControllers();
        Intrinsics.checkNotNullExpressionValue(controllers, "getControllers(...)");
        MediaRouter2.RoutingController routingControllerA = hdr.a(CollectionsKt.lastOrNull(controllers));
        return (routingControllerA == null || (transferableRoutes = routingControllerA.getTransferableRoutes()) == null) ? CollectionsKt.emptyList() : transferableRoutes;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenb
    public final List zzk() {
        List routes = this.zze.getRoutes();
        Intrinsics.checkNotNullExpressionValue(routes, "getRoutes(...)");
        return routes;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenb
    public final RouteListingPreference zzl() {
        return this.zze.getRouteListingPreference();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenb
    public final MediaRouter2.ScanToken zzm(MediaRouter2.ScanRequest scanRequest) {
        Intrinsics.checkNotNullParameter(scanRequest, "scanRequest");
        MediaRouter2.ScanToken scanTokenRequestScan = this.zze.requestScan(scanRequest);
        Intrinsics.checkNotNullExpressionValue(scanTokenRequestScan, "requestScan(...)");
        return scanTokenRequestScan;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenb
    public final void zzn(MediaRouter2.ScanToken scanToken) {
        if (scanToken != null) {
            this.zze.cancelScanRequest(scanToken);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenb
    public final void zzo(MediaRouter2$RouteCallback routeCallback) {
        Intrinsics.checkNotNullParameter(routeCallback, "routeCallback");
        this.zze.registerRouteCallback(ExecutorsKt.asExecutor(this.zzd), routeCallback, zzf);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenb
    public final void zzp(MediaRouter2$RouteCallback routeCallback) {
        Intrinsics.checkNotNullParameter(routeCallback, "routeCallback");
        this.zze.unregisterRouteCallback(routeCallback);
    }
}
