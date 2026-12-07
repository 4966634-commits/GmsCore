package com.google.android.libraries.wear.companion.tiles;

import android.content.ComponentName;
import android.graphics.drawable.Drawable;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00078gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00138gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/tiles/TileType;", "", "componentName", "Landroid/content/ComponentName;", "getComponentName", "()Landroid/content/ComponentName;", "name", "", "getName", "()Ljava/lang/String;", zzfjs.zzaA, "getApp", "supportsMultiInstance", "", "getSupportsMultiInstance", "()Z", "description", "getDescription", "previewImageDrawable", "Landroid/graphics/drawable/Drawable;", "getPreviewImageDrawable", "()Landroid/graphics/drawable/Drawable;", "recyclablePreview", "Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "getRecyclablePreview", "()Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "vendorMetadata", "", "getVendorMetadata", "()[B", "java.com.google.android.libraries.wear.companion.tiles_tiles"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface TileType {
    String getApp();

    ComponentName getComponentName();

    String getDescription();

    String getName();

    Drawable getPreviewImageDrawable();

    RecyclableDrawable getRecyclablePreview();

    boolean getSupportsMultiInstance();

    byte[] getVendorMetadata();
}
