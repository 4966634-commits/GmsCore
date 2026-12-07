package com.google.android.libraries.wear.companion.settings.activeunlock;

import android.content.Intent;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\f\u001a\u00020\rH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/settings/activeunlock/ActiveUnlockModel;", "", "activeUnlockTileTitle", "", "getActiveUnlockTileTitle", "()Ljava/lang/String;", "isActiveUnlockSupported", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "activeUnlockTileSummary", "getActiveUnlockTileSummary", "createActiveUnlockSettingsIntent", "Landroid/content/Intent;", "java.com.google.android.libraries.wear.companion.settings.activeunlock_activeunlock"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ActiveUnlockModel {
    Intent createActiveUnlockSettingsIntent();

    ValueStream<String> getActiveUnlockTileSummary();

    String getActiveUnlockTileTitle();

    ValueStream<Boolean> isActiveUnlockSupported();
}
