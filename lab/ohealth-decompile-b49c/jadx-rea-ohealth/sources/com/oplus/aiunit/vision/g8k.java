package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.maps.model.LatLng;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.sports.map.base.utils.SportRecordDataFormatUtils;
import com.heytap.sports.map.model.TrackPoint;
import com.oplus.aiunit.vision.ba1;
import com.oplus.aiunit.vision.m0f;
import com.platform.account.webview.constant.Constants;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 d2\u00020\u00012\u00020\u0002:\u0003PBIB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u001f\u0010%\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020!H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0005H\u0002¢\u0006\u0004\b/\u0010\u0004J\u000f\u00100\u001a\u00020\u0005H\u0002¢\u0006\u0004\b0\u0010\u0004J\r\u00101\u001a\u00020\u0005¢\u0006\u0004\b1\u0010\u0004J\u001f\u00104\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0005H\u0016¢\u0006\u0004\b9\u0010\u0004J\u001f\u0010<\u001a\u00020\u00052\u0006\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u000206H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00052\u0006\u0010:\u001a\u00020!H\u0016¢\u0006\u0004\b>\u0010)J\u0017\u0010?\u001a\u00020\u00052\u0006\u0010:\u001a\u00020!H\u0016¢\u0006\u0004\b?\u0010)J\u001f\u0010B\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u00052\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\bD\u0010-J\u0015\u0010F\u001a\u00020\u00052\u0006\u0010E\u001a\u00020!¢\u0006\u0004\bF\u0010)J\u0017\u0010I\u001a\u00020\u00052\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\u00052\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0005H\u0016¢\u0006\u0004\bO\u0010\u0004J\u000f\u0010P\u001a\u00020\u0005H\u0016¢\u0006\u0004\bP\u0010\u0004J\u0015\u0010R\u001a\u00020\u00052\u0006\u0010Q\u001a\u000206¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\u0005¢\u0006\u0004\bT\u0010\u0004J\r\u0010U\u001a\u00020\u0005¢\u0006\u0004\bU\u0010\u0004J\r\u0010V\u001a\u000206¢\u0006\u0004\bV\u00108J\r\u0010W\u001a\u00020\u0005¢\u0006\u0004\bW\u0010\u0004J\u0015\u0010Y\u001a\u00020\u00052\u0006\u0010X\u001a\u00020!¢\u0006\u0004\bY\u0010)J\u0017\u0010\\\u001a\u00020\u00052\b\u0010[\u001a\u0004\u0018\u00010Z¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\u00052\b\u0010[\u001a\u0004\u0018\u00010Z¢\u0006\u0004\b^\u0010]J\r\u0010_\u001a\u00020\u0005¢\u0006\u0004\b_\u0010\u0004R\u0014\u0010a\u001a\u00020!8\u0002X\u0082D¢\u0006\u0006\n\u0004\bI\u0010`R$\u0010h\u001a\u0004\u0018\u00010b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001c\u0010k\u001a\b\u0012\u0004\u0012\u00020K0i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010jR\u001c\u0010n\u001a\b\u0012\u0004\u0012\u00020m0l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010jR\u0014\u0010p\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010oR\u0016\u0010q\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010`R\u0018\u0010t\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010v\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010sR\u001c\u0010z\u001a\b\u0018\u00010wR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010}\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u007f\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010`R\u0019\u0010\u0082\u0001\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0018\u0010\u0084\u0001\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010|R\u0018\u0010\u0086\u0001\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010|R\u0017\u0010\"\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010|R\u0018\u0010\u0089\u0001\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010|R\u0019\u0010\u008b\u0001\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0081\u0001R\u0019\u0010\u008d\u0001\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0081\u0001R\u0019\u0010\u008f\u0001\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u0081\u0001R\u0019\u0010\u0091\u0001\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0081\u0001R\u0018\u0010\u0093\u0001\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010|R\u0018\u0010\u0095\u0001\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010`R\u0018\u0010\u0097\u0001\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010|R\u0018\u0010\u0099\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010oR)\u0010\u009e\u0001\u001a\u00020!2\u0007\u0010\u009a\u0001\u001a\u00020!8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b\u009b\u0001\u0010`\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R#\u0010¡\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u009f\u0001\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010jR\u0018\u0010¥\u0001\u001a\u00030¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0019\u0010§\u0001\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010\u0081\u0001R\u001c\u0010«\u0001\u001a\u0005\u0018\u00010¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0018\u0010¬\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010oR\u0018\u0010°\u0001\u001a\u00030\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0018\u0010²\u0001\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b±\u0001\u0010`R\u0018\u0010´\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b³\u0001\u0010oR\u001c\u0010¸\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R)\u0010¼\u0001\u001a\u0002022\u0007\u0010\u009a\u0001\u001a\u0002028\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b`\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001R\u0017\u0010½\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010oR\u0018\u0010¿\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¾\u0001\u0010oR&\u0010Ã\u0001\u001a\u000f\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0À\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u0018\u0010Å\u0001\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÄ\u0001\u0010`R'\u0010Æ\u0001\u001a\u00020!2\u0007\u0010\u009a\u0001\u001a\u00020!8\u0006@BX\u0086\u000e¢\u0006\r\n\u0004\b\u0006\u0010`\u001a\u0005\bo\u0010\u009d\u0001R\u0017\u0010Ç\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010oR\u0017\u0010È\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010oR\u0017\u0010É\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010oR\u0018\u0010Ê\u0001\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000f\u0010\u0081\u0001R\u001d\u0010Í\u0001\u001a\t\u0012\u0004\u0012\u00020G0Ë\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010Ì\u0001R\u0017\u0010Î\u0001\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010|R\u0015\u0010Ï\u0001\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010oR\u0018\u0010Ó\u0001\u001a\u00030Ð\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u0018\u0010Õ\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÔ\u0001\u0010oR\u0019\u0010Ø\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0016\u0010Ù\u0001\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010|R\u001d\u0010Ü\u0001\u001a\t\u0012\u0004\u0012\u00020Z0Ú\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bo\u0010Û\u0001R\u0018\u0010à\u0001\u001a\u00030Ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u0017\u0010ã\u0001\u001a\u00020\u00058BX\u0082\u0004¢\u0006\b\u001a\u0006\bá\u0001\u0010â\u0001R\u0016\u0010å\u0001\u001a\u0002068BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bä\u0001\u00108R\u001a\u0010ç\u0001\u001a\b\u0012\u0004\u0012\u00020K0l8F¢\u0006\b\u001a\u0006\bÞ\u0001\u0010æ\u0001R\u0014\u0010é\u0001\u001a\u00020G8F¢\u0006\b\u001a\u0006\bÖ\u0001\u0010è\u0001R\u0014\u0010ë\u0001\u001a\u00020@8F¢\u0006\b\u001a\u0006\bÔ\u0001\u0010ê\u0001R\u0014\u0010ì\u0001\u001a\u00020G8F¢\u0006\b\u001a\u0006\bÑ\u0001\u0010è\u0001R\u0013\u0010î\u0001\u001a\u0002068F¢\u0006\u0007\u001a\u0005\bí\u0001\u00108R\u0014\u0010ð\u0001\u001a\u00020!8F¢\u0006\b\u001a\u0006\bï\u0001\u0010\u009d\u0001¨\u0006ñ\u0001"}, d2 = {"Lcom/oplus/aiunit/vision/g8k;", "", "Lcom/oplus/aiunit/vision/m0f$b;", "<init>", "()V", "", "N", "n0", "r0", "B0", "Landroid/content/Context;", "context", "z0", "(Landroid/content/Context;)V", "Q", "R", "S", "E0", "Lcom/heytap/databaseengine/model/SportRecord;", "y0", "()Lcom/heytap/databaseengine/model/SportRecord;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "I0", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "J0", "()Lcom/heytap/databaseengine/model/OneTimeSport;", "A0", "F0", ExifInterface.GPS_DIRECTION_TRUE, "U", "G0", UserInfo.SEX_OTHER, "", "mDuration", "Lcom/oplus/aiunit/vision/vyk;", "data", "q0", "(ILcom/oplus/aiunit/vision/vyk;)V", "seconds", "u0", "(I)V", "Landroid/location/Location;", "location", "t0", "(Landroid/location/Location;)V", "o0", "p0", "v0", "D0", "Lcom/heytap/health/sport/model/MovingGoal;", "goal", "g0", "(Landroid/content/Context;Lcom/heytap/health/sport/model/MovingGoal;)V", "", "i0", "()Z", "K0", "curStep", "isNormalExit", "L0", "(IZ)V", "w0", "C0", "", "sensorTimeStamp", "b", "(Lcom/oplus/aiunit/vision/vyk;J)V", "d", "step", "M0", "", "altitude", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(D)V", "Lcom/heytap/sports/map/model/TrackPoint;", "point", "f", "(Lcom/heytap/sports/map/model/TrackPoint;)V", "e", "c", "immediate", "H0", "(Z)V", "P", "l0", "k0", "m0", "statusLevel", "s0", "Lcom/oplus/aiunit/vision/g8k$b;", "listener", "addSportDataChangeListener", "(Lcom/oplus/aiunit/vision/g8k$b;)V", "removeSportDataChangeListener", "x0", "I", "conScenario", "Lcom/google/android/gms/maps/model/LatLng;", "Lcom/google/android/gms/maps/model/LatLng;", "b0", "()Lcom/google/android/gms/maps/model/LatLng;", "setHistoryLatLng", "(Lcom/google/android/gms/maps/model/LatLng;)V", "historyLatLng", "", "Ljava/util/List;", "mCoordinateTrackerLists", "", "", "mCoordinateTrackerListsString", "Z", "isDebugMode", "mSportMode", "g", "Lcom/heytap/databaseengine/model/OneTimeSport;", "mOneTimeSport", CmcdData.STREAMING_FORMAT_HLS, "mOneTimeSportForDb", "Lcom/oplus/aiunit/vision/g8k$c;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/g8k$c;", "mTimeHandler", "j", "J", "mLastTenSecStep", "k", "mLast1kmSeconds", CmcdData.STREAM_TYPE_LIVE, "D", "mLastFiveSecDistance", CmcdData.OBJECT_TYPE_MANIFEST, "mOffsetTime", "n", "mStartTime", "o", TtmlNode.TAG_P, "mEndTime", "q", "mCalories", "r", "mDistance", CmcdData.STREAMING_FORMAT_SS, "mLastTimeDistance", "t", "mLastTimeCalories", "u", "mLastTimeStep", "v", "mRealTimePace", "w", "mCurrStep", "x", "isPause", "value", "y", "Y", "()I", "duration", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "z", "mAltitudes", "Lcom/oplus/aiunit/vision/h8l;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/aiunit/vision/h8l;", "mStepDetail", "B", "mAltitude", "Lcom/oplus/aiunit/vision/w2l;", "C", "Lcom/oplus/aiunit/vision/w2l;", "mSportsSpeaker", "switchAutoPause", "Lcom/oplus/aiunit/vision/xae;", ExifInterface.LONGITUDE_EAST, "Lcom/oplus/aiunit/vision/xae;", "mPathSmoothTool", UserInfo.SEX_FEMALE, "initPointNum", "G", "mVoiceSwitch", "Lcom/oplus/aiunit/vision/m0f;", "H", "Lcom/oplus/aiunit/vision/m0f;", "mProfessionalMode", "Lcom/heytap/health/sport/model/MovingGoal;", "d0", "()Lcom/heytap/health/sport/model/MovingGoal;", "mMovingGoal", "mFlagGoalCompleted", "K", "mFlagHalfGoalCompleted", "", "L", "Ljava/util/Map;", "mPaceMap", "M", "mKmCount", "gpsSignal", "mIsStepSport", "inAutoPauseState", "changedFrequency", "mLastMinDistance", "Ljava/util/LinkedList;", "Ljava/util/LinkedList;", "mDistanceQueue", "mLastFiveSecStepForPace", "hasPressureSensor", "Lcom/oplus/aiunit/vision/ri8;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/oplus/aiunit/vision/ri8;", "mGpsStatusHelper", ExifInterface.LONGITUDE_WEST, "mIsStop", "X", "Lcom/oplus/aiunit/vision/vyk;", "mLastDisplayData", "mSaveTrackDataTime", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "mSportDataChangeListeners", "Lcom/oplus/aiunit/vision/ba1$a;", "a0", "Lcom/oplus/aiunit/vision/ba1$a;", "mOnGpsStatusChangeListener", "e0", "()Lkotlin/Unit;", "motionData", "j0", "isStepSport", "()Ljava/util/List;", "historyCoordiates", "()D", "distance", "()J", "currStep", "calories", "h0", "isDistanceGreaterThan200", "f0", "realTimePace", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportDataTransformer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportDataTransformer.kt\ncom/heytap/sports/sportmode/SportDataTransformer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1280:1\n1#2:1281\n*E\n"})
/* loaded from: classes7.dex */
public final class g8k implements m0f.b {

