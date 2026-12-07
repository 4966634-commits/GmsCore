package com.google.android.libraries.wear.companion.notification.parser;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.List;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\r\n\u0002\b\b\bg\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/InboxStyle;", "Lcom/google/android/libraries/wear/companion/notification/parser/NotificationStyle;", "texts", "", "", "getTexts", "()Ljava/util/List;", "bigTitle", "getBigTitle", "()Ljava/lang/CharSequence;", TtmlNode.TAG_BODY, "getBody", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface InboxStyle extends NotificationStyle {
    CharSequence getBigTitle();

    CharSequence getBody();

    List<CharSequence> getTexts();
}
