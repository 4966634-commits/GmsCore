package com.heytap.health.core.widget.charts.data;

import android.graphics.Path;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010/\u001a\u00020\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/heytap/health/core/widget/charts/data/HighlightLineBean;", "", "<init>", "()V", "dataSetLabel", "", "getDataSetLabel", "()Ljava/lang/String;", "setDataSetLabel", "(Ljava/lang/String;)V", "startX", "", "getStartX", "()F", "setStartX", "(F)V", "endX", "getEndX", "setEndX", "radius", "getRadius", "setRadius", "lineWidth", "getLineWidth", "setLineWidth", "fillDrawable", "Landroid/graphics/drawable/Drawable;", "getFillDrawable", "()Landroid/graphics/drawable/Drawable;", "setFillDrawable", "(Landroid/graphics/drawable/Drawable;)V", "linePath", "Landroid/graphics/Path;", "getLinePath", "()Landroid/graphics/Path;", "cubicFillPath", "getCubicFillPath", "firstAndLastPoints", "", "getFirstAndLastPoints", "()[F", "onlyOnePoint", "", "getOnlyOnePoint", "()Z", "setOnlyOnePoint", "(Z)V", "toString", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HighlightLineBean {

    @Nullable
    private String dataSetLabel;
    private float endX;

    @Nullable
    private Drawable fillDrawable;
    private float lineWidth;
    private float radius;
    private float startX;

    @NotNull
    private final Path linePath = new Path();

    @NotNull
    private final Path cubicFillPath = new Path();

    /* renamed from: firstAndLastPoints, reason: from kotlin metadata and from toString */
    @NotNull
    private final float[] firstPoints = new float[4];
    private boolean onlyOnePoint = true;

    @NotNull
    public final Path getCubicFillPath() {
        return this.cubicFillPath;
    }

    @Nullable
    public final String getDataSetLabel() {
        return this.dataSetLabel;
    }

    public final float getEndX() {
        return this.endX;
    }

    @Nullable
    public final Drawable getFillDrawable() {
        return this.fillDrawable;
    }

    @NotNull
    /* renamed from: getFirstAndLastPoints, reason: from getter */
    public final float[] getFirstPoints() {
        return this.firstPoints;
    }

    @NotNull
    public final Path getLinePath() {
        return this.linePath;
    }

    public final float getLineWidth() {
        return this.lineWidth;
    }

    public final boolean getOnlyOnePoint() {
        return this.onlyOnePoint;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final float getStartX() {
        return this.startX;
    }

    public final void setDataSetLabel(@Nullable String str) {
        this.dataSetLabel = str;
    }

    public final void setEndX(float f) {
        this.endX = f;
    }

    public final void setFillDrawable(@Nullable Drawable drawable) {
        this.fillDrawable = drawable;
    }

    public final void setLineWidth(float f) {
        this.lineWidth = f;
    }

    public final void setOnlyOnePoint(boolean z) {
        this.onlyOnePoint = z;
    }

    public final void setRadius(float f) {
        this.radius = f;
    }

    public final void setStartX(float f) {
        this.startX = f;
    }

    @NotNull
    public String toString() {
        String str = this.dataSetLabel;
        float f = this.startX;
        float f2 = this.endX;
        float f3 = this.radius;
        float f4 = this.lineWidth;
        Drawable drawable = this.fillDrawable;
        Path path = this.linePath;
        Path path2 = this.cubicFillPath;
        String string = Arrays.toString(this.firstPoints);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return "HighlightLineBean(dataSetLabel=" + str + ", startX=" + f + ", endX=" + f2 + ", radius=" + f3 + ", lineWidth=" + f4 + ", fillDrawable=" + drawable + ", linePath=" + path + ", cubicFillPath=" + path2 + ", firstPoints=" + string + ", onlyOnePoint=" + this.onlyOnePoint + ")";
    }
}
