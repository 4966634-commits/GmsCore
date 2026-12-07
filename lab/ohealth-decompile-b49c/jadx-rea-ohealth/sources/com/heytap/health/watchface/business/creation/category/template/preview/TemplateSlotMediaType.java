package com.heytap.health.watchface.business.creation.category.template.preview;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "", "<init>", "(Ljava/lang/String;I)V", "", "isVideoLike", "()Z", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "IMAGE", "VIDEO", "LIVEPHOTO", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateSlotMediaType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TemplateSlotMediaType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final TemplateSlotMediaType IMAGE = new TemplateSlotMediaType("IMAGE", 0);
    public static final TemplateSlotMediaType VIDEO = new TemplateSlotMediaType("VIDEO", 1);
    public static final TemplateSlotMediaType LIVEPHOTO = new TemplateSlotMediaType("LIVEPHOTO", 2);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType$a;", "", "<init>", "()V", "", "name", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "", "b", "(Ljava/lang/String;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TemplateSlotMediaType a(@Nullable String name) {
            return (StringsKt.equals(name, "LIVEPHOTO", true) || StringsKt.equals(name, "LIVE_PHOTO", true)) ? TemplateSlotMediaType.LIVEPHOTO : StringsKt.equals(name, "VIDEO", true) ? TemplateSlotMediaType.VIDEO : TemplateSlotMediaType.IMAGE;
        }

        public final boolean b(@Nullable String name) {
            return StringsKt.equals(name, "VIDEO", true) || StringsKt.equals(name, "LIVEPHOTO", true) || StringsKt.equals(name, "LIVE_PHOTO", true);
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ TemplateSlotMediaType[] $values() {
        return new TemplateSlotMediaType[]{IMAGE, VIDEO, LIVEPHOTO};
    }

    static {
        TemplateSlotMediaType[] templateSlotMediaTypeArr$values = $values();
        $VALUES = templateSlotMediaTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(templateSlotMediaTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private TemplateSlotMediaType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TemplateSlotMediaType> getEntries() {
        return $ENTRIES;
    }

    public static TemplateSlotMediaType valueOf(String str) {
        return (TemplateSlotMediaType) Enum.valueOf(TemplateSlotMediaType.class, str);
    }

    public static TemplateSlotMediaType[] values() {
        return (TemplateSlotMediaType[]) $VALUES.clone();
    }

    public final boolean isVideoLike() {
        return this == VIDEO || this == LIVEPHOTO;
    }
}
