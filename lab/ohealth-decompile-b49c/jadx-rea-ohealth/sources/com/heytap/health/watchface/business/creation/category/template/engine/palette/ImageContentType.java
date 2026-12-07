package com.heytap.health.watchface.business.creation.category.template.engine.palette;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\n\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\r\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;", "", "", ResourcesUtil.ResourceType.RAW, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getRaw", "()Ljava/lang/String;", "", "isLinkage", "()Z", "isMulti", "isCoop", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "NORMAL", "MULTI", "COOP", "LINKAGE", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ImageContentType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ImageContentType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String raw;
    public static final ImageContentType NORMAL = new ImageContentType("NORMAL", 0, ImageElement.CONTENT_TYPE_NORMAL);
    public static final ImageContentType MULTI = new ImageContentType("MULTI", 1, ImageElement.CONTENT_TYPE_MULTI);
    public static final ImageContentType COOP = new ImageContentType("COOP", 2, ImageElement.CONTENT_TYPE_COOP);
    public static final ImageContentType LINKAGE = new ImageContentType("LINKAGE", 3, ImageElement.CONTENT_TYPE_LINKAGE);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType$a;", "", "<init>", "()V", "", ResourcesUtil.ResourceType.RAW, "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nImageContentType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageContentType.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,37:1\n1310#2,2:38\n*S KotlinDebug\n*F\n+ 1 ImageContentType.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType$Companion\n*L\n32#1:38,2\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ImageContentType a(@Nullable String raw) {
            ImageContentType imageContentType;
            if (raw == null || StringsKt.isBlank(raw)) {
                return ImageContentType.NORMAL;
            }
            ImageContentType[] imageContentTypeArrValues = ImageContentType.values();
            int length = imageContentTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    imageContentType = null;
                    break;
                }
                imageContentType = imageContentTypeArrValues[i];
                if (Intrinsics.areEqual(imageContentType.getRaw(), raw)) {
                    break;
                }
                i++;
            }
            if (imageContentType != null) {
                return imageContentType;
            }
            throw new IllegalArgumentException("unknown image contentType=" + raw);
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ ImageContentType[] $values() {
        return new ImageContentType[]{NORMAL, MULTI, COOP, LINKAGE};
    }

    static {
        ImageContentType[] imageContentTypeArr$values = $values();
        $VALUES = imageContentTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(imageContentTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private ImageContentType(String str, int i, String str2) {
        this.raw = str2;
    }

    @NotNull
    public static EnumEntries<ImageContentType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    @NotNull
    public static final ImageContentType parse(@Nullable String str) {
        return INSTANCE.a(str);
    }

    public static ImageContentType valueOf(String str) {
        return (ImageContentType) Enum.valueOf(ImageContentType.class, str);
    }

    public static ImageContentType[] values() {
        return (ImageContentType[]) $VALUES.clone();
    }

    @NotNull
    public final String getRaw() {
        return this.raw;
    }

    public final boolean isCoop() {
        return this == COOP;
    }

    public final boolean isLinkage() {
        return this == LINKAGE;
    }

    public final boolean isMulti() {
        return this == MULTI || this == COOP;
    }
}
