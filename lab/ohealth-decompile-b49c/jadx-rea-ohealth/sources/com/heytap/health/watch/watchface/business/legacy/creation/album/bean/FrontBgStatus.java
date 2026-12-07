package com.heytap.health.watch.watchface.business.legacy.creation.album.bean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watch/watchface/business/legacy/creation/album/bean/FrontBgStatus;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_ADJUST", "NOT_SUPPORT", "SUPPORT_AND_DEFAULT_USE", "SUPPORT_AND_DEFAULT_NOT_USE", "SUPPORT_AND_NOT_NEED_USE", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class FrontBgStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FrontBgStatus[] $VALUES;
    public static final FrontBgStatus NOT_ADJUST = new FrontBgStatus("NOT_ADJUST", 0);
    public static final FrontBgStatus NOT_SUPPORT = new FrontBgStatus("NOT_SUPPORT", 1);
    public static final FrontBgStatus SUPPORT_AND_DEFAULT_USE = new FrontBgStatus("SUPPORT_AND_DEFAULT_USE", 2);
    public static final FrontBgStatus SUPPORT_AND_DEFAULT_NOT_USE = new FrontBgStatus("SUPPORT_AND_DEFAULT_NOT_USE", 3);
    public static final FrontBgStatus SUPPORT_AND_NOT_NEED_USE = new FrontBgStatus("SUPPORT_AND_NOT_NEED_USE", 4);

    private static final /* synthetic */ FrontBgStatus[] $values() {
        return new FrontBgStatus[]{NOT_ADJUST, NOT_SUPPORT, SUPPORT_AND_DEFAULT_USE, SUPPORT_AND_DEFAULT_NOT_USE, SUPPORT_AND_NOT_NEED_USE};
    }

    static {
        FrontBgStatus[] frontBgStatusArr$values = $values();
        $VALUES = frontBgStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(frontBgStatusArr$values);
    }

    private FrontBgStatus(String str, int i) {
    }

    @NotNull
    public static EnumEntries<FrontBgStatus> getEntries() {
        return $ENTRIES;
    }

    public static FrontBgStatus valueOf(String str) {
        return (FrontBgStatus) Enum.valueOf(FrontBgStatus.class, str);
    }

    public static FrontBgStatus[] values() {
        return (FrontBgStatus[]) $VALUES.clone();
    }
}
