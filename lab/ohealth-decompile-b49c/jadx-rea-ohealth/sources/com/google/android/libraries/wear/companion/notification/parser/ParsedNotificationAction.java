package com.google.android.libraries.wear.companion.notification.parser;

import android.app.PendingIntent;
import androidx.core.app.RemoteInput;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.List;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R\u0012\u0010\u001a\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001dX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0012\u0010 \u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006!À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/ParsedNotificationAction;", "", DBHealthReviewPlan.TITLE, "", "getTitle", "()Ljava/lang/CharSequence;", "intent", "Landroid/app/PendingIntent;", "getIntent", "()Landroid/app/PendingIntent;", "intentId", "", "getIntentId", "()Ljava/lang/String;", "allowGeneratedReplies", "", "getAllowGeneratedReplies", "()Z", "remoteInputs", "", "Lcom/google/android/libraries/wear/companion/notification/parser/ParsedRemoteInput;", "getRemoteInputs", "()Ljava/util/List;", "backingRemoteInputs", "Landroidx/core/app/RemoteInput;", "getBackingRemoteInputs", "hintDisplayActionInline", "getHintDisplayActionInline", "watchIntent", "Lcom/google/android/libraries/wear/companion/notification/parser/ParsedWatchIntent;", "getWatchIntent", "()Lcom/google/android/libraries/wear/companion/notification/parser/ParsedWatchIntent;", "isWatchContentIntent", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ParsedNotificationAction {
    boolean getAllowGeneratedReplies();

    List<RemoteInput> getBackingRemoteInputs();

    boolean getHintDisplayActionInline();

    PendingIntent getIntent();

    String getIntentId();

    List<ParsedRemoteInput> getRemoteInputs();

    CharSequence getTitle();

    ParsedWatchIntent getWatchIntent();

    boolean isWatchContentIntent();
}
