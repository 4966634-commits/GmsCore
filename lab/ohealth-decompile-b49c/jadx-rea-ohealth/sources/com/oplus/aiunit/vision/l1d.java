package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.clockwork.companion.partnerapi.AppNotificationConfig;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.google.android.libraries.wear.companion.settings.SettingsModel;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.notification.PartnerApiHelperWrapper;
import com.heytap.health.watch.notification.impl.ui.NotificationSyncAdapter;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u0011J\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010$J+\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020(H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u001cH\u0002¢\u0006\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/l1d;", "", "<init>", "()V", "Lcom/google/android/libraries/wear/companion/settings/manager/WatchSettingsModel;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/google/android/libraries/wear/companion/settings/manager/WatchSettingsModel;", "Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationFilteringModel;", "g", "()Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationFilteringModel;", "", "isOpen", "o", "(Z)Z", "", "Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$b;", "c", "()Ljava/util/List;", "", "packageName", "n", "(Ljava/lang/String;Z)Z", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "e", "()Lcom/google/android/libraries/wear/companion/watch/Watch;", TtmlNode.ATTR_TTS_ORIGIN, TtmlNode.TAG_P, "(Ljava/util/List;)Ljava/util/List;", "Lcom/google/android/clockwork/companion/partnerapi/AppNotificationConfig;", "f", "j", "(Ljava/lang/String;)Z", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Z)Lcom/google/android/clockwork/companion/partnerapi/AppNotificationConfig;", "appNotificationConfig", "b", "(Lcom/google/android/clockwork/companion/partnerapi/AppNotificationConfig;)Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$b;", "configList", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Z)Ljava/util/List;", "", "d", "(Z)I", "code", "k", "(I)Z", DBTableConstants.BreathRateTable.CONFIG, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/google/android/clockwork/companion/partnerapi/AppNotificationConfig;)Z", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class l1d {

    @NotNull
    public static final l1d a = new l1d();

    public static final int q(NotificationSyncAdapter.Item item, NotificationSyncAdapter.Item item2) {
        if (item.getSwitchStatus() && !item2.getSwitchStatus()) {
            return 1;
        }
        if (item.getSwitchStatus() || !item2.getSwitchStatus()) {
            return Collator.getInstance(Locale.CHINESE).compare(item.getAppName(), item2.getAppName());
        }
        return -1;
    }

    public final NotificationSyncAdapter.Item b(AppNotificationConfig appNotificationConfig) {
        String packageName = appNotificationConfig.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return new NotificationSyncAdapter.Item(0, packageName, appNotificationConfig.getAppName(), i(appNotificationConfig));
    }

    @NotNull
    public final List<NotificationSyncAdapter.Item> c() {
        ArrayList arrayList = new ArrayList();
        try {
            List<AppNotificationConfig> listF = f();
            if (!listF.isEmpty()) {
                for (AppNotificationConfig appNotificationConfig : listF) {
                    f2b.c("NTF_WearOSUtils", "getAllAppInfos, config: " + appNotificationConfig);
                    arrayList.add(b(appNotificationConfig));
                }
            }
        } catch (Exception unused) {
            f2b.g("NTF_WearOSUtils", "getAllAppInfos, PartnerApiTimeoutException");
        }
        return p(arrayList);
    }

    public final int d(boolean isOpen) {
        return isOpen ? 2 : 1;
    }

    public final Watch e() {
        ip4 ip4Var = lo4.managerApi;
        Watch watch = null;
        if (ip4Var.getNodeByMac(ip4Var.getCurrActiveMac()) != null) {
            CompanionSdk companionSdk = CompanionSdk.INSTANCE;
            if (companionSdk.isInitialized()) {
                Result<List<Watch>, WatchApi.PairedWatchesError> currentValue = companionSdk.getApiProvider().getWatchApi().getPairedWatches().getCurrentValue();
                if (currentValue != null) {
                    Object zza = currentValue.getZza();
                    if (zza instanceof com.google.android.libraries.wear.common.result.zza) {
                        zza = null;
                    }
                    List list = (List) zza;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Watch watch2 = (Watch) it.next();
                            if (TextUtils.equals(watch2.getMacAddress().orNull(), lo4.managerApi.getCurrActiveMac())) {
                                watch = watch2;
                                break;
                            }
                        }
                        f2b.o("NTF_WearOSUtils", "[getCurrentWatch] --> watch=" + watch);
                        return watch;
                    }
                }
                f2b.g("NTF_WearOSUtils", "getCurrentWatch error, no devices");
            }
        }
        return null;
    }

    public final List<AppNotificationConfig> f() {
        List<AppNotificationConfig> listE = PartnerApiHelperWrapper.e(jf8.a());
        ArrayList arrayList = new ArrayList();
        List<AppNotificationConfig> list = listE;
        if (list != null && !list.isEmpty()) {
            for (AppNotificationConfig appNotificationConfig : listE) {
                String packageName = appNotificationConfig.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                if (j(packageName) && appNotificationConfig.getCanChangeMuteSetting()) {
                    Intrinsics.checkNotNull(appNotificationConfig);
                    arrayList.add(appNotificationConfig);
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public final NotificationFilteringModel g() {
        SettingsModel settingsModel;
        Watch watchE = e();
        if (watchE == null || (settingsModel = watchE.getSettingsModel()) == null) {
            return null;
        }
        return settingsModel.getNotificationFilteringModel();
    }

    @Nullable
    public final WatchSettingsModel h() {
        SettingsModel settingsModel;
        Watch watchE = e();
        if (watchE == null || (settingsModel = watchE.getSettingsModel()) == null) {
            return null;
        }
        return settingsModel.getWatchSettingsModel();
    }

    public final boolean i(AppNotificationConfig config) {
        return config.getNotificationStatus() == 2;
    }

    public final boolean j(String packageName) {
        Intent launchIntentForPackage = jf8.a().getPackageManager().getLaunchIntentForPackage(packageName);
        if (launchIntentForPackage != null) {
            String action = launchIntentForPackage.getAction();
            Set<String> categories = launchIntentForPackage.getCategories();
            if (Intrinsics.areEqual("android.intent.action.MAIN", action) && categories != null && categories.contains("android.intent.category.LAUNCHER")) {
                return true;
            }
        }
        return false;
    }

    public final boolean k(int code) {
        return code == 0;
    }

    public final List<AppNotificationConfig> l(List<? extends AppNotificationConfig> configList, boolean isOpen) {
        ArrayList arrayList = new ArrayList();
        for (AppNotificationConfig appNotificationConfig : configList) {
            if (i(appNotificationConfig) != isOpen) {
                AppNotificationConfig appNotificationConfigA = AppNotificationConfig.newBuilder().e(appNotificationConfig.getPackageName()).d(d(isOpen)).a();
                Intrinsics.checkNotNull(appNotificationConfigA);
                arrayList.add(appNotificationConfigA);
            }
        }
        return arrayList;
    }

    public final AppNotificationConfig m(String packageName, boolean isOpen) {
        return AppNotificationConfig.newBuilder().e(packageName).d(d(isOpen)).a();
    }

    public final boolean n(@NotNull String packageName, boolean isOpen) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        int iF = PartnerApiHelperWrapper.f(jf8.a(), m(packageName, isOpen));
        f2b.c("NTF_WearOSUtils", "setAppSwitchStatus, packageName: " + packageName + ", setCode: " + iF);
        return k(iF);
    }

    public final boolean o(boolean isOpen) {
        try {
            Context contextA = jf8.a();
            List<AppNotificationConfig> listF = f();
            if (listF.isEmpty()) {
                return false;
            }
            return PartnerApiHelperWrapper.d(contextA, l(listF, isOpen));
        } catch (Exception unused) {
            f2b.g("NTF_WearOSUtils", "setMainSwitchStatus, PartnerApiTimeoutException");
            return false;
        }
    }

    public final List<NotificationSyncAdapter.Item> p(List<NotificationSyncAdapter.Item> origin) {
        if (origin.isEmpty()) {
            return origin;
        }
        Collections.sort(origin, new Comparator() { // from class: com.oplus.aiunit.vision.k1d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return l1d.q((NotificationSyncAdapter.Item) obj, (NotificationSyncAdapter.Item) obj2);
            }
        });
        return origin;
    }
}
