package com.google.android.libraries.wear.companion.notification.parser;

import android.graphics.Bitmap;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.List;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u0012\u0010\u0013\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001dX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006 À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/ProgressStyle;", "Lcom/google/android/libraries/wear/companion/notification/parser/NotificationStyle;", "progressSegments", "", "Lcom/google/android/libraries/wear/companion/notification/parser/Segment;", "getProgressSegments", "()Ljava/util/List;", "progressPoints", "Lcom/google/android/libraries/wear/companion/notification/parser/Point;", "getProgressPoints", "progress", "", "getProgress", "()I", "progressMax", "getProgressMax", "isProgressIndeterminate", "", "()Z", "isStyledByProgress", "progressTrackerIconBitmap", "Landroid/graphics/Bitmap;", "getProgressTrackerIconBitmap", "()Landroid/graphics/Bitmap;", "progressStartIconBitmap", "getProgressStartIconBitmap", "progressEndIconBitmap", "getProgressEndIconBitmap", TtmlNode.TAG_BODY, "", "getBody", "()Ljava/lang/CharSequence;", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ProgressStyle extends NotificationStyle {
    CharSequence getBody();

    int getProgress();

    Bitmap getProgressEndIconBitmap();

    int getProgressMax();

    List<Point> getProgressPoints();

    List<Segment> getProgressSegments();

    Bitmap getProgressStartIconBitmap();

    Bitmap getProgressTrackerIconBitmap();

    boolean isProgressIndeterminate();

    boolean isStyledByProgress();
}
