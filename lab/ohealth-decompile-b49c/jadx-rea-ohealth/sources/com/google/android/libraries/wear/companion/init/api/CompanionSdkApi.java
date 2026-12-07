package com.google.android.libraries.wear.companion.init.api;

import android.content.Context;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.apiprovider.CompanionApiProvider;
import com.google.android.libraries.wear.companion.init.configuration.SdkConfiguration;
import com.google.android.libraries.wear.companion.process.SdkProcess;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/api/CompanionSdkApi;", "", "initialize", "", "configuration", "Lcom/google/android/libraries/wear/companion/init/configuration/SdkConfiguration;", "isInitialized", "", "getProcess", "Lcom/google/android/libraries/wear/companion/process/SdkProcess;", "getApiProvider", "Lcom/google/android/libraries/wear/companion/apiprovider/CompanionApiProvider;", "disableBackgroundComponentsInitialization", "context", "Landroid/content/Context;", "java.com.google.android.libraries.wear.companion.init.api_api"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface CompanionSdkApi {
    void disableBackgroundComponentsInitialization(Context context);

    CompanionApiProvider getApiProvider();

    SdkProcess getProcess();

    void initialize(SdkConfiguration configuration);

    boolean isInitialized();
}
