package com.google.android.libraries.wear.companion.watchfaces.editor;

import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.watchfaces.WatchFaceFlavor;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProvider;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationSlot;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationType;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.StyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting;
import com.google.common.base.Optional;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u0000 =2\u00020\u0001:\u0004:;<=J,\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0006H&J4\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0006H&J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0018\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020*H&J \u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H&J\u0018\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.H&J\u0010\u00101\u001a\u00020'2\u0006\u00102\u001a\u00020\fH&J\u0010\u00103\u001a\u00020'2\u0006\u0010,\u001a\u00020\u001aH&JD\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0016050\u00032\u0006\u0010,\u001a\u00020\u001a2\b\b\u0001\u00106\u001a\u00020\u00062\b\b\u0001\u00107\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u00108\u001a\u00020\u0006H&J0\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0016050\u00032\u0006\u0010(\u001a\u00020\u001d2\b\b\u0001\u00106\u001a\u00020\u00062\b\b\u0001\u00107\u001a\u00020\u0006H&R\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014R\u001e\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0014R\u001e\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00190\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0014R\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001e\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00190\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\"ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006>À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;", "", "startEditing", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "previewSize", "", "compressionType", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PreviewCompressionType;", "compressionQuality", "resumeEditing", "sessionToken", "", "stopEditing", "saveChanges", "", "editingState", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$EditingState;", "getEditingState", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "preview", "Landroid/graphics/drawable/Drawable;", "getPreview", "complicationSlots", "", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationSlot;", "getComplicationSlots", "userStyleSettings", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/UserStyleSetting;", "getUserStyleSettings", "photoSupportType", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", "getPhotoSupportType", "()Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "flavors", "Lcom/google/android/libraries/wear/companion/watchfaces/WatchFaceFlavor;", "getFlavors", "setStyle", "", "setting", "option", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/StyleOption;", "setComplication", "slot", "provider", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationProvider;", "type", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationType;", "setFlavor", "flavorId", "removeComplication", "getComplicationHighlight", "Lcom/google/common/base/Optional;", "highlightTint", "backgroundTint", "highlightPreviewSize", "getStyleHighlight", "EditingState", "PreviewCompressionType", "PhotoSupportType", "Companion", "java.com.google.android.libraries.wear.companion.watchfaces.editor_editor"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface LiveWatchFaceEditor {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.zza;
    public static final int DEFAULT_PREVIEW_SIZE = 360;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$Companion;", "", "<init>", "()V", "DEFAULT_PREVIEW_SIZE", "", "java.com.google.android.libraries.wear.companion.watchfaces.editor_editor"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion zza = new Companion();

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$EditingState;", "", "<init>", "(Ljava/lang/String;I)V", "IS_EDITING", "CAN_EDIT", "CANNOT_EDIT", "UNKNOWN", "java.com.google.android.libraries.wear.companion.watchfaces.editor_editor"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class EditingState {
        public static final EditingState CANNOT_EDIT;
        public static final EditingState CAN_EDIT;
        public static final EditingState IS_EDITING;
        public static final EditingState UNKNOWN;
        private static final /* synthetic */ EditingState[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            EditingState editingState = new EditingState("IS_EDITING", 0);
            IS_EDITING = editingState;
            EditingState editingState2 = new EditingState("CAN_EDIT", 1);
            CAN_EDIT = editingState2;
            EditingState editingState3 = new EditingState("CANNOT_EDIT", 2);
            CANNOT_EDIT = editingState3;
            EditingState editingState4 = new EditingState("UNKNOWN", 3);
            UNKNOWN = editingState4;
            EditingState[] editingStateArr = {editingState, editingState2, editingState3, editingState4};
            zza = editingStateArr;
            zzb = EnumEntriesKt.enumEntries(editingStateArr);
        }

        private EditingState(String str, int i) {
        }

        public static EnumEntries<EditingState> getEntries() {
            return zzb;
        }

        public static EditingState valueOf(String str) {
            return (EditingState) Enum.valueOf(EditingState.class, str);
        }

        public static EditingState[] values() {
            return (EditingState[]) zza.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", "", "<init>", "(Ljava/lang/String;I)V", "SUPPORT_NONE", "SUPPORT_SINGLE", "SUPPORT_MULTIPLE", "PHOTO_SYNC_IN_PROGRESS", "java.com.google.android.libraries.wear.companion.watchfaces.editor_editor"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class PhotoSupportType {
        public static final PhotoSupportType PHOTO_SYNC_IN_PROGRESS;
        public static final PhotoSupportType SUPPORT_MULTIPLE;
        public static final PhotoSupportType SUPPORT_NONE;
        public static final PhotoSupportType SUPPORT_SINGLE;
        private static final /* synthetic */ PhotoSupportType[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            PhotoSupportType photoSupportType = new PhotoSupportType("SUPPORT_NONE", 0);
            SUPPORT_NONE = photoSupportType;
            PhotoSupportType photoSupportType2 = new PhotoSupportType("SUPPORT_SINGLE", 1);
            SUPPORT_SINGLE = photoSupportType2;
            PhotoSupportType photoSupportType3 = new PhotoSupportType("SUPPORT_MULTIPLE", 2);
            SUPPORT_MULTIPLE = photoSupportType3;
            PhotoSupportType photoSupportType4 = new PhotoSupportType("PHOTO_SYNC_IN_PROGRESS", 3);
            PHOTO_SYNC_IN_PROGRESS = photoSupportType4;
            PhotoSupportType[] photoSupportTypeArr = {photoSupportType, photoSupportType2, photoSupportType3, photoSupportType4};
            zza = photoSupportTypeArr;
            zzb = EnumEntriesKt.enumEntries(photoSupportTypeArr);
        }

        private PhotoSupportType(String str, int i) {
        }

        public static EnumEntries<PhotoSupportType> getEntries() {
            return zzb;
        }

        public static PhotoSupportType valueOf(String str) {
            return (PhotoSupportType) Enum.valueOf(PhotoSupportType.class, str);
        }

        public static PhotoSupportType[] values() {
            return (PhotoSupportType[]) zza.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PreviewCompressionType;", "", "<init>", "(Ljava/lang/String;I)V", "WEBP_LOSSLESS", "WEBP_LOSSY", "java.com.google.android.libraries.wear.companion.watchfaces.editor_editor"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class PreviewCompressionType {
        public static final PreviewCompressionType WEBP_LOSSLESS;
        public static final PreviewCompressionType WEBP_LOSSY;
        private static final /* synthetic */ PreviewCompressionType[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            PreviewCompressionType previewCompressionType = new PreviewCompressionType("WEBP_LOSSLESS", 0);
            WEBP_LOSSLESS = previewCompressionType;
            PreviewCompressionType previewCompressionType2 = new PreviewCompressionType("WEBP_LOSSY", 1);
            WEBP_LOSSY = previewCompressionType2;
            PreviewCompressionType[] previewCompressionTypeArr = {previewCompressionType, previewCompressionType2};
            zza = previewCompressionTypeArr;
            zzb = EnumEntriesKt.enumEntries(previewCompressionTypeArr);
        }

        private PreviewCompressionType(String str, int i) {
        }

        public static EnumEntries<PreviewCompressionType> getEntries() {
            return zzb;
        }

        public static PreviewCompressionType valueOf(String str) {
            return (PreviewCompressionType) Enum.valueOf(PreviewCompressionType.class, str);
        }

        public static PreviewCompressionType[] values() {
            return (PreviewCompressionType[]) zza.clone();
        }
    }

    static /* synthetic */ SingleValueStream getComplicationHighlight$default(LiveWatchFaceEditor liveWatchFaceEditor, ComplicationSlot complicationSlot, int i, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getComplicationHighlight");
        }
        if ((i5 & 8) != 0) {
            i3 = 100;
        }
        int i6 = i3;
        if ((i5 & 16) != 0) {
            i4 = DEFAULT_PREVIEW_SIZE;
        }
        return liveWatchFaceEditor.getComplicationHighlight(complicationSlot, i, i2, i6, i4);
    }

    static /* synthetic */ SingleValueStream resumeEditing$default(LiveWatchFaceEditor liveWatchFaceEditor, String str, int i, PreviewCompressionType previewCompressionType, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeEditing");
        }
        if ((i3 & 2) != 0) {
            i = DEFAULT_PREVIEW_SIZE;
        }
        if ((i3 & 4) != 0) {
            previewCompressionType = PreviewCompressionType.WEBP_LOSSLESS;
        }
        if ((i3 & 8) != 0) {
            i2 = 100;
        }
        return liveWatchFaceEditor.resumeEditing(str, i, previewCompressionType, i2);
    }

    static /* synthetic */ SingleValueStream startEditing$default(LiveWatchFaceEditor liveWatchFaceEditor, int i, PreviewCompressionType previewCompressionType, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startEditing");
        }
        if (1 == (i3 & 1)) {
            i = DEFAULT_PREVIEW_SIZE;
        }
        if ((i3 & 2) != 0) {
            previewCompressionType = PreviewCompressionType.WEBP_LOSSY;
        }
        if ((i3 & 4) != 0) {
            i2 = 100;
        }
        return liveWatchFaceEditor.startEditing(i, previewCompressionType, i2);
    }

    SingleValueStream<Optional<Drawable>> getComplicationHighlight(ComplicationSlot slot, @ColorInt int highlightTint, @ColorInt int backgroundTint, int compressionQuality, int highlightPreviewSize);

    ValueStream<List<ComplicationSlot>> getComplicationSlots();

    ValueStream<EditingState> getEditingState();

    SingleValueStream<List<WatchFaceFlavor>> getFlavors();

    SingleValueStream<PhotoSupportType> getPhotoSupportType();

    ValueStream<Drawable> getPreview();

    SingleValueStream<Optional<Drawable>> getStyleHighlight(UserStyleSetting setting, @ColorInt int highlightTint, @ColorInt int backgroundTint);

    ValueStream<List<UserStyleSetting>> getUserStyleSettings();

    void removeComplication(ComplicationSlot slot);

    SingleValueStream<SuccessOrFailure> resumeEditing(String sessionToken, int previewSize, PreviewCompressionType compressionType, int compressionQuality);

    void setComplication(ComplicationSlot slot, ComplicationProvider provider);

    void setComplication(ComplicationSlot slot, ComplicationProvider provider, ComplicationType type);

    void setFlavor(String flavorId);

    void setStyle(UserStyleSetting setting, StyleOption option);

    SingleValueStream<SuccessOrFailure> startEditing(int previewSize, PreviewCompressionType compressionType, int compressionQuality);

    SingleValueStream<SuccessOrFailure> stopEditing(boolean saveChanges);
}
