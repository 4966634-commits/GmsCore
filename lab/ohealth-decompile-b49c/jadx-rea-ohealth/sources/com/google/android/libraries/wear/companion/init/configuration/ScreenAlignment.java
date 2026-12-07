package com.google.android.libraries.wear.companion.init.configuration;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/ScreenAlignment;", "", "apiValue", "", "<init>", "(Ljava/lang/String;II)V", "getApiValue", "()I", "DEFAULT", FontOption.ALIGN_CENTER, "START", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ScreenAlignment {
    public static final ScreenAlignment CENTER;
    public static final ScreenAlignment DEFAULT;
    public static final ScreenAlignment START;
    private static final /* synthetic */ ScreenAlignment[] zzb;
    private static final /* synthetic */ EnumEntries zzc;
    private final int zza;

    static {
        ScreenAlignment screenAlignment = new ScreenAlignment("DEFAULT", 0, 0);
        DEFAULT = screenAlignment;
        ScreenAlignment screenAlignment2 = new ScreenAlignment(FontOption.ALIGN_CENTER, 1, 2);
        CENTER = screenAlignment2;
        ScreenAlignment screenAlignment3 = new ScreenAlignment("START", 2, 1);
        START = screenAlignment3;
        ScreenAlignment[] screenAlignmentArr = {screenAlignment, screenAlignment2, screenAlignment3};
        zzb = screenAlignmentArr;
        zzc = EnumEntriesKt.enumEntries(screenAlignmentArr);
    }

    private ScreenAlignment(String str, int i, int i2) {
        this.zza = i2;
    }

    public static EnumEntries<ScreenAlignment> getEntries() {
        return zzc;
    }

    public static ScreenAlignment valueOf(String str) {
        return (ScreenAlignment) Enum.valueOf(ScreenAlignment.class, str);
    }

    public static ScreenAlignment[] values() {
        return (ScreenAlignment[]) zzb.clone();
    }

    /* renamed from: getApiValue, reason: from getter */
    public final int getZza() {
        return this.zza;
    }
}