    /* renamed from: b0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int c0 = 8;

    @Nullable
    public static volatile g8k d0;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final h8l mStepDetail;

    /* renamed from: B, reason: from kotlin metadata */
    public double mAltitude;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public w2l mSportsSpeaker;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean switchAutoPause;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final xae mPathSmoothTool;

    /* renamed from: F, reason: from kotlin metadata */
    public int initPointNum;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean mVoiceSwitch;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public m0f mProfessionalMode;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public MovingGoal mMovingGoal;

    /* renamed from: J, reason: from kotlin metadata */
    public boolean mFlagGoalCompleted;

    /* renamed from: K, reason: from kotlin metadata */
    public boolean mFlagHalfGoalCompleted;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public Map<Integer, Integer> mPaceMap;

    /* renamed from: M, reason: from kotlin metadata */
    public int mKmCount;

    /* renamed from: N, reason: from kotlin metadata */
    public int gpsSignal;

    /* renamed from: O, reason: from kotlin metadata */
    public boolean mIsStepSport;

    /* renamed from: P, reason: from kotlin metadata */
    public boolean inAutoPauseState;

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean changedFrequency;

    /* renamed from: R, reason: from kotlin metadata */
    public double mLastMinDistance;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public final LinkedList<Double> mDistanceQueue;

    /* renamed from: T, reason: from kotlin metadata */
    public long mLastFiveSecStepForPace;

    /* renamed from: U, reason: from kotlin metadata */
    public final boolean hasPressureSensor;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public final ri8 mGpsStatusHelper;

    /* renamed from: W, reason: from kotlin metadata */
    public boolean mIsStop;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public vyk mLastDisplayData;

    /* renamed from: Y, reason: from kotlin metadata */
    public final long mSaveTrackDataTime;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<b> mSportDataChangeListeners;

    /* renamed from: a, reason: from kotlin metadata */
    public final int conScenario;

    /* renamed from: a0, reason: from kotlin metadata */
    @NotNull
    public final ba1.a mOnGpsStatusChangeListener;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public LatLng historyLatLng;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public List<TrackPoint> mCoordinateTrackerLists;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public List<String> mCoordinateTrackerListsString;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean isDebugMode;

    /* renamed from: f, reason: from kotlin metadata */
    public int mSportMode;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public OneTimeSport mOneTimeSport;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public OneTimeSport mOneTimeSportForDb;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public c mTimeHandler;

    /* renamed from: j, reason: from kotlin metadata */
    public long mLastTenSecStep;

    /* renamed from: k, reason: from kotlin metadata */
    public int mLast1kmSeconds;

    /* renamed from: l, reason: from kotlin metadata */
    public double mLastFiveSecDistance;

    /* renamed from: m, reason: from kotlin metadata */
    public long mOffsetTime;

    /* renamed from: n, reason: from kotlin metadata */
    public long mStartTime;

    /* renamed from: o, reason: from kotlin metadata */
    public long mDuration;

