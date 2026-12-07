package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationSlot;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH&¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/uqp;", "Lcom/oplus/aiunit/vision/ip9;", "Landroid/graphics/drawable/Drawable;", ResourcesUtil.ResourceType.DRAWABLE, "", "P4", "(Landroid/graphics/drawable/Drawable;)V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;", "editor", "", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationSlot;", "complicationSlotList", "D0", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;Ljava/util/List;)V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/UserStyleSetting;", "styleSettings", "e1", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", "photoType", "Q3", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;)V", "Lcom/oplus/aiunit/vision/sje;", "photoSlot", "Z3", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;Lcom/oplus/aiunit/vision/sje;)V", "T0", "()V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$EditingState;", "status", "O7", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$EditingState;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface uqp extends ip9 {
    void D0(@NotNull LiveWatchFaceEditor editor, @NotNull List<? extends ComplicationSlot> complicationSlotList);

    void O7(@NotNull LiveWatchFaceEditor.EditingState status);

    void P4(@NotNull Drawable drawable);

    void Q3(@NotNull LiveWatchFaceEditor editor, @NotNull LiveWatchFaceEditor.PhotoSupportType photoType);

    void T0();

    void Z3(@NotNull LiveWatchFaceEditor editor, @NotNull PhotoTypeSlot photoSlot);

    void e1(@NotNull LiveWatchFaceEditor editor, @NotNull List<? extends UserStyleSetting> styleSettings);
}
