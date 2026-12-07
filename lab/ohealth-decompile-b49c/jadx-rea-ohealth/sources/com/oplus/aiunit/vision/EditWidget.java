package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/mpp;", "Lcom/oplus/aiunit/vision/df1;", "", "toString", "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/bpp;", "d", "Ljava/util/List;", "()Ljava/util/List;", "setWidget", "(Ljava/util/List;)V", "widget", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.mpp, reason: from toString */
/* loaded from: classes2.dex */
public final class EditWidget extends df1 {

    /* renamed from: d, reason: from kotlin metadata */
    @SerializedName("group")
    @NotNull
    private List<Widget> widget;

    @NotNull
    public final List<Widget> d() {
        return this.widget;
    }

    @NotNull
    public String toString() {
        return "EditWidget(category=" + getCategory() + ",x=" + getX() + ",y=" + getY() + ",widget=" + this.widget + ")";
    }
}
