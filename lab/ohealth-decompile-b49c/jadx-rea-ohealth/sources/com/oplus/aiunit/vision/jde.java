package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/jde;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class jde {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Map<String, List<Integer>> b = MapsKt.mapOf(TuplesKt.to("android.permission.CAMERA", CollectionsKt.listOf((Object[]) new Integer[]{1, 8})), TuplesKt.to("android.permission.ACCESS_COARSE_LOCATION", CollectionsKt.listOf((Object[]) new Integer[]{5, 8, 13})), TuplesKt.to("android.permission.ACCESS_FINE_LOCATION", CollectionsKt.listOf((Object[]) new Integer[]{5, 8, 13})), TuplesKt.to("android.permission.ACCESS_BACKGROUND_LOCATION", CollectionsKt.listOf((Object[]) new Integer[]{5, 13})), TuplesKt.to("android.permission.READ_CONTACTS", CollectionsKt.listOf(9)), TuplesKt.to("android.permission.READ_CALL_LOG", CollectionsKt.listOf(9)), TuplesKt.to("android.permission.CALL_PHONE", CollectionsKt.listOf(9)), TuplesKt.to("android.permission.ANSWER_PHONE_CALLS", CollectionsKt.listOf(9)), TuplesKt.to("android.permission.SEND_SMS", CollectionsKt.listOf(9)), TuplesKt.to("android.permission.READ_PHONE_STATE", CollectionsKt.listOf((Object[]) new Integer[]{9, 2, 5})), TuplesKt.to("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE", CollectionsKt.listOf((Object[]) new Integer[]{16, 17})), TuplesKt.to("android.permission.PACKAGE_USAGE_STATS", CollectionsKt.listOf(3)), TuplesKt.to("android.permission.READ_CALENDAR", CollectionsKt.listOf(11)), TuplesKt.to("android.permission.WRITE_CALENDAR", CollectionsKt.listOf(11)), TuplesKt.to("android.permission.RECORD_AUDIO", CollectionsKt.listOf(3)), TuplesKt.to("android.permission.READ_EXTERNAL_STORAGE", CollectionsKt.listOf((Object[]) new Integer[]{1, 6, 14})), TuplesKt.to("android.permission.READ_MEDIA_IMAGES", CollectionsKt.listOf((Object[]) new Integer[]{1, 6})), TuplesKt.to("android.permission.READ_MEDIA_AUDIO", CollectionsKt.listOf(14)), TuplesKt.to("android.permission.READ_MEDIA_VISUAL_USER_SELECTED", CollectionsKt.listOf(6)), TuplesKt.to("android.permission.WRITE_EXTERNAL_STORAGE", CollectionsKt.listOf((Object[]) new Integer[]{1, 6})), TuplesKt.to("android.permission.ACTIVITY_RECOGNITION", CollectionsKt.listOf(5)), TuplesKt.to("android.permission.BLUETOOTH_SCAN", CollectionsKt.listOf(8)), TuplesKt.to("android.permission.BLUETOOTH_CONNECT", CollectionsKt.listOf(8)), TuplesKt.to("android.permission.SYSTEM_ALERT_WINDOW", CollectionsKt.listOf(5)));

    @NotNull
    public static final Map<String, Integer> c;

    @NotNull
    public static final Map<String, Integer> d;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010R&\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/jde$a;", "", "<init>", "()V", "", "featureId", "", "perm", "b", "(ILjava/lang/String;)Ljava/lang/String;", "c", "(Ljava/lang/String;)Ljava/lang/String;", "d", "", "permList", "e", "(Ljava/util/List;)Ljava/lang/String;", "stringIdList", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "permFeatureMap", "Ljava/util/Map;", "stringMap", "titleMap", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPermWord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermWord.kt\ncom/heytap/health/base/permission/wxbpermission/PermWord$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,305:1\n1869#2,2:306\n774#2:308\n865#2,2:309\n1869#2:311\n1869#2,2:312\n1870#2:314\n774#2:315\n865#2,2:316\n1869#2,2:318\n*S KotlinDebug\n*F\n+ 1 PermWord.kt\ncom/heytap/health/base/permission/wxbpermission/PermWord$Companion\n*L\n56#1:306,2\n59#1:308\n59#1:309,2\n65#1:311\n66#1:312,2\n65#1:314\n70#1:315\n70#1:316,2\n85#1:318,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.jde$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(List<Integer> stringIdList) {
            String string;
            String string2;
            List<Integer> list = stringIdList;
            if (list == null || list.isEmpty()) {
                return "";
            }
            Context contextA = jf8.a();
            if (stringIdList.size() == 1) {
                return (contextA == null || (string2 = contextA.getString(stringIdList.get(0).intValue())) == null) ? "" : string2;
            }
            Iterator it = CollectionsKt.distinct(stringIdList).iterator();
            String str = "-";
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (contextA == null || (string = contextA.getString(iIntValue)) == null) {
                    string = "";
                }
                str = ((Object) str) + string + "\n-";
            }
            return StringsKt.last(str) == '-' ? StringsKt.dropLast(str, 1) : str;
        }

        @JvmStatic
        @NotNull
        public final String b(int featureId, @NotNull String perm) {
            Intrinsics.checkNotNullParameter(perm, "perm");
            Integer num = (Integer) jde.c.get(perm + featureId);
            if (num == null) {
                return "";
            }
            String string = jf8.a().getString(num.intValue());
            Intrinsics.checkNotNull(string);
            return string;
        }

        @JvmStatic
        @NotNull
        public final String c(@NotNull String perm) {
            Intrinsics.checkNotNullParameter(perm, "perm");
            Integer num = (Integer) jde.d.get(perm);
            if (num == null) {
                return "";
            }
            String string = jf8.a().getString(num.intValue());
            Intrinsics.checkNotNull(string);
            return string;
        }

        @JvmStatic
        @NotNull
        public final String d(@NotNull String perm) {
            Intrinsics.checkNotNullParameter(perm, "perm");
            ArrayList arrayList = new ArrayList();
            List list = (List) jde.b.get(perm);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    Integer num = (Integer) jde.c.get(perm + iIntValue);
                    arrayList.add(Integer.valueOf(num != null ? num.intValue() : -1));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((Number) obj).intValue() != -1) {
                    arrayList2.add(obj);
                }
            }
            return a(arrayList2);
        }

        @JvmStatic
        @NotNull
        public final String e(@NotNull List<String> permList) {
            Intrinsics.checkNotNullParameter(permList, "permList");
            ArrayList arrayList = new ArrayList();
            for (String str : permList) {
                List list = (List) jde.b.get(str);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        Integer num = (Integer) jde.c.get(str + iIntValue);
                        arrayList.add(Integer.valueOf(num != null ? num.intValue() : -1));
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((Number) obj).intValue() != -1) {
                    arrayList2.add(obj);
                }
            }
            return a(arrayList2);
        }

        public Companion() {
        }
    }

    static {
        Pair pair = TuplesKt.to("android.permission.CAMERA1", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_camera_share));
        Pair pair2 = TuplesKt.to("android.permission.CAMERA8", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_camera_pair));
        int i = com.heytap.health.base.R$string.lib_base_permission_location_track;
        Pair pair3 = TuplesKt.to("android.permission.ACCESS_COARSE_LOCATION5", Integer.valueOf(i));
        int i2 = com.heytap.health.base.R$string.lib_base_permission_location_bluetooth_pair_new;
        Pair pair4 = TuplesKt.to("android.permission.ACCESS_COARSE_LOCATION8", Integer.valueOf(i2));
        int i3 = com.heytap.health.base.R$string.lib_base_permission_location_help_device;
        Pair pair5 = TuplesKt.to("android.permission.ACCESS_COARSE_LOCATION13", Integer.valueOf(i3));
        Pair pair6 = TuplesKt.to("android.permission.ACCESS_FINE_LOCATION5", Integer.valueOf(i));
        Pair pair7 = TuplesKt.to("android.permission.ACCESS_FINE_LOCATION8", Integer.valueOf(i2));
        Pair pair8 = TuplesKt.to("android.permission.ACCESS_FINE_LOCATION13", Integer.valueOf(i3));
        Pair pair9 = TuplesKt.to("android.permission.ACCESS_BACKGROUND_LOCATION5", Integer.valueOf(i));
        Pair pair10 = TuplesKt.to("android.permission.ACCESS_BACKGROUND_LOCATION13", Integer.valueOf(i3));
        Pair pair11 = TuplesKt.to("android.permission.READ_CONTACTS9", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_read_contacts_list));
        Pair pair12 = TuplesKt.to("android.permission.READ_CALL_LOG9", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_check_contacts_list));
        Pair pair13 = TuplesKt.to("android.permission.CALL_PHONE9", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_phone_dial));
        Pair pair14 = TuplesKt.to("android.permission.ANSWER_PHONE_CALLS9", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_phone_answer));
        Pair pair15 = TuplesKt.to("android.permission.SEND_SMS9", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_send_sms));
        Pair pair16 = TuplesKt.to("android.permission.READ_PHONE_STATE9", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_read_phone_state_device_call));
        Pair pair17 = TuplesKt.to("android.permission.READ_CALENDAR11", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_calendar));
        Pair pair18 = TuplesKt.to("android.permission.RECORD_AUDIO3", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_record_audio_snore));
        int i4 = com.heytap.health.base.R$string.lib_base_permission_storage_camera_ai;
        Pair pair19 = TuplesKt.to("android.permission.READ_EXTERNAL_STORAGE6", Integer.valueOf(i4));
        Pair pair20 = TuplesKt.to("android.permission.READ_MEDIA_IMAGES6", Integer.valueOf(i4));
        int i5 = com.heytap.health.base.R$string.lib_base_permission_storage_log;
        Pair pair21 = TuplesKt.to("android.permission.READ_MEDIA_AUDIO14", Integer.valueOf(i5));
        Pair pair22 = TuplesKt.to("android.permission.READ_MEDIA_VISUAL_USER_SELECTED6", Integer.valueOf(i4));
        Pair pair23 = TuplesKt.to("android.permission.READ_EXTERNAL_STORAGE14", Integer.valueOf(i5));
        Pair pair24 = TuplesKt.to("android.permission.WRITE_EXTERNAL_STORAGE6", Integer.valueOf(i4));
        Pair pair25 = TuplesKt.to("android.permission.ACTIVITY_RECOGNITION5", Integer.valueOf(com.heytap.health.base.R$string.lib_base_sports_permission_notice_m1));
        int i6 = com.heytap.health.base.R$string.lib_base_sports_permission_nearby_equipment_tip;
        c = MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, pair24, pair25, TuplesKt.to("android.permission.BLUETOOTH_SCAN8", Integer.valueOf(i6)), TuplesKt.to("android.permission.BLUETOOTH_CONNECT8", Integer.valueOf(i6)), TuplesKt.to("android.permission.BLUETOOTH8", Integer.valueOf(i6)), TuplesKt.to("android.permission.BLUETOOTH_ADMIN8", Integer.valueOf(i6)), TuplesKt.to("android.permission.SYSTEM_ALERT_WINDOW5", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_overlay_run)), TuplesKt.to("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE16", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_bind_notification_listener_content_music)), TuplesKt.to("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE17", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_bind_notification_listener_content_notification)), TuplesKt.to("android.permission.PACKAGE_USAGE_STATS3", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_read_stats_sleep_service)));
        Pair pair26 = TuplesKt.to("android.permission.ACTIVITY_RECOGNITION", Integer.valueOf(com.heytap.health.base.R$string.lib_base_sports_permission_notice_t1));
        int i7 = com.heytap.health.base.R$string.lib_base_permission_location_title;
        Pair pair27 = TuplesKt.to("android.permission.ACCESS_COARSE_LOCATION", Integer.valueOf(i7));
        Pair pair28 = TuplesKt.to("android.permission.ACCESS_FINE_LOCATION", Integer.valueOf(i7));
        Pair pair29 = TuplesKt.to("android.permission.ACCESS_BACKGROUND_LOCATION", Integer.valueOf(i7));
        int i8 = com.heytap.health.base.R$string.lib_base_permission_storage_title;
        Pair pair30 = TuplesKt.to("android.permission.READ_EXTERNAL_STORAGE", Integer.valueOf(i8));
        int i9 = com.heytap.health.base.R$string.lib_base_permission_images_title;
        Pair pair31 = TuplesKt.to("android.permission.READ_MEDIA_IMAGES", Integer.valueOf(i9));
        Pair pair32 = TuplesKt.to("android.permission.READ_MEDIA_AUDIO", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_read_media_audio_title));
        Pair pair33 = TuplesKt.to("android.permission.READ_MEDIA_VISUAL_USER_SELECTED", Integer.valueOf(i9));
        Pair pair34 = TuplesKt.to("android.permission.WRITE_EXTERNAL_STORAGE", Integer.valueOf(i8));
        Pair pair35 = TuplesKt.to("android.permission.WRITE_EXTERNAL_STORAGE", Integer.valueOf(i8));
        int i10 = com.heytap.health.base.R$string.lib_base_permission_calendar_title;
        Pair pair36 = TuplesKt.to("android.permission.READ_CALENDAR", Integer.valueOf(i10));
        Pair pair37 = TuplesKt.to("android.permission.WRITE_CALENDAR", Integer.valueOf(i10));
        Pair pair38 = TuplesKt.to("android.permission.SEND_SMS", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_sms_title));
        Pair pair39 = TuplesKt.to("android.permission.CAMERA", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_camera_title));
        Pair pair40 = TuplesKt.to("android.permission.READ_CONTACTS", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_read_contacts_title));
        Pair pair41 = TuplesKt.to("android.permission.RECORD_AUDIO", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_record_audio_title));
        Pair pair42 = TuplesKt.to("android.permission.CALL_PHONE", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_phone_title_1));
        Pair pair43 = TuplesKt.to("android.permission.ANSWER_PHONE_CALLS", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_phone_title_2));
        Pair pair44 = TuplesKt.to("android.permission.READ_CALL_LOG", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_call_record_title));
        Pair pair45 = TuplesKt.to("android.permission.READ_PHONE_STATE", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_phone_title));
        Pair pair46 = TuplesKt.to("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_bind_notification_listener));
        Pair pair47 = TuplesKt.to("android.permission.PACKAGE_USAGE_STATS", Integer.valueOf(com.heytap.health.base.R$string.lib_base_permission_package_usage_stat));
        int i11 = com.heytap.health.base.R$string.lib_base_sports_permission_nearby_equipment;
        d = MapsKt.mapOf(pair26, pair27, pair28, pair29, pair30, pair31, pair32, pair33, pair34, pair35, pair36, pair37, pair38, pair39, pair40, pair41, pair42, pair43, pair44, pair45, pair46, pair47, TuplesKt.to("android.permission.BLUETOOTH_CONNECT", Integer.valueOf(i11)), TuplesKt.to("android.permission.BLUETOOTH_SCAN", Integer.valueOf(i11)), TuplesKt.to("android.permission.SYSTEM_ALERT_WINDOW", Integer.valueOf(com.heytap.health.base.R$string.lib_base_sports_permission_notice_t4)));
    }

    @JvmStatic
    @NotNull
    public static final String d(int i, @NotNull String str) {
        return INSTANCE.b(i, str);
    }

    @JvmStatic
    @NotNull
    public static final String e(@NotNull String str) {
        return INSTANCE.c(str);
    }

    @JvmStatic
    @NotNull
    public static final String f(@NotNull String str) {
        return INSTANCE.d(str);
    }
}
