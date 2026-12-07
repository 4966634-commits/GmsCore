package com.heytap.nearx.cloudconfig;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.accessory.constant.Constants;
import com.heytap.common.LogLevel;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.nearx.cloudconfig.api.AreaCode;
import com.heytap.nearx.cloudconfig.datasource.DataSourceManager;
import com.heytap.nearx.cloudconfig.datasource.DirConfig;
import com.heytap.nearx.cloudconfig.device.DeviceInfo;
import com.heytap.nearx.cloudconfig.impl.EntityDBProvider;
import com.heytap.nearx.cloudconfig.observable.Scheduler;
import com.heytap.nearx.cloudconfig.proxy.ProxyManager;
import com.heytap.nearx.cloudconfig.receiver.NetStateChangeReceiver;
import com.heytap.nearx.net.ICloudHttpClient;
import com.oplus.aiunit.vision.ApkBuildInfo;
import com.oplus.aiunit.vision.BuildKey;
import com.oplus.aiunit.vision.ConfigData;
import com.oplus.aiunit.vision.ConfigTrace;
import com.oplus.aiunit.vision.MatchConditions;
import com.oplus.aiunit.vision.ay6;
import com.oplus.aiunit.vision.b2b;
import com.oplus.aiunit.vision.by6;
import com.oplus.aiunit.vision.cy6;
import com.oplus.aiunit.vision.ds9;
import com.oplus.aiunit.vision.dy6;
import com.oplus.aiunit.vision.ef0;
import com.oplus.aiunit.vision.eq9;
import com.oplus.aiunit.vision.ey6;
import com.oplus.aiunit.vision.gnh;
import com.oplus.aiunit.vision.i5f;
import com.oplus.aiunit.vision.iao;
import com.oplus.aiunit.vision.it9;
import com.oplus.aiunit.vision.jr3;
import com.oplus.aiunit.vision.m5l;
import com.oplus.aiunit.vision.mr3;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.o17;
import com.oplus.aiunit.vision.of5;
import com.oplus.aiunit.vision.oqc;
import com.oplus.aiunit.vision.qa6;
import com.oplus.aiunit.vision.spn;
import com.oplus.aiunit.vision.sv7;
import com.oplus.aiunit.vision.t6l;
import com.oplus.aiunit.vision.v7e;
import com.oplus.aiunit.vision.ve5;
import com.oplus.aiunit.vision.wv9;
import com.oplus.aiunit.vision.xx6;
import com.oplus.aiunit.vision.ym0;
import com.oplus.aiunit.vision.yx6;
import com.oplus.aiunit.vision.yze;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Â\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 Ø\u00012\u00020\u00012\u00020\u0001:\u0006¤\u0001¡\u0001\u009c\u0001B»\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e\u0012\u0010\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u000e\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001b\u0012\b\b\u0002\u0010 \u001a\u00020\u001b¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u001bH\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010.\u001a\u00020\u001b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00150,H\u0002¢\u0006\u0004\b.\u0010/JC\u00108\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u000107\"\u0004\b\u0000\u00100\"\u0004\b\u0001\u001012\b\u00103\u001a\u0004\u0018\u0001022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u000204H\u0002¢\u0006\u0004\b8\u00109J7\u0010?\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030>2\b\u00103\u001a\u0004\u0018\u00010\u000f2\u0006\u0010:\u001a\u0002042\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;H\u0002¢\u0006\u0004\b?\u0010@J%\u0010B\u001a\u00020#2\u0014\u0010A\u001a\u0010\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u0013\u0018\u00010;H\u0002¢\u0006\u0004\bB\u0010CJ\u001d\u0010E\u001a\u00020#*\u00020\u00012\b\b\u0002\u0010D\u001a\u00020\u0015H\u0002¢\u0006\u0004\bE\u0010FJ\u001d\u0010G\u001a\u00020#*\u00020\u00012\b\b\u0002\u0010D\u001a\u00020\u0015H\u0002¢\u0006\u0004\bG\u0010FJ\u0017\u0010I\u001a\u00020#2\u0006\u0010H\u001a\u00020\u0015H\u0002¢\u0006\u0004\bI\u0010JJ\u001b\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0KH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020#2\u0006\u0010N\u001a\u00020\bH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u001bH\u0000¢\u0006\u0004\bQ\u0010(J\u000f\u0010R\u001a\u00020\u001bH\u0016¢\u0006\u0004\bR\u0010(J\u0015\u0010T\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u0015¢\u0006\u0004\bT\u0010UJ+\u0010X\u001a\u00020#\"\u0004\b\u0000\u0010'2\f\u0010V\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010W\u001a\u00028\u0000H\u0016¢\u0006\u0004\bX\u0010YJ%\u0010Z\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010'2\f\u0010V\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\bZ\u0010[J\u0015\u0010]\u001a\u00020\\2\u0006\u0010S\u001a\u00020\u0015¢\u0006\u0004\b]\u0010^J3\u0010b\u001a\u00028\u0000\"\u0004\b\u0000\u0010'2\f\u0010_\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010`\u001a\u00020\u00152\b\b\u0002\u0010a\u001a\u00020\b¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u001bH\u0000¢\u0006\u0004\bd\u0010+J\u000f\u0010e\u001a\u00020\u001bH\u0016¢\u0006\u0004\be\u0010(J\r\u0010f\u001a\u00020\u0015¢\u0006\u0004\bf\u0010gJ\u0015\u0010i\u001a\u00020#2\u0006\u0010h\u001a\u00020\u0015¢\u0006\u0004\bi\u0010JJ'\u0010j\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u001b2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00150,H\u0007¢\u0006\u0004\bj\u0010kJ5\u0010p\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010o2\u0006\u0010l\u001a\u00020\u00152\u0006\u0010m\u001a\u00020\b2\b\b\u0002\u0010n\u001a\u00020\u001bH\u0000¢\u0006\u0004\bp\u0010qJK\u0010w\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010v\"\u0004\b\u0000\u0010r2\u0006\u0010t\u001a\u00020s2\u0006\u0010B\u001a\u00020\b2\u0006\u0010m\u001a\u0002042\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010u\u001a\u00020<H\u0000¢\u0006\u0004\bw\u0010xJ\u0015\u0010{\u001a\u00020#2\u0006\u0010z\u001a\u00020y¢\u0006\u0004\b{\u0010|J\u001e\u0010\u007f\u001a\u00020#2\u0006\u0010}\u001a\u00020\b2\u0006\u0010~\u001a\u00020\u000f¢\u0006\u0005\b\u007f\u0010\u0080\u0001J:\u0010\u0081\u0001\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u000107\"\u0004\b\u0000\u00100\"\u0004\b\u0001\u001012\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u000204¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J.\u0010\u0083\u0001\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030>2\u0006\u0010:\u001a\u0002042\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0019\u0010\u0086\u0001\u001a\u00030\u0085\u00012\u0006\u0010`\u001a\u00020\u0015¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0011\u0010\u0089\u0001\u001a\u00030\u0088\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u000f\u0010\u008b\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u008b\u0001\u0010(J:\u0010\u008e\u0001\u001a\u00020#2\f\b\u0002\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00012\u001a\u0010V\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00130;\"\u0006\u0012\u0002\b\u00030\u0013¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0019\u0010\u0091\u0001\u001a\u00020\u00002\u0007\u0010\u0090\u0001\u001a\u00020\u0011¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J*\u0010\u0093\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0K2\n\u0010_\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J*\u0010\u0095\u0001\u001a\u00020#2\u0006\u0010a\u001a\u00020\b2\u0006\u0010`\u001a\u00020\u00152\u0006\u0010N\u001a\u00020\bH\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0019\u0010\u0097\u0001\u001a\u00020#2\u0006\u0010`\u001a\u00020\u0015H\u0000¢\u0006\u0005\b\u0097\u0001\u0010JJB\u0010\u009c\u0001\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u00022\u0007\u0010\u0098\u0001\u001a\u00020\u00152\u0007\u0010\u0099\u0001\u001a\u00020\u00152\u0014\u0010\u009b\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u009a\u0001H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J%\u0010¡\u0001\u001a\u00020#2\u0007\u0010\u009e\u0001\u001a\u00020\u00152\b\u0010 \u0001\u001a\u00030\u009f\u0001H\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0011\u0010£\u0001\u001a\u00020#H\u0016¢\u0006\u0005\b£\u0001\u0010%R\u001f\u0010¦\u0001\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010,8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010©\u0001\u001a\u00030§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¨\u0001R\u0018\u0010¬\u0001\u001a\u00030ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010«\u0001R(\u0010°\u0001\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\b\u0012\u0006\u0012\u0002\b\u00030o0\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R$\u0010²\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010¯\u0001R\u0018\u0010¶\u0001\u001a\u00030³\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0018\u0010º\u0001\u001a\u00030·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u001a\u0010¾\u0001\u001a\u00030»\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001c\u0010Â\u0001\u001a\u0005\u0018\u00010¿\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Æ\u0001\u001a\u00030Ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0018\u0010È\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÇ\u0001\u0010OR\u001c\u0010Ì\u0001\u001a\u0005\u0018\u00010É\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u001c\u0010Ð\u0001\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u0017\u0010Ó\u0001\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u0017\u0010Õ\u0001\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010Ò\u0001R\u001f\u0010Ú\u0001\u001a\u00030Ö\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bB\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001R)\u0010ß\u0001\u001a\u00030Ã\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010Å\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000f\n\u0006\b\u0091\u0001\u0010à\u0001\u001a\u0005\br\u0010á\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\be\u0010â\u0001R\u001a\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000f\n\u0005\bd\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001R\u0019\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010æ\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010ç\u0001R\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bb\u0010¥\u0001R\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b.\u0010¥\u0001R\u001f\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bR\u0010¥\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010Ò\u0001R\u0018\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010è\u0001R\u0016\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010è\u0001R\u0018\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\r\n\u0004\bG\u0010O\u001a\u0005\b½\u0001\u0010(R\u0018\u0010\u001d\u001a\u00020\u001b8\u0006¢\u0006\r\n\u0004\bI\u0010O\u001a\u0005\bé\u0001\u0010(R%\u0010\u001f\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b]\u0010O\u001a\u0005\bê\u0001\u0010(\"\u0006\bë\u0001\u0010ì\u0001R%\u0010 \u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\bZ\u0010O\u001a\u0005\bí\u0001\u0010(\"\u0006\bî\u0001\u0010ì\u0001¨\u0006ï\u0001"}, d2 = {"Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "", "Landroid/content/Context;", "context", "Lcom/heytap/nearx/cloudconfig/Env;", "apiEnv", "Lcom/oplus/aiunit/vision/n2b;", "logger", "", "statisticRatio", "Lcom/oplus/aiunit/vision/ey6$b;", "providerFactory", "Lcom/oplus/aiunit/vision/ay6$b;", "entityConverterFactory", "", "Lcom/oplus/aiunit/vision/yx6$a;", "adapterFactories", "Lcom/oplus/aiunit/vision/ds9;", "localConfigs", "Ljava/lang/Class;", "defaultConfigs", "", "productId", "configRootDir", "Lcom/oplus/aiunit/vision/mab;", "matchConditions", "matchConditiones", "", "fireUntilFetched", "networkChangeUpdateSwitch", "processName", "isGatewayUpdate", "enableRandomTimeRequest", "<init>", "(Landroid/content/Context;Lcom/heytap/nearx/cloudconfig/Env;Lcom/oplus/aiunit/vision/n2b;ILcom/oplus/aiunit/vision/ey6$b;Lcom/oplus/aiunit/vision/ay6$b;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/mab;Lcom/oplus/aiunit/vision/mab;ZZLjava/lang/String;ZZ)V", "", "M", "()V", "u", ExifInterface.GPS_DIRECTION_TRUE, "()Z", "retryState", "S", "(Z)Z", "", "keyList", "x", "(Ljava/util/List;)Z", "In", "Out", "Lcom/oplus/aiunit/vision/ay6$a;", "skipPast", "Ljava/lang/reflect/Type;", "inType", "outType", "Lcom/oplus/aiunit/vision/ay6;", "Y", "(Lcom/oplus/aiunit/vision/ay6$a;Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;)Lcom/oplus/aiunit/vision/ay6;", "returnType", "", "", "annotations", "Lcom/oplus/aiunit/vision/yx6;", "X", "(Lcom/oplus/aiunit/vision/yx6$a;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lcom/oplus/aiunit/vision/yx6;", "configs", TtmlNode.TAG_P, "([Ljava/lang/Class;)V", "tag", "d0", "(Ljava/lang/Object;Ljava/lang/String;)V", "C", "message", "D", "(Ljava/lang/String;)V", "Lkotlin/Pair;", "f0", "()Lkotlin/Pair;", "version", "Z", "(I)V", "R", "y", "configCode", "G", "(Ljava/lang/String;)I", "clazz", "impl", "g0", "(Ljava/lang/Class;Ljava/lang/Object;)V", UserInfo.SEX_FEMALE, "(Ljava/lang/Class;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/i5f;", ExifInterface.LONGITUDE_EAST, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/i5f;", NotificationCompat.CATEGORY_SERVICE, "configId", "configType", "w", "(Ljava/lang/Class;Ljava/lang/String;I)Ljava/lang/Object;", "t", CmcdData.STREAMING_FORMAT_SS, "h0", "()Ljava/lang/String;", "countryCode", "m0", UserInfo.SEX_OTHER, "(ZLjava/util/List;)Z", "moduleId", "type", "newEntity", "Lcom/oplus/aiunit/vision/ey6;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/lang/String;IZ)Lcom/oplus/aiunit/vision/ey6;", "H", "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, "annotation", "Lcom/oplus/aiunit/vision/v7e;", "b0", "(Ljava/lang/reflect/Method;ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/lang/annotation/Annotation;)Lcom/oplus/aiunit/vision/v7e;", "Lcom/oplus/aiunit/vision/ef0;", "annotationParser", "i0", "(Lcom/oplus/aiunit/vision/ef0;)V", "index", "entityAdapterFactory", "q", "(ILcom/oplus/aiunit/vision/yx6$a;)V", "B", "(Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;)Lcom/oplus/aiunit/vision/ay6;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lcom/oplus/aiunit/vision/yx6;", "Lcom/oplus/aiunit/vision/lr3;", "l0", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/lr3;", "Lcom/oplus/aiunit/vision/eq9;", "v", "()Lcom/oplus/aiunit/vision/eq9;", "U", "Lcom/oplus/aiunit/vision/jr3;", "configParser", "j0", "(Lcom/oplus/aiunit/vision/jr3;[Ljava/lang/Class;)V", "iSource", "r", "(Lcom/oplus/aiunit/vision/ds9;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "N", "(Ljava/lang/Class;)Lkotlin/Pair;", "a0", "(ILjava/lang/String;I)V", "c0", "categoryId", "eventId", "", "map", "c", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", NotificationCompat.CATEGORY_MESSAGE, "", "throwable", "b", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "converterFactories", "Lcom/heytap/nearx/cloudconfig/proxy/ProxyManager;", "Lcom/heytap/nearx/cloudconfig/proxy/ProxyManager;", "proxyManager", "Lcom/oplus/aiunit/vision/oqc;", "Lcom/oplus/aiunit/vision/oqc;", "runtimeComponents", "Ljava/util/concurrent/ConcurrentHashMap;", "d", "Ljava/util/concurrent/ConcurrentHashMap;", "configsCache", "e", "configsCodeTypeCache", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "f", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "dirConfig", "Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;", "g", "Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;", "dataSourceManager", "", CmcdData.STREAMING_FORMAT_HLS, "J", "lastCheckUpdateTime", "Lcom/heytap/nearx/cloudconfig/receiver/NetStateChangeReceiver;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/nearx/cloudconfig/receiver/NetStateChangeReceiver;", "mNetStateChangeReceiver", "Ljava/util/concurrent/atomic/AtomicBoolean;", "j", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitialized", "k", "disableInterval", "Landroid/os/Handler;", CmcdData.STREAM_TYPE_LIVE, "Landroid/os/Handler;", "mDelayHandler", "Landroid/os/HandlerThread;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/os/HandlerThread;", "discreteDelayThread", "n", "Ljava/lang/String;", "intervalParamsKey", "o", "lastCheckUpdateTimeKey", "Lcom/oplus/aiunit/vision/qa6;", "Lcom/oplus/aiunit/vision/qa6;", "I", "()Lcom/oplus/aiunit/vision/qa6;", "discreteTimeManager", "isTaskRunning$com_heytap_nearx_cloudconfig", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "k0", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "isTaskRunning", "Landroid/content/Context;", "()Landroid/content/Context;", "Lcom/heytap/nearx/cloudconfig/Env;", "Lcom/oplus/aiunit/vision/n2b;", "K", "()Lcom/oplus/aiunit/vision/n2b;", "Lcom/oplus/aiunit/vision/ey6$b;", "Lcom/oplus/aiunit/vision/ay6$b;", "Lcom/oplus/aiunit/vision/mab;", "L", "Q", "setGatewayUpdate", "(Z)V", "getEnableRandomTimeRequest", "setEnableRandomTimeRequest", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class CloudConfigCtrl implements o17, m5l {

    /* renamed from: A, reason: from kotlin metadata */
    public MatchConditions matchConditions;

    /* renamed from: B, reason: from kotlin metadata */
    public final MatchConditions matchConditiones;

    /* renamed from: C, reason: from kotlin metadata */
    public final boolean fireUntilFetched;

    /* renamed from: D, reason: from kotlin metadata */
    public final boolean networkChangeUpdateSwitch;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean isGatewayUpdate;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean enableRandomTimeRequest;

    /* renamed from: a, reason: from kotlin metadata */
    public final List<ay6.a> converterFactories;

    /* renamed from: b, reason: from kotlin metadata */
    public final ProxyManager proxyManager;

    /* renamed from: c, reason: from kotlin metadata */
    public final oqc runtimeComponents;

    /* renamed from: d, reason: from kotlin metadata */
    public final ConcurrentHashMap<String, ey6<?>> configsCache;

    /* renamed from: e, reason: from kotlin metadata */
    public final ConcurrentHashMap<String, Integer> configsCodeTypeCache;

    /* renamed from: f, reason: from kotlin metadata */
    public final DirConfig dirConfig;

    /* renamed from: g, reason: from kotlin metadata */
    public final DataSourceManager dataSourceManager;

    /* renamed from: h, reason: from kotlin metadata */
    public long lastCheckUpdateTime;

    /* renamed from: i, reason: from kotlin metadata */
    public NetStateChangeReceiver mNetStateChangeReceiver;

    /* renamed from: j, reason: from kotlin metadata */
    public final AtomicBoolean isInitialized;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean disableInterval;

    /* renamed from: l, reason: from kotlin metadata */
    public Handler mDelayHandler;

    /* renamed from: m, reason: from kotlin metadata */
    public HandlerThread discreteDelayThread;

    /* renamed from: n, reason: from kotlin metadata */
    public final String intervalParamsKey;

    /* renamed from: o, reason: from kotlin metadata */
    public final String lastCheckUpdateTimeKey;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final qa6 discreteTimeManager;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public AtomicBoolean isTaskRunning;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: s, reason: from kotlin metadata */
    public final Env apiEnv;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final n2b logger;

    /* renamed from: u, reason: from kotlin metadata */
    public final ey6.b<?> providerFactory;

    /* renamed from: v, reason: from kotlin metadata */
    public final ay6.b entityConverterFactory;

    /* renamed from: w, reason: from kotlin metadata */
    public final List<yx6.a> adapterFactories;

    /* renamed from: x, reason: from kotlin metadata */
    public final List<ds9> localConfigs;

    /* renamed from: y, reason: from kotlin metadata */
    public final List<Class<?>> defaultConfigs;

    /* renamed from: z, reason: from kotlin metadata */
    public final String productId;

    /* renamed from: I, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static int G = 90000;

    @NotNull
    public static final Lazy H = LazyKt.lazy(new Function0<ConcurrentHashMap<BuildKey, WeakReference<CloudConfigCtrl>>>() { // from class: com.heytap.nearx.cloudconfig.CloudConfigCtrl$Companion$ccMap$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ConcurrentHashMap<BuildKey, WeakReference<CloudConfigCtrl>> invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    @Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u00002\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0000¢\u0006\u0004\b/\u00100J5\u00106\u001a\u00020\u00002\n\b\u0002\u00102\u001a\u0004\u0018\u0001012\u001a\u00105\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030403\"\u0006\u0012\u0002\b\u000304¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\u00020\u00002\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0015\u0010>\u001a\u00020\u00002\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u00020\u00002\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0015\u0010E\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u0005¢\u0006\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010GR\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010JR\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010LR\u0016\u0010O\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010NR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010PR\u0016\u0010Q\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010PR \u0010S\u001a\f\u0012\u0006\b\u0001\u0012\u00020 \u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010RR\u001c\u0010W\u001a\b\u0012\u0004\u0012\u00020U0T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010VR$\u0010Y\u001a\u0010\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u000304\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010^R\u0016\u0010a\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010`R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010bR\u001a\u0010e\u001a\u0006\u0012\u0002\b\u00030c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010dR\u0016\u0010h\u001a\u00020f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010gR\u001c\u0010j\u001a\b\u0012\u0004\u0012\u00020i0T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010VR\u0016\u0010m\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010p\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010u\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010y\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010tR\u0016\u0010{\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010PR\u0016\u0010}\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010PR\u0016\u0010\u007f\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010tR\u0017\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010tR\u0017\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010`¨\u0006\u0082\u0001"}, d2 = {"Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/eg0;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/mab;", "e", "(Lcom/oplus/aiunit/vision/eg0;Landroid/content/Context;)Lcom/oplus/aiunit/vision/mab;", "d", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "ccfit", "", "j", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;)V", "", "version", "q", "(I)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$a;", "Lcom/heytap/nearx/cloudconfig/Env;", "env", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/nearx/cloudconfig/Env;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$a;", "Lcom/heytap/common/LogLevel;", "logLevel", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/common/LogLevel;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$a;", "Lcom/oplus/aiunit/vision/n2b$b;", "hook", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/n2b$b;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$a;", "", "productId", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$a;", "Lcom/oplus/aiunit/vision/ym0;", "areaHost", "b", "(Lcom/oplus/aiunit/vision/ym0;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$a;", Constants.EXTRA_PARAMS, CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/eg0;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$a;", "", "enableRandomTimeRequest", "g", "(Z)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$a;", "n", "()Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$a;", "Lcom/oplus/aiunit/vision/jr3;", "configParser", "", "Ljava/lang/Class;", "clazz", "f", "(Lcom/oplus/aiunit/vision/jr3;[Ljava/lang/Class;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$a;", "Lcom/heytap/nearx/net/ICloudHttpClient;", "client", "o", "(Lcom/heytap/nearx/net/ICloudHttpClient;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$a;", "Lcom/oplus/aiunit/vision/it9;", "networkCallback", "k", "(Lcom/oplus/aiunit/vision/it9;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$a;", "Lcom/oplus/aiunit/vision/wv9;", "mIRetryPolicy", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/wv9;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$a;", HttpHeaders.CTX, "c", "(Landroid/content/Context;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "Lcom/heytap/nearx/cloudconfig/Env;", "apiEnv", "Lcom/heytap/common/LogLevel;", "Lcom/oplus/aiunit/vision/n2b$b;", "logHooker", "Lcom/oplus/aiunit/vision/ym0;", "Lcom/heytap/nearx/cloudconfig/api/AreaCode;", "Lcom/heytap/nearx/cloudconfig/api/AreaCode;", "areaCode", "Ljava/lang/String;", "configDir", "[Ljava/lang/String;", "assetConfigs", "", "Lcom/oplus/aiunit/vision/ds9;", "Ljava/util/List;", "localConfigs", "[Ljava/lang/Class;", "defaultModule", "Lcom/oplus/aiunit/vision/o17;", "Lcom/oplus/aiunit/vision/o17;", "exceptionHandler", "Lcom/oplus/aiunit/vision/t6l;", "Lcom/oplus/aiunit/vision/t6l;", "statisticHandler", "I", "statisticRatio", "Lcom/oplus/aiunit/vision/jr3;", "Lcom/oplus/aiunit/vision/ey6$b;", "Lcom/oplus/aiunit/vision/ey6$b;", "dataProviderFactory", "Lcom/oplus/aiunit/vision/ay6$b;", "Lcom/oplus/aiunit/vision/ay6$b;", "entityConverterFactory", "Lcom/oplus/aiunit/vision/yx6$a;", "entityAdaptFactories", "r", "Lcom/oplus/aiunit/vision/eg0;", "apkBuildInfo", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/nearx/net/ICloudHttpClient;", "httpClient", "t", "Lcom/oplus/aiunit/vision/it9;", "u", "Z", "fireUntilFetched", "v", "Lcom/oplus/aiunit/vision/wv9;", "w", "switch", "x", "mProcessName", "y", "mAppName", "z", "isGatewayUpdate", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* renamed from: A, reason: from kotlin metadata */
        public boolean enableRandomTimeRequest;

        /* renamed from: B, reason: from kotlin metadata */
        public int version;

        /* renamed from: c, reason: from kotlin metadata */
        public n2b.b logHooker;

        /* renamed from: d, reason: from kotlin metadata */
        public ym0 areaHost;

        /* renamed from: h, reason: from kotlin metadata */
        public String[] assetConfigs;

        /* renamed from: j, reason: from kotlin metadata */
        public Class<?>[] defaultModule;

        /* renamed from: k, reason: from kotlin metadata */
        public o17 exceptionHandler;

        /* renamed from: l, reason: from kotlin metadata */
        public t6l statisticHandler;

        /* renamed from: q, reason: from kotlin metadata */
        public List<yx6.a> entityAdaptFactories;

        /* renamed from: r, reason: from kotlin metadata */
        public ApkBuildInfo apkBuildInfo;

        /* renamed from: s, reason: from kotlin metadata */
        public ICloudHttpClient httpClient;

        /* renamed from: t, reason: from kotlin metadata */
        public it9 networkCallback;

        /* renamed from: u, reason: from kotlin metadata */
        public boolean fireUntilFetched;

        /* renamed from: v, reason: from kotlin metadata */
        public wv9 mIRetryPolicy;

        /* renamed from: w, reason: from kotlin metadata */
        public boolean switch;

        /* renamed from: x, reason: from kotlin metadata */
        public String mProcessName;

        /* renamed from: y, reason: from kotlin metadata */
        public String mAppName;

        /* renamed from: z, reason: from kotlin metadata */
        public boolean isGatewayUpdate;

        /* renamed from: a, reason: from kotlin metadata */
        public Env apiEnv = Env.RELEASE;

        /* renamed from: b, reason: from kotlin metadata */
        public LogLevel logLevel = LogLevel.LEVEL_ERROR;

        /* renamed from: e, reason: from kotlin metadata */
        public AreaCode areaCode = AreaCode.CN;

        /* renamed from: f, reason: from kotlin metadata */
        public String productId = "";

        /* renamed from: g, reason: from kotlin metadata */
        public String configDir = "";

        /* renamed from: i, reason: from kotlin metadata */
        public List<ds9> localConfigs = new CopyOnWriteArrayList();

        /* renamed from: m, reason: from kotlin metadata */
        public int statisticRatio = 100;

        /* renamed from: n, reason: from kotlin metadata */
        public jr3 configParser = jr3.INSTANCE.a();

        /* renamed from: o, reason: from kotlin metadata */
        public ey6.b<?> dataProviderFactory = ey6.INSTANCE.a();

        /* renamed from: p, reason: from kotlin metadata */
        public ay6.b entityConverterFactory = by6.INSTANCE.b();

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"com/heytap/nearx/cloudconfig/CloudConfigCtrl$Builder$build$3$1", "Lcom/oplus/aiunit/vision/ds9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()[B", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
        /* renamed from: com.heytap.nearx.cloudconfig.CloudConfigCtrl$a$a, reason: collision with other inner class name */
        public static final class C0467a implements ds9 {
            public final /* synthetic */ String a;
            public final /* synthetic */ Context b;

            public C0467a(String str, Context context) {
                this.a = str;
                this.b = context;
            }

            @Override // com.oplus.aiunit.vision.ds9
            @NotNull
            public byte[] a() throws IOException {
                InputStream it = this.b.getAssets().open(this.a);
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                byte[] bytes = ByteStreamsKt.readBytes(it);
                it.close();
                return bytes;
            }
        }

        public a() {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            copyOnWriteArrayList.add(xx6.INSTANCE.a());
            this.entityAdaptFactories = copyOnWriteArrayList;
            this.apkBuildInfo = new ApkBuildInfo(null, 1, null);
            this.httpClient = ICloudHttpClient.INSTANCE.a();
            this.networkCallback = it9.INSTANCE.a();
            this.mProcessName = "";
            this.mAppName = "";
        }

        @NotNull
        public final a a(@NotNull Env env) {
            Intrinsics.checkParameterIsNotNull(env, "env");
            this.apiEnv = env;
            if (env.isDebug()) {
                i(LogLevel.LEVEL_VERBOSE);
            }
            return this;
        }

        @NotNull
        public final a b(@NotNull ym0 areaHost) {
            Intrinsics.checkParameterIsNotNull(areaHost, "areaHost");
            this.areaHost = areaHost;
            return this;
        }

        @NotNull
        public final synchronized CloudConfigCtrl c(@NotNull Context ctx) {
            List copyOnWriteArrayList;
            try {
                Intrinsics.checkParameterIsNotNull(ctx, "ctx");
                if (StringsKt.isBlank(this.productId)) {
                    throw new IllegalArgumentException("ensure you have set correct product id before use configs!");
                }
                Context contextD = iao.d(ctx);
                if (contextD == null) {
                    contextD = ctx;
                }
                BuildKey buildKeyA = this.apkBuildInfo.a(this.productId);
                Companion companion = CloudConfigCtrl.INSTANCE;
                if (companion.a().get(buildKeyA) != null) {
                    WeakReference<CloudConfigCtrl> weakReference = companion.a().get(buildKeyA);
                    if (weakReference == null) {
                        Intrinsics.throwNpe();
                    }
                    if (weakReference.get() != null) {
                        WeakReference<CloudConfigCtrl> weakReference2 = companion.a().get(buildKeyA);
                        if (weakReference2 == null) {
                            Intrinsics.throwNpe();
                        }
                        CloudConfigCtrl cloudConfigCtrl = weakReference2.get();
                        if (cloudConfigCtrl == null) {
                            Intrinsics.throwNpe();
                        }
                        CloudConfigCtrl cloudConfigCtrl2 = cloudConfigCtrl;
                        Intrinsics.checkExpressionValueIsNotNull(cloudConfigCtrl2, "this");
                        j(cloudConfigCtrl2);
                        Intrinsics.checkExpressionValueIsNotNull(cloudConfigCtrl, "ccMap[buildKey]!!.get()!…e(this)\n                }");
                        return cloudConfigCtrl;
                    }
                }
                if (this.areaHost == null) {
                    this.areaHost = this.apiEnv.isDebug() ? new sv7(this.apiEnv.testUpdateUrl()) : this.areaCode.areaHost$com_heytap_nearx_cloudconfig();
                }
                String[] strArr = this.assetConfigs;
                if (strArr != null) {
                    List<ds9> list = this.localConfigs;
                    if (strArr == null) {
                        Intrinsics.throwNpe();
                    }
                    ArrayList arrayList = new ArrayList(strArr.length);
                    for (String str : strArr) {
                        arrayList.add(new C0467a(str, contextD));
                    }
                    list.addAll(CollectionsKt.toMutableList((Collection) arrayList));
                }
                n2b n2bVar = new n2b(this.logLevel, "NearX.CloudConfig(" + this.productId + ')');
                n2b.b bVar = this.logHooker;
                if (bVar != null) {
                    if (bVar == null) {
                        Intrinsics.throwNpe();
                    }
                    n2bVar.j(bVar);
                }
                b2b.b.a(n2bVar);
                Context contextD2 = iao.d(contextD);
                if (contextD2 == null) {
                    contextD2 = contextD;
                }
                Env env = this.apiEnv;
                int i = this.statisticRatio;
                ey6.b<?> bVar2 = this.dataProviderFactory;
                ay6.b bVar3 = this.entityConverterFactory;
                List<yx6.a> list2 = this.entityAdaptFactories;
                List<ds9> list3 = this.localConfigs;
                Class<?>[] clsArr = this.defaultModule;
                if (clsArr == null || (copyOnWriteArrayList = ArraysKt.toMutableList(clsArr)) == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList();
                }
                CloudConfigCtrl cloudConfigCtrl3 = new CloudConfigCtrl(contextD2, env, n2bVar, i, bVar2, bVar3, list2, list3, copyOnWriteArrayList, this.productId, this.configDir, e(this.apkBuildInfo, contextD), d(this.apkBuildInfo, contextD), this.fireUntilFetched, this.switch, this.mProcessName, this.isGatewayUpdate, this.enableRandomTimeRequest, null);
                Object of5Var = this.statisticHandler;
                if (of5Var == null) {
                    of5Var = new of5(contextD, n2bVar);
                } else if (of5Var == null) {
                    Intrinsics.throwNpe();
                }
                cloudConfigCtrl3.g0(t6l.class, of5Var);
                o17 o17Var = this.exceptionHandler;
                if (o17Var != null) {
                    if (o17Var == null) {
                        Intrinsics.throwNpe();
                    }
                    cloudConfigCtrl3.g0(o17.class, o17Var);
                }
                cloudConfigCtrl3.g0(ICloudHttpClient.class, this.httpClient);
                ym0 ym0Var = this.areaHost;
                if (ym0Var == null) {
                    Intrinsics.throwNpe();
                }
                cloudConfigCtrl3.g0(ym0.class, ym0Var);
                Object ve5Var = this.mIRetryPolicy;
                if (ve5Var == null) {
                    ve5Var = new ve5();
                } else if (ve5Var == null) {
                    Intrinsics.throwNpe();
                }
                cloudConfigCtrl3.g0(wv9.class, ve5Var);
                cloudConfigCtrl3.g0(it9.class, this.networkCallback);
                Class<?>[] clsArr2 = this.defaultModule;
                if (clsArr2 != null && clsArr2.length != 0) {
                    jr3 jr3Var = this.configParser;
                    if (clsArr2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
                    }
                    cloudConfigCtrl3.j0(jr3Var, (Class[]) Arrays.copyOf(clsArr2, clsArr2.length));
                }
                cloudConfigCtrl3.M();
                CloudConfigCtrl.INSTANCE.a().put(buildKeyA, new WeakReference<>(cloudConfigCtrl3));
                return cloudConfigCtrl3;
            } catch (Throwable th) {
                throw th;
            }
        }

        public final MatchConditions d(@NotNull ApkBuildInfo apkBuildInfo, Context context) {
            String strB;
            DeviceInfo deviceInfo = new DeviceInfo(context);
            int iG = deviceInfo.G();
            int i = this.version;
            int i2 = i > 0 ? i : iG;
            if (this.mProcessName.length() > 0) {
                strB = this.mProcessName;
            } else {
                strB = yze.a.b(context);
                if (strB == null) {
                    strB = "";
                }
            }
            String str = strB;
            String strD = deviceInfo.D();
            String strF = deviceInfo.F();
            String region = apkBuildInfo.getRegion();
            if (region == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            String string = StringsKt.trim((CharSequence) region).toString();
            if (string == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String upperCase = string.toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
            String channelId = apkBuildInfo.getChannelId();
            String brand = apkBuildInfo.getBrand().length() == 0 ? Build.BRAND : apkBuildInfo.getBrand();
            Intrinsics.checkExpressionValueIsNotNull(brand, "if(brand.isEmpty()) Build.BRAND else brand");
            return new MatchConditions(str, upperCase, strD, i2, apkBuildInfo.getBuildNo(), channelId, brand, 0, strF, null, apkBuildInfo.getAdg() % 10000, 0, MapsKt.toMutableMap(apkBuildInfo.f()), 2688, null);
        }

        public final MatchConditions e(@NotNull ApkBuildInfo apkBuildInfo, Context context) {
            String strB;
            DeviceInfo deviceInfo = new DeviceInfo(context);
            int iG = deviceInfo.G();
            int i = this.version;
            int i2 = i > 0 ? i : iG;
            if (this.mProcessName.length() > 0) {
                strB = this.mProcessName;
            } else {
                strB = yze.a.b(context);
                if (strB == null) {
                    strB = "";
                }
            }
            String str = strB;
            String strE = this.mAppName.length() > 0 ? this.mAppName : deviceInfo.E();
            String strF = deviceInfo.F();
            String region = apkBuildInfo.getRegion();
            if (region == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            String string = StringsKt.trim((CharSequence) region).toString();
            if (string == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String upperCase = string.toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
            String channelId = apkBuildInfo.getChannelId();
            String brand = apkBuildInfo.getBrand().length() == 0 ? Build.BRAND : apkBuildInfo.getBrand();
            Intrinsics.checkExpressionValueIsNotNull(brand, "if(brand.isEmpty()) Build.BRAND else brand");
            return new MatchConditions(str, upperCase, strE, i2, apkBuildInfo.getBuildNo(), channelId, brand, 0, strF, null, apkBuildInfo.getAdg() % 10000, 0, MapsKt.toMutableMap(apkBuildInfo.f()), 2688, null);
        }

        @NotNull
        public final a f(@Nullable jr3 configParser, @NotNull Class<?>... clazz) {
            Intrinsics.checkParameterIsNotNull(clazz, "clazz");
            this.defaultModule = clazz;
            if (configParser != null) {
                this.configParser = configParser;
            }
            return this;
        }

        @NotNull
        public final a g(boolean enableRandomTimeRequest) {
            this.enableRandomTimeRequest = enableRandomTimeRequest;
            return this;
        }

        @NotNull
        public final a h(@NotNull n2b.b hook) {
            Intrinsics.checkParameterIsNotNull(hook, "hook");
            this.logHooker = hook;
            return this;
        }

        @NotNull
        public final a i(@NotNull LogLevel logLevel) {
            Intrinsics.checkParameterIsNotNull(logLevel, "logLevel");
            this.logLevel = logLevel;
            return this;
        }

        public final void j(CloudConfigCtrl ccfit) {
            Class<?>[] clsArr;
            if (this.apiEnv.ordinal() != ccfit.apiEnv.ordinal()) {
                ccfit.D("you have set different apiEnv with same cloudInstance[" + this.productId + "], current env is " + ccfit.apiEnv);
            }
            if (!Intrinsics.areEqual(this.httpClient, (ICloudHttpClient) ccfit.F(ICloudHttpClient.class))) {
                ccfit.D("you have reset httpClient with cloudInstance[" + this.productId + AbstractJsonLexerKt.END_LIST);
            }
            o17 o17Var = this.exceptionHandler;
            if (o17Var != null && !Intrinsics.areEqual(o17Var, (o17) ccfit.F(o17.class))) {
                ccfit.D("you have reset ExceptionHandler with cloudInstance[" + this.productId + AbstractJsonLexerKt.END_LIST);
            }
            t6l t6lVar = this.statisticHandler;
            if (t6lVar != null && !Intrinsics.areEqual(t6lVar, (t6l) ccfit.F(t6l.class))) {
                ccfit.D("you have reset StatisticHandler with cloudInstance[" + this.productId + AbstractJsonLexerKt.END_LIST);
            }
            wv9 wv9Var = this.mIRetryPolicy;
            if (wv9Var != null && !Intrinsics.areEqual(wv9Var, (wv9) ccfit.F(wv9.class))) {
                ccfit.D("you have reset IRetryPolicy with cloudInstance[" + this.productId + AbstractJsonLexerKt.END_LIST);
            }
            it9 it9Var = this.networkCallback;
            if (it9Var != null && !Intrinsics.areEqual(it9Var, (it9) ccfit.F(it9.class))) {
                ccfit.D("you have reset INetworkCallback with cloudInstance[" + this.productId + AbstractJsonLexerKt.END_LIST);
            }
            if (!Intrinsics.areEqual(this.dataProviderFactory, ccfit.entityConverterFactory)) {
                ccfit.D("you have set different dataProviderFactory with same cloudInstance[" + this.productId + "]..");
            }
            if (!Intrinsics.areEqual(this.entityConverterFactory, ccfit.entityConverterFactory)) {
                ccfit.D("you have set different entityConverterFactory with same cloudInstance[" + this.productId + "]..");
            }
            if (!Intrinsics.areEqual(this.entityAdaptFactories, ccfit.adapterFactories)) {
                ccfit.D("you have set different entityAdaptFactories with same cloudInstance[" + this.productId + "]..");
            }
            if (this.logHooker != null) {
                n2b logger = ccfit.getLogger();
                n2b.b bVar = this.logHooker;
                if (bVar == null) {
                    Intrinsics.throwNpe();
                }
                logger.j(bVar);
            }
            if (!Intrinsics.areEqual(this.configParser, jr3.INSTANCE.a()) && (clsArr = this.defaultModule) != null) {
                if (!(clsArr.length == 0)) {
                    jr3 jr3Var = this.configParser;
                    if (clsArr == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
                    }
                    ccfit.j0(jr3Var, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
                }
            }
            ccfit.p(this.defaultModule);
            n2b.h(ccfit.getLogger(), "CloudConfig", "use cached cloudConfig Instance...", null, null, 12, null);
        }

        @NotNull
        public final a k(@NotNull it9 networkCallback) {
            Intrinsics.checkParameterIsNotNull(networkCallback, "networkCallback");
            this.networkCallback = networkCallback;
            return this;
        }

        @NotNull
        public final a l(@NotNull String productId) {
            Intrinsics.checkParameterIsNotNull(productId, "productId");
            this.productId = productId;
            return this;
        }

        @NotNull
        public final a m(@NotNull ApkBuildInfo params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            this.apkBuildInfo = params;
            return this;
        }

        @NotNull
        public final a n() {
            this.isGatewayUpdate = true;
            return this;
        }

        @NotNull
        public final a o(@NotNull ICloudHttpClient client) {
            Intrinsics.checkParameterIsNotNull(client, "client");
            this.httpClient = client;
            return this;
        }

        @NotNull
        public final a p(@NotNull wv9 mIRetryPolicy) {
            Intrinsics.checkParameterIsNotNull(mIRetryPolicy, "mIRetryPolicy");
            this.mIRetryPolicy = mIRetryPolicy;
            return this;
        }

        @NotNull
        public final a q(int version) {
            this.version = version;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R-\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00048@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$b;", "", "<init>", "()V", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/oplus/aiunit/vision/w32;", "Ljava/lang/ref/WeakReference;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "ccMap$delegate", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/concurrent/ConcurrentHashMap;", "ccMap", "", "CLOUD_HANDLER_WHAT_TAG", "I", "MIN_UPDATE_INTERVAL", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.nearx.cloudconfig.CloudConfigCtrl$b, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final ConcurrentHashMap<BuildKey, WeakReference<CloudConfigCtrl>> a() {
            return (ConcurrentHashMap) CloudConfigCtrl.H.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$c;", "Landroid/os/Handler$Callback;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "configCtrl", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;)V", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class c implements Handler.Callback {

        /* renamed from: i, reason: from kotlin metadata */
        public final CloudConfigCtrl configCtrl;

        public c(@NotNull CloudConfigCtrl configCtrl) {
            Intrinsics.checkParameterIsNotNull(configCtrl, "configCtrl");
            this.configCtrl = configCtrl;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NotNull Message msg) {
            Intrinsics.checkParameterIsNotNull(msg, "msg");
            if (msg.what == 1) {
                Object obj = msg.obj;
                CloudConfigCtrl cloudConfigCtrl = this.configCtrl;
                if (obj == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                }
                cloudConfigCtrl.x((List) obj);
            }
            return true;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    public static final class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            CloudConfigCtrl.this.dirConfig.A();
            b2b.c(b2b.b, "CloudConfigCtrl", " running Main Thread", null, new Object[0], 4, null);
            CloudConfigCtrl.this.u();
        }
    }

    public CloudConfigCtrl(Context context, Env env, n2b n2bVar, int i, ey6.b<?> bVar, ay6.b bVar2, List<yx6.a> list, List<ds9> list2, List<Class<?>> list3, String str, String str2, MatchConditions mabVar, MatchConditions mabVar2, boolean z, boolean z2, String str3, boolean z3, boolean z4) {
        this.context = context;
        this.apiEnv = env;
        this.logger = n2bVar;
        this.providerFactory = bVar;
        this.entityConverterFactory = bVar2;
        this.adapterFactories = list;
        this.localConfigs = list2;
        this.defaultConfigs = list3;
        this.productId = str;
        this.matchConditions = mabVar;
        this.matchConditiones = mabVar2;
        this.fireUntilFetched = z;
        this.networkChangeUpdateSwitch = z2;
        this.isGatewayUpdate = z3;
        this.enableRandomTimeRequest = z4;
        this.converterFactories = CollectionsKt.listOf(by6.INSTANCE.a());
        this.proxyManager = new ProxyManager(this);
        this.runtimeComponents = new oqc();
        this.configsCache = new ConcurrentHashMap<>();
        this.configsCodeTypeCache = new ConcurrentHashMap<>();
        DirConfig dirConfig = new DirConfig(context, env, str, str2, this.matchConditions, n2bVar, z2, str3, mabVar2);
        this.dirConfig = dirConfig;
        this.dataSourceManager = DataSourceManager.INSTANCE.a(this, str, i, dirConfig, this.matchConditions);
        this.isInitialized = new AtomicBoolean(false);
        this.discreteDelayThread = new HandlerThread("discreteDelay-" + System.currentTimeMillis());
        this.intervalParamsKey = str + "-intervalParameter";
        this.lastCheckUpdateTimeKey = str + "-lastCheckUpdateTime";
        this.discreteTimeManager = new qa6(this);
        this.isTaskRunning = new AtomicBoolean(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean P(CloudConfigCtrl cloudConfigCtrl, boolean z, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = new CopyOnWriteArrayList();
        }
        return cloudConfigCtrl.O(z, list);
    }

    public static /* synthetic */ ey6 W(CloudConfigCtrl cloudConfigCtrl, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return cloudConfigCtrl.V(str, i, z);
    }

    public static /* synthetic */ void e0(CloudConfigCtrl cloudConfigCtrl, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = "CloudConfig";
        }
        cloudConfigCtrl.d0(obj, str);
    }

    @NotNull
    public final yx6<?, ?> A(@NotNull Type returnType, @NotNull Annotation[] annotations) {
        Intrinsics.checkParameterIsNotNull(returnType, "returnType");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        return X(null, returnType, annotations);
    }

    @Nullable
    public final <In, Out> ay6<In, Out> B(@NotNull Type inType, @NotNull Type outType) {
        Intrinsics.checkParameterIsNotNull(inType, "inType");
        Intrinsics.checkParameterIsNotNull(outType, "outType");
        return Y(null, inType, outType);
    }

    public final void C(@NotNull Object obj, String str) {
        n2b.n(this.logger, String.valueOf(str), String.valueOf(obj), null, null, 12, null);
    }

    public final void D(String message) {
        n2b.n(this.logger, "CloudConfig", message, null, null, 12, null);
    }

    @NotNull
    public final i5f E(@NotNull String configCode) {
        Intrinsics.checkParameterIsNotNull(configCode, "configCode");
        return i5f.INSTANCE.a(this, configCode);
    }

    @Nullable
    public <T> T F(@NotNull Class<T> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        return (T) this.runtimeComponents.a(clazz);
    }

    public final int G(@NotNull String configCode) {
        Intrinsics.checkParameterIsNotNull(configCode, "configCode");
        if (!this.configsCodeTypeCache.containsKey(configCode)) {
            return 0;
        }
        Integer num = this.configsCodeTypeCache.get(configCode);
        if (num == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(num, "configsCodeTypeCache.get(configCode)!!");
        return num.intValue();
    }

    @NotNull
    /* renamed from: H, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: I, reason: from getter */
    public final qa6 getDiscreteTimeManager() {
        return this.discreteTimeManager;
    }

    /* renamed from: J, reason: from getter */
    public final boolean getFireUntilFetched() {
        return this.fireUntilFetched;
    }

    @NotNull
    /* renamed from: K, reason: from getter */
    public final n2b getLogger() {
        return this.logger;
    }

    /* renamed from: L, reason: from getter */
    public final boolean getNetworkChangeUpdateSwitch() {
        return this.networkChangeUpdateSwitch;
    }

    public final void M() {
        if (iao.g()) {
            Scheduler.INSTANCE.a(new d());
            return;
        }
        this.dirConfig.A();
        b2b.c(b2b.b, "CloudConfigCtrl", "running IO Thread", null, new Object[0], 4, null);
        u();
    }

    @JvmName(name = "innerConfigInfo")
    @NotNull
    public final Pair<String, Integer> N(@NotNull Class<?> service) {
        Intrinsics.checkParameterIsNotNull(service, "service");
        return this.proxyManager.a(service);
    }

    @JvmName(name = "innerForceUpdate")
    public final boolean O(boolean retryState, @NotNull List<String> keyList) {
        Intrinsics.checkParameterIsNotNull(keyList, "keyList");
        if (retryState || this.disableInterval || !this.discreteTimeManager.b()) {
            x(keyList);
        } else if (this.discreteTimeManager.e()) {
            if (this.mDelayHandler == null) {
                HandlerThread handlerThread = new HandlerThread(this.productId + "-discreteDelay");
                this.discreteDelayThread = handlerThread;
                handlerThread.start();
                HandlerThread handlerThread2 = this.discreteDelayThread;
                if (handlerThread2 == null) {
                    Intrinsics.throwNpe();
                }
                if (handlerThread2.isAlive()) {
                    HandlerThread handlerThread3 = this.discreteDelayThread;
                    if (handlerThread3 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (handlerThread3.getLooper() != null) {
                        HandlerThread handlerThread4 = this.discreteDelayThread;
                        if (handlerThread4 == null) {
                            Intrinsics.throwNpe();
                        }
                        this.mDelayHandler = new Handler(handlerThread4.getLooper(), new c(this));
                    }
                }
                return false;
            }
            Handler handler = this.mDelayHandler;
            if (handler == null) {
                Intrinsics.throwNpe();
            }
            if (handler.hasMessages(1)) {
                n2b.b(this.logger, "Delay", "正在延迟期间，请稍后重试。", null, null, 12, null);
            } else if (this.isTaskRunning.compareAndSet(false, true)) {
                Handler handler2 = this.mDelayHandler;
                Message messageObtainMessage = handler2 != null ? handler2.obtainMessage() : null;
                if (messageObtainMessage != null) {
                    messageObtainMessage.what = 1;
                    messageObtainMessage.obj = keyList;
                    long jC = this.discreteTimeManager.c();
                    Handler handler3 = this.mDelayHandler;
                    if (handler3 != null) {
                        handler3.sendMessageDelayed(messageObtainMessage, jC);
                    }
                }
            } else {
                n2b.b(this.logger, "Delay", "当前有任务尚未完成，请稍后重试。", null, null, 12, null);
            }
        }
        return false;
    }

    /* renamed from: Q, reason: from getter */
    public final boolean getIsGatewayUpdate() {
        return this.isGatewayUpdate;
    }

    public final boolean R() {
        return this.isInitialized.get();
    }

    public final boolean S(boolean retryState) {
        if (System.currentTimeMillis() - this.lastCheckUpdateTime > 120000 || retryState) {
            return true;
        }
        C("you has already requested in last 120 seconds from CheckUpdate", "Update(" + this.productId + ')');
        return false;
    }

    public final boolean T() {
        if (System.currentTimeMillis() - this.lastCheckUpdateTime > G) {
            return true;
        }
        C("you has already requested in last " + (G / 1000) + " seconds [Gateway version checker] form Gateway", "Update(" + this.productId + ')');
        return false;
    }

    public final boolean U() {
        it9 it9Var = (it9) F(it9.class);
        return it9Var != null && it9Var.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final ey6<? extends Object> V(@NotNull final String moduleId, final int type, boolean newEntity) {
        Intrinsics.checkParameterIsNotNull(moduleId, "moduleId");
        if (!newEntity) {
            this.configsCache.containsKey(moduleId);
        }
        final ConfigTrace lr3VarL0 = l0(moduleId);
        if (lr3VarL0.getConfigType() == 0) {
            lr3VarL0.p(type);
        }
        if (this.isInitialized.get() && lr3VarL0.m()) {
            c0(moduleId);
        }
        if (this.configsCodeTypeCache.containsKey(moduleId)) {
            Integer num = this.configsCodeTypeCache.get(moduleId);
            if (num == null) {
                Intrinsics.throwNpe();
            }
            lr3VarL0.p(num.intValue());
        }
        n2b.b(this.logger, "CloudConfig", "configTrace.configType : " + lr3VarL0.getConfigType(), null, null, 12, null);
        final ey6 ey6VarA = this.providerFactory.a(this.context, lr3VarL0);
        lr3VarL0.n(new Function1<Integer, Unit>() { // from class: com.heytap.nearx.cloudconfig.CloudConfigCtrl$newEntityProvider$$inlined$let$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num2) {
                invoke(num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                if (mr3.a(lr3VarL0.getState()) || mr3.c(lr3VarL0.getState())) {
                    ey6VarA.a(lr3VarL0.getConfigId(), lr3VarL0.getConfigVersion(), lr3VarL0.getConfigPath());
                }
            }
        });
        this.proxyManager.e().e(ey6VarA);
        this.configsCache.put(moduleId, ey6VarA);
        return ey6VarA;
    }

    public final yx6<?, ?> X(yx6.a skipPast, Type returnType, Annotation[] annotations) {
        if (returnType == null) {
            throw new IllegalArgumentException("returnType == null");
        }
        if (annotations == null) {
            throw new IllegalArgumentException("annotations == null");
        }
        int iIndexOf = CollectionsKt.indexOf((List<? extends yx6.a>) this.adapterFactories, skipPast) + 1;
        int size = this.adapterFactories.size();
        for (int i = iIndexOf; i < size; i++) {
            yx6<?, ?> yx6VarA = this.adapterFactories.get(i).a(returnType, annotations, this);
            if (yx6VarA != null) {
                return yx6VarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(returnType);
        sb.append(".\n");
        if (skipPast != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.adapterFactories.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.adapterFactories.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.adapterFactories.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final <In, Out> ay6<In, Out> Y(ay6.a skipPast, Type inType, Type outType) {
        List<ay6.a> list = this.converterFactories;
        if (list == null) {
            Intrinsics.throwNpe();
        }
        int iIndexOf = CollectionsKt.indexOf((List<? extends ay6.a>) list, skipPast) + 1;
        List<ay6.a> list2 = this.converterFactories;
        if (list2 == null) {
            Intrinsics.throwNpe();
        }
        int size = list2.size();
        for (int i = iIndexOf; i < size; i++) {
            ay6<In, Out> ay6VarA = this.converterFactories.get(i).a(this, inType, outType);
            if (ay6VarA != null) {
                return ay6VarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate converter from ");
        sb.append(inType);
        sb.append(" to ");
        sb.append(outType);
        sb.append(".\n");
        if (skipPast != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.converterFactories.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.converterFactories.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.converterFactories.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public synchronized void Z(int version) {
        e0(this, "notify Update :productId " + this.productId + ", new version " + version, null, 1, null);
        if (U() && T()) {
            if (version > this.dirConfig.D()) {
                P(this, false, null, 2, null);
            }
        }
    }

    public void a0(int configType, @NotNull String configId, int version) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        d0("onConfigChecked: NetWork configType:" + configType + ", configId:" + configId + ", version:" + version, "ConfigState");
        if (configType == 1) {
            if (this.configsCache.get(configId) instanceof EntityDBProvider) {
                return;
            }
            V(configId, 1, true);
            return;
        }
        if (configType == 2) {
            if (this.configsCache.get(configId) instanceof cy6) {
                return;
            }
            V(configId, 2, true);
        } else {
            if (configType == 3) {
                if (this.configsCache.get(configId) instanceof dy6) {
                    return;
                }
                V(configId, 3, true);
                return;
            }
            d0("NewWork excation configType：" + configType + ",configId:" + configId + ",version:" + version, "ConfigCheck");
        }
    }

    @Override // com.oplus.aiunit.vision.o17
    public void b(@NotNull String msg, @NotNull Throwable throwable) {
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        Intrinsics.checkParameterIsNotNull(throwable, "throwable");
        o17 o17Var = (o17) F(o17.class);
        if (o17Var != null) {
            o17Var.b(msg, throwable);
        }
    }

    @Nullable
    public final <H> v7e<H> b0(@NotNull Method method, int p, @NotNull Type type, @NotNull Annotation[] annotations, @NotNull Annotation annotation) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(annotation, "annotation");
        return this.proxyManager.h(method, p, type, annotations, annotation);
    }

    @Override // com.oplus.aiunit.vision.m5l
    public void c(@NotNull Context context, @NotNull String categoryId, @NotNull String eventId, @NotNull Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(categoryId, "categoryId");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        Intrinsics.checkParameterIsNotNull(map, "map");
        t6l t6lVar = (t6l) F(t6l.class);
        if (t6lVar != null) {
            t6lVar.a(context, 20246, categoryId, eventId, map);
        }
    }

    public final void c0(@NotNull String configId) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        if (this.isInitialized.get()) {
            this.dataSourceManager.t(this.context, configId, U());
        }
    }

    public final void d0(@NotNull Object obj, String str) {
        n2b.b(this.logger, String.valueOf(str), String.valueOf(obj), null, null, 12, null);
    }

    @NotNull
    public Pair<String, Integer> f0() {
        return TuplesKt.to(this.productId, Integer.valueOf(this.dirConfig.D()));
    }

    public <T> void g0(@NotNull Class<T> clazz, T impl) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        this.runtimeComponents.b(clazz, impl);
    }

    @NotNull
    public final String h0() {
        return this.matchConditions.getRegionCode();
    }

    public final void i0(@NotNull ef0 annotationParser) {
        Intrinsics.checkParameterIsNotNull(annotationParser, "annotationParser");
        this.proxyManager.i(annotationParser);
    }

    public final void j0(@Nullable jr3 configParser, @NotNull Class<?>... clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        if (configParser == null || Intrinsics.areEqual(configParser, jr3.INSTANCE.a())) {
            return;
        }
        this.proxyManager.k(configParser, this.apiEnv, this.logger, (Class[]) Arrays.copyOf(clazz, clazz.length));
    }

    public final void k0(@NotNull AtomicBoolean atomicBoolean) {
        Intrinsics.checkParameterIsNotNull(atomicBoolean, "<set-?>");
        this.isTaskRunning = atomicBoolean;
    }

    @NotNull
    public final ConfigTrace l0(@NotNull String configId) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        ConfigTrace lr3VarL = this.dataSourceManager.getStateListener().l(configId);
        Intrinsics.checkExpressionValueIsNotNull(lr3VarL, "dataSourceManager.stateListener.trace(configId)");
        return lr3VarL;
    }

    public final void m0(@NotNull String countryCode) {
        Intrinsics.checkParameterIsNotNull(countryCode, "countryCode");
        this.matchConditions.o(countryCode);
    }

    public final void p(Class<?>[] configs) {
        if (configs == null || configs.length == 0) {
            return;
        }
        DataSourceManager dataSourceManager = this.dataSourceManager;
        ArrayList arrayList = new ArrayList(configs.length);
        for (Class<?> cls : configs) {
            arrayList.add(N(cls).getFirst());
        }
        dataSourceManager.r(arrayList);
        if (!this.isGatewayUpdate || this.dirConfig.D() == 0) {
            P(this, false, null, 2, null);
        } else {
            n2b.b(this.logger, "InitCheckUpdate", "本地存在配置并且已有网关，初始化不进行请求更新", null, null, 12, null);
        }
    }

    public final void q(int index, @NotNull yx6.a entityAdapterFactory) {
        Intrinsics.checkParameterIsNotNull(entityAdapterFactory, "entityAdapterFactory");
        if (this.adapterFactories.contains(entityAdapterFactory)) {
            return;
        }
        if (index >= this.adapterFactories.size()) {
            this.adapterFactories.add(entityAdapterFactory);
        } else {
            this.adapterFactories.add(Math.max(0, index), entityAdapterFactory);
        }
    }

    @NotNull
    public final CloudConfigCtrl r(@NotNull ds9 iSource) {
        Intrinsics.checkParameterIsNotNull(iSource, "iSource");
        this.localConfigs.add(iSource);
        return this;
    }

    public boolean s() {
        return t(false);
    }

    public final boolean t(boolean retryState) {
        if ((U() && S(retryState)) || this.disableInterval) {
            return P(this, retryState, null, 2, null);
        }
        return false;
    }

    public final void u() {
        gnh.f.e(this.context, this.matchConditions.getProcessName());
        this.discreteTimeManager.d(this.enableRandomTimeRequest, this.intervalParamsKey, this.lastCheckUpdateTimeKey);
        ym0 ym0Var = (ym0) F(ym0.class);
        if (ym0Var != null) {
            ym0Var.b(this);
        }
        if (this.networkChangeUpdateSwitch) {
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            NetStateChangeReceiver netStateChangeReceiver = new NetStateChangeReceiver(this, this.dirConfig);
            this.mNetStateChangeReceiver = netStateChangeReceiver;
            if (Build.VERSION.SDK_INT >= 33) {
                this.context.registerReceiver(netStateChangeReceiver, intentFilter, "android.permission.CHANGE_NETWORK_STATE", null, 2);
            } else {
                this.context.registerReceiver(netStateChangeReceiver, intentFilter, "android.permission.CHANGE_NETWORK_STATE", null);
            }
        }
        spn.INSTANCE.b(this.context, "2.4.2.9");
        wv9 wv9Var = (wv9) F(wv9.class);
        if (wv9Var != null) {
            wv9Var.c(this, this.context, this.matchConditions.p());
        }
        List<Class<?>> list = this.defaultConfigs;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(N((Class) it.next()).getFirst());
        }
        this.dataSourceManager.z(this.context, this.localConfigs, arrayList, new Function2<List<? extends ConfigData>, Function0<? extends Unit>, Unit>() { // from class: com.heytap.nearx.cloudconfig.CloudConfigCtrl$cloudInit$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends ConfigData> list2, Function0<? extends Unit> function0) {
                invoke2((List<ConfigData>) list2, (Function0<Unit>) function0);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull List<ConfigData> list2, @NotNull Function0<Unit> stateListener) {
                Intrinsics.checkParameterIsNotNull(list2, "<anonymous parameter 0>");
                Intrinsics.checkParameterIsNotNull(stateListener, "stateListener");
                if (!this.this$0.getFireUntilFetched()) {
                    this.this$0.isInitialized.set(true);
                }
                stateListener.invoke();
                if (!this.this$0.U()) {
                    this.this$0.isInitialized.compareAndSet(false, true);
                    this.this$0.dataSourceManager.k();
                    return;
                }
                if (this.this$0.getIsGatewayUpdate() && this.this$0.dirConfig.D() != 0) {
                    n2b.b(this.this$0.getLogger(), "InitCheckUpdate", "本地存在配置并且已有网关，初始化不进行请求更新", null, null, 12, null);
                    return;
                }
                n2b.b(this.this$0.getLogger(), "InitCheckUpdate", "初始化进行请求更新", null, null, 12, null);
                boolean zP = CloudConfigCtrl.P(this.this$0, false, null, 2, null);
                this.this$0.isInitialized.compareAndSet(false, true);
                CloudConfigCtrl cloudConfigCtrl = this.this$0;
                StringBuilder sb = new StringBuilder();
                sb.append("on ConfigInstance initialized , net checkUpdating ");
                sb.append(zP ? "success" : "failed");
                sb.append(", and fireUntilFetched[");
                sb.append(this.this$0.getFireUntilFetched());
                sb.append("]\n");
                CloudConfigCtrl.e0(cloudConfigCtrl, sb.toString(), null, 1, null);
                if (zP) {
                    return;
                }
                this.this$0.dataSourceManager.k();
            }
        });
    }

    @NotNull
    public final eq9 v() {
        return this.dataSourceManager.getStateListener();
    }

    public final <T> T w(@NotNull Class<T> service, @NotNull String configId, int configType) {
        Intrinsics.checkParameterIsNotNull(service, "service");
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        if (configId.length() > 0) {
            this.proxyManager.j(service, configId, configType);
        } else {
            n2b.d(this.logger, "Create", "create方法中配置项config_code 参数没有设置，请检查设置...", null, null, 12, null);
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap = this.configsCodeTypeCache;
        if (concurrentHashMap != null && !concurrentHashMap.contains(configId)) {
            this.configsCodeTypeCache.put(configId, Integer.valueOf(configType));
        }
        return (T) this.proxyManager.g(service, configId, configType);
    }

    public final boolean x(List<String> keyList) {
        boolean zM = this.dataSourceManager.m(this.context, keyList);
        if (zM) {
            this.lastCheckUpdateTime = System.currentTimeMillis();
        }
        return zM;
    }

    public boolean y() {
        return this.apiEnv.isDebug();
    }

    public synchronized void z() {
        NetStateChangeReceiver netStateChangeReceiver;
        try {
            Handler handler = this.mDelayHandler;
            if (handler != null) {
                if (handler != null) {
                    handler.removeMessages(1);
                }
                HandlerThread handlerThread = this.discreteDelayThread;
                if (handlerThread != null && handlerThread.isAlive()) {
                    HandlerThread handlerThread2 = this.discreteDelayThread;
                    if (handlerThread2 != null) {
                        handlerThread2.quit();
                    }
                    this.discreteDelayThread = null;
                    this.mDelayHandler = null;
                }
            }
            this.configsCache.clear();
            this.proxyManager.d();
            this.dataSourceManager.o();
            if (this.networkChangeUpdateSwitch && (netStateChangeReceiver = this.mNetStateChangeReceiver) != null) {
                this.context.unregisterReceiver(netStateChangeReceiver);
                this.mNetStateChangeReceiver = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public /* synthetic */ CloudConfigCtrl(Context context, Env env, n2b n2bVar, int i, ey6.b bVar, ay6.b bVar2, List list, List list2, List list3, String str, String str2, MatchConditions mabVar, MatchConditions mabVar2, boolean z, boolean z2, String str3, boolean z3, boolean z4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, env, n2bVar, i, bVar, bVar2, list, list2, list3, str, str2, mabVar, mabVar2, z, z2, str3, z3, z4);
    }
}
