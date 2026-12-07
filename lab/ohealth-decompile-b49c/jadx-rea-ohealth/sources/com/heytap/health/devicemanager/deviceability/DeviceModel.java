package com.heytap.health.devicemanager.deviceability;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.device_manager_base.ScreenType;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.oplus.aiunit.vision.ExtraInfo;
import com.oplus.aiunit.vision.es5;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hkb;
import com.oplus.aiunit.vision.j3b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lua;
import com.oplus.aiunit.vision.ncc;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.qzd;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bS\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00020\t2\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\f\"\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJL\u0010\u0013\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u001d\u0010\u0012\u001a\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\u0002\b\u00112\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\f\"\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u0016J\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u0016J\u000f\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u0016J\u000f\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u0016J\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u0016J\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0016J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u0016J\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\u0016J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\u0016J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u0016J\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010\u0016J\u000f\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010\u0016J\u000f\u0010(\u001a\u00020\tH\u0016¢\u0006\u0004\b(\u0010\u0016J\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\u0016J\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010\u0016J\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u0016J\r\u0010,\u001a\u00020\t¢\u0006\u0004\b,\u0010\u0016J\r\u0010-\u001a\u00020\t¢\u0006\u0004\b-\u0010\u0016J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010\u0016J\u000f\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u0010\u0016J\r\u00100\u001a\u00020\t¢\u0006\u0004\b0\u0010\u0016J\r\u00101\u001a\u00020\t¢\u0006\u0004\b1\u0010\u0016J\u000f\u00102\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u0010\u0016J\u000f\u00103\u001a\u00020\tH\u0016¢\u0006\u0004\b3\u0010\u0016J\u000f\u00104\u001a\u00020\tH\u0016¢\u0006\u0004\b4\u0010\u0016J\u000f\u00105\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010\u0016J\u000f\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u0010\u0016J\u000f\u00107\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u0010\u0016J\u000f\u00108\u001a\u00020\tH\u0016¢\u0006\u0004\b8\u0010\u0016J\u000f\u00109\u001a\u00020\tH\u0016¢\u0006\u0004\b9\u0010\u0016J\u000f\u0010:\u001a\u00020\tH\u0016¢\u0006\u0004\b:\u0010\u0016J\u000f\u0010;\u001a\u00020\tH\u0016¢\u0006\u0004\b;\u0010\u0016J\u000f\u0010<\u001a\u00020\tH\u0016¢\u0006\u0004\b<\u0010\u0016J\u000f\u0010=\u001a\u00020\tH\u0016¢\u0006\u0004\b=\u0010\u0016J\u000f\u0010>\u001a\u00020\tH\u0016¢\u0006\u0004\b>\u0010\u0016J\u000f\u0010?\u001a\u00020\tH\u0016¢\u0006\u0004\b?\u0010\u0016J\u000f\u0010@\u001a\u00020\tH\u0016¢\u0006\u0004\b@\u0010\u0016J#\u0010D\u001a\u00020C2\b\u0010A\u001a\u0004\u0018\u00010\u00032\b\u0010B\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\t¢\u0006\u0004\bF\u0010\u0016J\u000f\u0010G\u001a\u00020\tH\u0016¢\u0006\u0004\bG\u0010\u0016J\u000f\u0010H\u001a\u00020\tH\u0016¢\u0006\u0004\bH\u0010\u0016J\u0019\u0010J\u001a\u00020\u00032\b\u0010I\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020C2\u0006\u0010L\u001a\u00020\tH\u0016¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020C¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\tH\u0016¢\u0006\u0004\bQ\u0010\u0016J\u000f\u0010R\u001a\u00020\tH\u0016¢\u0006\u0004\bR\u0010\u0016J\u000f\u0010S\u001a\u00020\tH\u0016¢\u0006\u0004\bS\u0010\u0016J\r\u0010T\u001a\u00020\t¢\u0006\u0004\bT\u0010\u0016J\u000f\u0010U\u001a\u00020\tH\u0016¢\u0006\u0004\bU\u0010\u0016J\u000f\u0010V\u001a\u00020\tH\u0016¢\u0006\u0004\bV\u0010\u0016J\u000f\u0010W\u001a\u00020\tH\u0016¢\u0006\u0004\bW\u0010\u0016J\u000f\u0010X\u001a\u00020\tH\u0016¢\u0006\u0004\bX\u0010\u0016J\r\u0010Y\u001a\u00020\t¢\u0006\u0004\bY\u0010\u0016J\r\u0010[\u001a\u00020Z¢\u0006\u0004\b[\u0010\\J\r\u0010^\u001a\u00020]¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\tH\u0016¢\u0006\u0004\b`\u0010\u0016J\u0011\u0010a\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\ba\u0010bJ\u0011\u0010d\u001a\u0004\u0018\u00010cH\u0016¢\u0006\u0004\bd\u0010eJ\u0017\u0010h\u001a\u00020\t2\u0006\u0010g\u001a\u00020fH\u0016¢\u0006\u0004\bh\u0010iJ\r\u0010j\u001a\u00020\t¢\u0006\u0004\bj\u0010\u0016J\u0017\u0010l\u001a\u00020\t2\u0006\u0010g\u001a\u00020kH\u0016¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020\t2\u0006\u0010g\u001a\u00020nH\u0016¢\u0006\u0004\bo\u0010pR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010b\"\u0004\bt\u0010\u0006R\u0014\u0010v\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\bu\u0010rR\u001b\u0010z\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010\u0016R\u0014\u0010}\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b{\u0010|R\u001c\u0010\u0080\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b~\u0010x\u001a\u0004\b\u007f\u0010\u0016R\u001e\u0010\u0083\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010x\u001a\u0005\b\u0082\u0001\u0010\u0016R\u001e\u0010\u0086\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010x\u001a\u0005\b\u0085\u0001\u0010\u0016R\u001e\u0010\u0089\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010x\u001a\u0005\b\u0088\u0001\u0010\u0016R\u0016\u0010\u008b\u0001\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010|R\u0016\u0010\u008d\u0001\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010|R\u0016\u0010\u008f\u0001\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010|R\u001e\u0010\u0092\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010x\u001a\u0005\b\u0091\u0001\u0010\u0016R\u0016\u0010\u0094\u0001\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010|R\u0016\u0010\u0096\u0001\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010|R\u001e\u0010\u0099\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010x\u001a\u0005\b\u0098\u0001\u0010\u0016R\u001e\u0010\u009c\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010x\u001a\u0005\b\u009b\u0001\u0010\u0016R\u001e\u0010\u009f\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010x\u001a\u0005\b\u009e\u0001\u0010\u0016R\u001e\u0010¢\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b \u0001\u0010x\u001a\u0005\b¡\u0001\u0010\u0016R\u001e\u0010¥\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b£\u0001\u0010x\u001a\u0005\b¤\u0001\u0010\u0016R\u001e\u0010¨\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b¦\u0001\u0010x\u001a\u0005\b§\u0001\u0010\u0016R\u001e\u0010«\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b©\u0001\u0010x\u001a\u0005\bª\u0001\u0010\u0016R\u001e\u0010®\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b¬\u0001\u0010x\u001a\u0005\b\u00ad\u0001\u0010\u0016R\u001e\u0010±\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b¯\u0001\u0010x\u001a\u0005\b°\u0001\u0010\u0016R\u001e\u0010´\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b²\u0001\u0010x\u001a\u0005\b³\u0001\u0010\u0016R\u001e\u0010·\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\bµ\u0001\u0010x\u001a\u0005\b¶\u0001\u0010\u0016R\u001e\u0010º\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b¸\u0001\u0010x\u001a\u0005\b¹\u0001\u0010\u0016R\u001e\u0010½\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b»\u0001\u0010x\u001a\u0005\b¼\u0001\u0010\u0016R\u001e\u0010À\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b¾\u0001\u0010x\u001a\u0005\b¿\u0001\u0010\u0016¨\u0006Á\u0001"}, d2 = {"Lcom/heytap/health/devicemanager/deviceability/DeviceModel;", "Lcom/oplus/aiunit/vision/ncc;", "Lcom/oplus/aiunit/vision/qzd;", "", "model", "<init>", "(Ljava/lang/String;)V", "", "models", "", "U6", "(Ljava/util/List;)Z", "", "arg", "x8", "([Ljava/lang/String;)Z", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "S6", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;[Ljava/lang/String;)Z", "R7", "()Z", "T7", "W7", "Z7", "m8", "F7", "K7", "j8", "J7", "L7", "I7", "u8", "t8", "h8", "c8", "n8", "d8", "o8", "a8", "k8", "b8", "e8", "g8", "f8", "M", "p8", "r8", "q8", "i8", "s8", "P7", "N7", "G7", "Q7", "v8", "H7", "O7", "l8", "Y7", "V7", "I8", "M7", "N8", "boardId", "projectId", "", "u7", "(Ljava/lang/String;Ljava/lang/String;)I", "S7", "U7", "X7", IDeviceEvent.FLAG_MAC, "i7", "(Ljava/lang/String;)Ljava/lang/String;", "isBle", "v7", "(Z)I", "j7", "()I", "H8", "G8", "M8", "y8", "L8", "J8", "F8", "Y6", "K8", "Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "s7", "()Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "Lcom/oplus/aiunit/vision/hkb;", "o7", "()Lcom/oplus/aiunit/vision/hkb;", "p1", "h7", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/vc7;", "g7", "()Lcom/oplus/aiunit/vision/vc7;", "Lcom/oplus/aiunit/vision/es5$d;", "deviceGroup", "C8", "(Lcom/oplus/aiunit/vision/es5$d;)Z", "T6", "Lcom/oplus/aiunit/vision/es5$d$b;", "E8", "(Lcom/oplus/aiunit/vision/es5$d$b;)Z", "Lcom/oplus/aiunit/vision/es5$d$a;", "D8", "(Lcom/oplus/aiunit/vision/es5$d$a;)Z", "g", "Ljava/lang/String;", "p7", "setModel", CmcdData.STREAMING_FORMAT_HLS, "TAG", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "y7", "watch1", "j", "Z", "watch2", "k", "c7", "band", CmcdData.STREAM_TYPE_LIVE, "r7", "onePlusBand", CmcdData.OBJECT_TYPE_MANIFEST, "A7", "watchFree", "n", "q7", "onePlus", "o", "realMe", TtmlNode.TAG_P, "watch3", "q", "watch4", "r", "m7", "heisenberg", CmcdData.STREAMING_FORMAT_SS, "watchStar", "t", "watchSE", "u", "B7", "watchWuYi", "v", "z7", "watchEMei", "w", "b7", "bagelWatch", "x", "t7", "starRiverWatch", "y", "d7", "chiliEWatch", "z", "a7", "astraWatch", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "l7", "haloWatch", "B", "f7", "columbusWatch_oppo", "C", "e7", "columbusWatch_oplus", "D", "n7", "iwatch", ExifInterface.LONGITUDE_EAST, "x7", "taycanWatch_oppo", UserInfo.SEX_FEMALE, "w7", "taycanWatch_oplus", "G", "k7", "flyerWatch", "H", "C7", "windriderWatch", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceModel.kt\ncom/heytap/health/devicemanager/deviceability/DeviceModel\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,696:1\n31#2,5:697\n31#2,5:702\n31#2,5:707\n31#2,5:712\n31#2,5:717\n31#2,5:722\n31#2,5:727\n31#2,5:732\n31#2,5:737\n31#2,5:742\n31#2,5:747\n31#2,5:752\n31#2,5:757\n31#2,5:762\n31#2,5:767\n31#2,5:772\n31#2,5:777\n31#2,5:782\n31#2,5:787\n31#2,5:792\n31#2,5:797\n31#2,5:802\n31#2,5:807\n31#2,5:812\n31#2,5:817\n31#2,5:822\n31#2,5:827\n31#2,5:832\n31#2,5:837\n31#2,5:842\n31#2,5:847\n31#2,5:852\n31#2,5:857\n31#2,5:862\n31#2,5:867\n31#2,5:872\n31#2,5:877\n31#2,5:882\n31#2,5:887\n31#2,5:892\n31#2,5:897\n31#2,5:902\n31#2,5:907\n*S KotlinDebug\n*F\n+ 1 DeviceModel.kt\ncom/heytap/health/devicemanager/deviceability/DeviceModel\n*L\n295#1:697,5\n324#1:702,5\n332#1:707,5\n339#1:712,5\n343#1:717,5\n347#1:722,5\n355#1:727,5\n363#1:732,5\n365#1:737,5\n369#1:742,5\n373#1:747,5\n381#1:752,5\n389#1:757,5\n397#1:762,5\n405#1:767,5\n409#1:772,5\n425#1:777,5\n429#1:782,5\n433#1:787,5\n437#1:792,5\n441#1:797,5\n445#1:802,5\n453#1:807,5\n461#1:812,5\n470#1:817,5\n484#1:822,5\n502#1:827,5\n512#1:832,5\n520#1:837,5\n530#1:842,5\n538#1:847,5\n547#1:852,5\n555#1:857,5\n559#1:862,5\n568#1:867,5\n584#1:872,5\n592#1:877,5\n603#1:882,5\n619#1:887,5\n628#1:892,5\n632#1:897,5\n636#1:902,5\n669#1:907,5\n*E\n"})
/* loaded from: classes10.dex */
public class DeviceModel implements ncc, qzd {

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public String model;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean watch2;

    /* renamed from: o, reason: from kotlin metadata */
    public final boolean realMe;

    /* renamed from: p, reason: from kotlin metadata */
    public final boolean watch3;

    /* renamed from: q, reason: from kotlin metadata */
    public final boolean watch4;

    /* renamed from: s, reason: from kotlin metadata */
    public final boolean watchStar;

    /* renamed from: t, reason: from kotlin metadata */
    public final boolean watchSE;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "BaseAbility";

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy watch1 = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.tz5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.Q8(this.i));
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy band = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vz5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.R6(this.i));
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy onePlusBand = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wz5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.z8(this.i));
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy watchFree = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xz5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.S8(this.i));
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy onePlus = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yz5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.A8(this.i));
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy heisenberg = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zz5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.E7(this.i));
        }
    });

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy watchWuYi = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.a06
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.T8(this.i));
        }
    });

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy watchEMei = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.b06
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.R8(this.i));
        }
    });

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Lazy bagelWatch = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.c06
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.Q6(this.i));
        }
    });

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Lazy starRiverWatch = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.d06
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.B8(this.i));
        }
    });

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Lazy chiliEWatch = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.e06
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.V6(this.i));
        }
    });

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Lazy astraWatch = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.f06
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.P6(this.i));
        }
    });

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Lazy haloWatch = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.g06
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.D7(this.i));
        }
    });

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Lazy columbusWatch_oppo = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.h06
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.X6(this.i));
        }
    });

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Lazy columbusWatch_oplus = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.i06
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.W6(this.i));
        }
    });

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy iwatch = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.j06
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.w8(this.i));
        }
    });

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Lazy taycanWatch_oppo = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.k06
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.P8(this.i));
        }
    });

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final Lazy taycanWatch_oplus = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.l06
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.O8(this.i));
        }
    });

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final Lazy flyerWatch = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.m06
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.Z6(this.i));
        }
    });

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final Lazy windriderWatch = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.uz5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(DeviceModel.U8(this.i));
        }
    });

    public DeviceModel(@Nullable String str) {
        this.model = str;
    }

    public static final boolean A8(DeviceModel deviceModel) {
        es5.Companion bVar = es5.INSTANCE;
        return deviceModel.U6(bVar.w(bVar.x()));
    }

    public static final boolean B8(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.y());
    }

    public static final boolean D7(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.s());
    }

    public static final boolean E7(DeviceModel deviceModel) {
        es5.Companion bVar = es5.INSTANCE;
        return deviceModel.U6(bVar.w(bVar.u()));
    }

    public static final boolean O8(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.z());
    }

    public static final boolean P6(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.c());
    }

    public static final boolean P8(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.A());
    }

    public static final boolean Q6(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.d());
    }

    public static final boolean Q8(DeviceModel deviceModel) {
        es5.Companion bVar = es5.INSTANCE;
        return deviceModel.U6(bVar.w(bVar.B()));
    }

    public static final boolean R6(DeviceModel deviceModel) {
        es5.Companion bVar = es5.INSTANCE;
        return deviceModel.U6(bVar.w(bVar.e()));
    }

    public static final boolean R8(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.q());
    }

    public static final boolean S8(DeviceModel deviceModel) {
        es5.Companion bVar = es5.INSTANCE;
        return deviceModel.U6(bVar.w(bVar.G()));
    }

    public static final boolean T8(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.I());
    }

    public static final boolean U8(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.H());
    }

    public static final boolean V6(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.j());
    }

    public static final boolean W6(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.k());
    }

    public static final boolean X6(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.l());
    }

    public static final boolean Z6(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.r());
    }

    public static final boolean w8(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.v());
    }

    public static final boolean z8(DeviceModel deviceModel) {
        return deviceModel.x8(es5.INSTANCE.g());
    }

    public final boolean A7() {
        return ((Boolean) this.watchFree.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.qzd
    public boolean B4() {
        return super.B4();
    }

    public final boolean B7() {
        return ((Boolean) this.watchWuYi.getValue()).booleanValue();
    }

    public final boolean C7() {
        return ((Boolean) this.windriderWatch.getValue()).booleanValue();
    }

    public boolean C8(@NotNull es5.BaseDevice deviceGroup) {
        Intrinsics.checkNotNullParameter(deviceGroup, "deviceGroup");
        es5.Companion bVar = es5.INSTANCE;
        String str = this.model;
        if (str == null) {
            str = "";
        }
        es5.BaseDevice dVarN = bVar.n(str);
        if (dVarN == null) {
            gp4.a(this.TAG, this.model + " not find deviceGroup");
            return false;
        }
        gp4.a(this.TAG, "find " + dVarN + " ,check " + deviceGroup);
        return dVarN.getDate() - deviceGroup.getDate() >= 0.0f;
    }

    public boolean D8(@NotNull es5.BaseDevice.a deviceGroup) {
        Intrinsics.checkNotNullParameter(deviceGroup, "deviceGroup");
        return N7() && C8(deviceGroup);
    }

    public boolean E8(@NotNull es5.BaseDevice.b deviceGroup) {
        Intrinsics.checkNotNullParameter(deviceGroup, "deviceGroup");
        return P7() && C8(deviceGroup);
    }

    public boolean F7() {
        return c7() || r7();
    }

    public boolean F8() {
        return (P7() || F7() || M()) ? false : true;
    }

    public boolean G7() {
        return F7() || j8() || I7();
    }

    public boolean G8() {
        if (G7() || R7() || u8()) {
            return true;
        }
        if (P7() && C8(es5.BaseDevice.b.C0527b.c)) {
            return true;
        }
        return N7() && C8(es5.BaseDevice.a.b.c);
    }

    public boolean H7() {
        return P7();
    }

    public boolean H8() {
        return u8() || c8() || J7() || getRealMe();
    }

    public boolean I7() {
        return m7();
    }

    public boolean I8() {
        return N7() && C8(es5.BaseDevice.a.b.c);
    }

    public boolean J7() {
        return q7() || this.realMe;
    }

    public boolean J8() {
        return (R7() || J7() || getRealMe() || F7()) ? false : true;
    }

    public boolean K7() {
        return r7();
    }

    public final boolean K8() {
        if (!S5() || u8()) {
            return N7() && C8(es5.BaseDevice.a.b.c);
        }
        return true;
    }

    /* renamed from: L7, reason: from getter */
    public boolean getRealMe() {
        return this.realMe;
    }

    public boolean L8() {
        return P7() && !R7();
    }

    @Override // com.oplus.aiunit.vision.ncc
    public boolean M() {
        return n7();
    }

    public boolean M7() {
        return J7() || getRealMe() || u8() || o8() || e8() || M() || p8() || s8();
    }

    public boolean M8() {
        return P7() && C8(es5.BaseDevice.b.C0528d.c);
    }

    public boolean N7() {
        return G7() || Q7() || e8() || i8() || s8();
    }

    public boolean N8() {
        return N7() || S5();
    }

    public boolean O7() {
        return N7() && C8(es5.BaseDevice.a.b.c);
    }

    public boolean P7() {
        return R7() || T7() || getWatch3() || getWatch4() || u8() || o8() || p8();
    }

    public boolean Q7() {
        return J7() || getRealMe();
    }

    public boolean R7() {
        return y7();
    }

    @Override // com.oplus.aiunit.vision.qzd
    public boolean S5() {
        return super.S5();
    }

    public final boolean S6(String model, Function2<? super String, ? super String, Boolean> block, String... arg) {
        if (model != null) {
            for (String str : arg) {
                if (block.invoke(model, str).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean S7() {
        return Intrinsics.areEqual(es5.INSTANCE.D(), this.model);
    }

    public final boolean T6() {
        return (e8() && nl0.b(jf8.a()) == RegionUtils.AccountRegion.US) ? false : true;
    }

    public boolean T7() {
        return this.watch2 || this.watchSE;
    }

    public final boolean U6(List<String> models) {
        Iterator<String> it = models.iterator();
        while (it.hasNext()) {
            if (x8(it.next())) {
                return true;
            }
        }
        return false;
    }

    public boolean U7() {
        return false;
    }

    public boolean V7() {
        return false;
    }

    /* renamed from: W7, reason: from getter */
    public boolean getWatch3() {
        return this.watch3;
    }

    public boolean X7() {
        return false;
    }

    public boolean Y6() {
        return P7() && !R7();
    }

    public boolean Y7() {
        return false;
    }

    /* renamed from: Z7, reason: from getter */
    public boolean getWatch4() {
        return this.watch4;
    }

    public final boolean a7() {
        return ((Boolean) this.astraWatch.getValue()).booleanValue();
    }

    public boolean a8() {
        return a7();
    }

    public final boolean b7() {
        return ((Boolean) this.bagelWatch.getValue()).booleanValue();
    }

    public boolean b8() {
        return a7() || l7();
    }

    public final boolean c7() {
        return ((Boolean) this.band.getValue()).booleanValue();
    }

    public boolean c8() {
        return b7();
    }

    public final boolean d7() {
        return ((Boolean) this.chiliEWatch.getValue()).booleanValue();
    }

    public boolean d8() {
        return d7();
    }

    public final boolean e7() {
        return ((Boolean) this.columbusWatch_oplus.getValue()).booleanValue();
    }

    public boolean e8() {
        return g8() || f8();
    }

    @Override // com.oplus.aiunit.vision.qzd
    public boolean f1() {
        return super.f1();
    }

    public final boolean f7() {
        return ((Boolean) this.columbusWatch_oppo.getValue()).booleanValue();
    }

    public final boolean f8() {
        return e7();
    }

    @Nullable
    public ExtraInfo g7() {
        if (e8() || s8()) {
            return new ExtraInfo(ScreenType.SCREEN_TYPE_ROUND, (short) 466, (short) 466, (short) 233, null, 16, null);
        }
        if (!i8()) {
            return null;
        }
        return new ExtraInfo(ScreenType.SCREEN_TYPE_SQUARE, (short) 390, (short) 450, (short) 90, null, 16, null);
    }

    public final boolean g8() {
        return f7();
    }

    @Nullable
    /* renamed from: h7, reason: from getter */
    public String getModel() {
        return this.model;
    }

    public boolean h8() {
        return z7() || c8();
    }

    @NotNull
    public String i7(@Nullable String mac) {
        String strB;
        Iterator<es5.DeviceParams> it = es5.INSTANCE.o().iterator();
        while (true) {
            if (!it.hasNext()) {
                strB = "";
                break;
            }
            es5.DeviceParams next = it.next();
            if (Intrinsics.areEqual(next.getModel(), this.model)) {
                strB = next.getBtNamePrefix();
                break;
            }
        }
        if (strB.length() <= 0) {
            return strB;
        }
        return strB + " " + DeviceUtilsKt.c(mac);
    }

    public boolean i8() {
        return k7();
    }

    @Override // com.oplus.aiunit.vision.qzd
    public boolean j4() {
        return super.j4();
    }

    public final int j7() {
        es5.DeviceParams eVarP = es5.INSTANCE.p(this.model);
        if (eVarP != null) {
            return eVarP.getDeviceType();
        }
        return 1;
    }

    public boolean j8() {
        return A7();
    }

    public final boolean k7() {
        return ((Boolean) this.flyerWatch.getValue()).booleanValue();
    }

    public boolean k8() {
        return l7();
    }

    public final boolean l7() {
        return ((Boolean) this.haloWatch.getValue()).booleanValue();
    }

    /* renamed from: l8, reason: from getter */
    public boolean getWatchSE() {
        return this.watchSE;
    }

    public final boolean m7() {
        return ((Boolean) this.heisenberg.getValue()).booleanValue();
    }

    /* renamed from: m8, reason: from getter */
    public boolean getWatchStar() {
        return this.watchStar;
    }

    @Override // com.oplus.aiunit.vision.qzd
    public boolean n6() {
        return super.n6();
    }

    public final boolean n7() {
        return ((Boolean) this.iwatch.getValue()).booleanValue();
    }

    public boolean n8() {
        return t7();
    }

    @NotNull
    public final hkb o7() {
        return L8() ? (T7() || getWatch3() || getWatch4() || getWatchStar() || c8()) ? lua.a : j3b.a : j3b.a;
    }

    public boolean o8() {
        return t7() || d7() || b8();
    }

    @Override // com.oplus.aiunit.vision.ncc
    public boolean p1() {
        return D8(es5.BaseDevice.a.c.c);
    }

    @Nullable
    public final String p7() {
        return this.model;
    }

    public boolean p8() {
        return r8() || q8();
    }

    public final boolean q7() {
        return ((Boolean) this.onePlus.getValue()).booleanValue();
    }

    public final boolean q8() {
        return w7();
    }

    public final boolean r7() {
        return ((Boolean) this.onePlusBand.getValue()).booleanValue();
    }

    public final boolean r8() {
        return x7();
    }

    @NotNull
    public final DevicePageType s7() {
        hkb hkbVarO7 = o7();
        if (Intrinsics.areEqual(hkbVarO7, lua.a)) {
            return DevicePageType.LITTLE_SMART_MODULE;
        }
        if (Intrinsics.areEqual(hkbVarO7, j3b.a)) {
            return DevicePageType.ON_STUB_MODULE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public boolean s8() {
        return C7();
    }

    public final boolean t7() {
        return ((Boolean) this.starRiverWatch.getValue()).booleanValue();
    }

    public boolean t8() {
        return B7();
    }

    public int u7(@Nullable String boardId, @Nullable String projectId) {
        return (R7() && TextUtils.equals(boardId, "9") && TextUtils.equals(projectId, "19903")) ? 1 : 0;
    }

    public boolean u8() {
        return B7() || z7() || b7();
    }

    public int v7(boolean isBle) {
        es5.DeviceParams eVarP;
        es5.DeviceParams eVarP2;
        if (isBle) {
            if (!G8() || (eVarP2 = es5.INSTANCE.p(this.model)) == null) {
                return -1;
            }
            return eVarP2.getDeviceType();
        }
        if (!H8() || (eVarP = es5.INSTANCE.p(this.model)) == null) {
            return -1;
        }
        return eVarP.getDeviceType();
    }

    public boolean v8() {
        return P7() || N7() || M();
    }

    public final boolean w7() {
        return ((Boolean) this.taycanWatch_oplus.getValue()).booleanValue();
    }

    public final boolean x7() {
        return ((Boolean) this.taycanWatch_oppo.getValue()).booleanValue();
    }

    public final boolean x8(String... arg) {
        return S6(this.model, DeviceModel$modelEquals$1$1.INSTANCE, (String[]) Arrays.copyOf(arg, arg.length));
    }

    public final boolean y7() {
        return ((Boolean) this.watch1.getValue()).booleanValue();
    }

    public final boolean y8() {
        return N7() && C8(es5.BaseDevice.a.b.c);
    }

    public final boolean z7() {
        return ((Boolean) this.watchEMei.getValue()).booleanValue();
    }
}