    /* renamed from: p, reason: from kotlin metadata */
    public long mEndTime;

    /* renamed from: q, reason: from kotlin metadata */
    public double mCalories;

    /* renamed from: r, reason: from kotlin metadata */
    public double mDistance;

    /* renamed from: s, reason: from kotlin metadata */
    public double mLastTimeDistance;

    /* renamed from: t, reason: from kotlin metadata */
    public double mLastTimeCalories;

    /* renamed from: u, reason: from kotlin metadata */
    public long mLastTimeStep;

    /* renamed from: v, reason: from kotlin metadata */
    public int mRealTimePace;

    /* renamed from: w, reason: from kotlin metadata */
    public long mCurrStep;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean isPause;

    /* renamed from: y, reason: from kotlin metadata */
    public int duration;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public List<TimeStampedData> mAltitudes;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000eR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u000eR\u0014\u0010\u001c\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/g8k$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/g8k;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/g8k;", "getInstance$annotations", "instance", "", "TAG", "Ljava/lang/String;", "", "TIME_UPDATE_FREQUENCY", "I", "MSG_SAVE_TRACK_DATA", "", "MATH_DATA_FOR_PACE", "D", "FILTER_QUEUE_LENGTH", "AUTO_PAUSE_TRIGGER", "MSG_UPDATE", "MSG_UPDATE_FIVE_SECONDS", "MSG_UPDATE_AUTO_PAUSE", "MSG_PROGRESS_DIE_CHECK", "mInstance", "Lcom/oplus/aiunit/vision/g8k;", "HIGHT_LOCATION_TIMEOUT", "DISTANCE_QUEUE_CAPACITY", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.g8k$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final g8k a() {
            if (g8k.d0 == null) {
                synchronized (g8k.class) {
                    try {
                        if (g8k.d0 == null) {
                            g8k.d0 = new g8k(null);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            g8k g8kVar = g8k.d0;
            Intrinsics.checkNotNull(g8kVar);
            return g8kVar;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H&¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0006H&¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0006H&¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u000f¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/g8k$b;", "", "", "duration", "Lcom/oplus/aiunit/vision/vyk;", "data", "", "B3", "(ILcom/oplus/aiunit/vision/vyk;)V", "Landroid/location/Location;", "location", "o7", "(Landroid/location/Location;)V", "seconds", "q7", "(I)V", "J2", "()V", "Q8", "L5", "I9", "statusLevel", "onGpsStatusChanged", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void B3(int duration, @Nullable vyk data);

        void I9();

        void J2();

        void L5();

        void Q8();

        void o7(@Nullable Location location);

        void onGpsStatusChanged(int statusLevel);

        void q7(int seconds);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/g8k$c;", "Landroid/os/Handler;", "Landroid/os/Looper;", "looper", "<init>", "(Lcom/oplus/aiunit/vision/g8k;Landroid/os/Looper;)V", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)V", "c", "()V", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class c extends Handler {
        public final /* synthetic */ g8k a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull g8k g8kVar, Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.a = g8kVar;
        }

        public final void a() {
            removeMessages(1087363529);
            removeMessages(1087363527);
            removeMessages(1087363528);
        }

        public final void b() {
            g8k g8kVar = this.a;
            g8kVar.mLastTenSecStep = g8kVar.mCurrStep;
            g8k g8kVar2 = this.a;
            g8kVar2.mLastFiveSecDistance = g8kVar2.mDistance;
            sendEmptyMessageDelayed(1087363529, 1000 - (this.a.mDuration - (this.a.getDuration() * 1000)));
            sendEmptyMessageDelayed(1087363528, 5000L);
            if (this.a.switchAutoPause) {
                this.a.inAutoPauseState = false;
                sendEmptyMessageDelayed(1087363527, 10000L);
            }
        }

        public final void c() {
            g8k g8kVar = this.a;
            g8kVar.mLastTenSecStep = g8kVar.mCurrStep;
            g8k g8kVar2 = this.a;
            g8kVar2.mLastFiveSecDistance = g8kVar2.mDistance;
            sendEmptyMessageDelayed(1087363529, 1000L);
            sendEmptyMessageDelayed(1087363528, 5000L);
            if (this.a.switchAutoPause) {
                this.a.inAutoPauseState = false;
                m0f m0fVar = this.a.mProfessionalMode;
                Intrinsics.checkNotNull(m0fVar);
                m0fVar.y(false);
                sendEmptyMessageDelayed(1087363527, 10000L);
            }
            sendEmptyMessage(1087363523);
        }

        public final void d() {
            removeMessages(1087363529);
            removeMessages(1087363527);
            removeMessages(1087363528);
            removeMessages(1087363523);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            int size;
            double d;
            Intrinsics.checkNotNullParameter(msg, "msg");
            int i = msg.what;
            if (i == 1087363523) {
                this.a.B0();
                return;
            }
            switch (i) {
                case 1087363527:
                    if (!this.a.isPause) {
                        if (this.a.mCurrStep - this.a.mLastTenSecStep >= 5) {
                            sendEmptyMessageDelayed(1087363527, 10000L);
                            g8k g8kVar = this.a;
                            g8kVar.mLastTenSecStep = g8kVar.mCurrStep;
                            break;
                        } else {
                            f2b.c("SportDataTransformer", "auto pause");
                            this.a.inAutoPauseState = true;
                            this.a.n0();
                            removeMessages(1087363527);
                            break;
                        }
                    }
                    break;
                case 1087363528:
                    int size2 = this.a.mDistanceQueue.size();
                    int iL = 0;
                    double dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
                    if (size2 != 0) {
                        if (size2 != 4) {
                            size = this.a.mDistanceQueue.size();
                            Double d2 = (Double) this.a.mDistanceQueue.peek();
                            if (d2 != null) {
                                dDoubleValue = d2.doubleValue();
                            }
                            this.a.mDistanceQueue.add(Double.valueOf(this.a.mDistance));
                            d = this.a.mDistance;
                        } else {
                            size = this.a.mDistanceQueue.size();
                            Double d3 = (Double) this.a.mDistanceQueue.poll();
                            if (d3 != null) {
                                dDoubleValue = d3.doubleValue();
                            }
                            this.a.mDistanceQueue.add(Double.valueOf(this.a.mDistance));
                            d = this.a.mDistance;
                        }
                        dDoubleValue = d - dDoubleValue;
                    } else {
                        this.a.mDistanceQueue.add(Double.valueOf(this.a.mDistance));
                        size = 0;
                    }
                    if (this.a.mDistanceQueue.size() > 1) {
                        g8k g8kVar2 = this.a;
                        if (!g8kVar2.mIsStepSport || this.a.mCurrStep - this.a.mLastFiveSecStepForPace >= 5) {
                            iL = (int) fwk.l((int) ((size * 5) / dDoubleValue));
                        } else {
                            this.a.mDistanceQueue.clear();
                        }
                        g8kVar2.mRealTimePace = iL;
                        g8k g8kVar3 = this.a;
                        g8kVar3.u0(g8kVar3.mRealTimePace);
                    }
                    if (this.a.hasPressureSensor && !this.a.isPause) {
                        List list = this.a.mAltitudes;
                        Intrinsics.checkNotNull(list);
                        if (list.get(this.a.getDuration()) == null) {
                            List list2 = this.a.mAltitudes;
                            Intrinsics.checkNotNull(list2);
                            list2.add(new TimeStampedData(this.a.getDuration() * 1000, (float) this.a.mAltitude));
                        }
                    }
                    g8k g8kVar4 = this.a;
                    g8kVar4.mLastFiveSecStepForPace = g8kVar4.mCurrStep;
                    sendEmptyMessageDelayed(1087363528, 5000L);
                    break;
                case 1087363529:
                    f2b.c("SportDataTransformer", "handleMessage MSG_UPDATE: " + this.a.getDuration());
                    this.a.O();
                    this.a.r0();
                    sendEmptyMessageDelayed(1087363529, 1000L);
                    break;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/g8k$d", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends yv0<CommonBackBean> {
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.c("SportDataTransformer", "deleteTemporaryData onResult");
            f2b.g("SportDataTransformer", "deleteTemporaryData errorCode:" + result.getErrorCode());
            f2b.c("SportDataTransformer", "deleteTemporaryData obj:" + result.getObj());
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/vision/g8k$e", "Lcom/oplus/aiunit/vision/ba1$a;", "", "onStarted", "()V", "onStopped", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "statusLevel", "b", "(I)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements ba1.a {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.ba1.a
        public void a() {
            f2b.o("GpsStatusHelper", "SportDataTransformer onFirstFix");
        }

        @Override // com.oplus.aiunit.vision.ba1.a
        public void b(int statusLevel) {
            f2b.o("GpsStatusHelper", "SportDataTransformer onSatelliteStatusChanged statusLevel = " + statusLevel);
            g8k.this.gpsSignal = statusLevel;
            g8k.this.x0();
            g8k g8kVar = g8k.this;
            g8kVar.s0(g8kVar.getGpsSignal());
        }

        @Override // com.oplus.aiunit.vision.ba1.a
        public void onStarted() {
            f2b.o("GpsStatusHelper", "SportDataTransformer onStarted");
        }

        @Override // com.oplus.aiunit.vision.ba1.a
        public void onStopped() {
            f2b.o("GpsStatusHelper", "SportDataTransformer onStopped");
            g8k.this.gpsSignal = 0;
            g8k g8kVar = g8k.this;
            g8kVar.s0(g8kVar.getGpsSignal());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/g8k$f", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f extends yv0<CommonBackBean> {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            List list;
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.c("SportDataTransformer", "continueMoving errorCode:" + result.getErrorCode());
            Object obj = result.getObj();
            List list2 = obj instanceof List ? (List) obj : null;
            if (result.getErrorCode() != 0 || (list = list2) == null || list.isEmpty()) {
                return;
            }
            f2b.c("SportDataTransformer", "continueMoving getObj:" + list2);
            g8k g8kVar = g8k.this;
            Object obj2 = list2.get(0);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.heytap.databaseengine.model.OneTimeSport");
            g8kVar.I0((OneTimeSport) obj2);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T> implements a04 {
        public g() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Integer it) {
            Intrinsics.checkNotNullParameter(it, "it");
            g8k.this.F0();
            g8k.this.A0();
            g8k.this.G0();
            g8k.this.T();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/g8k$h", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class h extends yv0<CommonBackBean> {
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.g("SportDataTransformer", "saveSportRecord : errorCode = " + result.getErrorCode());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/g8k$i", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class i extends yv0<CommonBackBean> {
        public i() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.c("SportDataTransformer", "enter saveTrackData onResult");
            f2b.g("SportDataTransformer", "saveTrackData errorCode:" + result.getErrorCode());
            f2b.c("SportDataTransformer", "List:" + result.getObj());
            heh hehVarB = heh.b();
            OneTimeSport oneTimeSport = g8k.this.mOneTimeSport;
            Intrinsics.checkNotNull(oneTimeSport);
            hehVarB.f(new meh("SPORT_BUS_TYPE_SPORT_TRACK", oneTimeSport));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/g8k$j", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class j extends yv0<CommonBackBean> {
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.c("SportDataTransformer", "saveTrackDataTimed onResult");
            f2b.g("SportDataTransformer", "saveTrackDataTimed errorCode:" + result.getErrorCode());
            f2b.c("SportDataTransformer", "saveTrackDataTimed obj:" + result.getObj());
        }
    }

    public /* synthetic */ g8k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static final g8k c0() {
        return INSTANCE.a();
    }

    public final void A0() {
        f2b.c("SportDataTransformer", "prepareTrackData: SportTrack enter");
        this.mOneTimeSport = J0();
        OneTimeSport oneTimeSport = new OneTimeSport();
        this.mOneTimeSportForDb = oneTimeSport;
        Intrinsics.checkNotNull(oneTimeSport);
        oneTimeSport.setStartTimestamp(this.mStartTime);
        OneTimeSport oneTimeSport2 = this.mOneTimeSportForDb;
        Intrinsics.checkNotNull(oneTimeSport2);
        oneTimeSport2.setEndTimestamp(this.mEndTime);
        OneTimeSport oneTimeSport3 = this.mOneTimeSportForDb;
        Intrinsics.checkNotNull(oneTimeSport3);
        oneTimeSport3.setTimezone(h55.s(null));
        OneTimeSport oneTimeSport4 = this.mOneTimeSportForDb;
        Intrinsics.checkNotNull(oneTimeSport4);
        OneTimeSport oneTimeSport5 = this.mOneTimeSport;
        Intrinsics.checkNotNull(oneTimeSport5);
        oneTimeSport4.setData(oneTimeSport5.getData());
        OneTimeSport oneTimeSport6 = this.mOneTimeSportForDb;
        Intrinsics.checkNotNull(oneTimeSport6);
        OneTimeSport oneTimeSport7 = this.mOneTimeSport;
        Intrinsics.checkNotNull(oneTimeSport7);
        oneTimeSport6.setVersion(oneTimeSport7.getVersion());
        OneTimeSport oneTimeSport8 = this.mOneTimeSportForDb;
        Intrinsics.checkNotNull(oneTimeSport8);
        OneTimeSport oneTimeSport9 = this.mOneTimeSport;
        Intrinsics.checkNotNull(oneTimeSport9);
        oneTimeSport8.setDeviceType(oneTimeSport9.getDeviceType());
        OneTimeSport oneTimeSport10 = this.mOneTimeSportForDb;
        Intrinsics.checkNotNull(oneTimeSport10);
        OneTimeSport oneTimeSport11 = this.mOneTimeSport;
        Intrinsics.checkNotNull(oneTimeSport11);
        oneTimeSport10.setMetaData(oneTimeSport11.getMetaData());
        OneTimeSport oneTimeSport12 = this.mOneTimeSportForDb;
        Intrinsics.checkNotNull(oneTimeSport12);
        oneTimeSport12.setSsoid(hnh.l().t("user_ssoid"));
        OneTimeSport oneTimeSport13 = this.mOneTimeSportForDb;
        Intrinsics.checkNotNull(oneTimeSport13);
        oneTimeSport13.setDeviceUniqueId(xim.i());
        OneTimeSport oneTimeSport14 = this.mOneTimeSportForDb;
        Intrinsics.checkNotNull(oneTimeSport14);
        oneTimeSport14.setSportMode(this.mSportMode);
        OneTimeSport oneTimeSport15 = this.mOneTimeSportForDb;
        Intrinsics.checkNotNull(oneTimeSport15);
        oneTimeSport15.setSyncStatus(0);
        f2b.c("SportDataTransformer", "prepareTrackData: end");
    }

    public final void B0() {
        if (bt.j().o()) {
            c cVar = this.mTimeHandler;
            Intrinsics.checkNotNull(cVar);
            cVar.sendEmptyMessageDelayed(1087363523, 1000L);
        } else {
            Object systemService = v9k.a().getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).cancelAll();
            L0((int) this.mCurrStep, false);
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
    }

    public void C0(int curStep) {
        f2b.o("SportDataTransformer", "recoverSport duration: " + this.mDuration + " , mShowDuration:" + this.duration);
        w2l w2lVar = this.mSportsSpeaker;
        if (w2lVar != null) {
            Intrinsics.checkNotNull(w2lVar);
            w2lVar.D();
        }
        if (this.mMovingGoal.getSportMode() != 10) {
            this.mGpsStatusHelper.a();
        }
        s5k.f(v9k.a());
        this.mOffsetTime = System.currentTimeMillis();
        this.isPause = false;
        m0f m0fVar = this.mProfessionalMode;
        Intrinsics.checkNotNull(m0fVar);
        m0fVar.v(curStep);
        c cVar = this.mTimeHandler;
        Intrinsics.checkNotNull(cVar);
        cVar.b();
        this.mStepDetail.g();
    }

    public final void D0() {
        f2b.o("SportDataTransformer", "release mCurrStep=" + this.mCurrStep + " mIsStop=" + this.mIsStop);
        if (!this.mIsStop) {
            L0((int) this.mCurrStep, false);
        }
        synchronized (g8k.class) {
            d0 = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    @SuppressLint({"CheckResult"})
    public final void E0() {
        f2b.c("SportDataTransformer", "saveSportDB");
        ocd.d0(0).h0(mqh.d()).d(new g());
    }

    public final void F0() {
        f2b.c("SportDataTransformer", "saveSportRecord");
        ArrayList arrayList = new ArrayList();
        arrayList.add(y0());
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1003);
        dataInsertOption.setDatas(arrayList);
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new h());
    }

    public final void G0() {
        f2b.c("SportDataTransformer", "enter saveTrackData");
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.mOneTimeSportForDb);
        f2b.c("SportDataTransformer", "saveTrackData sportList size=" + arrayList.size());
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1004);
        dataInsertOption.setDatas(arrayList);
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new i());
    }

    public final void H0(boolean immediate) {
        if (!immediate && System.currentTimeMillis() - this.mSaveTrackDataTime < 60000) {
            f2b.c("SportDataTransformer", "insert too often...");
            return;
        }
        f2b.c("SportDataTransformer", "saveTrackDataTimed enter");
        if (this.duration <= 0) {
            f2b.g("SportDataTransformer", "saveTrackDataTimed duration is 0 return");
            return;
        }
        OneTimeSport oneTimeSportJ0 = J0();
        hnh.l().D("user_moving_half_goal_completed", this.mFlagHalfGoalCompleted);
        hnh.l().D("user_moving_goal_completed", this.mFlagGoalCompleted);
        oneTimeSportJ0.setEndTimestamp(System.currentTimeMillis());
        ArrayList arrayList = new ArrayList();
        arrayList.add(oneTimeSportJ0);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1004);
        dataInsertOption.setDatas(arrayList);
        SportHealthDataAPI.getInstance().insertTrackTemp(dataInsertOption).D0(mqh.f()).subscribe(new j());
    }

    public final void I0(OneTimeSport oneTimeSport) {
        if (oneTimeSport == null) {
            return;
        }
        f2b.c("SportDataTransformer", "setMotionData: oneTimeSport:" + oneTimeSport);
        this.mStartTime = oneTimeSport.getStartTimestamp();
        TrackMetaData trackMetaData = (TrackMetaData) nk8.a(oneTimeSport.getMetaData(), TrackMetaData.class);
        this.mLastTimeDistance = ((double) trackMetaData.getTotalDistance()) / 1000.0d;
        this.mLastTimeCalories = trackMetaData.getTotalCalories() / 1000.0d;
        long totalSteps = trackMetaData.getTotalSteps();
        this.mLastTimeStep = totalSteps;
        this.mDistance = this.mLastTimeDistance;
        this.mCalories = this.mLastTimeCalories;
        this.mCurrStep = totalSteps;
        long totalTime = (int) trackMetaData.getTotalTime();
        this.mDuration = totalTime;
        f2b.c("SportDataTransformer", "setMotionData mDuration = " + totalTime);
        this.mFlagHalfGoalCompleted = hnh.l().h("user_moving_half_goal_completed", false);
        this.mFlagGoalCompleted = hnh.l().h("user_moving_goal_completed", false);
        List<TimeStampedData> listE = SportRecordDataFormatUtils.e(oneTimeSport.getData(), "elevation", false);
        if (listE != null) {
            this.mAltitudes = listE;
        }
        List<TimeStampedData> listE2 = SportRecordDataFormatUtils.e(oneTimeSport.getData(), RecordCombinedLineChart.KEY_STEP_CADENCE, false);
        if (listE2 != null) {
            this.mStepDetail.j(listE2);
        }
        Map<Integer, Integer> mapC = SportRecordDataFormatUtils.c(oneTimeSport.getDeviceType(), trackMetaData);
        Intrinsics.checkNotNullExpressionValue(mapC, "getKmPaceData(...)");
        double dDoubleValue = new BigDecimal(this.mDistance).setScale(2, RoundingMode.DOWN).doubleValue() % 1;
        f2b.c("SportDataTransformer", "setMotionData mDistance % 1 = " + dDoubleValue);
        if (dDoubleValue > AudioStats.AUDIO_AMPLITUDE_NONE) {
            this.mKmCount = mapC.size() - 1;
            mapC.remove(Integer.valueOf(mapC.size() - 1));
            this.mPaceMap = mapC;
        } else {
            this.mKmCount = mapC.size();
            this.mPaceMap = mapC;
        }
        if (!this.mPaceMap.isEmpty()) {
            int size = this.mPaceMap.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = this.mPaceMap.get(Integer.valueOf(i2));
                if (num != null) {
                    this.mLast1kmSeconds += num.intValue();
                }
            }
        }
        f2b.c("SportDataTransformer", "setMotionData mLast1kmSeconds = " + this.mLast1kmSeconds);
        if (oneTimeSport.getData() != null) {
            List<TrackPoint> listF = SportRecordDataFormatUtils.f(oneTimeSport);
            f2b.o("SportDataTransformer", " setMotionData list = " + (listF != null ? Integer.valueOf(listF.size()) : null));
            if (listF == null || listF.size() <= 0) {
                return;
            }
            this.mCoordinateTrackerLists.addAll(listF);
            if (listF.size() <= 21) {
                m0f m0fVar = this.mProfessionalMode;
                Intrinsics.checkNotNull(m0fVar);
                m0fVar.w(listF);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i3 = 21; i3 > 0; i3--) {
                TrackPoint trackPoint = listF.get(listF.size() - i3);
                Intrinsics.checkNotNullExpressionValue(trackPoint, "get(...)");
                arrayList.add(trackPoint);
            }
            m0f m0fVar2 = this.mProfessionalMode;
            Intrinsics.checkNotNull(m0fVar2);
            m0fVar2.w(arrayList);
        }
    }

    public final OneTimeSport J0() {
        f2b.c("SportDataTransformer", "setTrackData enter ");
        OneTimeSport oneTimeSport = new OneTimeSport();
        oneTimeSport.setSsoid(hnh.l().t("user_ssoid"));
        oneTimeSport.setStartTimestamp(this.mStartTime);
        oneTimeSport.setEndTimestamp(this.mEndTime);
        oneTimeSport.setTimezone(h55.s(null));
        oneTimeSport.setVersion(100);
        oneTimeSport.setDeviceType("Phone");
        HashMap map = new HashMap();
        if (this.isDebugMode) {
            map.put("gps", SportRecordDataFormatUtils.h(h8k.a()));
        } else if (this.mCoordinateTrackerLists.size() > 0) {
            String strH = SportRecordDataFormatUtils.h(this.mCoordinateTrackerLists);
            map.put("gps", strH);
            f2b.c("SportDataTransformer", "setTrackData trackData : " + strH);
        }
        List<TimeStampedData> list = this.mAltitudes;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() > 0) {
                map.put("elevation", SportRecordDataFormatUtils.b(this.mAltitudes));
            }
        }
        if (this.mStepDetail.e() != null && this.mStepDetail.e().size() > 0) {
            map.put(RecordCombinedLineChart.KEY_STEP_CADENCE, SportRecordDataFormatUtils.i(this.mStepDetail.e()));
        }
        oneTimeSport.setData(nk8.g(map));
        f2b.c("SportDataTransformer", "setTrackData version : " + oneTimeSport.getVersion());
        f2b.c("SportDataTransformer", "setTrackData version default: 100");
        TrackMetaData trackMetaData = new TrackMetaData();
        long j2 = this.mStartTime;
        StringBuilder sb = new StringBuilder();
        sb.append(j2);
        trackMetaData.setSportId(sb.toString());
        trackMetaData.setSportMode(this.mSportMode);
        double d2 = 1000;
        trackMetaData.setTotalCalories((long) (this.mCalories * d2));
        trackMetaData.setTotalTime(this.duration * 1000);
        trackMetaData.setTotalDistance((int) (this.mDistance * d2));
        trackMetaData.setTotalSteps((int) this.mCurrStep);
        f2b.c("SportDataTransformer", "setTrackData duration=" + this.duration + "; mDistance=" + this.mDistance + " ");
        trackMetaData.setAvgPace((int) Math.round(((double) this.duration) / this.mDistance));
        if (this.mKmCount != 0) {
            double dDoubleValue = new BigDecimal(this.mDistance).setScale(2, RoundingMode.DOWN).doubleValue();
            f2b.c("SportDataTransformer", "setTrackData lmDistance = " + this.mDistance + "; distance = " + dDoubleValue + " mkmCount = " + this.mKmCount);
            if (dDoubleValue - this.mKmCount > 0.009d) {
                f2b.c("SportDataTransformer", "setTrackData lastKm >= 0.01");
                this.mPaceMap.put(Integer.valueOf(this.mKmCount), Integer.valueOf((int) Math.round((this.duration - this.mLast1kmSeconds) / (dDoubleValue - this.mKmCount))));
            }
            f2b.c("SportDataTransformer", "setTrackData mDuration  :" + (this.mDuration / 1000));
            f2b.c("SportDataTransformer", "setTrackData mShowDuration :" + this.duration);
        } else {
            this.mPaceMap.put(0, Integer.valueOf(trackMetaData.getAvgPace()));
        }
        f2b.c("SportDataTransformer", "setTrackData mKmCount2 = " + this.mKmCount);
        f2b.c("SportDataTransformer", "setTrackData last pace in pace map: " + this.mPaceMap.get(Integer.valueOf(this.mKmCount)));
        Object objMin = Collections.min(this.mPaceMap.values());
        Intrinsics.checkNotNullExpressionValue(objMin, "min(...)");
        trackMetaData.setBestPace(((Number) objMin).intValue());
        trackMetaData.setPaceMap(this.mPaceMap);
        trackMetaData.setAvgStepRate((int) Math.round(this.mCurrStep / (this.duration / 60.0d)));
        trackMetaData.setBestStepRate(this.mStepDetail.b());
        oneTimeSport.setMetaData(nk8.g(trackMetaData));
        f2b.c("SportDataTransformer", "setTrackData metadata mPaceMap.size() :" + this.mPaceMap.size());
        f2b.c("SportDataTransformer", "setTrackData metadata:" + trackMetaData);
        oneTimeSport.setSsoid(hnh.l().t("user_ssoid"));
        oneTimeSport.setDeviceUniqueId(xim.i());
        oneTimeSport.setSportMode(this.mSportMode);
        oneTimeSport.setSyncStatus(0);
        f2b.c("SportDataTransformer", "setTrackData: done");
        return oneTimeSport;
    }

