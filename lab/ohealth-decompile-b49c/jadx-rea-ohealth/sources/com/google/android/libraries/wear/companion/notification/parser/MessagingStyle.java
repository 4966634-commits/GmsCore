package com.google.android.libraries.wear.companion.notification.parser;

import android.graphics.Bitmap;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.List;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0017ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/MessagingStyle;", "Lcom/google/android/libraries/wear/companion/notification/parser/NotificationStyle;", DBHealthReviewPlan.TITLE, "", "getTitle", "()Ljava/lang/CharSequence;", "deviceUser", "getDeviceUser", "deviceUserKey", "", "getDeviceUserKey", "()Ljava/lang/String;", "deviceUserAvatar", "Landroid/graphics/Bitmap;", "getDeviceUserAvatar", "()Landroid/graphics/Bitmap;", "messages", "", "Lcom/google/android/libraries/wear/companion/notification/parser/Message;", "getMessages", "()Ljava/util/List;", "isGroupConversation", "", "()Z", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface MessagingStyle extends NotificationStyle {
    CharSequence getDeviceUser();

    Bitmap getDeviceUserAvatar();

    String getDeviceUserKey();

    List<Message> getMessages();

    CharSequence getTitle();

    boolean isGroupConversation();
}
