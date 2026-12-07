package com.heytap.facekit.converter.type;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'ROTATION_IMAGE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'¨\u0006("}, d2 = {"Lcom/heytap/facekit/converter/type/ManifestWidgetType;", "", "", "jsonKey", "Lcom/heytap/facekit/converter/type/WatchFaceWidgetType;", "widgetType", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/heytap/facekit/converter/type/WatchFaceWidgetType;)V", "Ljava/lang/String;", "getJsonKey", "()Ljava/lang/String;", "Lcom/heytap/facekit/converter/type/WatchFaceWidgetType;", "getWidgetType", "()Lcom/heytap/facekit/converter/type/WatchFaceWidgetType;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "IMAGE", "ROTATION_IMAGE", "NUMBER_IMAGE", "LINE_IMAGE", "ARC_IMAGE", "TEXT", "ARC_TEXT", "IMAGE_TEXT", "LINE_PROGRESS", "ARC_PROGRESS", "SEQUENCE_FRAME", "CLICK_ELEMENT", "CLICK_IMAGE", "COMPLICATION", "MASH_COVER", "DATA_LINKAGE_IMAGE", "DATA_LINKAGE_SEQUENCE_FRAME", "TIME_TEMPLATE", "CLOCK", "EDIT_WIDGET", "FS_ANIMATION", "VJA_ANIMATION", "STYLE_ANIM", "PNG_DELTA_ANIMATION", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nManifestWidgetType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManifestWidgetType.kt\ncom/heytap/facekit/converter/type/ManifestWidgetType\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,64:1\n8811#2,2:65\n9071#2,4:67\n*S KotlinDebug\n*F\n+ 1 ManifestWidgetType.kt\ncom/heytap/facekit/converter/type/ManifestWidgetType\n*L\n60#1:65,2\n60#1:67,4\n*E\n"})
/* loaded from: classes8.dex */
public final class ManifestWidgetType {
    private static final /* synthetic */ ManifestWidgetType[] $VALUES;
    public static final ManifestWidgetType ARC_IMAGE;
    public static final ManifestWidgetType ARC_PROGRESS;
    public static final ManifestWidgetType ARC_TEXT;
    public static final ManifestWidgetType CLICK_ELEMENT;
    public static final ManifestWidgetType CLICK_IMAGE;
    public static final ManifestWidgetType CLOCK;
    public static final ManifestWidgetType COMPLICATION;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final ManifestWidgetType DATA_LINKAGE_IMAGE;
    public static final ManifestWidgetType DATA_LINKAGE_SEQUENCE_FRAME;
    public static final ManifestWidgetType EDIT_WIDGET;
    public static final ManifestWidgetType FS_ANIMATION;
    public static final ManifestWidgetType IMAGE = new ManifestWidgetType("IMAGE", 0, "Image", WatchFaceWidgetType.STATIC_PIC);
    public static final ManifestWidgetType IMAGE_TEXT;
    public static final ManifestWidgetType LINE_IMAGE;
    public static final ManifestWidgetType LINE_PROGRESS;
    public static final ManifestWidgetType MASH_COVER;
    public static final ManifestWidgetType NUMBER_IMAGE;
    public static final ManifestWidgetType PNG_DELTA_ANIMATION;
    public static final ManifestWidgetType ROTATION_IMAGE;
    public static final ManifestWidgetType SEQUENCE_FRAME;
    public static final ManifestWidgetType STYLE_ANIM;
    public static final ManifestWidgetType TEXT;
    public static final ManifestWidgetType TIME_TEMPLATE;
    public static final ManifestWidgetType VJA_ANIMATION;

    @NotNull
    private static final Map<String, ManifestWidgetType> jsonKeyMap;

    @NotNull
    private final String jsonKey;

    @NotNull
    private final WatchFaceWidgetType widgetType;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/facekit/converter/type/ManifestWidgetType$a;", "", "<init>", "()V", "", "key", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/facekit/converter/type/ManifestWidgetType;", "", "jsonKeyMap", "Ljava/util/Map;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.heytap.facekit.converter.type.ManifestWidgetType$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final ManifestWidgetType a(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return (ManifestWidgetType) ManifestWidgetType.jsonKeyMap.get(key);
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ ManifestWidgetType[] $values() {
        return new ManifestWidgetType[]{IMAGE, ROTATION_IMAGE, NUMBER_IMAGE, LINE_IMAGE, ARC_IMAGE, TEXT, ARC_TEXT, IMAGE_TEXT, LINE_PROGRESS, ARC_PROGRESS, SEQUENCE_FRAME, CLICK_ELEMENT, CLICK_IMAGE, COMPLICATION, MASH_COVER, DATA_LINKAGE_IMAGE, DATA_LINKAGE_SEQUENCE_FRAME, TIME_TEMPLATE, CLOCK, EDIT_WIDGET, FS_ANIMATION, VJA_ANIMATION, STYLE_ANIM, PNG_DELTA_ANIMATION};
    }

