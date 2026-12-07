package com.oplus.aiunit.core.data;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/core/data/DownloadType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "DOWNLOAD_NONE", "DOWNLOAD_LOST", "DOWNLOAD_NEW", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class DownloadType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DownloadType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final DownloadType DOWNLOAD_NONE = new DownloadType("DOWNLOAD_NONE", 0);
    public static final DownloadType DOWNLOAD_LOST = new DownloadType("DOWNLOAD_LOST", 1);
    public static final DownloadType DOWNLOAD_NEW = new DownloadType("DOWNLOAD_NEW", 2);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/core/data/DownloadType$a;", "", "<init>", "()V", "", "type", "Lcom/oplus/aiunit/core/data/DownloadType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/oplus/aiunit/core/data/DownloadType;", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.core.data.DownloadType$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @JvmStatic
        @NotNull
        public final DownloadType a(int type) {
            if (type != 0) {
                if (type == 1) {
                    return DownloadType.DOWNLOAD_LOST;
                }
                if (type == 2) {
                    return DownloadType.DOWNLOAD_NEW;
                }
            }
            return DownloadType.DOWNLOAD_NONE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ DownloadType[] $values() {
        return new DownloadType[]{DOWNLOAD_NONE, DOWNLOAD_LOST, DOWNLOAD_NEW};
    }

    static {
        DownloadType[] downloadTypeArr$values = $values();
        $VALUES = downloadTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private DownloadType(String str, int i) {
    }

    @JvmStatic
    @NotNull
    public static final DownloadType find(int i) {
        return INSTANCE.a(i);
    }

    @NotNull
    public static EnumEntries<DownloadType> getEntries() {
        return $ENTRIES;
    }

    public static DownloadType valueOf(String str) {
        return (DownloadType) Enum.valueOf(DownloadType.class, str);
    }

    public static DownloadType[] values() {
        return (DownloadType[]) $VALUES.clone();
    }
}
