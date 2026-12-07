package com.google.android.libraries.wear.companion.notification.parser;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/CustomStyle;", "Lcom/google/android/libraries/wear/companion/notification/parser/NotificationStyle;", DBHealthReviewPlan.TITLE, "", "getTitle", "()Ljava/lang/CharSequence;", TtmlNode.TAG_BODY, "getBody", "image", "Lcom/google/android/libraries/wear/companion/notification/parser/BigPictureImage;", "getImage", "()Lcom/google/android/libraries/wear/companion/notification/parser/BigPictureImage;", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface CustomStyle extends NotificationStyle {
    CharSequence getBody();

    BigPictureImage getImage();

    CharSequence getTitle();
}
