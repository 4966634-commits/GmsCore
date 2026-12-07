package com.heytap.health.watch.notification;

import android.app.Notification;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureStyle;
import com.google.android.libraries.wear.companion.notification.parser.BigTextStyle;
import com.google.android.libraries.wear.companion.notification.parser.CustomStyle;
import com.google.android.libraries.wear.companion.notification.parser.InboxStyle;
import com.google.android.libraries.wear.companion.notification.parser.MessagingStyle;
import com.google.android.libraries.wear.companion.notification.parser.NotificationStyle;
import com.google.android.libraries.wear.companion.notification.parser.ParsedContentIntent;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import com.google.android.libraries.wear.companion.notification.parser.StandardStyle;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.xqg;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0003\b\u0083\u0001\b\u0087\b\u0018\u0000 ¦\u00012\u00020\u0001:\u0002§\u0001BÅ\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001b\u0012\b\b\u0002\u0010 \u001a\u00020\u001b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010&\u001a\u00020%\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u0000¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u001b2\b\u0010-\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b.\u0010,J\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b1\u00100J\u0010\u00102\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b2\u00100J\u0010\u00103\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b3\u00100J\u0010\u00104\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b4\u00100J\u0010\u00105\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b7\u00106J\u0010\u00108\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b:\u00109J\u0010\u0010;\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b;\u00109J\u0010\u0010<\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b<\u00109J\u0010\u0010=\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b=\u00109J\u0010\u0010>\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b>\u00109J\u0010\u0010?\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b?\u00109J\u0010\u0010@\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b@\u00109J\u0010\u0010A\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\bA\u00109J\u0010\u0010B\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\bB\u00109J\u0010\u0010C\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\bC\u00109J\u0010\u0010D\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\bD\u00109J\u0010\u0010E\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\bG\u00109J\u0010\u0010H\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\bJ\u0010IJ\u0010\u0010K\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\bK\u0010IJ\u0010\u0010L\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\bL\u0010IJ\u0010\u0010M\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\bM\u0010IJ\u0012\u0010N\u001a\u0004\u0018\u00010!HÆ\u0003¢\u0006\u0004\bN\u0010OJ\u0012\u0010P\u001a\u0004\u0018\u00010!HÆ\u0003¢\u0006\u0004\bP\u0010OJ\u0012\u0010Q\u001a\u0004\u0018\u00010!HÆ\u0003¢\u0006\u0004\bQ\u0010OJ\u0010\u0010R\u001a\u00020%HÆ\u0003¢\u0006\u0004\bR\u0010SJ\u0012\u0010T\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\bT\u0010UJÎ\u0002\u0010V\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u001b2\b\b\u0002\u0010 \u001a\u00020\u001b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010&\u001a\u00020%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0004\bV\u0010WJ\u0010\u0010X\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\bX\u00109J\u0010\u0010Y\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bY\u00100J\u001a\u0010Z\u001a\u00020\u001b2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bZ\u0010[R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\\\u001a\u0004\b]\u00100\"\u0004\b^\u0010_R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\\\u001a\u0004\b`\u00100\"\u0004\ba\u0010_R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\\\u001a\u0004\bb\u00100\"\u0004\bc\u0010_R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\\\u001a\u0004\bd\u00100\"\u0004\be\u0010_R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\\\u001a\u0004\bf\u00100\"\u0004\bg\u0010_R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010h\u001a\u0004\bi\u00106\"\u0004\bj\u0010kR\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010h\u001a\u0004\bl\u00106\"\u0004\bm\u0010kR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010n\u001a\u0004\bo\u00109\"\u0004\bp\u0010qR\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010n\u001a\u0004\br\u00109\"\u0004\bs\u0010qR\"\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010n\u001a\u0004\bt\u00109\"\u0004\bu\u0010qR\"\u0010\u000f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010n\u001a\u0004\bv\u00109\"\u0004\bw\u0010qR\"\u0010\u0010\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010n\u001a\u0004\bx\u00109\"\u0004\by\u0010qR\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010n\u001a\u0004\bz\u00109\"\u0004\b{\u0010qR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010n\u001a\u0004\b|\u00109\"\u0004\b}\u0010qR\"\u0010\u0013\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010n\u001a\u0004\b~\u00109\"\u0004\b\u007f\u0010qR$\u0010\u0014\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0014\u0010n\u001a\u0005\b\u0080\u0001\u00109\"\u0005\b\u0081\u0001\u0010qR$\u0010\u0015\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0015\u0010n\u001a\u0005\b\u0082\u0001\u00109\"\u0005\b\u0083\u0001\u0010qR$\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0016\u0010n\u001a\u0005\b\u0084\u0001\u00109\"\u0005\b\u0085\u0001\u0010qR$\u0010\u0017\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0017\u0010n\u001a\u0005\b\u0086\u0001\u00109\"\u0005\b\u0087\u0001\u0010qR&\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0019\u0010\u0088\u0001\u001a\u0005\b\u0089\u0001\u0010F\"\u0006\b\u008a\u0001\u0010\u008b\u0001R$\u0010\u001a\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u001a\u0010n\u001a\u0005\b\u008c\u0001\u00109\"\u0005\b\u008d\u0001\u0010qR%\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u001c\u0010\u008e\u0001\u001a\u0004\b\u001c\u0010I\"\u0006\b\u008f\u0001\u0010\u0090\u0001R%\u0010\u001d\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u001d\u0010\u008e\u0001\u001a\u0004\b\u001d\u0010I\"\u0006\b\u0091\u0001\u0010\u0090\u0001R%\u0010\u001e\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u001e\u0010\u008e\u0001\u001a\u0004\b\u001e\u0010I\"\u0006\b\u0092\u0001\u0010\u0090\u0001R%\u0010\u001f\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u001f\u0010\u008e\u0001\u001a\u0004\b\u001f\u0010I\"\u0006\b\u0093\u0001\u0010\u0090\u0001R&\u0010 \u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b \u0010\u008e\u0001\u001a\u0005\b\u0094\u0001\u0010I\"\u0006\b\u0095\u0001\u0010\u0090\u0001R(\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\"\u0010\u0096\u0001\u001a\u0005\b\u0097\u0001\u0010O\"\u0006\b\u0098\u0001\u0010\u0099\u0001R(\u0010#\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b#\u0010\u0096\u0001\u001a\u0005\b\u009a\u0001\u0010O\"\u0006\b\u009b\u0001\u0010\u0099\u0001R(\u0010$\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b$\u0010\u0096\u0001\u001a\u0005\b\u009c\u0001\u0010O\"\u0006\b\u009d\u0001\u0010\u0099\u0001R&\u0010&\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b&\u0010\u009e\u0001\u001a\u0005\b\u009f\u0001\u0010S\"\u0006\b \u0001\u0010¡\u0001R(\u0010'\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b'\u0010¢\u0001\u001a\u0005\b£\u0001\u0010U\"\u0006\b¤\u0001\u0010¥\u0001¨\u0006¨\u0001"}, d2 = {"Lcom/heytap/health/watch/notification/HealthNotificationBean;", "", "", "id", "color", "flags", "userId", "groupAlertBehavior", "", "whenTimeMillis", "postTimeMillis", "", "key", "tag", DBHealthReviewPlan.TITLE, DBDataCollection.CONTENT, "appName", "group", "groupKey", "subText", "bridgeTag", "packageName", "contentIntentId", "channelId", "", "verifyCode", "verifyUuidKey", "", "isEmergency", "isWorkProfile", "isGroupSummary", "isInterruptible", "shouldOnlyAlertOnce", "Landroid/graphics/drawable/Icon;", "appIconBitmap", "smallIconBitmap", "largeIconBitmap", "Lcom/heytap/health/watch/notification/MessageStyle;", "style", TtmlNode.ATTR_TTS_ORIGIN, "<init>", "(IIIIIJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[BLjava/lang/String;ZZZZZLandroid/graphics/drawable/Icon;Landroid/graphics/drawable/Icon;Landroid/graphics/drawable/Icon;Lcom/heytap/health/watch/notification/MessageStyle;Ljava/lang/Object;)V", Vo2MaxRecord.MeasurementMethod.OTHER, "repeat", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Z", "cache", "repeatGmail", "component1", "()I", "component2", "component3", "component4", "component5", "component6", "()J", "component7", "component8", "()Ljava/lang/String;", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "()[B", "component21", "component22", "()Z", "component23", "component24", "component25", "component26", "component27", "()Landroid/graphics/drawable/Icon;", "component28", "component29", "component30", "()Lcom/heytap/health/watch/notification/MessageStyle;", "component31", "()Ljava/lang/Object;", "copy", "(IIIIIJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[BLjava/lang/String;ZZZZZLandroid/graphics/drawable/Icon;Landroid/graphics/drawable/Icon;Landroid/graphics/drawable/Icon;Lcom/heytap/health/watch/notification/MessageStyle;Ljava/lang/Object;)Lcom/heytap/health/watch/notification/HealthNotificationBean;", "toString", "hashCode", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "setId", "(I)V", "getColor", "setColor", "getFlags", "setFlags", "getUserId", "setUserId", "getGroupAlertBehavior", "setGroupAlertBehavior", "J", "getWhenTimeMillis", "setWhenTimeMillis", "(J)V", "getPostTimeMillis", "setPostTimeMillis", "Ljava/lang/String;", "getKey", "setKey", "(Ljava/lang/String;)V", "getTag", "setTag", "getTitle", "setTitle", "getContent", "setContent", "getAppName", "setAppName", "getGroup", "setGroup", "getGroupKey", "setGroupKey", "getSubText", "setSubText", "getBridgeTag", "setBridgeTag", "getPackageName", "setPackageName", "getContentIntentId", "setContentIntentId", "getChannelId", "setChannelId", "[B", "getVerifyCode", "setVerifyCode", "([B)V", "getVerifyUuidKey", "setVerifyUuidKey", "Z", "setEmergency", "(Z)V", "setWorkProfile", "setGroupSummary", "setInterruptible", "getShouldOnlyAlertOnce", "setShouldOnlyAlertOnce", "Landroid/graphics/drawable/Icon;", "getAppIconBitmap", "setAppIconBitmap", "(Landroid/graphics/drawable/Icon;)V", "getSmallIconBitmap", "setSmallIconBitmap", "getLargeIconBitmap", "setLargeIconBitmap", "Lcom/heytap/health/watch/notification/MessageStyle;", "getStyle", "setStyle", "(Lcom/heytap/health/watch/notification/MessageStyle;)V", "Ljava/lang/Object;", "getOrigin", "setOrigin", "(Ljava/lang/Object;)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class HealthNotificationBean {

    @NotNull
    private static final String ACTIONS = "mActions";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String VALUE = "value";

    @Nullable
    private Icon appIconBitmap;

    @NotNull
    private String appName;

    @NotNull
    private String bridgeTag;

    @NotNull
    private String channelId;
    private int color;

    @NotNull
    private String content;

    @NotNull
    private String contentIntentId;
    private int flags;

    @NotNull
    private String group;
    private int groupAlertBehavior;

    @NotNull
    private String groupKey;
    private int id;
    private boolean isEmergency;
    private boolean isGroupSummary;
    private boolean isInterruptible;
    private boolean isWorkProfile;

    @NotNull
    private String key;

    @Nullable
    private Icon largeIconBitmap;

    @Nullable
    private Object origin;

    @NotNull
    private String packageName;
    private long postTimeMillis;
    private boolean shouldOnlyAlertOnce;

    @Nullable
    private Icon smallIconBitmap;

    @NotNull
    private MessageStyle style;

    @NotNull
    private String subText;

    @NotNull
    private String tag;

    @NotNull
    private String title;
    private int userId;

    @NotNull
    private byte[] verifyCode;

    @NotNull
    private String verifyUuidKey;
    private long whenTimeMillis;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/health/watch/notification/HealthNotificationBean$a;", "", "<init>", "()V", "Lcom/google/android/libraries/wear/companion/notification/parser/ParsedNotification;", "ntf", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "b", "(Lcom/google/android/libraries/wear/companion/notification/parser/ParsedNotification;)Lcom/heytap/health/watch/notification/HealthNotificationBean;", "Landroid/service/notification/StatusBarNotification;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/service/notification/StatusBarNotification;)Lcom/heytap/health/watch/notification/HealthNotificationBean;", "Landroid/os/Bundle;", "extras", "", "char", "e", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", "f", "bean", "Lcom/heytap/health/watch/notification/MessageStyle;", "c", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/google/android/libraries/wear/companion/notification/parser/ParsedNotification;)Lcom/heytap/health/watch/notification/MessageStyle;", "sbn", "d", "(Landroid/service/notification/StatusBarNotification;)Lcom/heytap/health/watch/notification/MessageStyle;", "", "g", "(Landroid/service/notification/StatusBarNotification;)Z", "ACTIONS", "Ljava/lang/String;", "VALUE", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.HealthNotificationBean$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HealthNotificationBean a(@NotNull StatusBarNotification ntf) {
            Intrinsics.checkNotNullParameter(ntf, "ntf");
            HealthNotificationBean healthNotificationBean = new HealthNotificationBean(0, 0, 0, 0, 0, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, null, null, null, null, Integer.MAX_VALUE, null);
            healthNotificationBean.setId(ntf.getId());
            healthNotificationBean.setColor(ntf.getNotification().color);
            healthNotificationBean.setFlags(ntf.getNotification().flags);
            healthNotificationBean.setUserId(ntf.getUid());
            healthNotificationBean.setGroupAlertBehavior(ntf.getNotification().getGroupAlertBehavior());
            healthNotificationBean.setWhenTimeMillis(ntf.getNotification().when);
            healthNotificationBean.setPostTimeMillis(ntf.getPostTime());
            String channelId = ntf.getNotification().getChannelId();
            if (channelId == null) {
                channelId = "";
            }
            healthNotificationBean.setChannelId(channelId);
            String key = ntf.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            healthNotificationBean.setKey(key);
            String tag = ntf.getTag();
            if (tag == null) {
                tag = "";
            }
            healthNotificationBean.setTag(tag);
            Bundle extras = ntf.getNotification().extras;
            Intrinsics.checkNotNullExpressionValue(extras, "extras");
            healthNotificationBean.setTitle(e(extras, NotificationCompat.EXTRA_TITLE));
            healthNotificationBean.setContent(e(extras, NotificationCompat.EXTRA_TEXT));
            String packageName = ntf.getPackageName();
            if (packageName == null) {
                packageName = "";
            }
            healthNotificationBean.setAppName(packageName);
            String groupKey = ntf.getGroupKey();
            if (groupKey == null) {
                groupKey = "";
            }
            healthNotificationBean.setGroup(groupKey);
            String groupKey2 = ntf.getGroupKey();
            if (groupKey2 == null) {
                groupKey2 = "";
            }
            healthNotificationBean.setGroupKey(groupKey2);
            healthNotificationBean.setSubText(e(extras, NotificationCompat.EXTRA_SUB_TEXT));
            healthNotificationBean.setBridgeTag(f(extras.getBundle("android.wearable.EXTENSIONS"), "bridgeTag"));
            String packageName2 = ntf.getPackageName();
            healthNotificationBean.setPackageName(packageName2 != null ? packageName2 : "");
            String key2 = ntf.getKey();
            Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
            healthNotificationBean.setContentIntentId(key2);
            healthNotificationBean.setStyle(d(ntf));
            healthNotificationBean.setSmallIconBitmap(ntf.getNotification().getSmallIcon());
            healthNotificationBean.setLargeIconBitmap(ntf.getNotification().getLargeIcon());
            healthNotificationBean.setOrigin(ntf);
            try {
                if (healthNotificationBean.getStyle().getValue() == MessageStyle.STYLE_CUSTOM.getValue() && healthNotificationBean.getTitle().length() == 0 && healthNotificationBean.getContent().length() == 0 && !NotificationCompat.isGroupSummary(ntf.getNotification())) {
                    ArrayList arrayList = (ArrayList) xqg.k(ntf.getNotification().contentView).d(HealthNotificationBean.ACTIONS).g();
                    if (arrayList != null && arrayList.size() == 1) {
                        String string = xqg.k(arrayList.get(0)).d("value").toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        healthNotificationBean.setTitle(string);
                    }
                    if (arrayList != null && arrayList.size() == 2) {
                        String string2 = xqg.k(arrayList.get(0)).d("value").toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        healthNotificationBean.setTitle(string2);
                        String string3 = xqg.k(arrayList.get(1)).d("value").toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                        healthNotificationBean.setContent(string3);
                    }
                    return healthNotificationBean;
                }
            } catch (Exception e) {
                f2b.v("NTF_HealthNtfBean", "convert: " + e.getMessage());
            }
            return healthNotificationBean;
        }

        @NotNull
        public final HealthNotificationBean b(@NotNull ParsedNotification ntf) {
            String id;
            Intrinsics.checkNotNullParameter(ntf, "ntf");
            HealthNotificationBean healthNotificationBean = new HealthNotificationBean(0, 0, 0, 0, 0, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, null, null, null, null, Integer.MAX_VALUE, null);
            healthNotificationBean.setId(ntf.getId());
            healthNotificationBean.setColor(ntf.getColor());
            healthNotificationBean.setFlags(ntf.getFlags());
            healthNotificationBean.setUserId(ntf.getUserId());
            Integer groupAlertBehavior = ntf.getGroupAlertBehavior();
            healthNotificationBean.setGroupAlertBehavior(groupAlertBehavior != null ? groupAlertBehavior.intValue() : 0);
            healthNotificationBean.setWhenTimeMillis(ntf.getWhenTimeMillis());
            healthNotificationBean.setPostTimeMillis(ntf.getPostTimeMillis());
            healthNotificationBean.setKey(ntf.getKey());
            String tag = ntf.getTag();
            String str = "";
            if (tag == null) {
                tag = "";
            }
            healthNotificationBean.setTag(tag);
            CharSequence title = ntf.getTitle();
            healthNotificationBean.setTitle((title == null || StringsKt.isBlank(title)) ? "" : String.valueOf(ntf.getTitle()));
            healthNotificationBean.setAppName(ntf.getPackageName());
            String group = ntf.getGroup();
            if (group == null) {
                group = "";
            }
            healthNotificationBean.setGroup(group);
            healthNotificationBean.setGroupKey(ntf.getGroupKey());
            CharSequence subText = ntf.getSubText();
            healthNotificationBean.setSubText((subText == null || StringsKt.isBlank(subText)) ? "" : String.valueOf(ntf.getSubText()));
            healthNotificationBean.setGroupSummary(ntf.isGroupSummary());
            healthNotificationBean.setWorkProfile(ntf.isWorkProfile());
            healthNotificationBean.setInterruptible(ntf.isInterruptible());
            healthNotificationBean.setEmergency(ntf.isEmergency());
            healthNotificationBean.setShouldOnlyAlertOnce(ntf.getShouldOnlyAlertOnce());
            String bridgeTag = ntf.getBridgeTag();
            if (bridgeTag == null) {
                bridgeTag = "";
            }
            healthNotificationBean.setBridgeTag(bridgeTag);
            healthNotificationBean.setPackageName(ntf.getPackageName());
            ParsedContentIntent contentIntent = ntf.getContentIntent();
            if (contentIntent != null && (id = contentIntent.getId()) != null) {
                str = id;
            }
            healthNotificationBean.setContentIntentId(str);
            healthNotificationBean.setStyle(c(healthNotificationBean, ntf));
            if (ntf.getSmallIconBitmap() != null) {
                healthNotificationBean.setSmallIconBitmap(Icon.createWithBitmap(ntf.getSmallIconBitmap()));
            }
            if (ntf.getLargeIconBitmap() != null) {
                healthNotificationBean.setLargeIconBitmap(Icon.createWithBitmap(ntf.getLargeIconBitmap()));
            }
            healthNotificationBean.setOrigin(ntf);
            return healthNotificationBean;
        }

        public final MessageStyle c(HealthNotificationBean bean, ParsedNotification ntf) {
            String string;
            String string2;
            String string3;
            String string4;
            NotificationStyle style = ntf.getStyle();
            String str = "";
            if (style instanceof BigPictureStyle) {
                MessageStyle messageStyle = MessageStyle.STYLE_BIG_PICTURE;
                CharSequence body = ((BigPictureStyle) style).getBody();
                if (body != null && (string4 = body.toString()) != null) {
                    str = string4;
                }
                bean.setContent(str);
                return messageStyle;
            }
            if (style instanceof InboxStyle) {
                MessageStyle messageStyle2 = MessageStyle.STYLE_INBOX;
                CharSequence body2 = ((InboxStyle) style).getBody();
                if (body2 != null && (string3 = body2.toString()) != null) {
                    str = string3;
                }
                bean.setContent(str);
                return messageStyle2;
            }
            if (style instanceof MessagingStyle) {
                MessageStyle messageStyle3 = MessageStyle.STYLE_MESSAGING;
                bean.setContent("");
                return messageStyle3;
            }
            if (style instanceof BigTextStyle) {
                MessageStyle messageStyle4 = MessageStyle.STYLE_BIG_TEXT;
                CharSequence body3 = ((BigTextStyle) style).getBody();
                if (body3 != null && (string2 = body3.toString()) != null) {
                    str = string2;
                }
                bean.setContent(str);
                return messageStyle4;
            }
            if (!(style instanceof CustomStyle)) {
                MessageStyle messageStyle5 = MessageStyle.STYLE_STANDARD;
                if (style instanceof StandardStyle) {
                    bean.setContent(((StandardStyle) style).getBody().toString());
                    return messageStyle5;
                }
                bean.setContent("");
                return messageStyle5;
            }
            MessageStyle messageStyle6 = MessageStyle.STYLE_CUSTOM;
            CharSequence body4 = ((CustomStyle) style).getBody();
            if (body4 != null && (string = body4.toString()) != null) {
                str = string;
            }
            bean.setContent(str);
            return messageStyle6;
        }

        public final MessageStyle d(StatusBarNotification sbn) {
            MessageStyle messageStyle = MessageStyle.STYLE_STANDARD;
            String string = sbn.getNotification().extras.getString(NotificationCompat.EXTRA_TEMPLATE);
            return TextUtils.equals(string, "com.opus.verify_style") ? MessageStyle.STYLE_VERIFY_CODE : g(sbn) ? MessageStyle.STYLE_RED_PACKAGE : TextUtils.equals(string, Notification.BigPictureStyle.class.getName()) ? MessageStyle.STYLE_BIG_PICTURE : TextUtils.equals(string, Notification.MessagingStyle.class.getName()) ? MessageStyle.STYLE_MESSAGING : TextUtils.equals(string, Notification.BigTextStyle.class.getName()) ? MessageStyle.STYLE_BIG_TEXT : TextUtils.equals(string, Notification.InboxStyle.class.getName()) ? MessageStyle.STYLE_INBOX : TextUtils.equals(string, Notification.DecoratedCustomViewStyle.class.getName()) ? MessageStyle.STYLE_CUSTOM : messageStyle;
        }

        @NotNull
        public final String e(@Nullable Bundle extras, @NotNull String str) {
            CharSequence charSequence;
            Intrinsics.checkNotNullParameter(str, "char");
            if (extras != null) {
                try {
                    charSequence = extras.getCharSequence(str);
                } catch (Exception e) {
                    f2b.g("NTF_HealthNtfBean", "getCharSequence: " + e.getMessage());
                }
            } else {
                charSequence = null;
            }
            if (charSequence != null && !StringsKt.isBlank(charSequence)) {
                return charSequence.toString();
            }
            return "";
        }

        @NotNull
        public final String f(@Nullable Bundle extras, @NotNull String str) {
            String string;
            Intrinsics.checkNotNullParameter(str, "char");
            if (extras != null) {
                try {
                    string = extras.getString(str);
                } catch (Exception e) {
                    f2b.g("NTF_HealthNtfBean", "getCharSequence: " + e.getMessage());
                }
            } else {
                string = null;
            }
            if (string != null && !StringsKt.isBlank(string)) {
                return string.toString();
            }
            return "";
        }

        public final boolean g(StatusBarNotification sbn) {
            String tag;
            String channelId = sbn.getNotification().getChannelId();
            if (channelId == null) {
                channelId = "";
            }
            return Intrinsics.areEqual("com.android.systemui", sbn.getPackageName()) && Intrinsics.areEqual("ENVELOPE", channelId) && (tag = sbn.getTag()) != null && StringsKt.contains$default((CharSequence) tag, (CharSequence) "WeChatEnvelopeHandler", false, 2, (Object) null);
        }

        public Companion() {
        }
    }

    public HealthNotificationBean() {
        this(0, 0, 0, 0, 0, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, null, null, null, null, Integer.MAX_VALUE, null);
    }

    public static /* synthetic */ HealthNotificationBean copy$default(HealthNotificationBean healthNotificationBean, int i, int i2, int i3, int i4, int i5, long j, long j2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, byte[] bArr, String str13, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Icon icon, Icon icon2, Icon icon3, MessageStyle messageStyle, Object obj, int i6, Object obj2) {
        Object obj3;
        MessageStyle messageStyle2;
        int i7 = (i6 & 1) != 0 ? healthNotificationBean.id : i;
        int i8 = (i6 & 2) != 0 ? healthNotificationBean.color : i2;
        int i9 = (i6 & 4) != 0 ? healthNotificationBean.flags : i3;
        int i10 = (i6 & 8) != 0 ? healthNotificationBean.userId : i4;
        int i11 = (i6 & 16) != 0 ? healthNotificationBean.groupAlertBehavior : i5;
        long j3 = (i6 & 32) != 0 ? healthNotificationBean.whenTimeMillis : j;
        long j4 = (i6 & 64) != 0 ? healthNotificationBean.postTimeMillis : j2;
        String str14 = (i6 & 128) != 0 ? healthNotificationBean.key : str;
        String str15 = (i6 & 256) != 0 ? healthNotificationBean.tag : str2;
        String str16 = (i6 & 512) != 0 ? healthNotificationBean.title : str3;
        String str17 = (i6 & 1024) != 0 ? healthNotificationBean.content : str4;
        String str18 = (i6 & 2048) != 0 ? healthNotificationBean.appName : str5;
        int i12 = i7;
        String str19 = (i6 & 4096) != 0 ? healthNotificationBean.group : str6;
        String str20 = (i6 & 8192) != 0 ? healthNotificationBean.groupKey : str7;
        String str21 = (i6 & 16384) != 0 ? healthNotificationBean.subText : str8;
        String str22 = (i6 & 32768) != 0 ? healthNotificationBean.bridgeTag : str9;
        String str23 = (i6 & 65536) != 0 ? healthNotificationBean.packageName : str10;
        String str24 = (i6 & 131072) != 0 ? healthNotificationBean.contentIntentId : str11;
        String str25 = (i6 & 262144) != 0 ? healthNotificationBean.channelId : str12;
        byte[] bArr2 = (i6 & 524288) != 0 ? healthNotificationBean.verifyCode : bArr;
        String str26 = (i6 & 1048576) != 0 ? healthNotificationBean.verifyUuidKey : str13;
        boolean z6 = (i6 & 2097152) != 0 ? healthNotificationBean.isEmergency : z;
        boolean z7 = (i6 & 4194304) != 0 ? healthNotificationBean.isWorkProfile : z2;
        boolean z8 = (i6 & 8388608) != 0 ? healthNotificationBean.isGroupSummary : z3;
        boolean z9 = (i6 & 16777216) != 0 ? healthNotificationBean.isInterruptible : z4;
        boolean z10 = (i6 & 33554432) != 0 ? healthNotificationBean.shouldOnlyAlertOnce : z5;
        Icon icon4 = (i6 & 67108864) != 0 ? healthNotificationBean.appIconBitmap : icon;
        Icon icon5 = (i6 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? healthNotificationBean.smallIconBitmap : icon2;
        Icon icon6 = (i6 & 268435456) != 0 ? healthNotificationBean.largeIconBitmap : icon3;
        MessageStyle messageStyle3 = (i6 & 536870912) != 0 ? healthNotificationBean.style : messageStyle;
        if ((i6 & 1073741824) != 0) {
            messageStyle2 = messageStyle3;
            obj3 = healthNotificationBean.origin;
        } else {
            obj3 = obj;
            messageStyle2 = messageStyle3;
        }
        return healthNotificationBean.copy(i12, i8, i9, i10, i11, j3, j4, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, bArr2, str26, z6, z7, z8, z9, z10, icon4, icon5, icon6, messageStyle2, obj3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getGroup() {
        return this.group;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getGroupKey() {
        return this.groupKey;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final String getBridgeTag() {
        return this.bridgeTag;
    }

    @NotNull
    /* renamed from: component17, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    @NotNull
    /* renamed from: component18, reason: from getter */
    public final String getContentIntentId() {
        return this.contentIntentId;
    }

    @NotNull
    /* renamed from: component19, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    @NotNull
    /* renamed from: component20, reason: from getter */
    public final byte[] getVerifyCode() {
        return this.verifyCode;
    }

    @NotNull
    /* renamed from: component21, reason: from getter */
    public final String getVerifyUuidKey() {
        return this.verifyUuidKey;
    }

    /* renamed from: component22, reason: from getter */
    public final boolean getIsEmergency() {
        return this.isEmergency;
    }

    /* renamed from: component23, reason: from getter */
    public final boolean getIsWorkProfile() {
        return this.isWorkProfile;
    }

    /* renamed from: component24, reason: from getter */
    public final boolean getIsGroupSummary() {
        return this.isGroupSummary;
    }

    /* renamed from: component25, reason: from getter */
    public final boolean getIsInterruptible() {
        return this.isInterruptible;
    }

    /* renamed from: component26, reason: from getter */
    public final boolean getShouldOnlyAlertOnce() {
        return this.shouldOnlyAlertOnce;
    }

    @Nullable
    /* renamed from: component27, reason: from getter */
    public final Icon getAppIconBitmap() {
        return this.appIconBitmap;
    }

    @Nullable
    /* renamed from: component28, reason: from getter */
    public final Icon getSmallIconBitmap() {
        return this.smallIconBitmap;
    }

    @Nullable
    /* renamed from: component29, reason: from getter */
    public final Icon getLargeIconBitmap() {
        return this.largeIconBitmap;
    }

    /* renamed from: component3, reason: from getter */
    public final int getFlags() {
        return this.flags;
    }

    @NotNull
    /* renamed from: component30, reason: from getter */
    public final MessageStyle getStyle() {
        return this.style;
    }

    @Nullable
    /* renamed from: component31, reason: from getter */
    public final Object getOrigin() {
        return this.origin;
    }

    /* renamed from: component4, reason: from getter */
    public final int getUserId() {
        return this.userId;
    }

    /* renamed from: component5, reason: from getter */
    public final int getGroupAlertBehavior() {
        return this.groupAlertBehavior;
    }

    /* renamed from: component6, reason: from getter */
    public final long getWhenTimeMillis() {
        return this.whenTimeMillis;
    }

    /* renamed from: component7, reason: from getter */
    public final long getPostTimeMillis() {
        return this.postTimeMillis;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    public final HealthNotificationBean copy(int id, int color, int flags, int userId, int groupAlertBehavior, long whenTimeMillis, long postTimeMillis, @NotNull String key, @NotNull String tag, @NotNull String title, @NotNull String content, @NotNull String appName, @NotNull String group, @NotNull String groupKey, @NotNull String subText, @NotNull String bridgeTag, @NotNull String packageName, @NotNull String contentIntentId, @NotNull String channelId, @NotNull byte[] verifyCode, @NotNull String verifyUuidKey, boolean isEmergency, boolean isWorkProfile, boolean isGroupSummary, boolean isInterruptible, boolean shouldOnlyAlertOnce, @Nullable Icon appIconBitmap, @Nullable Icon smallIconBitmap, @Nullable Icon largeIconBitmap, @NotNull MessageStyle style, @Nullable Object origin) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        Intrinsics.checkNotNullParameter(subText, "subText");
        Intrinsics.checkNotNullParameter(bridgeTag, "bridgeTag");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(contentIntentId, "contentIntentId");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(verifyCode, "verifyCode");
        Intrinsics.checkNotNullParameter(verifyUuidKey, "verifyUuidKey");
        Intrinsics.checkNotNullParameter(style, "style");
        return new HealthNotificationBean(id, color, flags, userId, groupAlertBehavior, whenTimeMillis, postTimeMillis, key, tag, title, content, appName, group, groupKey, subText, bridgeTag, packageName, contentIntentId, channelId, verifyCode, verifyUuidKey, isEmergency, isWorkProfile, isGroupSummary, isInterruptible, shouldOnlyAlertOnce, appIconBitmap, smallIconBitmap, largeIconBitmap, style, origin);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthNotificationBean)) {
            return false;
        }
        HealthNotificationBean healthNotificationBean = (HealthNotificationBean) other;
        return this.id == healthNotificationBean.id && this.color == healthNotificationBean.color && this.flags == healthNotificationBean.flags && this.userId == healthNotificationBean.userId && this.groupAlertBehavior == healthNotificationBean.groupAlertBehavior && this.whenTimeMillis == healthNotificationBean.whenTimeMillis && this.postTimeMillis == healthNotificationBean.postTimeMillis && Intrinsics.areEqual(this.key, healthNotificationBean.key) && Intrinsics.areEqual(this.tag, healthNotificationBean.tag) && Intrinsics.areEqual(this.title, healthNotificationBean.title) && Intrinsics.areEqual(this.content, healthNotificationBean.content) && Intrinsics.areEqual(this.appName, healthNotificationBean.appName) && Intrinsics.areEqual(this.group, healthNotificationBean.group) && Intrinsics.areEqual(this.groupKey, healthNotificationBean.groupKey) && Intrinsics.areEqual(this.subText, healthNotificationBean.subText) && Intrinsics.areEqual(this.bridgeTag, healthNotificationBean.bridgeTag) && Intrinsics.areEqual(this.packageName, healthNotificationBean.packageName) && Intrinsics.areEqual(this.contentIntentId, healthNotificationBean.contentIntentId) && Intrinsics.areEqual(this.channelId, healthNotificationBean.channelId) && Intrinsics.areEqual(this.verifyCode, healthNotificationBean.verifyCode) && Intrinsics.areEqual(this.verifyUuidKey, healthNotificationBean.verifyUuidKey) && this.isEmergency == healthNotificationBean.isEmergency && this.isWorkProfile == healthNotificationBean.isWorkProfile && this.isGroupSummary == healthNotificationBean.isGroupSummary && this.isInterruptible == healthNotificationBean.isInterruptible && this.shouldOnlyAlertOnce == healthNotificationBean.shouldOnlyAlertOnce && Intrinsics.areEqual(this.appIconBitmap, healthNotificationBean.appIconBitmap) && Intrinsics.areEqual(this.smallIconBitmap, healthNotificationBean.smallIconBitmap) && Intrinsics.areEqual(this.largeIconBitmap, healthNotificationBean.largeIconBitmap) && this.style == healthNotificationBean.style && Intrinsics.areEqual(this.origin, healthNotificationBean.origin);
    }

    @Nullable
    public final Icon getAppIconBitmap() {
        return this.appIconBitmap;
    }

    @NotNull
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    public final String getBridgeTag() {
        return this.bridgeTag;
    }

    @NotNull
    public final String getChannelId() {
        return this.channelId;
    }

    public final int getColor() {
        return this.color;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final String getContentIntentId() {
        return this.contentIntentId;
    }

    public final int getFlags() {
        return this.flags;
    }

    @NotNull
    public final String getGroup() {
        return this.group;
    }

    public final int getGroupAlertBehavior() {
        return this.groupAlertBehavior;
    }

    @NotNull
    public final String getGroupKey() {
        return this.groupKey;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @Nullable
    public final Icon getLargeIconBitmap() {
        return this.largeIconBitmap;
    }

    @Nullable
    public final Object getOrigin() {
        return this.origin;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    public final long getPostTimeMillis() {
        return this.postTimeMillis;
    }

    public final boolean getShouldOnlyAlertOnce() {
        return this.shouldOnlyAlertOnce;
    }

    @Nullable
    public final Icon getSmallIconBitmap() {
        return this.smallIconBitmap;
    }

    @NotNull
    public final MessageStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final String getSubText() {
        return this.subText;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getUserId() {
        return this.userId;
    }

    @NotNull
    public final byte[] getVerifyCode() {
        return this.verifyCode;
    }

    @NotNull
    public final String getVerifyUuidKey() {
        return this.verifyUuidKey;
    }

    public final long getWhenTimeMillis() {
        return this.whenTimeMillis;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((((((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.color)) * 31) + Integer.hashCode(this.flags)) * 31) + Integer.hashCode(this.userId)) * 31) + Integer.hashCode(this.groupAlertBehavior)) * 31) + Long.hashCode(this.whenTimeMillis)) * 31) + Long.hashCode(this.postTimeMillis)) * 31) + this.key.hashCode()) * 31) + this.tag.hashCode()) * 31) + this.title.hashCode()) * 31) + this.content.hashCode()) * 31) + this.appName.hashCode()) * 31) + this.group.hashCode()) * 31) + this.groupKey.hashCode()) * 31) + this.subText.hashCode()) * 31) + this.bridgeTag.hashCode()) * 31) + this.packageName.hashCode()) * 31) + this.contentIntentId.hashCode()) * 31) + this.channelId.hashCode()) * 31) + Arrays.hashCode(this.verifyCode)) * 31) + this.verifyUuidKey.hashCode()) * 31) + Boolean.hashCode(this.isEmergency)) * 31) + Boolean.hashCode(this.isWorkProfile)) * 31) + Boolean.hashCode(this.isGroupSummary)) * 31) + Boolean.hashCode(this.isInterruptible)) * 31) + Boolean.hashCode(this.shouldOnlyAlertOnce)) * 31;
        Icon icon = this.appIconBitmap;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.smallIconBitmap;
        int iHashCode3 = (iHashCode2 + (icon2 == null ? 0 : icon2.hashCode())) * 31;
        Icon icon3 = this.largeIconBitmap;
        int iHashCode4 = (((iHashCode3 + (icon3 == null ? 0 : icon3.hashCode())) * 31) + this.style.hashCode()) * 31;
        Object obj = this.origin;
        return iHashCode4 + (obj != null ? obj.hashCode() : 0);
    }

    public final boolean isEmergency() {
        return this.isEmergency;
    }

    public final boolean isGroupSummary() {
        return this.isGroupSummary;
    }

    public final boolean isInterruptible() {
        return this.isInterruptible;
    }

    public final boolean isWorkProfile() {
        return this.isWorkProfile;
    }

    public final boolean repeat(@NotNull HealthNotificationBean other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this == other) {
            return true;
        }
        return Intrinsics.areEqual(this.key, other.key) && Intrinsics.areEqual(this.title, other.title) && Intrinsics.areEqual(this.content, other.content) && Math.abs(this.postTimeMillis - other.postTimeMillis) < 200;
    }

    public final boolean repeatGmail(@Nullable HealthNotificationBean cache) {
        return cache != null && Intrinsics.areEqual(this.packageName, "com.google.android.gm") && !this.isGroupSummary && Intrinsics.areEqual(this.title, cache.title) && Intrinsics.areEqual(this.content, cache.content) && this.flags == cache.flags && this.whenTimeMillis == cache.whenTimeMillis && this.groupAlertBehavior == cache.groupAlertBehavior && Intrinsics.areEqual(this.tag, cache.tag) && Intrinsics.areEqual(this.group, cache.group) && Intrinsics.areEqual(this.groupKey, cache.groupKey) && Intrinsics.areEqual(this.bridgeTag, cache.bridgeTag) && Intrinsics.areEqual(this.contentIntentId, cache.contentIntentId) && this.isEmergency == cache.isEmergency && this.isWorkProfile == cache.isWorkProfile && Intrinsics.areEqual(this.subText, cache.subText) && this.isInterruptible == cache.isInterruptible && this.style == cache.style;
    }

    public final void setAppIconBitmap(@Nullable Icon icon) {
        this.appIconBitmap = icon;
    }

    public final void setAppName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appName = str;
    }

    public final void setBridgeTag(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bridgeTag = str;
    }

    public final void setChannelId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channelId = str;
    }

    public final void setColor(int i) {
        this.color = i;
    }

    public final void setContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setContentIntentId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contentIntentId = str;
    }

    public final void setEmergency(boolean z) {
        this.isEmergency = z;
    }

    public final void setFlags(int i) {
        this.flags = i;
    }

    public final void setGroup(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.group = str;
    }

    public final void setGroupAlertBehavior(int i) {
        this.groupAlertBehavior = i;
    }

    public final void setGroupKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupKey = str;
    }

    public final void setGroupSummary(boolean z) {
        this.isGroupSummary = z;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setInterruptible(boolean z) {
        this.isInterruptible = z;
    }

    public final void setKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    public final void setLargeIconBitmap(@Nullable Icon icon) {
        this.largeIconBitmap = icon;
    }

    public final void setOrigin(@Nullable Object obj) {
        this.origin = obj;
    }

    public final void setPackageName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.packageName = str;
    }

    public final void setPostTimeMillis(long j) {
        this.postTimeMillis = j;
    }

    public final void setShouldOnlyAlertOnce(boolean z) {
        this.shouldOnlyAlertOnce = z;
    }

    public final void setSmallIconBitmap(@Nullable Icon icon) {
        this.smallIconBitmap = icon;
    }

    public final void setStyle(@NotNull MessageStyle messageStyle) {
        Intrinsics.checkNotNullParameter(messageStyle, "<set-?>");
        this.style = messageStyle;
    }

    public final void setSubText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subText = str;
    }

    public final void setTag(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setUserId(int i) {
        this.userId = i;
    }

    public final void setVerifyCode(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.verifyCode = bArr;
    }

    public final void setVerifyUuidKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.verifyUuidKey = str;
    }

    public final void setWhenTimeMillis(long j) {
        this.whenTimeMillis = j;
    }

    public final void setWorkProfile(boolean z) {
        this.isWorkProfile = z;
    }

    @NotNull
    public String toString() {
        return "HealthNotificationBean(id=" + this.id + ", color=" + this.color + ", flags=" + this.flags + ", userId=" + this.userId + ", groupAlertBehavior=" + this.groupAlertBehavior + ", whenTimeMillis=" + this.whenTimeMillis + ", postTimeMillis=" + this.postTimeMillis + ", key=" + this.key + ", tag=" + this.tag + ", title=" + this.title + ", content=" + this.content + ", appName=" + this.appName + ", group=" + this.group + ", groupKey=" + this.groupKey + ", subText=" + this.subText + ", bridgeTag=" + this.bridgeTag + ", packageName=" + this.packageName + ", contentIntentId=" + this.contentIntentId + ", channelId=" + this.channelId + ", verifyCode=" + Arrays.toString(this.verifyCode) + ", verifyUuidKey=" + this.verifyUuidKey + ", isEmergency=" + this.isEmergency + ", isWorkProfile=" + this.isWorkProfile + ", isGroupSummary=" + this.isGroupSummary + ", isInterruptible=" + this.isInterruptible + ", shouldOnlyAlertOnce=" + this.shouldOnlyAlertOnce + ", appIconBitmap=" + this.appIconBitmap + ", smallIconBitmap=" + this.smallIconBitmap + ", largeIconBitmap=" + this.largeIconBitmap + ", style=" + this.style + ", origin=" + this.origin + ")";
    }

    public HealthNotificationBean(int i, int i2, int i3, int i4, int i5, long j, long j2, @NotNull String key, @NotNull String tag, @NotNull String title, @NotNull String content, @NotNull String appName, @NotNull String group, @NotNull String groupKey, @NotNull String subText, @NotNull String bridgeTag, @NotNull String packageName, @NotNull String contentIntentId, @NotNull String channelId, @NotNull byte[] verifyCode, @NotNull String verifyUuidKey, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, @Nullable Icon icon, @Nullable Icon icon2, @Nullable Icon icon3, @NotNull MessageStyle style, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        Intrinsics.checkNotNullParameter(subText, "subText");
        Intrinsics.checkNotNullParameter(bridgeTag, "bridgeTag");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(contentIntentId, "contentIntentId");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(verifyCode, "verifyCode");
        Intrinsics.checkNotNullParameter(verifyUuidKey, "verifyUuidKey");
        Intrinsics.checkNotNullParameter(style, "style");
        this.id = i;
        this.color = i2;
        this.flags = i3;
        this.userId = i4;
        this.groupAlertBehavior = i5;
        this.whenTimeMillis = j;
        this.postTimeMillis = j2;
        this.key = key;
        this.tag = tag;
        this.title = title;
        this.content = content;
        this.appName = appName;
        this.group = group;
        this.groupKey = groupKey;
        this.subText = subText;
        this.bridgeTag = bridgeTag;
        this.packageName = packageName;
        this.contentIntentId = contentIntentId;
        this.channelId = channelId;
        this.verifyCode = verifyCode;
        this.verifyUuidKey = verifyUuidKey;
        this.isEmergency = z;
        this.isWorkProfile = z2;
        this.isGroupSummary = z3;
        this.isInterruptible = z4;
        this.shouldOnlyAlertOnce = z5;
        this.appIconBitmap = icon;
        this.smallIconBitmap = icon2;
        this.largeIconBitmap = icon3;
        this.style = style;
        this.origin = obj;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HealthNotificationBean(int i, int i2, int i3, int i4, int i5, long j, long j2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, byte[] bArr, String str13, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Icon icon, Icon icon2, Icon icon3, MessageStyle messageStyle, Object obj, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        int i7 = (i6 & 1) != 0 ? 0 : i;
        this(i7, (i6 & 2) != 0 ? 0 : i2, (i6 & 4) != 0 ? 0 : i3, (i6 & 8) != 0 ? 0 : i4, (i6 & 16) != 0 ? 0 : i5, (i6 & 32) != 0 ? 0L : j, (i6 & 64) == 0 ? j2 : 0L, (i6 & 128) != 0 ? "" : str, (i6 & 256) != 0 ? "" : str2, (i6 & 512) != 0 ? "" : str3, (i6 & 1024) != 0 ? "" : str4, (i6 & 2048) != 0 ? "" : str5, (i6 & 4096) != 0 ? "" : str6, (i6 & 8192) != 0 ? "" : str7, (i6 & 16384) != 0 ? "" : str8, (i6 & 32768) != 0 ? "" : str9, (i6 & 65536) != 0 ? "" : str10, (i6 & 131072) != 0 ? "" : str11, (i6 & 262144) != 0 ? "" : str12, (i6 & 524288) != 0 ? new byte[0] : bArr, (i6 & 1048576) == 0 ? str13 : "", (i6 & 2097152) != 0 ? false : z, (i6 & 4194304) != 0 ? false : z2, (i6 & 8388608) != 0 ? false : z3, (i6 & 16777216) != 0 ? false : z4, (i6 & 33554432) == 0 ? z5 : false, (i6 & 67108864) != 0 ? null : icon, (i6 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? null : icon2, (i6 & 268435456) != 0 ? null : icon3, (i6 & 536870912) != 0 ? MessageStyle.STYLE_STANDARD : messageStyle, (i6 & 1073741824) != 0 ? null : obj);
    }
}
