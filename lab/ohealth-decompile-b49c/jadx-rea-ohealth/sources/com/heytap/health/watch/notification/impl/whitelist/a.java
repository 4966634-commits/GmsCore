package com.heytap.health.watch.notification.impl.whitelist;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.watch.commonnotification.NotificationSwitches;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.heytap.health.watch.notification.NotificationRoomBean;
import com.heytap.health.watch.notification.impl.R$string;
import com.heytap.health.watch.notification.impl.whitelist.NotificationRoom;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.NotificationRoomBeanStatus;
import com.oplus.aiunit.vision.axc;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i38;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mwc;
import com.oplus.aiunit.vision.mzc;
import com.oplus.aiunit.vision.qyc;
import com.oplus.aiunit.vision.rzc;
import com.oplus.aiunit.vision.xim;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0019\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u0003J\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0003J\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\bJ\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010\u0003J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0002¢\u0006\u0004\b)\u0010\u0017J\u001d\u0010+\u001a\u00020\t2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010!J\u001f\u00100\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u000eH\u0002¢\u0006\u0004\b2\u0010#J\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u00020\u0012H\u0002¢\u0006\u0004\b5\u00106J#\u00108\u001a\b\u0012\u0004\u0012\u0002040\u001a2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0002¢\u0006\u0004\b8\u00109J\u0019\u0010:\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u0010!R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010<R \u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010?R \u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010?¨\u0006B"}, d2 = {"Lcom/heytap/health/watch/notification/impl/whitelist/a;", "", "<init>", "()V", "", "packageName", "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Z", "", "y", "w", "t", "status", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;Z)I", "x", "Lcom/heytap/health/watch/notification/NotificationRoomBean;", "r", "(Ljava/lang/String;)Lcom/heytap/health/watch/notification/NotificationRoomBean;", "", CmcdData.STREAMING_FORMAT_SS, "()Ljava/util/List;", "b", "(Ljava/lang/String;)I", "", "beans", "c", "(Ljava/util/List;)I", "z", "o", "j", "(Ljava/lang/String;)Ljava/lang/String;", "q", "()I", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "g", "f", "k", "packages", TtmlNode.TAG_P, "(Ljava/util/List;)V", "u", "feature", "newStatus", "v", "(Ljava/lang/String;Z)Z", CmcdData.STREAMING_FORMAT_HLS, "item", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watch/notification/NotificationRoomBean;)J", "items", "n", "(Ljava/util/List;)Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "mPackageSwitchCache", "", "Ljava/util/Map;", "onSwitch", "offSwitch", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationRoomHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationRoomHolder.kt\ncom/heytap/health/watch/notification/impl/whitelist/NotificationRoomHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,736:1\n1869#2,2:737\n1869#2,2:739\n*S KotlinDebug\n*F\n+ 1 NotificationRoomHolder.kt\ncom/heytap/health/watch/notification/impl/whitelist/NotificationRoomHolder\n*L\n87#1:737,2\n312#1:739,2\n*E\n"})
/* loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, Boolean> mPackageSwitchCache = new ConcurrentHashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, Integer> onSwitch;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, Integer> offSwitch;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/watch/notification/impl/whitelist/a$a", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.impl.whitelist.a$a, reason: collision with other inner class name */
    public static final class C0418a implements jp4.b {
        public final /* synthetic */ Ref.BooleanRef a;
        public final /* synthetic */ CountDownLatch b;

        public C0418a(Ref.BooleanRef booleanRef, CountDownLatch countDownLatch) {
            this.a = booleanRef;
            this.b = countDownLatch;
        }

        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(boolean success, int code) {
            if (success) {
                this.a.element = true;
            }
            this.b.countDown();
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        onSwitch = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        offSwitch = linkedHashMap2;
        linkedHashMap.put("wrist_off_push", Integer.MIN_VALUE);
        linkedHashMap.put("light_up", 1073741824);
        linkedHashMap.put("breeno", 268435456);
        linkedHashMap.put("flashback", 536870912);
        linkedHashMap.put("screen_on_push", 33554432);
        linkedHashMap.put("com.tencent.mm", 67108864);
        linkedHashMap.put("main_switch", Integer.valueOf(C.BUFFER_FLAG_FIRST_SAMPLE));
        linkedHashMap2.put("wrist_off_push", Integer.MAX_VALUE);
        linkedHashMap2.put("light_up", -1073741825);
        linkedHashMap2.put("breeno", -268435457);
        linkedHashMap2.put("flashback", -536870913);
        linkedHashMap2.put("screen_on_push", -33554433);
        linkedHashMap2.put("com.tencent.mm", -67108865);
        linkedHashMap2.put("main_switch", -134217729);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A(@NotNull String packageName, boolean status) {
        boolean zV;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        boolean zIsCurrentConnected = lo4.managerApi.isCurrentConnected();
        boolean z = true;
        if (zIsCurrentConnected) {
            switch (packageName.hashCode()) {
                case -1380919631:
                    if (!packageName.equals("breeno")) {
                        zV = true;
                        z = false;
                        break;
                    } else {
                        zV = v("breeno", status);
                        break;
                    }
                case -1146848041:
                    if (packageName.equals("flashback")) {
                        zV = v("flashback", status);
                        break;
                    }
                    break;
                case -973170826:
                    if (packageName.equals("com.tencent.mm")) {
                        zV = v("com.tencent.mm", status);
                        break;
                    }
                    break;
                case -946668966:
                    if (packageName.equals("wrist_off_push")) {
                        zV = v("wrist_off_push", status);
                        break;
                    }
                    break;
                case -730694534:
                    if (packageName.equals("main_switch")) {
                        zV = v("main_switch", status);
                        break;
                    }
                    break;
                case 848062631:
                    if (packageName.equals("screen_on_push")) {
                        zV = v("screen_on_push", status);
                        break;
                    }
                    break;
                case 991960676:
                    if (packageName.equals("light_up")) {
                        zV = v("light_up", status);
                        break;
                    }
                    break;
            }
        } else {
            zV = true;
        }
        if (zIsCurrentConnected && z && !zV) {
            f2b.v("NTF_RoomHolder", "updateWithSync: not update db");
            return 0;
        }
        int iF = NotificationRoom.INSTANCE.a().g().f(new NotificationRoomBeanStatus(packageName, status));
        if (iF > 0) {
            mPackageSwitchCache.put(packageName, Boolean.valueOf(status));
            if (!zIsCurrentConnected) {
                iin.e(jf8.a().getString(R$string.settings_enable_after_connected));
            }
        }
        return iF;
    }

    public final void a() {
        List<String> listMutableListOf = CollectionsKt.mutableListOf("main_switch", "screen_on_push", "wrist_off_push", "light_up");
        List<NotificationRoomBean> listC = NotificationRoom.INSTANCE.a().g().c(listMutableListOf);
        if (listC == null || listC.size() != listMutableListOf.size()) {
            ArrayList arrayList = new ArrayList();
            p(arrayList);
            f2b.o("NTF_RoomHolder", "checkDefaultSwitches: insert default:" + n(arrayList).size());
        }
    }

    public final int b(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        int iE = NotificationRoom.INSTANCE.a().g().e(new NotificationRoomBean(packageName, "", 0, null, false));
        if (iE > 0) {
            mPackageSwitchCache.remove(packageName);
        }
        return iE;
    }

    public final int c(@NotNull List<NotificationRoomBean> beans) {
        Intrinsics.checkNotNullParameter(beans, "beans");
        int iJ = NotificationRoom.INSTANCE.a().g().j(beans);
        if (iJ > 0) {
            Iterator<NotificationRoomBean> it = beans.iterator();
            while (it.hasNext()) {
                mPackageSwitchCache.remove(it.next().getPackageName());
            }
        }
        return iJ;
    }

    public final void d() {
        b("com.coloros.alarmclock");
    }

    public final void e() throws PackageManager.NameNotFoundException {
        String appName;
        List<NotificationRoomBean> listD = NotificationRoom.INSTANCE.a().g().d();
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (NotificationRoomBean notificationRoomBean : listD) {
            if (notificationRoomBean.getViewType() == 0 && ((appName = notificationRoomBean.getAppName()) == null || appName.length() == 0)) {
                String strI = i(notificationRoomBean.getPackageName());
                if (strI == null || strI.length() == 0) {
                    arrayList.add(notificationRoomBean);
                } else {
                    notificationRoomBean.setAppName(strI);
                    z = true;
                }
            }
        }
        if (z) {
            f2b.o("NTF_RoomHolder", "queryAll: fix appName size = " + NotificationRoom.INSTANCE.a().g().b(listD));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        f2b.o("NTF_RoomHolder", "queryAll: fix appName delete = " + NotificationRoom.INSTANCE.a().g().j(arrayList));
    }

    public final void f() throws PackageManager.NameNotFoundException {
        NotificationRoomBean notificationRoomBean;
        String appName;
        List<String> listK = qyc.a.k();
        if (listK != null) {
            NotificationRoom.Companion aVar = NotificationRoom.INSTANCE;
            List<NotificationRoomBean> listC = aVar.a().g().c(listK);
            if (listC != null) {
                if (listC.size() > 1) {
                    aVar.a().g().j(listC);
                    listC.clear();
                }
                if (listC.size() == 1 && (notificationRoomBean = listC.get(0)) != null && ((appName = notificationRoomBean.getAppName()) == null || appName.length() == 0)) {
                    aVar.a().g().e(notificationRoomBean);
                    listC.clear();
                }
            }
            List<NotificationRoomBean> list = listC;
            if (list != null && !list.isEmpty()) {
                f2b.o("NTF_RoomHolder", "fixMms: mms is exist");
                return;
            }
            PackageManager packageManager = jf8.a().getApplicationContext().getPackageManager();
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            Iterator<T> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                String str = ((ResolveInfo) it.next()).activityInfo.packageName;
                qyc qycVar = qyc.a;
                Intrinsics.checkNotNull(str);
                if (qycVar.g(str)) {
                    a aVar2 = a;
                    String strI = aVar2.i(str);
                    f2b.o("NTF_RoomHolder", "fixMms: insert=" + aVar2.m(new NotificationRoomBean(str, strI, 0, mzc.a.b(strI), qycVar.i(str))) + Consistents.SPLIT_DOS + str);
                    return;
                }
            }
            f2b.v("NTF_RoomHolder", "fixMms: no launch mms exist");
        }
    }

    public final void g() {
        rzc rzcVarG;
        NotificationRoomBean notificationRoomBeanQuery;
        if (xim.o() < 26 || (notificationRoomBeanQuery = (rzcVarG = NotificationRoom.INSTANCE.a().g()).query("com.coloros.weather.service")) == null) {
            return;
        }
        f2b.o("NTF_RoomHolder", "fixWeather: " + rzcVarG.g(new NotificationRoomBean("com.coloros.weather2", notificationRoomBeanQuery.getAppName(), notificationRoomBeanQuery.getViewType(), notificationRoomBeanQuery.getAppNamePy(), notificationRoomBeanQuery.getIsOpen())) + " " + rzcVarG.e(notificationRoomBeanQuery));
    }

    public final int h() {
        int i = l("light_up") ? 1073741824 : 0;
        if (l("wrist_off_push")) {
            i |= Integer.MIN_VALUE;
        }
        if (l("breeno")) {
            i |= 268435456;
        }
        if (l("flashback")) {
            i |= 536870912;
        }
        if (l("screen_on_push")) {
            i |= 33554432;
        }
        if (l("com.tencent.mm")) {
            i |= 67108864;
        }
        NotificationListenerUtil.Companion companion = NotificationListenerUtil.INSTANCE;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        boolean zG = companion.g(contextA);
        if (l("main_switch") && zG) {
            i |= C.BUFFER_FLAG_FIRST_SAMPLE;
        }
        return zG ? i | 3 : i | 1;
    }

    public final String i(String packageName) throws PackageManager.NameNotFoundException {
        try {
            PackageManager packageManager = jf8.a().getApplicationContext().getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 1);
            if (packageInfo == null) {
                return null;
            }
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            return String.valueOf(applicationInfo != null ? applicationInfo.loadLabel(packageManager) : null);
        } catch (Exception e) {
            f2b.g("NTF_RoomHolder", "getAppName: " + e.getMessage());
            return null;
        }
    }

    @NotNull
    public final String j(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return packageName + "_fluid";
    }

    public final List<NotificationRoomBean> k() throws PackageManager.NameNotFoundException {
        f2b.c("NTF_RoomHolder", "getLaunchAppList, brand: " + Build.BRAND + ", model: " + Build.MODEL + ", manufacturer: " + Build.MANUFACTURER);
        ArrayList arrayList = new ArrayList();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        PackageManager packageManager = jf8.a().getApplicationContext().getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            String str = it.next().activityInfo.packageName;
            if (str != null) {
                qyc qycVar = qyc.a;
                if (!qycVar.f(str)) {
                    String strI = i(str);
                    String strU = u(str);
                    arrayList.add(new NotificationRoomBean(strU, strI, 0, mzc.a.b(strI), qycVar.i(strU)));
                }
            }
        }
        f2b.c("NTF_RoomHolder", "[getLaunchAppList] --> " + arrayList);
        p(arrayList);
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(xim.o() >= 26 ? "com.coloros.weather2" : "com.coloros.weather.service", 1);
            String packageName = packageInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            String strI2 = i(packageName);
            String packageName2 = packageInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
            arrayList.add(new NotificationRoomBean(packageName2, strI2, 0, mzc.a.b(strI2), true));
            return arrayList;
        } catch (Exception e) {
            f2b.g("NTF_RoomHolder", "[getLaunchAppList] --> " + e.getMessage());
            return arrayList;
        }
    }

    public final boolean l(@NotNull String packageName) {
        List<String> listK;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (axc.INSTANCE.a().contains(packageName)) {
            return false;
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap = mPackageSwitchCache;
        if (concurrentHashMap.containsKey(packageName)) {
            return Intrinsics.areEqual(concurrentHashMap.get(packageName), Boolean.TRUE);
        }
        qyc qycVar = qyc.a;
        if (qycVar.g(packageName) && (listK = qycVar.k()) != null) {
            for (String str : listK) {
                ConcurrentHashMap<String, Boolean> concurrentHashMap2 = mPackageSwitchCache;
                if (concurrentHashMap2.containsKey(str)) {
                    return Intrinsics.areEqual(concurrentHashMap2.get(str), Boolean.TRUE);
                }
            }
        }
        NotificationRoomBean notificationRoomBeanR = r(packageName);
        if (notificationRoomBeanR != null) {
            return notificationRoomBeanR.getIsOpen();
        }
        f2b.v("NTF_RoomHolder", "getPackageSwitchStatus: default false");
        return false;
    }

    public final long m(NotificationRoomBean item) {
        long jG = NotificationRoom.INSTANCE.a().g().g(item);
        if (jG > 0) {
            mPackageSwitchCache.put(item.getPackageName(), Boolean.valueOf(item.getIsOpen()));
        }
        return jG;
    }

    public final List<Long> n(List<NotificationRoomBean> items) {
        List<Long> listA = NotificationRoom.INSTANCE.a().g().a(items);
        for (NotificationRoomBean notificationRoomBean : items) {
            mPackageSwitchCache.put(notificationRoomBean.getPackageName(), Boolean.valueOf(notificationRoomBean.getIsOpen()));
        }
        return listA;
    }

    public final boolean o(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (Intrinsics.areEqual(packageName, "com.google.android.apps.maps") && mwc.a(lo4.managerApi.getCurrActiveMac()).U2()) {
            f2b.o("NTF_RoomHolder", "isFluidOn: " + packageName + " force ignore");
            return false;
        }
        if (!i38.INSTANCE.c().keySet().contains(packageName)) {
            return false;
        }
        boolean zH = hnh.m("NTF_SP").h(j(packageName), true);
        f2b.o("NTF_RoomHolder", "isFluidOn: " + packageName + zzfjs.zzaO + zH);
        return zH;
    }

    public final void p(List<NotificationRoomBean> packages) {
        packages.add(new NotificationRoomBean("main_switch", "", 1000, "", true));
        packages.add(new NotificationRoomBean("wrist_off_push", "", 990, "", false));
        packages.add(new NotificationRoomBean("cloud_msg", "", 995, "", false));
        packages.add(new NotificationRoomBean("screen_on_push", "", 980, "", false));
        packages.add(new NotificationRoomBean("light_up", "", 970, "", false));
        packages.add(new NotificationRoomBean("breeno", "", 960, "", true));
        packages.add(new NotificationRoomBean("flashback", "", 950, "", true));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0082. Please report as an issue. */
    @SuppressLint({"Range"})
    public final int q() {
        int i;
        int i2;
        Context contextA = jf8.a();
        File databasePath = contextA.getDatabasePath("notification-whitelist.db");
        if (databasePath == null) {
            return s().size();
        }
        if (!databasePath.exists()) {
            f2b.o("NTF_RoomHolder", "oldDataConvert: not exist old db");
            return s().size();
        }
        Cursor cursorQuery = null;
        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(databasePath.getAbsolutePath(), null, 1);
        int size = 0;
        try {
            try {
                try {
                    ArrayList arrayList = new ArrayList();
                    cursorQuery = sQLiteDatabaseOpenDatabase.query("notification_list", null, null, null, null, null, null);
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("packageName"));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("appName"));
                            int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex(TtmlNode.TEXT_EMPHASIS_MARK_OPEN));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("appNameTag"));
                            switch (string.hashCode()) {
                                case -1515670041:
                                    if (string.equals("com.coloros.weather.service")) {
                                        string2 = a.i(string);
                                    }
                                    i2 = 0;
                                    break;
                                case -946668966:
                                    if (!string.equals("wrist_off_push")) {
                                        i2 = 0;
                                        break;
                                    } else {
                                        string2 = contextA.getString(R$string.settings_sync_notification_no_push_wrist_off_title);
                                        i = 990;
                                        i2 = i;
                                        break;
                                    }
                                case -730694534:
                                    if (!string.equals("main_switch")) {
                                        i2 = 0;
                                        break;
                                    } else {
                                        string2 = contextA.getString(com.heytap.health.watch.notification.R$string.settings_sync_notification);
                                        i = 1000;
                                        i2 = i;
                                        break;
                                    }
                                case 848062631:
                                    if (!string.equals("screen_on_push")) {
                                        i2 = 0;
                                        break;
                                    } else {
                                        string2 = contextA.getString(R$string.settings_sync_notification_no_push_screen_on_title);
                                        i = 980;
                                        i2 = i;
                                        break;
                                    }
                                case 991960676:
                                    if (!string.equals("light_up")) {
                                        i2 = 0;
                                        break;
                                    } else {
                                        string2 = contextA.getString(R$string.settings_light_up);
                                        i = 970;
                                        i2 = i;
                                        break;
                                    }
                                default:
                                    i2 = 0;
                                    break;
                            }
                            String str = string2;
                            if (!axc.INSTANCE.a().contains(string)) {
                                arrayList.add(new NotificationRoomBean(string, str, i2, string3, i3 == 1));
                            }
                        }
                        cursorQuery.close();
                        sQLiteDatabaseOpenDatabase.close();
                        f2b.o("NTF_RoomHolder", "oldDataConvert: insert old data size=" + arrayList.size());
                        size = a.n(arrayList).size();
                    }
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                } catch (Exception e) {
                    f2b.g("NTF_RoomHolder", "initInTransport: " + e.getMessage());
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    if (sQLiteDatabaseOpenDatabase != null && sQLiteDatabaseOpenDatabase.isOpen()) {
                    }
                }
                if (sQLiteDatabaseOpenDatabase.isOpen()) {
                    sQLiteDatabaseOpenDatabase.close();
                }
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    try {
                        if (!cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                    } catch (Exception unused) {
                        f2b.o("NTF_RoomHolder", "initInTransport: double close, ignore");
                        throw th;
                    }
                }
                if (sQLiteDatabaseOpenDatabase != null && sQLiteDatabaseOpenDatabase.isOpen()) {
                    sQLiteDatabaseOpenDatabase.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
            f2b.o("NTF_RoomHolder", "initInTransport: double close, ignore");
        }
        databasePath.delete();
        return size > 0 ? size : s().size();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0066  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final NotificationRoomBean r(@NotNull String packageName) {
        String str;
        String strI;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        NotificationRoomBean notificationRoomBeanQuery = NotificationRoom.INSTANCE.a().g().query(packageName);
        if (notificationRoomBeanQuery == null) {
            qyc qycVar = qyc.a;
            if (qycVar.f(packageName) || (strI = i(packageName)) == null) {
                str = packageName;
            } else {
                boolean zI = qycVar.i(packageName);
                str = packageName;
                NotificationRoomBean notificationRoomBean = new NotificationRoomBean(str, strI, 0, mzc.a.b(strI), zI);
                if (a.m(notificationRoomBean) > 0) {
                    f2b.o("NTF_RoomHolder", "query: this package=" + str + " not exit, now insert success");
                    mPackageSwitchCache.put(str, Boolean.valueOf(zI));
                    notificationRoomBeanQuery = notificationRoomBean;
                }
            }
        }
        if (notificationRoomBeanQuery != null) {
            mPackageSwitchCache.put(str, Boolean.valueOf(notificationRoomBeanQuery.getIsOpen()));
        }
        return notificationRoomBeanQuery;
    }

    @NotNull
    public final List<NotificationRoomBean> s() {
        List<NotificationRoomBean> listD = NotificationRoom.INSTANCE.a().g().d();
        for (NotificationRoomBean notificationRoomBean : listD) {
            mPackageSwitchCache.put(notificationRoomBean.getPackageName(), Boolean.valueOf(notificationRoomBean.getIsOpen()));
        }
        return listD;
    }

    public final void t() {
        f2b.o("NTF_RoomHolder", "[reSync] --> ");
        lo4.deviceMultiple.messageApi.j(lo4.managerApi.m(), new MessageEvent(2, 206, null));
    }

    public final String u(String packageName) {
        return qyc.a.g(packageName) ? "com.android.mms" : packageName;
    }

    public final boolean v(String feature, boolean newStatus) throws InterruptedException {
        int iIntValue;
        int iH = h();
        if (newStatus) {
            Integer num = onSwitch.get(feature);
            Intrinsics.checkNotNull(num);
            iIntValue = iH | num.intValue();
        } else {
            Integer num2 = offSwitch.get(feature);
            Intrinsics.checkNotNull(num2);
            iIntValue = iH & num2.intValue();
        }
        f2b.o("NTF_RoomHolder", "[sendFeatureSwitchStatus] --> " + Integer.toBinaryString(iIntValue));
        byte[] byteArray = NotificationSwitches.NotificationSwitchData.newBuilder().setSwitchData(iIntValue).build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        MessageEvent messageEvent = new MessageEvent(2, 84, byteArray);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        lo4.deviceMultiple.messageApi.i(lo4.managerApi.m(), messageEvent, new C0418a(booleanRef, countDownLatch));
        try {
            countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            countDownLatch.countDown();
            f2b.g("NTF_RoomHolder", "[sendFeatureSwitchStatus] --> " + e.getMessage());
        }
        return booleanRef.element;
    }

    public final void w() {
        int iH = h();
        f2b.o("NTF_RoomHolder", "[syncSwitchToDevice] --> " + Integer.toBinaryString(iH));
        byte[] byteArray = NotificationSwitches.NotificationSwitchData.newBuilder().setSwitchData(iH).build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        lo4.deviceMultiple.messageApi.j(lo4.managerApi.m(), new MessageEvent(2, 84, byteArray));
    }

    public final int x(@NotNull String packageName, boolean status) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        int iF = NotificationRoom.INSTANCE.a().g().f(new NotificationRoomBeanStatus(packageName, status));
        if (iF > 0) {
            mPackageSwitchCache.put(packageName, Boolean.valueOf(status));
        }
        return iF;
    }

    public final void y() {
        int iQ = q();
        if (iQ <= 0) {
            f2b.o("NTF_RoomHolder", "updateDbData: no data, insert " + n(k()).size());
            return;
        }
        f2b.o("NTF_RoomHolder", "updateDbData: already size = " + iQ);
        f();
        g();
        d();
        a();
        e();
    }

    public final void z() throws PackageManager.NameNotFoundException {
        List<NotificationRoomBean> listS = s();
        for (NotificationRoomBean notificationRoomBean : listS) {
            String strI = i(notificationRoomBean.getPackageName());
            notificationRoomBean.setAppName(strI);
            notificationRoomBean.setAppNamePy(mzc.a.b(strI));
        }
        f2b.o("NTF_RoomHolder", "updateLanguage: update " + n(listS).size());
    }
}
