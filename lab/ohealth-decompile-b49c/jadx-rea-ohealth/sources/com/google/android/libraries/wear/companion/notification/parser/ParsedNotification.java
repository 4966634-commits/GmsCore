package com.google.android.libraries.wear.companion.notification.parser;

import android.graphics.Bitmap;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import java.util.List;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0012\u0010\u0019\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0012\u0010\u001b\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\tR\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\tR\u0012\u0010\u001f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0005R\u0012\u0010!\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0005R\u0014\u0010#\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\tR\u0012\u0010%\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u000eR\u0014\u0010&\u001a\u0004\u0018\u00010'X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u0004\u0018\u00010'X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010)R\u0012\u0010,\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u000eR\u0014\u0010-\u001a\u0004\u0018\u00010'X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010)R\u0012\u0010/\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0005R\u0012\u00101\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u000eR\u0012\u00102\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u000eR\u0014\u00104\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u00107\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\tR\u0014\u00109\u001a\u0004\u0018\u00010\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0014R\u0012\u0010;\u001a\u00020<X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010?\u001a\u0004\u0018\u00010@X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0018\u0010C\u001a\b\u0012\u0004\u0012\u00020E0DX¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0018\u0010H\u001a\b\u0012\u0004\u0012\u00020E0DX¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010GR\u0012\u0010J\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\u000eR\u0012\u0010K\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u000eR\u0014\u0010M\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\tR\u0012\u0010O\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u0018R\u0012\u0010Q\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\bR\u0010\u000eR\u0012\u0010S\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010\u0005R\u0014\u0010U\u001a\u0004\u0018\u00010VX¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010Xø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006YÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/ParsedNotification;", "", "id", "", "getId", "()I", "key", "", "getKey", "()Ljava/lang/String;", "groupKey", "getGroupKey", "isGroupSummary", "", "()Z", "tag", "getTag", DBHealthReviewPlan.TITLE, "", "getTitle", "()Ljava/lang/CharSequence;", "whenTimeMillis", "", "getWhenTimeMillis", "()J", "postTimeMillis", "getPostTimeMillis", "packageName", "getPackageName", "appName", "getAppName", "flags", "getFlags", "userId", "getUserId", "group", "getGroup", "isWorkProfile", "appIconBitmap", "Landroid/graphics/Bitmap;", "getAppIconBitmap", "()Landroid/graphics/Bitmap;", "smallIconBitmap", "getSmallIconBitmap", "isSmallIconVectorDrawable", "largeIconBitmap", "getLargeIconBitmap", "color", "getColor", "isInterruptible", "shouldOnlyAlertOnce", "getShouldOnlyAlertOnce", "groupAlertBehavior", "getGroupAlertBehavior", "()Ljava/lang/Integer;", "bridgeTag", "getBridgeTag", "subText", "getSubText", "style", "Lcom/google/android/libraries/wear/companion/notification/parser/NotificationStyle;", "getStyle", "()Lcom/google/android/libraries/wear/companion/notification/parser/NotificationStyle;", "contentIntent", "Lcom/google/android/libraries/wear/companion/notification/parser/ParsedContentIntent;", "getContentIntent", "()Lcom/google/android/libraries/wear/companion/notification/parser/ParsedContentIntent;", DBWristTemperatureStat.ACTIONS, "", "Lcom/google/android/libraries/wear/companion/notification/parser/ParsedNotificationAction;", "getActions", "()Ljava/util/List;", "wearableActions", "getWearableActions", "isEmergency", "wasSuspended", "getWasSuspended", "category", "getCategory", "revision", "getRevision", "showWhen", "getShowWhen", "defaults", "getDefaults", AppConfig.CHANNEL, "Lcom/google/android/libraries/wear/companion/notification/parser/ParsedChannel;", "getChannel", "()Lcom/google/android/libraries/wear/companion/notification/parser/ParsedChannel;", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ParsedNotification {
    List<ParsedNotificationAction> getActions();

    Bitmap getAppIconBitmap();

    String getAppName();

    String getBridgeTag();

    String getCategory();

    ParsedChannel getChannel();

    int getColor();

    ParsedContentIntent getContentIntent();

    int getDefaults();

    int getFlags();

    String getGroup();

    Integer getGroupAlertBehavior();

    String getGroupKey();

    int getId();

    String getKey();

    Bitmap getLargeIconBitmap();

    String getPackageName();

    long getPostTimeMillis();

    long getRevision();

    boolean getShouldOnlyAlertOnce();

    boolean getShowWhen();

    Bitmap getSmallIconBitmap();

    NotificationStyle getStyle();

    CharSequence getSubText();

    String getTag();

    CharSequence getTitle();

    int getUserId();

    boolean getWasSuspended();

    List<ParsedNotificationAction> getWearableActions();

    long getWhenTimeMillis();

    boolean isEmergency();

    boolean isGroupSummary();

    boolean isInterruptible();

    boolean isSmallIconVectorDrawable();

    boolean isWorkProfile();
}
