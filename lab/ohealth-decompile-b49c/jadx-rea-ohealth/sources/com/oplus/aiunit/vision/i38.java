package com.oplus.aiunit.vision;

import android.app.Notification;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.health.international.BuildConfig;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.heytap.health.watch.notification.NotificationRoomBean;
import com.heytap.health.watch.notification.impl.fluid.ImageBean;
import com.heytap.health.watch.notification.impl.fluid.TextBean;
import com.heytap.health.watch.notification.impl.module.NotificationModule;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\u0010\r\n\u0002\b\b\u0018\u0000 ,2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010#J)\u0010'\u001a\u0004\u0018\u00010\t2\u0016\u0010&\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010%0$\"\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/i38;", "", "<init>", "()V", "Landroid/service/notification/StatusBarNotification;", "sbn", "", "n", "(Landroid/service/notification/StatusBarNotification;)V", "", "packageName", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "bean", "g", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)V", "Landroid/os/Bundle;", "bundle", CmcdData.STREAM_TYPE_LIVE, "(Landroid/os/Bundle;)V", "capsuleJson", "Lkotlin/Pair;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "bitmap", "titleB", "titleB1", "textC2", "f", "(Landroid/os/Bundle;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "key", DBAssessmentRecord.EXTRA, "k", "(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;", "", "", "values", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([Ljava/lang/CharSequence;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "tag", "b", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFluidManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FluidManager.kt\ncom/heytap/health/watch/notification/impl/fluid/FluidManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,240:1\n1869#2,2:241\n774#2:243\n865#2,2:244\n1869#2,2:246\n13472#3,2:248\n*S KotlinDebug\n*F\n+ 1 FluidManager.kt\ncom/heytap/health/watch/notification/impl/fluid/FluidManager\n*L\n92#1:241,2\n193#1:243\n193#1:244,2\n199#1:246,2\n223#1:248,2\n*E\n"})
/* loaded from: classes2.dex */
public final class i38 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String c = BuildConfig.APPLICATION_ID;

    @NotNull
    public static final Lazy<Set<String>> d = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.g38
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return i38.j();
        }
    });

    @NotNull
    public static final Lazy<Map<String, AppLocalInfo>> e = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.h38
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return i38.c();
        }
    });

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String tag = "NTF_Fluid";

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0014\u0010 \u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0017R\u0014\u0010!\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\u0017¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/i38$a;", "", "<init>", "()V", "Landroid/service/notification/StatusBarNotification;", "sbn", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/service/notification/StatusBarNotification;)V", "", "", "fluidCache$delegate", "Lkotlin/Lazy;", "b", "()Ljava/util/Set;", "fluidCache", "", "Lcom/oplus/aiunit/vision/ji0;", "LOCAL_SUPPORT_APPS$delegate", "c", "()Ljava/util/Map;", "LOCAL_SUPPORT_APPS", "ZOMATO", "Ljava/lang/String;", "GOOGLE_MAP", "UBER_EATS", "OLA", "GRAB", "UBER", "BOLT", "ZALO", "BLINKIT", "DELIVEROO", "SELF", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.i38$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull StatusBarNotification sbn) {
            Intrinsics.checkNotNullParameter(sbn, "sbn");
            if (Build.VERSION.SDK_INT >= 36 && c().containsKey(sbn.getPackageName())) {
                boolean zHasPromotableCharacteristics = sbn.getNotification().hasPromotableCharacteristics();
                f2b.o("NTF_", sbn.getPackageName() + ", hasPromotableCharacteristics=" + zHasPromotableCharacteristics);
                if (zHasPromotableCharacteristics && mwc.a(lo4.managerApi.getCurrActiveMac()).j3()) {
                    com.heytap.health.watch.notification.impl.whitelist.a aVar = com.heytap.health.watch.notification.impl.whitelist.a.a;
                    String packageName = sbn.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    if (aVar.o(packageName)) {
                        NotificationModule.a.z(sbn);
                        return;
                    }
                }
            }
            if (b().contains(sbn.getKey())) {
                NotificationModule.a.j(sbn);
            }
        }

        @NotNull
        public final Set<String> b() {
            return (Set) i38.d.getValue();
        }

        @NotNull
        public final Map<String, AppLocalInfo> c() {
            return (Map) i38.e.getValue();
        }

        public Companion() {
        }
    }

    public static final Map c() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("com.application.zomato", new AppLocalInfo("Zomato", com.heytap.health.watch.notification.impl.R$drawable.icon_zomato, "com.application.zomato"));
        linkedHashMap.put("com.google.android.apps.maps", new AppLocalInfo("GoogleMap", com.heytap.health.watch.notification.impl.R$drawable.icon_google_map, "com.google.android.apps.maps"));
        linkedHashMap.put("com.ubercab.eats", new AppLocalInfo("Uber Eats", com.heytap.health.watch.notification.impl.R$drawable.icon_uber_eats, "com.ubercab.eats"));
        linkedHashMap.put("com.autocab.MxTaxiQuintanaRoo", new AppLocalInfo("Ola", com.heytap.health.watch.notification.impl.R$drawable.icon_ola, "com.autocab.MxTaxiQuintanaRoo"));
        linkedHashMap.put("com.grabtaxi.passenger", new AppLocalInfo("Garb", com.heytap.health.watch.notification.impl.R$drawable.icon_grab, "com.grabtaxi.passenger"));
        linkedHashMap.put("com.ubercab", new AppLocalInfo("Uber", com.heytap.health.watch.notification.impl.R$drawable.icon_uber, "com.ubercab"));
        linkedHashMap.put("ee.mtakso.client", new AppLocalInfo("Bolt", com.heytap.health.watch.notification.impl.R$drawable.icon_bolt, "ee.mtakso.client"));
        linkedHashMap.put("com.zing.zalo", new AppLocalInfo("Zalo", com.heytap.health.watch.notification.impl.R$drawable.icon_zalo, "com.zing.zalo"));
        linkedHashMap.put("com.grofers.customerapp", new AppLocalInfo("Blinkit", com.heytap.health.watch.notification.impl.R$drawable.icon_blinkit, "com.grofers.customerapp"));
        linkedHashMap.put("com.deliveroo.orderapp", new AppLocalInfo("Deliveroo", com.heytap.health.watch.notification.impl.R$drawable.icon_deliveroo, "com.deliveroo.orderapp"));
        String str = c;
        linkedHashMap.put(str, new AppLocalInfo("Health", 0, str));
        return linkedHashMap;
    }

    public static final Set j() {
        return new LinkedHashSet();
    }

    public final void f(Bundle bundle, Bitmap bitmap, String titleB, String titleB1, String textC2) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        if (bitmap != null) {
            String strG = o6b.g(String.valueOf(Arrays.hashCode(swc.a.e(bitmap))));
            Intrinsics.checkNotNullExpressionValue(strG, "strToMD5(...)");
            arrayList.add(new ImageBean("{" + strG + "}_D1", "D1", bitmap, false, 8, null));
            arrayList.add(new ImageBean("{" + strG + "}_A", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, bitmap, false, 8, null));
            arrayList.add(new ImageBean("{" + strG + "}_A1", "A1", bitmap, false, 8, null));
        }
        bundle.putParcelableArrayList("KEY_IMAGES", arrayList);
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        if (titleB.length() > 0) {
            arrayList2.add(new TextBean(titleB, "B", -1, 0L, false, 0, 56, null));
        }
        if (titleB1.length() > 0) {
            arrayList2.add(new TextBean(titleB1, "B1", -1, 0L, false, 0, 56, null));
        }
        if (textC2.length() > 0) {
            arrayList2.add(new TextBean(textC2, "C2", -2500135, 0L, false, 0, 56, null));
        }
        f2b.c(this.tag, "buildNewPbData: b=" + titleB + " b1=" + titleB1 + " c2=" + textC2);
        bundle.putParcelableArrayList("KEY_TEXTS", arrayList2);
    }

    public final void g(@NotNull HealthNotificationBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        HealthNotificationBean healthNotificationBeanCopy$default = HealthNotificationBean.copy$default(bean, 0, 0, 0, 0, 0, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, null, null, null, null, Integer.MAX_VALUE, null);
        healthNotificationBeanCopy$default.setAppName("ignore");
        com.heytap.health.watch.notification.a.a.e(healthNotificationBeanCopy$default);
        INSTANCE.b().remove(bean.getKey());
    }

    public final void h(@NotNull String packageName) {
        String packageName2 = packageName;
        Intrinsics.checkNotNullParameter(packageName2, "packageName");
        Set<String> setB = INSTANCE.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setB) {
            if (StringsKt.contains$default((CharSequence) obj, (CharSequence) packageName2, false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        List list = CollectionsKt.toList(arrayList);
        if (list.isEmpty()) {
            f2b.o(this.tag, "dismissNotifyFluidByPackage: no fluid card for " + packageName2);
            return;
        }
        f2b.o(this.tag, "dismissNotifyFluidByPackage: package=" + packageName2 + ", count=" + list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g(new HealthNotificationBean(0, 0, 0, 0, 0, 0L, 0L, (String) it.next(), null, null, null, packageName2, null, null, null, null, packageName, null, null, null, null, false, false, false, false, false, null, null, null, null, null, 2147415935, null));
            packageName2 = packageName;
        }
    }

    public final String i(CharSequence... values) {
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                return null;
            }
            CharSequence charSequence = values[i];
            String string = charSequence != null ? charSequence.toString() : null;
            if (string != null && !StringsKt.isBlank(string)) {
                return string;
            }
            i++;
        }
    }

    public final String k(String key, Bundle extra) {
        CharSequence charSequence = extra.getCharSequence(key);
        if (charSequence == null || charSequence.length() == 0) {
            return null;
        }
        return charSequence.toString();
    }

    public final void l(Bundle bundle) {
        StringBuilder sb = new StringBuilder();
        Set<String> setKeySet = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        for (String str : setKeySet) {
            sb.append(str + " = " + bundle.get(str) + "\n");
        }
        f2b.c(this.tag, "sendCardData: " + ((Object) sb));
    }

    public final Pair<String, String> m(String capsuleJson) {
        String strB;
        String strB2;
        if (capsuleJson == null || capsuleJson.length() == 0) {
            return new Pair<>("", "");
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(capsuleJson).optJSONObject("capsuleData");
            if (jSONObjectOptJSONObject == null) {
                return new Pair<>("", "");
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("firstTitle");
            if (jSONObjectOptJSONObject2 == null || (strB = j38.b(jSONObjectOptJSONObject2, "text")) == null) {
                strB = "";
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("lastTitle");
            if (jSONObjectOptJSONObject3 == null || (strB2 = j38.b(jSONObjectOptJSONObject3, "text")) == null) {
                strB2 = "";
            }
            return new Pair<>(strB, strB2);
        } catch (Exception e2) {
            f2b.v("NTF_Fluid", "parseCapsuleData error: " + e2.getMessage());
            return new Pair<>("", "");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f9 A[PHI: r2
  0x00f9: PHI (r2v4 java.lang.String) = (r2v3 java.lang.String), (r2v13 java.lang.String), (r2v17 java.lang.String) binds: [B:25:0x00d6, B:27:0x00de, B:32:0x00f5] A[DONT_GENERATE, DONT_INLINE]] */
    @RequiresApi(36)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(@NotNull StatusBarNotification sbn) {
        Bitmap bitmapE;
        Drawable drawableLoadDrawable;
        String str;
        Drawable drawableLoadDrawable2;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        Bundle bundle = new Bundle();
        Notification notification = sbn.getNotification();
        Bundle bundle2 = notification.extras;
        Intrinsics.checkNotNull(bundle2);
        l(bundle2);
        Icon largeIcon = notification.getLargeIcon();
        if (largeIcon == null || (drawableLoadDrawable2 = largeIcon.loadDrawable(jf8.a())) == null || (bitmapE = DrawableKt.toBitmap$default(drawableLoadDrawable2, 0, 0, null, 7, null)) == null) {
            Icon smallIcon = notification.getSmallIcon();
            if (smallIcon == null || (drawableLoadDrawable = smallIcon.loadDrawable(jf8.a())) == null) {
                a1d a1dVar = a1d.a;
                String packageName = sbn.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                bitmapE = a1dVar.e(packageName);
            } else {
                bitmapE = DrawableKt.toBitmap$default(drawableLoadDrawable, 0, 0, null, 7, null);
            }
        }
        bundle.putParcelable("D1", bitmapE);
        Pair<String, String> pairM = m(bundle2.getString("oplus.livealert.capsule"));
        String string = StringsKt.trim((CharSequence) (pairM.component1() + pairM.component2())).toString();
        if (string.length() == 0) {
            String strI = i(notification.getShortCriticalText(), k(NotificationCompat.EXTRA_TITLE, bundle2));
            string = strI == null ? "" : strI;
        }
        String strI2 = i(k(NotificationCompat.EXTRA_TITLE, bundle2), k(NotificationCompat.EXTRA_TITLE_BIG, bundle2));
        String str2 = strI2 == null ? "" : strI2;
        String strK = k(NotificationCompat.EXTRA_SUB_TEXT, bundle2);
        if (strK == null && (strK = k(NotificationCompat.EXTRA_TEXT, bundle2)) == null) {
            com.heytap.health.watch.notification.impl.whitelist.a aVar = com.heytap.health.watch.notification.impl.whitelist.a.a;
            String packageName2 = sbn.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
            NotificationRoomBean notificationRoomBeanR = aVar.r(packageName2);
            strK = notificationRoomBeanR != null ? notificationRoomBeanR.getAppName() : null;
            if (strK == null) {
                str = "";
            }
        } else {
            str = strK;
        }
        bundle.putString("B", string);
        bundle.putString("B1", str2);
        bundle.putString("C2", str);
        f(bundle, bitmapE, string, str2, str);
        com.heytap.health.watch.notification.a.a.a(HealthNotificationBean.INSTANCE.a(sbn), bundle);
        Set<String> setB = INSTANCE.b();
        String key = sbn.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        setB.add(key);
    }
}
