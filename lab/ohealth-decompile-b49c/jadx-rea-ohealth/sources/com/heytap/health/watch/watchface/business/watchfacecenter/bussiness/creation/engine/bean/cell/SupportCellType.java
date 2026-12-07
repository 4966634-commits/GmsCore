package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.engine.bean.cell;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.engine.bean.cell.times.NumberTimeCell;
import com.oplus.aiunit.vision.EditWidget;
import com.oplus.aiunit.vision.FgImageCell;
import com.oplus.aiunit.vision.ImageCell;
import com.oplus.aiunit.vision.MultiMediaCell;
import com.oplus.aiunit.vision.TextCell;
import com.oplus.aiunit.vision.b6h;
import com.oplus.aiunit.vision.deo;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u001d\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/engine/bean/cell/SupportCellType;", "", "", "category", "Ljava/lang/Class;", "clazz", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Class;)V", "Ljava/lang/String;", "getCategory", "()Ljava/lang/String;", "Ljava/lang/Class;", "getClazz", "()Ljava/lang/Class;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "MultiMediaCellType", "VideoCoverCellType", "WidgetGroupCellType", "TextCellType", "ImageCellType", "NumberTimeCellType", "RotationTimeCellType", "FgImageCellType", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class SupportCellType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SupportCellType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String category;

    @NotNull
    private final Class<?> clazz;
    public static final SupportCellType MultiMediaCellType = new SupportCellType("MultiMediaCellType", 0, "MultiMedia", MultiMediaCell.class);
    public static final SupportCellType VideoCoverCellType = new SupportCellType("VideoCoverCellType", 1, "VideoCover", deo.class);
    public static final SupportCellType WidgetGroupCellType = new SupportCellType("WidgetGroupCellType", 2, "EditWidget", EditWidget.class);
    public static final SupportCellType TextCellType = new SupportCellType("TextCellType", 3, "Text", TextCell.class);
    public static final SupportCellType ImageCellType = new SupportCellType("ImageCellType", 4, "Image", ImageCell.class);
    public static final SupportCellType NumberTimeCellType = new SupportCellType("NumberTimeCellType", 5, "NumberImage", NumberTimeCell.class);
    public static final SupportCellType RotationTimeCellType = new SupportCellType("RotationTimeCellType", 6, "RotationImage", b6h.class);
    public static final SupportCellType FgImageCellType = new SupportCellType("FgImageCellType", 7, "FrontImages", FgImageCell.class);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/engine/bean/cell/SupportCellType$a;", "", "<init>", "()V", "", "category", "Ljava/lang/Class;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/Class;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSupportCellType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SupportCellType.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/engine/bean/cell/SupportCellType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.engine.bean.cell.SupportCellType$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final Class<?> a(@NotNull String category) {
            SupportCellType supportCellType;
            Intrinsics.checkNotNullParameter(category, "category");
            SupportCellType[] supportCellTypeArrValues = SupportCellType.values();
            int length = supportCellTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    supportCellType = null;
                    break;
                }
                supportCellType = supportCellTypeArrValues[i];
                if (Intrinsics.areEqual(supportCellType.getCategory(), category)) {
                    break;
                }
                i++;
            }
            if (supportCellType != null) {
                return supportCellType.getClazz();
            }
            return null;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ SupportCellType[] $values() {
        return new SupportCellType[]{MultiMediaCellType, VideoCoverCellType, WidgetGroupCellType, TextCellType, ImageCellType, NumberTimeCellType, RotationTimeCellType, FgImageCellType};
    }

    static {
        SupportCellType[] supportCellTypeArr$values = $values();
        $VALUES = supportCellTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(supportCellTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private SupportCellType(String str, int i, String str2, Class cls) {
        this.category = str2;
        this.clazz = cls;
    }

    @JvmStatic
    @Nullable
    public static final Class<?> getCellType(@NotNull String str) {
        return INSTANCE.a(str);
    }

    @NotNull
    public static EnumEntries<SupportCellType> getEntries() {
        return $ENTRIES;
    }

    public static SupportCellType valueOf(String str) {
        return (SupportCellType) Enum.valueOf(SupportCellType.class, str);
    }

    public static SupportCellType[] values() {
        return (SupportCellType[]) $VALUES.clone();
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    public final Class<?> getClazz() {
        return this.clazz;
    }
}