    static {
        WatchFaceWidgetType watchFaceWidgetType = WatchFaceWidgetType.ROTATION_PIC;
        ROTATION_IMAGE = new ManifestWidgetType("ROTATION_IMAGE", 1, "RotationImage", watchFaceWidgetType);
        WatchFaceWidgetType watchFaceWidgetType2 = WatchFaceWidgetType.SELECT_PIC;
        NUMBER_IMAGE = new ManifestWidgetType("NUMBER_IMAGE", 2, "NumberImage", watchFaceWidgetType2);
        LINE_IMAGE = new ManifestWidgetType("LINE_IMAGE", 3, "LineImage", WatchFaceWidgetType.LINE_PIC);
        ARC_IMAGE = new ManifestWidgetType("ARC_IMAGE", 4, "ArcImage", WatchFaceWidgetType.ARC_PIC);
        TEXT = new ManifestWidgetType("TEXT", 5, "Text", WatchFaceWidgetType.GROUP_TEXT);
        ARC_TEXT = new ManifestWidgetType("ARC_TEXT", 6, "ArcText", WatchFaceWidgetType.ARC_TEXT_BOX);
        IMAGE_TEXT = new ManifestWidgetType("IMAGE_TEXT", 7, "ImageText", WatchFaceWidgetType.GROUP_PIC);
        LINE_PROGRESS = new ManifestWidgetType("LINE_PROGRESS", 8, "LineProgress", WatchFaceWidgetType.LINE_PROGRESS);
        ARC_PROGRESS = new ManifestWidgetType("ARC_PROGRESS", 9, "ArcProgress", WatchFaceWidgetType.CIRCLE_PROGRESS);
        SEQUENCE_FRAME = new ManifestWidgetType("SEQUENCE_FRAME", 10, "SequenceFrame", WatchFaceWidgetType.FRAME_ANIMATE);
        CLICK_ELEMENT = new ManifestWidgetType("CLICK_ELEMENT", 11, "ClickElement", WatchFaceWidgetType.JUMP);
        CLICK_IMAGE = new ManifestWidgetType("CLICK_IMAGE", 12, "ClickImage", watchFaceWidgetType2);
        COMPLICATION = new ManifestWidgetType("COMPLICATION", 13, "complication", WatchFaceWidgetType.NONE);
        MASH_COVER = new ManifestWidgetType("MASH_COVER", 14, "MashCover", WatchFaceWidgetType.RECTANGLE);
        DATA_LINKAGE_IMAGE = new ManifestWidgetType("DATA_LINKAGE_IMAGE", 15, "DataLinkageImage", WatchFaceWidgetType.CUSTOM_SELECT_PIC);
        DATA_LINKAGE_SEQUENCE_FRAME = new ManifestWidgetType("DATA_LINKAGE_SEQUENCE_FRAME", 16, "DataLinkageSequenceFrame", WatchFaceWidgetType.STATE_FRAME_ANIMATE);
        TIME_TEMPLATE = new ManifestWidgetType("TIME_TEMPLATE", 17, "TimeTemplate", WatchFaceWidgetType.TIME_TEMPLATE);
        CLOCK = new ManifestWidgetType("CLOCK", 18, "Clock", watchFaceWidgetType);
        EDIT_WIDGET = new ManifestWidgetType("EDIT_WIDGET", 19, "EditWidget", WatchFaceWidgetType.EDIT_WIDGET);
        FS_ANIMATION = new ManifestWidgetType("FS_ANIMATION", 20, "FsAnimation", WatchFaceWidgetType.FS_ANIMATION);
        VJA_ANIMATION = new ManifestWidgetType("VJA_ANIMATION", 21, "VjaAnimation", WatchFaceWidgetType.VJA_ANIMATION);
        STYLE_ANIM = new ManifestWidgetType("STYLE_ANIM", 22, "StyleAnim", WatchFaceWidgetType.STYLE_ANIM);
        PNG_DELTA_ANIMATION = new ManifestWidgetType("PNG_DELTA_ANIMATION", 23, "PngDeltaAnimation", WatchFaceWidgetType.PNG_DELTA_ANIMATION);
        $VALUES = $values();
        INSTANCE = new Companion(null);
        ManifestWidgetType[] manifestWidgetTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(manifestWidgetTypeArrValues.length), 16));
        for (ManifestWidgetType manifestWidgetType : manifestWidgetTypeArrValues) {
            linkedHashMap.put(manifestWidgetType.jsonKey, manifestWidgetType);
        }
        jsonKeyMap = linkedHashMap;
    }

    private ManifestWidgetType(String str, int i, String str2, WatchFaceWidgetType watchFaceWidgetType) {
        this.jsonKey = str2;
        this.widgetType = watchFaceWidgetType;
    }

    public static ManifestWidgetType valueOf(String str) {
        return (ManifestWidgetType) Enum.valueOf(ManifestWidgetType.class, str);
    }

    public static ManifestWidgetType[] values() {
        return (ManifestWidgetType[]) $VALUES.clone();
    }

    @NotNull
    public final String getJsonKey() {
        return this.jsonKey;
    }

    @NotNull
    public final WatchFaceWidgetType getWidgetType() {
        return this.widgetType;
    }
}
