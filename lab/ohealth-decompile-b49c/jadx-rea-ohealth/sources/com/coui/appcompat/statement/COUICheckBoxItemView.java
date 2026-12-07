package com.coui.appcompat.statement;

import android.widget.LinearLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.aiunit.vision.mye;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/coui/appcompat/statement/COUICheckBoxItemView;", "Landroid/widget/LinearLayout;", "Lcom/coui/appcompat/checkbox/COUICheckBox$c;", "listener", "", "setOnStateChangeListener", "(Lcom/coui/appcompat/checkbox/COUICheckBox$c;)V", "Lcom/coui/appcompat/checkbox/COUICheckBox;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/coui/appcompat/checkbox/COUICheckBox;", "checkBox", "Lcom/oplus/aiunit/vision/mye;", "privacyItem", "Lcom/oplus/aiunit/vision/mye;", "getPrivacyItem", "()Lcom/oplus/aiunit/vision/mye;", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class COUICheckBoxItemView extends LinearLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public COUICheckBox checkBox;

    @NotNull
    public final mye getPrivacyItem() {
        return null;
    }

    public final void setOnStateChangeListener(@NotNull COUICheckBox.c listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.checkBox.setOnStateChangeListener(listener);
    }
}
