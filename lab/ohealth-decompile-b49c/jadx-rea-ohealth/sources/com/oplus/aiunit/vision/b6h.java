package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\"\u0010#\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0012\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/b6h;", "Lcom/oplus/aiunit/vision/ili;", "<init>", "()V", "", "e", "Ljava/lang/String;", "getAttribute", "()Ljava/lang/String;", "setAttribute", "(Ljava/lang/String;)V", "attribute", "f", "getType", "setType", "type", "", "g", "I", "getCenterX", "()I", "setCenterX", "(I)V", "centerX", CmcdData.STREAMING_FORMAT_HLS, "getCenterY", "setCenterY", "centerY", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getStartAngle", "setStartAngle", "startAngle", "j", "getEndAngle", "setEndAngle", "endAngle", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class b6h extends ili {

    /* renamed from: e, reason: from kotlin metadata */
    @SerializedName("attribute")
    @NotNull
    private String attribute;

    /* renamed from: f, reason: from kotlin metadata */
    @SerializedName("type")
    @NotNull
    private String type;

    /* renamed from: g, reason: from kotlin metadata */
    @SerializedName("center_x")
    private int centerX;

    /* renamed from: h, reason: from kotlin metadata */
    @SerializedName("center_y")
    private int centerY;

    /* renamed from: i, reason: from kotlin metadata */
    @SerializedName("startAngle")
    private int startAngle;

    /* renamed from: j, reason: from kotlin metadata */
    @SerializedName("endAngle")
    private int endAngle;

    public b6h() {
        super("RotationImage");
        this.attribute = "TIME";
        this.type = "MINUTE_ANGLE";
        this.endAngle = LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
    }
}
