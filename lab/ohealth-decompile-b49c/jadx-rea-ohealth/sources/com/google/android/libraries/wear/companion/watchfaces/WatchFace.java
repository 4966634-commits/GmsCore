package com.google.android.libraries.wear.companion.watchfaces;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import com.google.android.libraries.wear.companion.watchfaces.editor.thirdparty.ThirdPartyWatchFaceConfigModel;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000b8gX§\u0004¢\u0006\f\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0018\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006#À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/WatchFace;", "", "displayName", "", "getDisplayName", "()Ljava/lang/String;", "packageName", "getPackageName", "className", "getClassName", "previewImageDrawable", "Landroid/graphics/drawable/Drawable;", "getPreviewImageDrawable$annotations", "()V", "getPreviewImageDrawable", "()Landroid/graphics/drawable/Drawable;", "recyclablePreview", "Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "getRecyclablePreview", "()Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "supportsBuiltInEditor", "", "getSupportsBuiltInEditor", "()Z", "supportsMultipleFavoriteInstances", "getSupportsMultipleFavoriteInstances", "thirdPartyWatchFaceConfigModel", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/thirdparty/ThirdPartyWatchFaceConfigModel;", "getThirdPartyWatchFaceConfigModel", "()Lcom/google/android/libraries/wear/companion/watchfaces/editor/thirdparty/ThirdPartyWatchFaceConfigModel;", "flavors", "", "Lcom/google/android/libraries/wear/companion/watchfaces/WatchFaceFlavor;", "getFlavors", "()Ljava/util/List;", "java.com.google.android.libraries.wear.companion.watchfaces_watchfaces"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface WatchFace {
    @Deprecated(message = "Use preview instead")
    static /* synthetic */ void getPreviewImageDrawable$annotations() {
    }

    String getClassName();

    String getDisplayName();

    List<WatchFaceFlavor> getFlavors();

    String getPackageName();

    Drawable getPreviewImageDrawable();

    RecyclableDrawable getRecyclablePreview();

    boolean getSupportsBuiltInEditor();

    boolean getSupportsMultipleFavoriteInstances();

    ThirdPartyWatchFaceConfigModel getThirdPartyWatchFaceConfigModel();
}