    public void K0() {
        f2b.o("SportDataTransformer", "startSport");
        this.mProfessionalMode = new m0f(jf8.a(), this.mMovingGoal);
        bdl.i().j().j(this.mProfessionalMode);
        m0f m0fVar = this.mProfessionalMode;
        Intrinsics.checkNotNull(m0fVar);
        m0fVar.setProfessionalModeListener(this);
        if (hnh.l().h("is_in_motion", false)) {
            e0();
        }
        m0f m0fVar2 = this.mProfessionalMode;
        Intrinsics.checkNotNull(m0fVar2);
        m0fVar2.z(bdl.i().j().a());
        if (this.mMovingGoal.getSportMode() != 10) {
            f2b.c("SportDataTransformer", "startLocation");
            s5k.f(v9k.a());
            this.mGpsStatusHelper.a();
        }
        c cVar = this.mTimeHandler;
        Intrinsics.checkNotNull(cVar);
        cVar.c();
        hnh.l().D("is_in_motion", true);
        this.mStepDetail.k();
    }

    public void L0(int curStep, boolean isNormalExit) {
        f2b.o("SportDataTransformer", "stopSport duration: " + this.mDuration + " , mShowDuration:" + this.duration + " isNormalExit=" + isNormalExit);
        w2l w2lVar = this.mSportsSpeaker;
        if (w2lVar != null && isNormalExit) {
            Intrinsics.checkNotNull(w2lVar);
            w2lVar.F();
        }
        this.mIsStop = true;
        this.gpsSignal = 0;
        c cVar = this.mTimeHandler;
        Intrinsics.checkNotNull(cVar);
        cVar.sendEmptyMessage(1000);
        c cVar2 = this.mTimeHandler;
        Intrinsics.checkNotNull(cVar2);
        cVar2.d();
        m0f m0fVar = this.mProfessionalMode;
        Intrinsics.checkNotNull(m0fVar);
        m0fVar.A(curStep);
        m0f m0fVar2 = this.mProfessionalMode;
        Intrinsics.checkNotNull(m0fVar2);
        m0fVar2.setProfessionalModeListener(null);
        this.mProfessionalMode = null;
        this.mTimeHandler = null;
        this.mEndTime = System.currentTimeMillis();
        s5k.a(v9k.a());
        this.mStepDetail.l(this.mSportMode);
        if (isNormalExit) {
            E0();
        } else {
            H0(true);
        }
    }

