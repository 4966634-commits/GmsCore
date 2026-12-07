package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u0007\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/hlc;", "Lcom/oplus/aiunit/vision/df1;", "", "category", "<init>", "(Ljava/lang/String;)V", "", "d", "Ljava/util/List;", "getSrc", "()Ljava/util/List;", "(Ljava/util/List;)V", "src", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public class hlc extends df1 {

    /* renamed from: d, reason: from kotlin metadata */
    @SerializedName("src")
    @Nullable
    private List<String> src;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hlc(@NotNull String category) {
        super(category, 0, 0, 6, null);
        Intrinsics.checkNotNullParameter(category, "category");
    }

    public final void d(@Nullable List<String> list) {
        this.src = list;
    }
}
