package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcuw {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzA(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        ConnectionType connectionType = ConnectionType.UNTETHERED;
        WatchSetupStatus watchSetupStatus = WatchSetupStatus.STARTED;
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(connectionType, SetsKt.setOf(watchSetupStatus)), TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{watchSetupStatus, WatchSetupStatus.FINISHED}))));
        zzcvb.zze(connectionParams, "audit_recording/data/event", "privacy_settings");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzB(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        ConnectionType connectionType = ConnectionType.UNTETHERED;
        WatchSetupStatus watchSetupStatus = WatchSetupStatus.STARTED;
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(connectionType, SetsKt.setOf(watchSetupStatus)), TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf(watchSetupStatus))));
        zzcvb.zzd(connectionParams, "protogensettings/supported_locales/supported_locales");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzC(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf(WatchSetupStatus.STARTED))));
        zzcvb.zzd(connectionParams, "settings/com.google.android.clockwork.settings.SETTINGS");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzD(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{WatchSetupStatus.STARTED, WatchSetupStatus.FINISHED}))));
        zzcvb.zzd(connectionParams, "accounts/data/wear_installed_accounts");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzE(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{WatchSetupStatus.STARTED, WatchSetupStatus.FINISHED}))));
        zzcvb.zze(connectionParams, "tiles/data");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzF(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{WatchSetupStatus.STARTED, WatchSetupStatus.FINISHED}))));
        zzcvb.zzd(connectionParams, "active/data/active_watch_face", "favorites/data/favorites_order");
        zzcvb.zze(connectionParams, "complication_providers/data/provider_app", "favorites/data/favorite", "watch_face", "flavors/data/flavor");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzG(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{WatchSetupStatus.STARTED, WatchSetupStatus.FINISHED}))));
        zzcvb.zzd(connectionParams, "dynamic_ringer/status");
        zzcvb.zze(connectionParams, "protogensettings/notification_settings");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzH(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{WatchSetupStatus.STARTED, WatchSetupStatus.FINISHED}))));
        zzcvb.zze(connectionParams, "friendlyappnames", "installed_app/data/installed_apps");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzI(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{WatchSetupStatus.STARTED, WatchSetupStatus.FINISHED}))));
        zzcvb.zzd(connectionParams, "license_v2/data/license_index", "license_v2/data/app_license_details");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzJ(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{WatchSetupStatus.STARTED, WatchSetupStatus.FINISHED}))));
        zzcvb.zzd(connectionParams, "protogensettings/muted_apps/muted_apps", "protogensettings/time/is_24_hour_format", "protogensettings/unread_dot", "protogensettings/wrist_orientation");
        zzcvb.zze(connectionParams, "protogensettings/accessibility", "protogensettings/display", "protogensettings/safety_settings", "protogensettings/modes");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzK(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{WatchSetupStatus.STARTED, WatchSetupStatus.FINISHED}))));
        zzcvb.zze(connectionParams, "/bugreport/bugreport", "/bugreport/screenshot", "/bugreport/screen-recording");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzL(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{WatchSetupStatus.STARTED, WatchSetupStatus.FINISHED}))));
        zzcvb.zze(connectionParams, "batterystate");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzM(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{WatchSetupStatus.STARTED, WatchSetupStatus.FINISHED}))));
        zzcvb.zze(connectionParams, zzcwm.zzn);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzN(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{WatchSetupStatus.STARTED, WatchSetupStatus.FINISHED}))));
        zzcvb.zzd(connectionParams, "setup/restricted");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzO(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{WatchSetupStatus.STARTED, WatchSetupStatus.FINISHED}))));
        String strZza = zzpw.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzcvb.zzd(connectionParams, strZza);
        return Unit.INSTANCE;
    }

    public static final List zza() {
        return CollectionsKt.listOf((Object[]) new zzcub[]{zzcvb.zza(zzcuv.zza), zzcvb.zza(zzcuc.zza), zzcvb.zza(zzcum.zza), zzcvb.zza(zzcun.zza), zzcvb.zza(zzcuo.zza), zzcvb.zza(zzcup.zza), zzcvb.zza(zzcuq.zza), zzcvb.zza(zzcur.zza), zzcvb.zza(zzcus.zza), zzcvb.zza(zzcut.zza), zzcvb.zza(zzcuu.zza), zzcvb.zza(zzcud.zza), zzcvb.zza(zzcue.zza), zzcvb.zza(zzcuf.zza), zzcvb.zza(zzcug.zza), zzcvb.zza(zzcuh.zza), zzcvb.zza(zzcui.zza), zzcvb.zza(zzcuj.zza), zzcvb.zza(zzcuk.zza), zzcvb.zza(zzcul.zza)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzv(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        ConnectionType connectionType = ConnectionType.UNTETHERED;
        WatchSetupStatus watchSetupStatus = WatchSetupStatus.STARTED;
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(connectionType, SetsKt.setOf(watchSetupStatus)), TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{watchSetupStatus, WatchSetupStatus.FINISHED}))));
        zzcvb.zzb(connectionParams, "com.google.android.wearable.app", "com.google.android.wearable.setupwizard");
        zzcvb.zzc(connectionParams, "media_notification_message_watch", "fall_detection_capability", "wifi", "speaker", "cellular", "accounts", "legacy_calling", "setup_protocomm_channel", "wifi_ap_list_supported", "capability_wear_1p_license_v2", "capability_phone_switching", "battery_api_v2", "/account/capability/watch/account_apis", "3p_oauth_provider", "handle_remote_intent", "handle_remote_intent_data", "calendar_event_handler", "le_handle_remote_action", "third_party_media_controls");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzw(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        ConnectionType connectionType = ConnectionType.UNTETHERED;
        WatchSetupStatus watchSetupStatus = WatchSetupStatus.STARTED;
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(connectionType, SetsKt.setOf(watchSetupStatus)), TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{watchSetupStatus, WatchSetupStatus.FINISHED}))));
        zzcvb.zzd(connectionParams, "esim/capability/home", "esim/capability/companion");
        zzcvb.zze(connectionParams, "esim/data");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzx(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        ConnectionType connectionType = ConnectionType.UNTETHERED;
        WatchSetupStatus watchSetupStatus = WatchSetupStatus.STARTED;
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(connectionType, SetsKt.setOf(watchSetupStatus)), TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{watchSetupStatus, WatchSetupStatus.FINISHED}))));
        zzcvb.zzd(connectionParams, "lock_screen/data/supported_lock_screen_types");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzy(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        ConnectionType connectionType = ConnectionType.UNTETHERED;
        WatchSetupStatus watchSetupStatus = WatchSetupStatus.STARTED;
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(connectionType, SetsKt.setOf(watchSetupStatus)), TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{watchSetupStatus, WatchSetupStatus.FINISHED}))));
        zzcvb.zzd(connectionParams, "protogensettings/network_state/proxy_dns_servers");
        zzcvb.zze(connectionParams, "protogensettings/location/combined_location", "protogensettings/location/network_location_opt_in", "protogensettings/lock_status/lock_status");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzz(zzcub connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "$this$connectionParams");
        ConnectionType connectionType = ConnectionType.UNTETHERED;
        WatchSetupStatus watchSetupStatus = WatchSetupStatus.STARTED;
        connectionParams.zzb(MapsKt.mapOf(TuplesKt.to(connectionType, SetsKt.setOf(watchSetupStatus)), TuplesKt.to(ConnectionType.RESTRICTED, SetsKt.setOf((Object[]) new WatchSetupStatus[]{watchSetupStatus, WatchSetupStatus.FINISHED}))));
        zzcvb.zzd(connectionParams, "settings/home_info", "system_logging/settings", "setup/oem_setup_info");
        return Unit.INSTANCE;
    }
}