    public final void M0(int step) {
        w2l w2lVar = this.mSportsSpeaker;
        if (w2lVar != null) {
            Intrinsics.checkNotNull(w2lVar);
            w2lVar.F();
        }
        f2b.c("SportDataTransformer", "stopSport : step = " + step);
        this.mIsStop = true;
        T();
        c cVar = this.mTimeHandler;
        Intrinsics.checkNotNull(cVar);
        cVar.d();
        m0f m0fVar = this.mProfessionalMode;
        Intrinsics.checkNotNull(m0fVar);
        m0fVar.B(0);
        m0f m0fVar2 = this.mProfessionalMode;
        Intrinsics.checkNotNull(m0fVar2);
        m0fVar2.setProfessionalModeListener(null);
        this.mProfessionalMode = null;
        this.mTimeHandler = null;
        D0();
        bdl.i().j().j(null);
        s5k.a(v9k.a());
    }

    public final void N() {
        if (this.mMovingGoal.getSportMode() != 10) {
            if (this.mCoordinateTrackerLists.size() <= 1) {
                if (this.mCoordinateTrackerLists.size() == 1) {
                    this.mCoordinateTrackerLists.get(0).setPause(true);
                    return;
                }
                return;
            }
            List<TrackPoint> list = this.mCoordinateTrackerLists;
            TrackPoint trackPoint = list.get(list.size() - 1);
            if (trackPoint.isPause()) {
                return;
            }
            this.mCoordinateTrackerLists.add(new TrackPoint(new LatLng(trackPoint.getLatitude(), trackPoint.getLongitude()), SystemClock.elapsedRealtime(), trackPoint.getSpeed(), trackPoint.getBearing(), true));
            f2b.c("SportDataTransformer", "pauseSport : Latitude = " + trackPoint.getLatitude() + " Longitude = " + trackPoint.getLocation());
        }
    }

