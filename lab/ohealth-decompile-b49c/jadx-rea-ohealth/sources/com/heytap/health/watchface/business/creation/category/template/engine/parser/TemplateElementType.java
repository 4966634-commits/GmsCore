package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "", "", ResourcesUtil.ResourceType.RAW, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getRaw", "()Ljava/lang/String;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "IMAGE", "TIME", "TEXT", "FRAME", "STICKER", "WIDGET", "UNKNOWN", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateElementType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TemplateElementType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String raw;
    public static final TemplateElementType IMAGE = new TemplateElementType("IMAGE", 0, "image");
    public static final TemplateElementType TIME = new TemplateElementType("TIME", 1, "time");
    public static final TemplateElementType TEXT = new TemplateElementType("TEXT", 2, "text");
    public static final TemplateElementType FRAME = new TemplateElementType("FRAME", 3, TypedValues.AttributesType.S_FRAME);
    public static final TemplateElementType STICKER = new TemplateElementType("STICKER", 4, "sticker");
    public static final TemplateElementType WIDGET = new TemplateElementType("WIDGET", 5, "widget");
    public static final TemplateElementType UNKNOWN = new TemplateElementType("UNKNOWN", 6, "");

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType$a;", "", "<init>", "()V", "", ResourcesUtil.ResourceType.RAW, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplateConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateConfig.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,592:1\n1310#2,2:593\n*S KotlinDebug\n*F\n+ 1 TemplateConfig.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType$Companion\n*L\n52#1:593,2\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateElementType$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TemplateElementType a(@Nullable String raw) {
            TemplateElementType templateElementType;
            TemplateElementType[] templateElementTypeArrValues = TemplateElementType.values();
            int length = templateElementTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    templateElementType = null;
                    break;
                }
                templateElementType = templateElementTypeArrValues[i];
                if (Intrinsics.areEqual(templateElementType.getRaw(), raw)) {
                    break;
                }
                i++;
            }
            return templateElementType == null ? TemplateElementType.UNKNOWN : templateElementType;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ TemplateElementType[] $values() {
        return new TemplateElementType[]{IMAGE, TIME, TEXT, FRAME, STICKER, WIDGET, UNKNOWN};
    }

    static {
        TemplateElementType[] templateElementTypeArr$values = $values();
        $VALUES = templateElementTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(templateElementTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private TemplateElementType(String str, int i, String str2) {
        this.raw = str2;
    }

    @NotNull
    public static EnumEntries<TemplateElementType> getEntries() {
        return $ENTRIES;
    }

    public static TemplateElementType valueOf(String str) {
        return (TemplateElementType) Enum.valueOf(TemplateElementType.class, str);
    }

    public static TemplateElementType[] values() {
        return (TemplateElementType[]) $VALUES.clone();
    }

    @NotNull
    public final String getRaw() {
        return this.raw;
    }
}
