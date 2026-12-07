package com.google.android.libraries.wear.protogen;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/google/android/libraries/wear/protogen/App;", "", "<init>", "(Ljava/lang/String;I)V", "APP_HOME", "APP_ANDROID_COMPANION", "APP_IOS_COMPANION", "APP_SAFETY", "APP_PDMS", "java.com.google.android.libraries.wear.protogen_protogen"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class App {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ App[] $VALUES;
    public static final App APP_HOME = new App("APP_HOME", 0);
    public static final App APP_ANDROID_COMPANION = new App("APP_ANDROID_COMPANION", 1);
    public static final App APP_IOS_COMPANION = new App("APP_IOS_COMPANION", 2);
    public static final App APP_SAFETY = new App("APP_SAFETY", 3);
    public static final App APP_PDMS = new App("APP_PDMS", 4);

    private static final /* synthetic */ App[] $values() {
        return new App[]{APP_HOME, APP_ANDROID_COMPANION, APP_IOS_COMPANION, APP_SAFETY, APP_PDMS};
    }

    static {
        App[] appArr$values = $values();
        $VALUES = appArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(appArr$values);
    }

    private App(String str, int i) {
    }

    public static EnumEntries<App> getEntries() {
        return $ENTRIES;
    }

    public static App valueOf(String str) {
        return (App) Enum.valueOf(App.class, str);
    }

    public static App[] values() {
        return (App[]) $VALUES.clone();
    }
}