    public final void O() {
        int iCurrentTimeMillis = (int) (((this.mDuration + System.currentTimeMillis()) - this.mOffsetTime) / 1000);
        this.duration = iCurrentTimeMillis;
        if (this.changedFrequency || iCurrentTimeMillis <= 40) {
            return;
        }
        this.changedFrequency = true;
        if (j0b.a().b() != null) {
            j0b.a().b().X3(1);
        }
    }

    public final void P() {
        f2b.c("SportDataTransformer", "checkAutoPause MSG_AUTO_PAUSE_HALF_HOUR ");
        if (this.mLastMinDistance < this.mDistance) {
            f2b.c("SportDataTransformer", "checkAutoPause1 cancelAutoPause ");
            s5k.c(v9k.a());
        } else {
            f2b.c("SportDataTransformer", "checkAutoPause2 startAutoPauseDelay ");
            s5k.g(v9k.a());
        }
        s5k.f(v9k.a());
        this.mLastMinDistance = this.mDistance;
    }

    public final void Q() {
        if (this.mFlagGoalCompleted || 2 != this.mMovingGoal.getGoalType()) {
            return;
        }
        if (!this.mFlagHalfGoalCompleted && this.duration >= (this.mMovingGoal.getLongValue() * 60) / 2) {
            w2l w2lVar = this.mSportsSpeaker;
            if (w2lVar != null) {
                Intrinsics.checkNotNull(w2lVar);
                w2lVar.v();
            }
            this.mFlagHalfGoalCompleted = true;
            return;
        }
        if (this.duration >= this.mMovingGoal.getLongValue() * 60) {
            w2l w2lVar2 = this.mSportsSpeaker;
            if (w2lVar2 != null) {
                Intrinsics.checkNotNull(w2lVar2);
                w2lVar2.u(this.mDistance, this.duration);
            }
            this.mFlagGoalCompleted = true;
        }
    }

