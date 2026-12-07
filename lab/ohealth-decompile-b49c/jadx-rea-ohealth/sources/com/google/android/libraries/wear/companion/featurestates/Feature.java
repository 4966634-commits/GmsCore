package com.google.android.libraries.wear.companion.featurestates;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/google/android/libraries/wear/companion/featurestates/Feature;", "", "id", "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "TETHER_FEATURE_UNKNOWN", "TETHER_FEATURE_LICENSE_SYNC", "TETHER_FEATURE_CALENDAR_SYNC", "TETHER_FEATURE_CONTACTS_SYNC", "TETHER_FEATURE_LANGUAGE_SYNC", "TETHER_FEATURE_TIME_SYNC", "TETHER_FEATURE_COMPANION_CALL_MODULE", "TETHER_FEATURE_MEDIA_CONTROL", "TETHER_FEATURE_NOTIFICATION_BRIDGING", "TETHER_FEATURE_RE_AUTH", "TETHER_FEATURE_RESTORE", "TETHER_FEATURE_PHONE_SWITCHING", "TETHER_FEATURE_FIND_MY_PHONE", "TETHER_FEATURE_REMOTE_INTENTS", "TETHER_FEATURE_OAUTH", "TETHER_FEATURE_SYSTEM_SETTINGS_SYNC", "DEVICE_POLICY_IS_SUPERVISED", "java.com.google.android.libraries.wear.companion.featurestates_featurestates"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Feature {
    public static final Feature DEVICE_POLICY_IS_SUPERVISED;
    public static final Feature TETHER_FEATURE_CALENDAR_SYNC;
    public static final Feature TETHER_FEATURE_COMPANION_CALL_MODULE;
    public static final Feature TETHER_FEATURE_CONTACTS_SYNC;
    public static final Feature TETHER_FEATURE_FIND_MY_PHONE;
    public static final Feature TETHER_FEATURE_LANGUAGE_SYNC;
    public static final Feature TETHER_FEATURE_LICENSE_SYNC;
    public static final Feature TETHER_FEATURE_MEDIA_CONTROL;
    public static final Feature TETHER_FEATURE_NOTIFICATION_BRIDGING;
    public static final Feature TETHER_FEATURE_OAUTH;
    public static final Feature TETHER_FEATURE_PHONE_SWITCHING;
    public static final Feature TETHER_FEATURE_REMOTE_INTENTS;
    public static final Feature TETHER_FEATURE_RESTORE;
    public static final Feature TETHER_FEATURE_RE_AUTH;
    public static final Feature TETHER_FEATURE_SYSTEM_SETTINGS_SYNC;
    public static final Feature TETHER_FEATURE_TIME_SYNC;
    public static final Feature TETHER_FEATURE_UNKNOWN;
    private static final /* synthetic */ Feature[] zzb;
    private static final /* synthetic */ EnumEntries zzc;
    private final int zza;

    static {
        Feature feature = new Feature("TETHER_FEATURE_UNKNOWN", 0, 0);
        TETHER_FEATURE_UNKNOWN = feature;
        Feature feature2 = new Feature("TETHER_FEATURE_LICENSE_SYNC", 1, 1);
        TETHER_FEATURE_LICENSE_SYNC = feature2;
        Feature feature3 = new Feature("TETHER_FEATURE_CALENDAR_SYNC", 2, 2);
        TETHER_FEATURE_CALENDAR_SYNC = feature3;
        Feature feature4 = new Feature("TETHER_FEATURE_CONTACTS_SYNC", 3, 3);
        TETHER_FEATURE_CONTACTS_SYNC = feature4;
        Feature feature5 = new Feature("TETHER_FEATURE_LANGUAGE_SYNC", 4, 44);
        TETHER_FEATURE_LANGUAGE_SYNC = feature5;
        Feature feature6 = new Feature("TETHER_FEATURE_TIME_SYNC", 5, 5);
        TETHER_FEATURE_TIME_SYNC = feature6;
        Feature feature7 = new Feature("TETHER_FEATURE_COMPANION_CALL_MODULE", 6, 6);
        TETHER_FEATURE_COMPANION_CALL_MODULE = feature7;
        Feature feature8 = new Feature("TETHER_FEATURE_MEDIA_CONTROL", 7, 7);
        TETHER_FEATURE_MEDIA_CONTROL = feature8;
        Feature feature9 = new Feature("TETHER_FEATURE_NOTIFICATION_BRIDGING", 8, 8);
        TETHER_FEATURE_NOTIFICATION_BRIDGING = feature9;
        Feature feature10 = new Feature("TETHER_FEATURE_RE_AUTH", 9, 9);
        TETHER_FEATURE_RE_AUTH = feature10;
        Feature feature11 = new Feature("TETHER_FEATURE_RESTORE", 10, 10);
        TETHER_FEATURE_RESTORE = feature11;
        Feature feature12 = new Feature("TETHER_FEATURE_PHONE_SWITCHING", 11, 11);
        TETHER_FEATURE_PHONE_SWITCHING = feature12;
        Feature feature13 = new Feature("TETHER_FEATURE_FIND_MY_PHONE", 12, 12);
        TETHER_FEATURE_FIND_MY_PHONE = feature13;
        Feature feature14 = new Feature("TETHER_FEATURE_REMOTE_INTENTS", 13, 13);
        TETHER_FEATURE_REMOTE_INTENTS = feature14;
        Feature feature15 = new Feature("TETHER_FEATURE_OAUTH", 14, 14);
        TETHER_FEATURE_OAUTH = feature15;
        Feature feature16 = new Feature("TETHER_FEATURE_SYSTEM_SETTINGS_SYNC", 15, 15);
        TETHER_FEATURE_SYSTEM_SETTINGS_SYNC = feature16;
        Feature feature17 = new Feature("DEVICE_POLICY_IS_SUPERVISED", 16, 16);
        DEVICE_POLICY_IS_SUPERVISED = feature17;
        Feature[] featureArr = {feature, feature2, feature3, feature4, feature5, feature6, feature7, feature8, feature9, feature10, feature11, feature12, feature13, feature14, feature15, feature16, feature17};
        zzb = featureArr;
        zzc = EnumEntriesKt.enumEntries(featureArr);
    }

    private Feature(String str, int i, int i2) {
        this.zza = i2;
    }

    public static EnumEntries<Feature> getEntries() {
        return zzc;
    }

    public static Feature valueOf(String str) {
        return (Feature) Enum.valueOf(Feature.class, str);
    }

    public static Feature[] values() {
        return (Feature[]) zzb.clone();
    }

    /* renamed from: getId, reason: from getter */
    public final int getZza() {
        return this.zza;
    }
}
