package com.google.android.libraries.wear.companion.common.images;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.common.base.Optional;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "", "get", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/common/base/Optional;", "Landroid/graphics/drawable/Drawable;", "java.com.google.android.libraries.wear.companion.common.images_images"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface RecyclableDrawable {
    SingleValueStream<Optional<Drawable>> get();
}