    public final void R() {
        if (this.mFlagGoalCompleted || -1 == this.mMovingGoal.getGoalType()) {
            return;
        }
        int goalType = this.mMovingGoal.getGoalType();
        if (goalType == 0) {
            if (!this.mFlagHalfGoalCompleted && this.mDistance >= this.mMovingGoal.getDoubleValue() / 2) {
                w2l w2lVar = this.mSportsSpeaker;
                if (w2lVar != null) {
                    Intrinsics.checkNotNull(w2lVar);
                    w2lVar.v();
                }
                this.mFlagHalfGoalCompleted = true;
                return;
            }
            if (this.mDistance >= this.mMovingGoal.getDoubleValue()) {
                w2l w2lVar2 = this.mSportsSpeaker;
                if (w2lVar2 != null) {
                    Intrinsics.checkNotNull(w2lVar2);
                    w2lVar2.u(this.mDistance, this.duration);
                }
                this.mFlagGoalCompleted = true;
                return;
            }
            return;
        }
        if (goalType != 1) {
            return;
        }
        if (!this.mFlagHalfGoalCompleted && fwk.d(this.mCalories) >= this.mMovingGoal.getDoubleValue() / 2) {
            w2l w2lVar3 = this.mSportsSpeaker;
            if (w2lVar3 != null) {
                Intrinsics.checkNotNull(w2lVar3);
                w2lVar3.v();
            }
            this.mFlagHalfGoalCompleted = true;
            return;
        }
        if (fwk.d(this.mCalories) >= this.mMovingGoal.getDoubleValue()) {
            w2l w2lVar4 = this.mSportsSpeaker;
            if (w2lVar4 != null) {
                Intrinsics.checkNotNull(w2lVar4);
                w2lVar4.u(this.mDistance, this.duration);
            }
            this.mFlagGoalCompleted = true;
        }
    }

    public final void S() {
        f2b.c("SportDataTransformer", "checkProgress mDistance = " + this.mDistance + ", mKmCount = " + this.mKmCount);
        O();
        double d2 = this.mDistance;
        int i2 = this.mKmCount;
        if (d2 - i2 >= 1.0d) {
            int i3 = i2 == 0 ? this.duration : this.duration - this.mLast1kmSeconds;
            this.mLast1kmSeconds = this.duration;
            this.mPaceMap.put(Integer.valueOf(i2), Integer.valueOf(i3));
            if (this.mSportsSpeaker != null && this.mKmCount + 1 != this.mMovingGoal.getDoubleValue() / 2 && this.mKmCount + 1 != this.mMovingGoal.getDoubleValue()) {
                w2l w2lVar = this.mSportsSpeaker;
                Intrinsics.checkNotNull(w2lVar);
                w2lVar.s(this.mKmCount, this.duration);
            }
            this.mKmCount++;
        }
    }

    public final void T() {
        f2b.c("SportDataTransformer", "deleteTemporaryData enter");
        U();
        SportHealthDataAPI.getInstance().deleteTrackTemp(hnh.l().t("user_ssoid")).D0(mqh.f()).subscribe(new d());
    }

    public final void U() {
        hnh.l().D("is_in_motion", false);
        hnh.l().B("user_moving_goal", "");
        hnh.l().D("user_moving_goal_completed", false);
        hnh.l().D("user_moving_half_goal_completed", false);
    }

    public final double V() {
        return RangesKt.coerceAtMost(9999.0d, this.mCalories);
    }

    public final long W() {
        return RangesKt.coerceAtMost(99999L, this.mCurrStep);
    }

    public final double X() {
        return RangesKt.coerceAtMost(999.9d, this.mDistance);
    }

    /* renamed from: Y, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    /* renamed from: Z, reason: from getter */
    public final int getGpsSignal() {
        return this.gpsSignal;
    }

    @Override // com.oplus.aiunit.vision.m0f.b
    public void a(double altitude) {
        StringBuilder sb = new StringBuilder();
        sb.append(altitude);
        f2b.c("onAltitudeChanged", sb.toString());
        this.mAltitude = altitude;
    }

    @NotNull
    public final List<TrackPoint> a0() {
        return this.mCoordinateTrackerLists;
    }

    public final void addSportDataChangeListener(@Nullable b listener) {
        if (listener == null || this.mSportDataChangeListeners.contains(listener)) {
            return;
        }
        this.mSportDataChangeListeners.add(listener);
    }

