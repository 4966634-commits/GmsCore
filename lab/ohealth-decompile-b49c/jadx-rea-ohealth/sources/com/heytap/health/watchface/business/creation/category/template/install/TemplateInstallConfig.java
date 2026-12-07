package com.heytap.health.watchface.business.creation.category.template.install;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.oplus.aiunit.vision.TemplateTextState;
import com.oplus.aiunit.vision.TemplateWidgetSlotState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B¹\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\bHÆ\u0003¢\u0006\u0004\b$\u0010!J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\bHÆ\u0003¢\u0006\u0004\b%\u0010!J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001bJ\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00120\bHÆ\u0003¢\u0006\u0004\b'\u0010!J\u0010\u0010(\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001bJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u001bJÄ\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b.\u0010\u001bJ\u0010\u00100\u001a\u00020/HÖ\u0001¢\u0006\u0004\b0\u00101J\u001a\u00103\u001a\u00020\u00142\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b3\u00104R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b7\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b8\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b9\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00105\u001a\u0004\b:\u0010\u001bR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010;\u001a\u0004\b<\u0010!R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\b>\u0010#R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010;\u001a\u0004\b?\u0010!R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010;\u001a\u0004\b@\u0010!R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u00105\u001a\u0004\bA\u0010\u001bR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010;\u001a\u0004\bB\u0010!R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010C\u001a\u0004\bD\u0010)R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u00105\u001a\u0004\bE\u0010\u001bR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u00105\u001a\u0004\bF\u0010\u001b¨\u0006G"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;", "", "", "templateId", "configFileName", "packageName", "dataSourceCategoryId", "selectedTextSlotId", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "image", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "Lcom/oplus/aiunit/vision/f2n;", "textSlots", "Lcom/oplus/aiunit/vision/x4n;", "widgetSlots", "selectedFrameId", "Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateStickerSnapshotState;", "stickerSnapshots", "", "fromNfcTouch", "textColorStyleCurrent", "timeColorStyleCurrent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/util/List;", "component7", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "component8", "component9", "component10", "component11", "component12", "()Z", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;", "toString", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTemplateId", "getConfigFileName", "getPackageName", "getDataSourceCategoryId", "getSelectedTextSlotId", "Ljava/util/List;", "getImage", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "getTime", "getTextSlots", "getWidgetSlots", "getSelectedFrameId", "getStickerSnapshots", "Z", "getFromNfcTouch", "getTextColorStyleCurrent", "getTimeColorStyleCurrent", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TemplateInstallConfig {
    public static final int $stable = 8;

    @Nullable
    private final String configFileName;

    @Nullable
    private final String dataSourceCategoryId;
    private final boolean fromNfcTouch;

    @NotNull
    private final List<TemplateImageItem> image;

    @Nullable
    private final String packageName;

    @Nullable
    private final String selectedFrameId;

    @Nullable
    private final String selectedTextSlotId;

    @NotNull
    private final List<TemplateStickerSnapshotState> stickerSnapshots;

    @Nullable
    private final String templateId;

    @Nullable
    private final String textColorStyleCurrent;

    @NotNull
    private final List<TemplateTextState> textSlots;

    @NotNull
    private final TemplateTimeState time;

    @Nullable
    private final String timeColorStyleCurrent;

    @NotNull
    private final List<TemplateWidgetSlotState> widgetSlots;

    public TemplateInstallConfig(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull List<TemplateImageItem> image, @NotNull TemplateTimeState time, @NotNull List<TemplateTextState> textSlots, @NotNull List<TemplateWidgetSlotState> widgetSlots, @Nullable String str6, @NotNull List<TemplateStickerSnapshotState> stickerSnapshots, boolean z, @Nullable String str7, @Nullable String str8) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(textSlots, "textSlots");
        Intrinsics.checkNotNullParameter(widgetSlots, "widgetSlots");
        Intrinsics.checkNotNullParameter(stickerSnapshots, "stickerSnapshots");
        this.templateId = str;
        this.configFileName = str2;
        this.packageName = str3;
        this.dataSourceCategoryId = str4;
        this.selectedTextSlotId = str5;
        this.image = image;
        this.time = time;
        this.textSlots = textSlots;
        this.widgetSlots = widgetSlots;
        this.selectedFrameId = str6;
        this.stickerSnapshots = stickerSnapshots;
        this.fromNfcTouch = z;
        this.textColorStyleCurrent = str7;
        this.timeColorStyleCurrent = str8;
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getSelectedFrameId() {
        return this.selectedFrameId;
    }

    @NotNull
    public final List<TemplateStickerSnapshotState> component11() {
        return this.stickerSnapshots;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getFromNfcTouch() {
        return this.fromNfcTouch;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getTextColorStyleCurrent() {
        return this.textColorStyleCurrent;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getTimeColorStyleCurrent() {
        return this.timeColorStyleCurrent;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getConfigFileName() {
        return this.configFileName;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getDataSourceCategoryId() {
        return this.dataSourceCategoryId;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getSelectedTextSlotId() {
        return this.selectedTextSlotId;
    }

    @NotNull
    public final List<TemplateImageItem> component6() {
        return this.image;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final TemplateTimeState getTime() {
        return this.time;
    }

    @NotNull
    public final List<TemplateTextState> component8() {
        return this.textSlots;
    }

    @NotNull
    public final List<TemplateWidgetSlotState> component9() {
        return this.widgetSlots;
    }

    @NotNull
    public final TemplateInstallConfig copy(@Nullable String templateId, @Nullable String configFileName, @Nullable String packageName, @Nullable String dataSourceCategoryId, @Nullable String selectedTextSlotId, @NotNull List<TemplateImageItem> image, @NotNull TemplateTimeState time, @NotNull List<TemplateTextState> textSlots, @NotNull List<TemplateWidgetSlotState> widgetSlots, @Nullable String selectedFrameId, @NotNull List<TemplateStickerSnapshotState> stickerSnapshots, boolean fromNfcTouch, @Nullable String textColorStyleCurrent, @Nullable String timeColorStyleCurrent) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(textSlots, "textSlots");
        Intrinsics.checkNotNullParameter(widgetSlots, "widgetSlots");
        Intrinsics.checkNotNullParameter(stickerSnapshots, "stickerSnapshots");
        return new TemplateInstallConfig(templateId, configFileName, packageName, dataSourceCategoryId, selectedTextSlotId, image, time, textSlots, widgetSlots, selectedFrameId, stickerSnapshots, fromNfcTouch, textColorStyleCurrent, timeColorStyleCurrent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateInstallConfig)) {
            return false;
        }
        TemplateInstallConfig templateInstallConfig = (TemplateInstallConfig) other;
        return Intrinsics.areEqual(this.templateId, templateInstallConfig.templateId) && Intrinsics.areEqual(this.configFileName, templateInstallConfig.configFileName) && Intrinsics.areEqual(this.packageName, templateInstallConfig.packageName) && Intrinsics.areEqual(this.dataSourceCategoryId, templateInstallConfig.dataSourceCategoryId) && Intrinsics.areEqual(this.selectedTextSlotId, templateInstallConfig.selectedTextSlotId) && Intrinsics.areEqual(this.image, templateInstallConfig.image) && Intrinsics.areEqual(this.time, templateInstallConfig.time) && Intrinsics.areEqual(this.textSlots, templateInstallConfig.textSlots) && Intrinsics.areEqual(this.widgetSlots, templateInstallConfig.widgetSlots) && Intrinsics.areEqual(this.selectedFrameId, templateInstallConfig.selectedFrameId) && Intrinsics.areEqual(this.stickerSnapshots, templateInstallConfig.stickerSnapshots) && this.fromNfcTouch == templateInstallConfig.fromNfcTouch && Intrinsics.areEqual(this.textColorStyleCurrent, templateInstallConfig.textColorStyleCurrent) && Intrinsics.areEqual(this.timeColorStyleCurrent, templateInstallConfig.timeColorStyleCurrent);
    }

    @Nullable
    public final String getConfigFileName() {
        return this.configFileName;
    }

    @Nullable
    public final String getDataSourceCategoryId() {
        return this.dataSourceCategoryId;
    }

    public final boolean getFromNfcTouch() {
        return this.fromNfcTouch;
    }

    @NotNull
    public final List<TemplateImageItem> getImage() {
        return this.image;
    }

    @Nullable
    public final String getPackageName() {
        return this.packageName;
    }

    @Nullable
    public final String getSelectedFrameId() {
        return this.selectedFrameId;
    }

    @Nullable
    public final String getSelectedTextSlotId() {
        return this.selectedTextSlotId;
    }

    @NotNull
    public final List<TemplateStickerSnapshotState> getStickerSnapshots() {
        return this.stickerSnapshots;
    }

    @Nullable
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    public final String getTextColorStyleCurrent() {
        return this.textColorStyleCurrent;
    }

    @NotNull
    public final List<TemplateTextState> getTextSlots() {
        return this.textSlots;
    }

    @NotNull
    public final TemplateTimeState getTime() {
        return this.time;
    }

    @Nullable
    public final String getTimeColorStyleCurrent() {
        return this.timeColorStyleCurrent;
    }

    @NotNull
    public final List<TemplateWidgetSlotState> getWidgetSlots() {
        return this.widgetSlots;
    }

    public int hashCode() {
        String str = this.templateId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.configFileName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.packageName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dataSourceCategoryId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.selectedTextSlotId;
        int iHashCode5 = (((((((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.image.hashCode()) * 31) + this.time.hashCode()) * 31) + this.textSlots.hashCode()) * 31) + this.widgetSlots.hashCode()) * 31;
        String str6 = this.selectedFrameId;
        int iHashCode6 = (((((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.stickerSnapshots.hashCode()) * 31) + Boolean.hashCode(this.fromNfcTouch)) * 31;
        String str7 = this.textColorStyleCurrent;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.timeColorStyleCurrent;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TemplateInstallConfig(templateId=" + this.templateId + ", configFileName=" + this.configFileName + ", packageName=" + this.packageName + ", dataSourceCategoryId=" + this.dataSourceCategoryId + ", selectedTextSlotId=" + this.selectedTextSlotId + ", image=" + this.image + ", time=" + this.time + ", textSlots=" + this.textSlots + ", widgetSlots=" + this.widgetSlots + ", selectedFrameId=" + this.selectedFrameId + ", stickerSnapshots=" + this.stickerSnapshots + ", fromNfcTouch=" + this.fromNfcTouch + ", textColorStyleCurrent=" + this.textColorStyleCurrent + ", timeColorStyleCurrent=" + this.timeColorStyleCurrent + ")";
    }

    public /* synthetic */ TemplateInstallConfig(String str, String str2, String str3, String str4, String str5, List list, TemplateTimeState templateTimeState, List list2, List list3, String str6, List list4, boolean z, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? new TemplateTimeState(null, null, null, null, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null) : templateTimeState, (i & 128) != 0 ? CollectionsKt.emptyList() : list2, (i & 256) != 0 ? CollectionsKt.emptyList() : list3, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? CollectionsKt.emptyList() : list4, (i & 2048) != 0 ? false : z, (i & 4096) != 0 ? null : str7, (i & 8192) != 0 ? null : str8);
    }
}
