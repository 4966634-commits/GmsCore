package com.google.android.libraries.wear.companion.watchfaces.editor.styles;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.List;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ComplicationsUserStyleSetting;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/UserStyleSetting;", "<init>", "()V", "options", "", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ComplicationsStyleOption;", "getOptions", "()Ljava/util/List;", "currentOption", "getCurrentOption", "()Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ComplicationsStyleOption;", "java.com.google.android.libraries.wear.companion.watchfaces.editor.styles_styles"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class ComplicationsUserStyleSetting extends UserStyleSetting {
    public ComplicationsUserStyleSetting() {
        super(null);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public abstract ComplicationsStyleOption getCurrentOption();

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public abstract List<ComplicationsStyleOption> getOptions();
}
