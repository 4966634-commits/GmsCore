package com.google.android.libraries.wear.companion.experience;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import kotlin.Metadata;
import kotlin.Result;

@PublicApi
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u0007H&J\b\u0010\t\u001a\u00020\u0005H&J\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/experience/ExperienceApi;", "", "setAppTheme", "", "styleConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/StyleConfiguration;", "getAppTheme", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lkotlin/Result;", "getDefaultAppTheme", "getCanonicalAppTheme", "java.com.google.android.libraries.wear.companion.experience_experience"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ExperienceApi {
    SingleValueStream<Result<StyleConfiguration>> getAppTheme();

    SingleValueStream<Result<StyleConfiguration>> getCanonicalAppTheme(StyleConfiguration styleConfiguration);

    StyleConfiguration getDefaultAppTheme();

    void setAppTheme(StyleConfiguration styleConfiguration);
}