    @Override // com.oplus.aiunit.vision.m0f.b
    public void b(@NotNull vyk data, long sensorTimeStamp) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mDuration = (this.mDuration + System.currentTimeMillis()) - this.mOffsetTime;
        this.mOffsetTime = System.currentTimeMillis();
        this.mDistance = data.b() + this.mLastTimeDistance;
        this.mCalories = data.a() + this.mLastTimeCalories;
        this.mCurrStep = data.d() + this.mLastTimeStep;
        R();
        S();
        int iD = (int) (data.d() - this.mLastDisplayData.d());
        double dB = data.b() - this.mLastDisplayData.b();
        double dA = data.a() - this.mLastDisplayData.a();
        this.mLastDisplayData = data;
        this.mStepDetail.m(iD, dB, dA, sensorTimeStamp);
    }

    @Nullable
    /* renamed from: b0, reason: from getter */
    public final LatLng getHistoryLatLng() {
        return this.historyLatLng;
    }

    @Override // com.oplus.aiunit.vision.m0f.b
    public void c() {
        w2l w2lVar = this.mSportsSpeaker;
        if (w2lVar != null && !this.isPause) {
            Intrinsics.checkNotNull(w2lVar);
            w2lVar.G();
        }
        this.gpsSignal = 0;
        v0();
    }

    @Override // com.oplus.aiunit.vision.m0f.b
    public void d(@NotNull Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        if (this.isPause) {
            return;
        }
        t0(location);
    }

    @NotNull
    /* renamed from: d0, reason: from getter */
    public final MovingGoal getMMovingGoal() {
        return this.mMovingGoal;
    }

    @Override // com.oplus.aiunit.vision.m0f.b
    public void e() {
        p0();
    }

    public final Unit e0() {
        SportHealthDataAPI.getInstance().readTrackTemp(hnh.l().t("user_ssoid")).h0(oc0.b()).subscribe(new f());
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.m0f.b
    public void f(@NotNull TrackPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        m0f m0fVar = this.mProfessionalMode;
        if (m0fVar == null) {
            f2b.o("SportDataTransformer", "onNewTrackData() mProfessionalMode == null");
            return;
        }
        Intrinsics.checkNotNull(m0fVar);
        if (m0fVar.j() > 5 && !this.changedFrequency && this.mSportMode != 10) {
            this.changedFrequency = true;
            j0b.a().b().X3(1);
        }
        m0f m0fVar2 = this.mProfessionalMode;
        Intrinsics.checkNotNull(m0fVar2);
        if (m0fVar2.j() > 3) {
            this.mCoordinateTrackerLists.add(point);
        }
    }

    public final int f0() {
        if (getIsPause()) {
            return 0;
        }
        return this.mRealTimePace;
    }

    public void g0(@NotNull Context context, @NotNull MovingGoal goal) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(goal, "goal");
        z0(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mOffsetTime = jCurrentTimeMillis;
        this.mStartTime = jCurrentTimeMillis;
        this.mSportMode = goal.getSportMode();
        this.mMovingGoal = goal;
        if (this.mVoiceSwitch) {
            this.mSportsSpeaker = new w2l(goal);
        }
        hnh.l().B("user_moving_goal", nk8.g(this.mMovingGoal));
        this.isPause = false;
        this.initPointNum = 0;
    }

    public final boolean h0() {
        return new BigDecimal(X()).setScale(2, RoundingMode.DOWN).doubleValue() >= 0.2d;
    }

    /* renamed from: i0, reason: from getter */
    public boolean getIsPause() {
        return this.isPause;
    }

    public final boolean j0() {
        int i2 = this.mSportMode;
        if (i2 == 1 || i2 == 2) {
            return true;
        }
        return i2 != 3 && i2 == 10;
    }

    public final boolean k0() {
        return this.mMovingGoal.getSportMode() == 1;
    }

    public final void l0() {
        if (this.mDistance == this.mLastMinDistance) {
            o0();
        }
    }

    public final void m0() {
        Iterator<b> it = this.mSportDataChangeListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().L5();
        }
    }

    public final void n0() {
        this.inAutoPauseState = true;
        m0f m0fVar = this.mProfessionalMode;
        if (m0fVar != null) {
            Intrinsics.checkNotNull(m0fVar);
            m0fVar.u(bdl.i().j().a());
            m0f m0fVar2 = this.mProfessionalMode;
            Intrinsics.checkNotNull(m0fVar2);
            m0fVar2.y(true);
        }
        o0();
    }

    public final void o0() {
        Iterator<b> it = this.mSportDataChangeListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().J2();
        }
    }

    public final synchronized void p0() {
        Iterator<b> it = this.mSportDataChangeListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().Q8();
        }
    }

    public final void q0(int mDuration, vyk data) {
        Q();
        Iterator<b> it = this.mSportDataChangeListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().B3(mDuration, data);
        }
    }

    public final void r0() {
        f2b.c("SportDataTransformer", "onDataChange mShowDuration: " + this.duration);
        q0(this.duration, new vyk(RangesKt.coerceAtMost(99999L, this.mCurrStep), RangesKt.coerceAtMost(999.9d, this.mDistance), RangesKt.coerceAtMost(9999.0d, this.mCalories)));
    }

    public final void removeSportDataChangeListener(@Nullable b listener) {
        if (listener != null) {
            this.mSportDataChangeListeners.remove(listener);
        }
    }

    public final void s0(int statusLevel) {
        Iterator<b> it = this.mSportDataChangeListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onGpsStatusChanged(statusLevel);
        }
    }

    public final void t0(Location location) {
        Iterator<b> it = this.mSportDataChangeListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().o7(location);
        }
    }

    public final void u0(int seconds) {
        Iterator<b> it = this.mSportDataChangeListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().q7(seconds);
        }
    }

    public final synchronized void v0() {
        Iterator<b> it = this.mSportDataChangeListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().I9();
        }
    }

    public void w0(int curStep) {
        w2l w2lVar = this.mSportsSpeaker;
        if (w2lVar != null) {
            Intrinsics.checkNotNull(w2lVar);
            w2lVar.y();
        }
        this.isPause = true;
        if (this.mMovingGoal.getSportMode() != 10) {
            this.mGpsStatusHelper.b();
        }
        this.gpsSignal = 0;
        c cVar = this.mTimeHandler;
        if (cVar != null) {
            Intrinsics.checkNotNull(cVar);
            cVar.a();
        }
        O();
        r0();
        s5k.e(v9k.a());
        long jCurrentTimeMillis = (this.mDuration + System.currentTimeMillis()) - this.mOffsetTime;
        this.mDuration = jCurrentTimeMillis;
        f2b.o("SportDataTransformer", "pauseSport duration: " + jCurrentTimeMillis + " , mShowDuration:" + this.duration);
        m0f m0fVar = this.mProfessionalMode;
        if (m0fVar != null) {
            Intrinsics.checkNotNull(m0fVar);
            m0fVar.u(curStep);
        }
        N();
        this.mStepDetail.f();
        H0(true);
    }

    public final void x0() {
        int i2 = this.gpsSignal;
        if (i2 == 4) {
            w2l w2lVar = this.mSportsSpeaker;
            if (w2lVar != null) {
                Intrinsics.checkNotNull(w2lVar);
                w2lVar.x();
                return;
            }
            return;
        }
        w2l w2lVar2 = this.mSportsSpeaker;
        if (w2lVar2 == null || this.isPause || this.duration < 2 || i2 == -100) {
            return;
        }
        Intrinsics.checkNotNull(w2lVar2);
        w2lVar2.G();
    }

    public final SportRecord y0() {
        SportRecord sportRecord = new SportRecord();
        sportRecord.setDeviceUniqueId(xim.i());
        sportRecord.setDistance((int) (this.mDistance * 1000));
        sportRecord.setTrackType(this.mSportMode);
        sportRecord.setDuration(this.duration * 1000);
        sportRecord.setSsoid(hnh.l().t("user_ssoid"));
        sportRecord.setStartTime(this.mStartTime);
        sportRecord.setEndTime(this.mEndTime);
        sportRecord.setSyncStatus(0);
        sportRecord.setTimezone(h55.s(null));
        sportRecord.setAbnormalTrack(0);
        f2b.c("SportDataTransformer", "prepareDataForDP: SportRecord done");
        return sportRecord;
    }

    public final void z0(Context context) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        this.switchAutoPause = defaultSharedPreferences.getBoolean(context.getString(com.heytap.sports.R$string.sports_key_switch_auto_pause), false);
        this.mVoiceSwitch = defaultSharedPreferences.getBoolean(context.getString(com.heytap.sports.R$string.sports_key_switch_voice), true);
        f2b.c("SportDataTransformer", "switchAutoPause:" + this.switchAutoPause);
    }

    public g8k() throws NumberFormatException {
        this.conScenario = 20;
        this.mCoordinateTrackerLists = new ArrayList();
        this.mCoordinateTrackerListsString = new ArrayList();
        this.mSportMode = 1;
        this.mAltitudes = new ArrayList();
        this.mStepDetail = new h8l();
        this.mMovingGoal = new MovingGoal(2);
        this.mPaceMap = new LinkedHashMap();
        this.gpsSignal = -100;
        this.mIsStepSport = true;
        this.mDistanceQueue = new LinkedList<>();
        this.mLastDisplayData = new vyk(0L, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE);
        this.mSaveTrackDataTime = System.currentTimeMillis();
        this.mSportDataChangeListeners = new CopyOnWriteArrayList<>();
        e eVar = new e();
        this.mOnGpsStatusChangeListener = eVar;
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper(...)");
        this.mTimeHandler = new c(this, mainLooper);
        xae xaeVar = new xae();
        this.mPathSmoothTool = xaeVar;
        xaeVar.k(3);
        String strU = hnh.l().u("home_rank_latitude", GLUtils.VERSION_UNKNOWN);
        Intrinsics.checkNotNullExpressionValue(strU, "getString(...)");
        double d2 = Double.parseDouble(strU);
        String strU2 = hnh.l().u("home_rank_longtitude", GLUtils.VERSION_UNKNOWN);
        Intrinsics.checkNotNullExpressionValue(strU2, "getString(...)");
        double d3 = Double.parseDouble(strU2);
        if (d2 > AudioStats.AUDIO_AMPLITUDE_NONE && d3 > AudioStats.AUDIO_AMPLITUDE_NONE) {
            this.historyLatLng = new LatLng(d2, d3);
        }
        this.mIsStepSport = j0();
        this.isDebugMode = hnh.m("sport_debug_mode_sp").h("sport_debug_isOpen", false);
        this.mGpsStatusHelper = new ri8(jf8.a(), eVar);
    }
}
