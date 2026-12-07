package com.google.android.libraries.wear.companion.watchfaces.editor.complications;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/Complication;", "", "providerApp", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationProviderApp;", "getProviderApp", "()Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationProviderApp;", "provider", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationProvider;", "getProvider", "()Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationProvider;", "type", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationType;", "getType", "()Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationType;", "java.com.google.android.libraries.wear.companion.watchfaces.editor.complications_complications"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface Complication {
    ComplicationProvider getProvider();

    ComplicationProviderApp getProviderApp();

    ComplicationType getType();
}
