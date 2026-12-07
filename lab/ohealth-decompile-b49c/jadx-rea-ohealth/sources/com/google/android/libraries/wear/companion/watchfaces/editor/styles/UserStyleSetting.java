package com.google.android.libraries.wear.companion.watchfaces.editor.styles;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0016\u0010\f\u001a\u0004\u0018\u00010\r8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\u0082\u0001\u0006\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/UserStyleSetting;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "displayName", "getDisplayName", "description", "getDescription", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "options", "", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/StyleOption;", "getOptions", "()Ljava/util/List;", "currentOption", "getCurrentOption", "()Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/StyleOption;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/BooleanUserStyleSetting;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ComplicationsUserStyleSetting;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/CustomValueUserStyleSetting;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/DoubleRangeUserStyleSetting;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ListUserStyleSetting;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/LongRangeUserStyleSetting;", "java.com.google.android.libraries.wear.companion.watchfaces.editor.styles_styles"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class UserStyleSetting {
    private UserStyleSetting() {
        throw null;
    }

    public abstract StyleOption getCurrentOption();

    public abstract String getDescription();

    public abstract String getDisplayName();

    public abstract Drawable getIcon();

    public abstract String getId();

    public abstract List<StyleOption> getOptions();

    public /* synthetic */ UserStyleSetting(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
