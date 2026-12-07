package com.heytap.facekit.converter.context;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.image.ImageFormat;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.PreviewResourceSpec;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'WATCH_S2' uses external variables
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0080\u0001\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001%BY\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\"\u0010#j\u0002\b&j\u0002\b'¨\u0006("}, d2 = {"Lcom/heytap/facekit/converter/context/DeviceProfile;", "", "", "watchName", "", "screenWidth", "screenHeight", "imageFormatOpaque", "imageFormatAlpha", "imageFormatTintAlpha", "editWidgetVersion", "maxStyleCount", "Lcom/oplus/aiunit/vision/kxe;", "previewSpec", "Lcom/heytap/facekit/converter/context/ImageColorGamut;", "imageColorGamut", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIIIILcom/oplus/aiunit/vision/kxe;Lcom/heytap/facekit/converter/context/ImageColorGamut;)V", "Ljava/lang/String;", "getWatchName", "()Ljava/lang/String;", "I", "getScreenWidth", "()I", "getScreenHeight", "getImageFormatOpaque", "getImageFormatAlpha", "getImageFormatTintAlpha", "getEditWidgetVersion", "getMaxStyleCount", "Lcom/oplus/aiunit/vision/kxe;", "getPreviewSpec", "()Lcom/oplus/aiunit/vision/kxe;", "Lcom/heytap/facekit/converter/context/ImageColorGamut;", "getImageColorGamut", "()Lcom/heytap/facekit/converter/context/ImageColorGamut;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "WATCH_S2", "WATCH_FIT", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceProfile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceProfile.kt\ncom/heytap/facekit/converter/context/DeviceProfile\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,127:1\n8811#2,2:128\n9071#2,4:130\n*S KotlinDebug\n*F\n+ 1 DeviceProfile.kt\ncom/heytap/facekit/converter/context/DeviceProfile\n*L\n100#1:128,2\n100#1:130,4\n*E\n"})
/* loaded from: classes8.dex */
public final class DeviceProfile {
    private static final /* synthetic */ DeviceProfile[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final DeviceProfile WATCH_FIT;
    public static final DeviceProfile WATCH_S2;

    @NotNull
    private static final Map<String, DeviceProfile> jsonKeyMap;
    private final int editWidgetVersion;

    @NotNull
    private final ImageColorGamut imageColorGamut;
    private final int imageFormatAlpha;
    private final int imageFormatOpaque;
    private final int imageFormatTintAlpha;
    private final int maxStyleCount;

    @NotNull
    private final PreviewResourceSpec previewSpec;
    private final int screenHeight;
    private final int screenWidth;

    @NotNull
    private final String watchName;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/facekit/converter/context/DeviceProfile$a;", "", "<init>", "()V", "", "watchName", "Lcom/heytap/facekit/converter/context/DeviceProfile;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/facekit/converter/context/DeviceProfile;", "", "jsonKeyMap", "Ljava/util/Map;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.heytap.facekit.converter.context.DeviceProfile$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DeviceProfile a(@NotNull String watchName) {
            Intrinsics.checkNotNullParameter(watchName, "watchName");
            DeviceProfile deviceProfile = (DeviceProfile) DeviceProfile.jsonKeyMap.get(watchName);
            return deviceProfile == null ? DeviceProfile.WATCH_FIT : deviceProfile;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ DeviceProfile[] $values() {
        return new DeviceProfile[]{WATCH_S2, WATCH_FIT};
    }

    static {
        ImageFormat imageFormat = ImageFormat.JPG;
        int value = imageFormat.getValue();
        ImageFormat imageFormat2 = ImageFormat.PNG;
        int value2 = imageFormat2.getValue();
        ImageFormat imageFormat3 = ImageFormat.RGBA4444;
        WATCH_S2 = new DeviceProfile("WATCH_S2", 0, "watchS2_466x466", 466, 466, value, value2, imageFormat3.getValue(), 2, 30, new PreviewResourceSpec(248, 248, 124, imageFormat2.getValue()), ImageColorGamut.NATIVE);
        WATCH_FIT = new DeviceProfile("WATCH_FIT", 1, "watchFit_390x450", TemplateImageItem.DEFAULT_WIDTH, TemplateImageItem.DEFAULT_HEIGHT, imageFormat.getValue(), imageFormat3.getValue(), imageFormat3.getValue(), 2, 30, new PreviewResourceSpec(208, 240, 48, imageFormat2.getValue()), ImageColorGamut.DISPLAY_P3);
        $VALUES = $values();
        INSTANCE = new Companion(null);
        DeviceProfile[] deviceProfileArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(deviceProfileArrValues.length), 16));
        for (DeviceProfile deviceProfile : deviceProfileArrValues) {
            linkedHashMap.put(deviceProfile.watchName, deviceProfile);
        }
        jsonKeyMap = linkedHashMap;
    }

    private DeviceProfile(String str, int i, String str2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, PreviewResourceSpec previewResourceSpec, ImageColorGamut imageColorGamut) {
        this.watchName = str2;
        this.screenWidth = i2;
        this.screenHeight = i3;
        this.imageFormatOpaque = i4;
        this.imageFormatAlpha = i5;
        this.imageFormatTintAlpha = i6;
        this.editWidgetVersion = i7;
        this.maxStyleCount = i8;
        this.previewSpec = previewResourceSpec;
        this.imageColorGamut = imageColorGamut;
    }

    public static DeviceProfile valueOf(String str) {
        return (DeviceProfile) Enum.valueOf(DeviceProfile.class, str);
    }

    public static DeviceProfile[] values() {
        return (DeviceProfile[]) $VALUES.clone();
    }

    public final int getEditWidgetVersion() {
        return this.editWidgetVersion;
    }

    @NotNull
    public final ImageColorGamut getImageColorGamut() {
        return this.imageColorGamut;
    }

    public final int getImageFormatAlpha() {
        return this.imageFormatAlpha;
    }

    public final int getImageFormatOpaque() {
        return this.imageFormatOpaque;
    }

    public final int getImageFormatTintAlpha() {
        return this.imageFormatTintAlpha;
    }

    public final int getMaxStyleCount() {
        return this.maxStyleCount;
    }

    @NotNull
    public final PreviewResourceSpec getPreviewSpec() {
        return this.previewSpec;
    }

    public final int getScreenHeight() {
        return this.screenHeight;
    }

    public final int getScreenWidth() {
        return this.screenWidth;
    }

    @NotNull
    public final String getWatchName() {
        return this.watchName;
    }
}
