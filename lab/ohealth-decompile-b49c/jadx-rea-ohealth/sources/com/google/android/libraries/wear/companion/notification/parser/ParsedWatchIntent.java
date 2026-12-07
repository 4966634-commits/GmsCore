package com.google.android.libraries.wear.companion.notification.parser;

import android.os.Bundle;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/ParsedWatchIntent;", "", "type", "", "getType", "()I", Constants.EXTRA_INTENT_ACTION, "", "getAction", "()Ljava/lang/String;", "packageName", "getPackageName", "extras", "Landroid/os/Bundle;", "getExtras", "()Landroid/os/Bundle;", "flags", "getFlags", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ParsedWatchIntent {
    String getAction();

    Bundle getExtras();

    int getFlags();

    String getPackageName();

    int getType();
}
