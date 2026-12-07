package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00019B]\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0013J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJf\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0013J\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010\u0016J\u001a\u0010%\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0018R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b0\u0010\u0013R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b1\u0010\u0013R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b3\u0010\u001eR\u0014\u00107\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006:"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/a;", "", "id", "titleId", "", "maxCount", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/Capabilities;", "capabilities", "", "showTimeOverlayInImageEditor", "contentType", "bgShadeMask", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageContentItem;", DataCollection.CONTENT, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/heytap/health/watchface/business/creation/category/template/engine/parser/Capabilities;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/Capabilities;", "component5", "()Z", "component6", "component7", "component8", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;ILcom/heytap/health/watchface/business/creation/category/template/engine/parser/Capabilities;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageElement;", "toString", "hashCode", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getTitleId", "I", "getMaxCount", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/Capabilities;", "getCapabilities", "Z", "getShowTimeOverlayInImageEditor", "getContentType", "getBgShadeMask", "Ljava/util/List;", "getContent", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "getType", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ImageElement extends a {

    @NotNull
    public static final String CONTENT_TYPE_COOP = "coop";

    @NotNull
    public static final String CONTENT_TYPE_LINKAGE = "linkage";

    @NotNull
    public static final String CONTENT_TYPE_MULTI = "multi";

    @NotNull
    public static final String CONTENT_TYPE_NORMAL = "normal";

    @SerializedName("bgShadeMask")
    @NotNull
    private final String bgShadeMask;

    @SerializedName("capabilities")
    @NotNull
    private final Capabilities capabilities;

    @SerializedName(DataCollection.CONTENT)
    @NotNull
    private final List<ImageContentItem> content;

    @SerializedName("contentType")
    @NotNull
    private final String contentType;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("maxCount")
    private final int maxCount;

    @SerializedName("showTimeOverlayInImageEditor")
    private final boolean showTimeOverlayInImageEditor;

    @SerializedName("titleId")
    @NotNull
    private final String titleId;
    public static final int $stable = 8;

    public ImageElement() {
        this(null, null, 0, null, false, null, null, null, 255, null);
    }

    public static /* synthetic */ ImageElement copy$default(ImageElement imageElement, String str, String str2, int i, Capabilities capabilities, boolean z, String str3, String str4, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = imageElement.id;
        }
        if ((i2 & 2) != 0) {
            str2 = imageElement.titleId;
        }
        if ((i2 & 4) != 0) {
            i = imageElement.maxCount;
        }
        if ((i2 & 8) != 0) {
            capabilities = imageElement.capabilities;
        }
        if ((i2 & 16) != 0) {
            z = imageElement.showTimeOverlayInImageEditor;
        }
        if ((i2 & 32) != 0) {
            str3 = imageElement.contentType;
        }
        if ((i2 & 64) != 0) {
            str4 = imageElement.bgShadeMask;
        }
        if ((i2 & 128) != 0) {
            list = imageElement.content;
        }
        String str5 = str4;
        List list2 = list;
        boolean z2 = z;
        String str6 = str3;
        return imageElement.copy(str, str2, i, capabilities, z2, str6, str5, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitleId() {
        return this.titleId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getMaxCount() {
        return this.maxCount;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Capabilities getCapabilities() {
        return this.capabilities;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getShowTimeOverlayInImageEditor() {
        return this.showTimeOverlayInImageEditor;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getBgShadeMask() {
        return this.bgShadeMask;
    }

    @NotNull
    public final List<ImageContentItem> component8() {
        return this.content;
    }

    @NotNull
    public final ImageElement copy(@NotNull String id, @NotNull String titleId, int maxCount, @NotNull Capabilities capabilities, boolean showTimeOverlayInImageEditor, @NotNull String contentType, @NotNull String bgShadeMask, @NotNull List<ImageContentItem> content) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(bgShadeMask, "bgShadeMask");
        Intrinsics.checkNotNullParameter(content, "content");
        return new ImageElement(id, titleId, maxCount, capabilities, showTimeOverlayInImageEditor, contentType, bgShadeMask, content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageElement)) {
            return false;
        }
        ImageElement imageElement = (ImageElement) other;
        return Intrinsics.areEqual(this.id, imageElement.id) && Intrinsics.areEqual(this.titleId, imageElement.titleId) && this.maxCount == imageElement.maxCount && Intrinsics.areEqual(this.capabilities, imageElement.capabilities) && this.showTimeOverlayInImageEditor == imageElement.showTimeOverlayInImageEditor && Intrinsics.areEqual(this.contentType, imageElement.contentType) && Intrinsics.areEqual(this.bgShadeMask, imageElement.bgShadeMask) && Intrinsics.areEqual(this.content, imageElement.content);
    }

    @NotNull
    public final String getBgShadeMask() {
        return this.bgShadeMask;
    }

    @NotNull
    public final Capabilities getCapabilities() {
        return this.capabilities;
    }

    @NotNull
    public final List<ImageContentItem> getContent() {
        return this.content;
    }

    @NotNull
    public final String getContentType() {
        return this.contentType;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.engine.parser.a
    @NotNull
    public String getId() {
        return this.id;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    public final boolean getShowTimeOverlayInImageEditor() {
        return this.showTimeOverlayInImageEditor;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.engine.parser.a
    @NotNull
    public String getTitleId() {
        return this.titleId;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.engine.parser.a
    @NotNull
    public TemplateElementType getType() {
        return TemplateElementType.IMAGE;
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + this.titleId.hashCode()) * 31) + Integer.hashCode(this.maxCount)) * 31) + this.capabilities.hashCode()) * 31) + Boolean.hashCode(this.showTimeOverlayInImageEditor)) * 31) + this.contentType.hashCode()) * 31) + this.bgShadeMask.hashCode()) * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImageElement(id=" + this.id + ", titleId=" + this.titleId + ", maxCount=" + this.maxCount + ", capabilities=" + this.capabilities + ", showTimeOverlayInImageEditor=" + this.showTimeOverlayInImageEditor + ", contentType=" + this.contentType + ", bgShadeMask=" + this.bgShadeMask + ", content=" + this.content + ")";
    }

    public /* synthetic */ ImageElement(String str, String str2, int i, Capabilities capabilities, boolean z, String str3, String str4, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? new Capabilities(false, false, false, false, 15, null) : capabilities, (i2 & 16) != 0 ? true : z, (i2 & 32) != 0 ? CONTENT_TYPE_NORMAL : str3, (i2 & 64) == 0 ? str4 : "", (i2 & 128) != 0 ? CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageElement(@NotNull String id, @NotNull String titleId, int i, @NotNull Capabilities capabilities, boolean z, @NotNull String contentType, @NotNull String bgShadeMask, @NotNull List<ImageContentItem> content) {
        super(null);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(bgShadeMask, "bgShadeMask");
        Intrinsics.checkNotNullParameter(content, "content");
        this.id = id;
        this.titleId = titleId;
        this.maxCount = i;
        this.capabilities = capabilities;
        this.showTimeOverlayInImageEditor = z;
        this.contentType = contentType;
        this.bgShadeMask = bgShadeMask;
        this.content = content;
    }
}
