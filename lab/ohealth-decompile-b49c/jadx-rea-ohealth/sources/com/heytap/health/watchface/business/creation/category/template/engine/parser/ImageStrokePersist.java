package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokePersist;", "", "borderPath", "", Constants.EXTRA_PARAMS, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokeParamsPersist;", "<init>", "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokeParamsPersist;)V", "getBorderPath", "()Ljava/lang/String;", "getParams", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokeParamsPersist;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ImageStrokePersist {
    public static final int $stable = 0;

    @SerializedName("borderPath")
    @NotNull
    private final String borderPath;

    @SerializedName(Constants.EXTRA_PARAMS)
    @NotNull
    private final ImageStrokeParamsPersist params;

    /* JADX WARN: Multi-variable type inference failed */
    public ImageStrokePersist() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ImageStrokePersist copy$default(ImageStrokePersist imageStrokePersist, String str, ImageStrokeParamsPersist imageStrokeParamsPersist, int i, Object obj) {
        if ((i & 1) != 0) {
            str = imageStrokePersist.borderPath;
        }
        if ((i & 2) != 0) {
            imageStrokeParamsPersist = imageStrokePersist.params;
        }
        return imageStrokePersist.copy(str, imageStrokeParamsPersist);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getBorderPath() {
        return this.borderPath;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final ImageStrokeParamsPersist getParams() {
        return this.params;
    }

    @NotNull
    public final ImageStrokePersist copy(@NotNull String borderPath, @NotNull ImageStrokeParamsPersist params) {
        Intrinsics.checkNotNullParameter(borderPath, "borderPath");
        Intrinsics.checkNotNullParameter(params, "params");
        return new ImageStrokePersist(borderPath, params);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageStrokePersist)) {
            return false;
        }
        ImageStrokePersist imageStrokePersist = (ImageStrokePersist) other;
        return Intrinsics.areEqual(this.borderPath, imageStrokePersist.borderPath) && Intrinsics.areEqual(this.params, imageStrokePersist.params);
    }

    @NotNull
    public final String getBorderPath() {
        return this.borderPath;
    }

    @NotNull
    public final ImageStrokeParamsPersist getParams() {
        return this.params;
    }

    public int hashCode() {
        return (this.borderPath.hashCode() * 31) + this.params.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImageStrokePersist(borderPath=" + this.borderPath + ", params=" + this.params + ")";
    }

    public ImageStrokePersist(@NotNull String borderPath, @NotNull ImageStrokeParamsPersist params) {
        Intrinsics.checkNotNullParameter(borderPath, "borderPath");
        Intrinsics.checkNotNullParameter(params, "params");
        this.borderPath = borderPath;
        this.params = params;
    }

    public /* synthetic */ ImageStrokePersist(String str, ImageStrokeParamsPersist imageStrokeParamsPersist, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new ImageStrokeParamsPersist(false, 0, 0.0f, 0.0f, 0, 0, 63, null) : imageStrokeParamsPersist);
    }
}
