package com.google.android.libraries.wear.companion.watchfaces.editor.styles;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.List;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/DoubleRangeUserStyleSetting;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/UserStyleSetting;", "<init>", "()V", "minimumValue", "", "getMinimumValue", "()D", "maximumValue", "getMaximumValue", "defaultValue", "getDefaultValue", "options", "", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/DoubleRangeStyleOption;", "getOptions", "()Ljava/util/List;", "currentOption", "getCurrentOption", "()Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/DoubleRangeStyleOption;", "java.com.google.android.libraries.wear.companion.watchfaces.editor.styles_styles"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class DoubleRangeUserStyleSetting extends UserStyleSetting {
    public DoubleRangeUserStyleSetting() {
        super(null);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public abstract DoubleRangeStyleOption getCurrentOption();

    public abstract double getDefaultValue();

    public abstract double getMaximumValue();

    public abstract double getMinimumValue();

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public abstract List<DoubleRangeStyleOption> getOptions();
}
