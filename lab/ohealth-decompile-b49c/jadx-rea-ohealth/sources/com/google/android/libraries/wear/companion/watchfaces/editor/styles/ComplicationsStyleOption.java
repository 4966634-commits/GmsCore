package com.google.android.libraries.wear.companion.watchfaces.editor.styles;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ComplicationsStyleOption;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/StyleOption;", "<init>", "()V", "displayName", "", "getDisplayName", "()Ljava/lang/String;", "screenReaderName", "getScreenReaderName", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "java.com.google.android.libraries.wear.companion.watchfaces.editor.styles_styles"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class ComplicationsStyleOption extends StyleOption {
    public ComplicationsStyleOption() {
        super(null);
    }

    public abstract String getDisplayName();

    public abstract Drawable getIcon();

    public abstract String getScreenReaderName();
}
