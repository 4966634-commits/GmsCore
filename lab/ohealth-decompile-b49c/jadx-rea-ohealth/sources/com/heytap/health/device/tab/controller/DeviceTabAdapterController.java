package com.heytap.health.device.tab.controller;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArraySet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device.tab.DeviceTabAdapter;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import com.heytap.health.device.tab.itemview.wearable.DeviceInfoItem;
import com.heytap.health.device.tab.itemview.wearable.DeviceWatchFaceItem;
import com.heytap.health.device.tab.itemview.wearable.GmsCacheDevicesItem;
import com.heytap.health.device.tab.itemview.wearable.MenuMoreItem;
import com.heytap.health.device.tab.itemview.wearable.PermissionItem;
import com.heytap.health.devicemanager.api.IDeviceVersionUtilService;
import com.heytap.health.devicemanager.lock.LockSortTreeSet;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.GmsCacheDeviceWrapper;
import com.oplus.aiunit.vision.bt5;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.e3c;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f3c;
import com.oplus.aiunit.vision.g3c;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.gs5;
import com.oplus.aiunit.vision.h3c;
import com.oplus.aiunit.vision.i2c;
import com.oplus.aiunit.vision.i3c;
import com.oplus.aiunit.vision.i46;
import com.oplus.aiunit.vision.i8e;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.j2c;
import com.oplus.aiunit.vision.j3c;
import com.oplus.aiunit.vision.ju;
import com.oplus.aiunit.vision.k2c;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.k46;
import com.oplus.aiunit.vision.k56;
import com.oplus.aiunit.vision.k61;
import com.oplus.aiunit.vision.kw7;
import com.oplus.aiunit.vision.kxl;
import com.oplus.aiunit.vision.l2c;
import com.oplus.aiunit.vision.l3c;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.m2c;
import com.oplus.aiunit.vision.m3c;
import com.oplus.aiunit.vision.mf1;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.n2c;
import com.oplus.aiunit.vision.n3c;
import com.oplus.aiunit.vision.n6p;
import com.oplus.aiunit.vision.o2c;
import com.oplus.aiunit.vision.o3c;
import com.oplus.aiunit.vision.pee;
import com.oplus.aiunit.vision.q2c;
import com.oplus.aiunit.vision.q3c;
import com.oplus.aiunit.vision.r2c;
import com.oplus.aiunit.vision.s2c;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.tx5;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.u1o;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.v2c;
import com.oplus.aiunit.vision.vq5;
import com.oplus.aiunit.vision.vr5;
import com.oplus.aiunit.vision.w07;
import com.oplus.aiunit.vision.w2c;
import com.oplus.aiunit.vision.w56;
import com.oplus.aiunit.vision.xq5;
import com.oplus.aiunit.vision.y3c;
import com.oplus.aiunit.vision.y83;
import com.oplus.aiunit.vision.yx1;
import com.oplus.aiunit.vision.z2c;
import com.oplus.aiunit.vision.z3c;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u009f\u00012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\b\u0012\u0004\u0012\u00020\n0\t2\u00020\u000b2\u00020\f2\u00020\r:\u0001\u007fB9\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0010\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010 J#\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001b0%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0%H\u0002¢\u0006\u0004\b'\u0010(J#\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001b0%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0%H\u0002¢\u0006\u0004\b)\u0010(J#\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001b0%2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0%H\u0002¢\u0006\u0004\b+\u0010(J\u000f\u0010,\u001a\u00020\u001eH\u0002¢\u0006\u0004\b,\u0010 J\u000f\u0010-\u001a\u00020\u001eH\u0002¢\u0006\u0004\b-\u0010 J\u000f\u0010.\u001a\u00020\u001eH\u0016¢\u0006\u0004\b.\u0010 J\u000f\u0010/\u001a\u00020\u001eH\u0016¢\u0006\u0004\b/\u0010 J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u000200H\u0016¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u000200H\u0016¢\u0006\u0004\b4\u00102J\u0011\u00105\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b5\u00106J-\u0010:\u001a\b\u0012\u0002\b\u0003\u0018\u0001082\u0016\u00109\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u000308\u0012\u0004\u0012\u00020007H\u0016¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001b0%H\u0016¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\b\u0012\u0002\b\u0003\u0018\u000108H\u0016¢\u0006\u0004\b>\u0010?J\u001b\u0010@\u001a\b\u0012\u0002\b\u0003\u0018\u0001082\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080%H\u0016¢\u0006\u0004\bB\u0010=J\u0017\u0010D\u001a\u0002002\u0006\u0010C\u001a\u00020\u0019H\u0016¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u0002002\b\u0010\u0013\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\bF\u0010GJ\u0019\u0010I\u001a\u00020H2\b\u0010\u0013\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\bI\u0010JJ\u0011\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bL\u0010MJ1\u0010Q\u001a\u00020\u001e2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0%2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020N0%2\u0006\u0010P\u001a\u00020\u0019¢\u0006\u0004\bQ\u0010RJ\u001b\u0010U\u001a\u00020\u001e2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020S0%¢\u0006\u0004\bU\u0010VJ\u0017\u0010Y\u001a\u00020\u001e2\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\u0015\u0010\\\u001a\u00020\u001e2\u0006\u0010[\u001a\u00020\u0019¢\u0006\u0004\b\\\u0010]J\u001d\u0010_\u001a\u00020\u001e2\u0006\u0010^\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020\u0019¢\u0006\u0004\b_\u0010`J\u001f\u0010d\u001a\u00020\u001e2\u0006\u0010a\u001a\u00020\u001b2\u0006\u0010c\u001a\u00020bH\u0016¢\u0006\u0004\bd\u0010eJ\u001f\u0010g\u001a\u00020\u001e2\u0006\u0010a\u001a\u00020\u001b2\u0006\u0010f\u001a\u00020bH\u0016¢\u0006\u0004\bg\u0010eJ\u001d\u0010i\u001a\u00020\u001e2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020\u001b0%H\u0016¢\u0006\u0004\bi\u0010VJ\u001d\u0010m\u001a\u00020\u001e2\f\u0010l\u001a\b\u0012\u0004\u0012\u00020k0jH\u0016¢\u0006\u0004\bm\u0010nJ\u001f\u0010r\u001a\u00020\u001e2\u0006\u0010p\u001a\u00020o2\u0006\u0010q\u001a\u00020kH\u0016¢\u0006\u0004\br\u0010sJ\u0015\u0010u\u001a\u00020\u001e2\u0006\u0010t\u001a\u00020\u0019¢\u0006\u0004\bu\u0010]J\u0019\u0010v\u001a\u00020\u001e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\bv\u0010wJ\u0017\u0010y\u001a\u00020\u001e2\u0006\u0010x\u001a\u00020\nH\u0016¢\u0006\u0004\by\u0010zJ'\u0010}\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010{\u001a\u0002002\u0006\u0010|\u001a\u000200H\u0016¢\u0006\u0004\b}\u0010~J\u0017\u0010\u007f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u007f\u0010]J\u001b\u0010\u0081\u0001\u001a\u00020\u001e2\u0007\u0010\u0080\u0001\u001a\u000200H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J%\u0010\u0085\u0001\u001a\u00020\u001e2\u0007\u0010\u0083\u0001\u001a\u00020\n2\u0007\u0010\u0084\u0001\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u0010\u0089\u0001\u001a\u00020\u00198\u0002X\u0082D¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R(\u0010\u0092\u0001\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008e\u0001\u0010\u0088\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0005\b\u0091\u0001\u0010]R\u001d\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020N0\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R$\u0010\u0099\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u0002000\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R$\u0010\u009b\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020H0\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0098\u0001R!\u0010&\u001a\r\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001¨\u0006 \u0001"}, d2 = {"Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;", "Lcom/oplus/aiunit/vision/kw7;", "Lcom/oplus/aiunit/vision/k61;", "Lcom/heytap/health/device/tab/DeviceTabAdapter;", "Lcom/oplus/aiunit/vision/vr5;", "Lcom/oplus/aiunit/vision/vq5;", "Lcom/oplus/aiunit/vision/tx5;", "Lcom/oplus/aiunit/vision/up4$b;", "Lcom/oplus/aiunit/vision/gs5;", "Landroidx/lifecycle/Observer;", "Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;", "Lcom/oplus/aiunit/vision/i46;", "", "Lcom/oplus/aiunit/vision/i8e;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentActivity;", "activity", "", "data", "adapter", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentActivity;Ljava/util/List;Lcom/heytap/health/device/tab/DeviceTabAdapter;Landroidx/recyclerview/widget/RecyclerView;)V", "", IDeviceEvent.FLAG_MAC, "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "M0", "(Ljava/lang/String;)Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "", "C0", "()V", "device", "q1", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "m1", "", "deviceList", "N0", "(Ljava/util/List;)Ljava/util/List;", "o1", "resultList", "E0", "k1", "i1", "b0", "K", "", CmcdData.STREAM_TYPE_LIVE, "()Z", "r", "c", "d", "()Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/d61;", "filter", "J0", "(Lkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/d61;", "n", "()Ljava/util/List;", "g", "()Lcom/oplus/aiunit/vision/d61;", "K0", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/d61;", "L0", "model", "B0", "(Ljava/lang/String;)Z", "e", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Z", "Ljava/util/BitSet;", TtmlNode.TAG_P, "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Ljava/util/BitSet;", "Lcom/oplus/aiunit/vision/xq5;", "t", "()Lcom/oplus/aiunit/vision/xq5;", "Lcom/oplus/aiunit/vision/kxl;", "curVersionSupportedModels", "reason", "f1", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/ig8;", "devices", "p1", "(Ljava/util/List;)V", "Lcom/oplus/aiunit/vision/w07;", "type", "X", "(Lcom/oplus/aiunit/vision/w07;)V", "selectedMac", "e1", "(Ljava/lang/String;)V", "deviceInfo", "H0", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;Ljava/lang/String;)V", "info", "", "state", "M6", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)V", "battery", "notifyUpdateBattery", "list", "q", "Landroid/util/ArraySet;", "Lcom/oplus/aiunit/vision/mvc;", "interests", "getInterestingStatus", "(Landroid/util/ArraySet;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "nodeStatus", "J", "(Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "deleteMac", "D0", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;)V", "value", "Y0", "(Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;)V", "isReset", "isOobeFinish", "b", "(Ljava/lang/String;ZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, XmlReader.VALUE_ENABLE, "onChange", "(Z)V", "oobeStatusBean", "deviceStatusCallback", "Z0", "(Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;Lcom/oplus/aiunit/vision/i46;)V", "u", "Ljava/lang/String;", "TAG", "Lcom/oplus/aiunit/vision/y83;", "v", "Lcom/oplus/aiunit/vision/y83;", "clickRecord", "w", "getCurrDeviceMac", "()Ljava/lang/String;", "setCurrDeviceMac", "currDeviceMac", "x", "Ljava/util/List;", "supportedModels", "", "y", "Ljava/util/Map;", "tempTerminalMap", "z", "tempAbilityMap", "Lcom/heytap/health/devicemanager/lock/LockSortTreeSet;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/devicemanager/lock/LockSortTreeSet;", "B", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceTabAdapterController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceTabAdapterController.kt\ncom/heytap/health/device/tab/controller/DeviceTabAdapterController\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,955:1\n28#2,9:956\n28#2,9:965\n28#2,9:977\n28#2,9:986\n28#2,9:995\n17#2,5:1004\n23#2,3:1011\n28#2,9:1014\n17#2,9:1023\n17#2,5:1035\n23#2,3:1042\n1#3:974\n230#4,2:975\n1869#4,2:1009\n774#4:1032\n865#4,2:1033\n1869#4,2:1040\n*S KotlinDebug\n*F\n+ 1 DeviceTabAdapterController.kt\ncom/heytap/health/device/tab/controller/DeviceTabAdapterController\n*L\n250#1:956,9\n261#1:965,9\n289#1:977,9\n325#1:986,9\n346#1:995,9\n435#1:1004,5\n435#1:1011,3\n499#1:1014,9\n882#1:1023,9\n783#1:1035,5\n783#1:1042,3\n284#1:975,2\n438#1:1009,2\n514#1:1032\n514#1:1033,2\n785#1:1040,2\n*E\n"})
/* loaded from: classes10.dex */
public final class DeviceTabAdapterController extends kw7<k61<?>, DeviceTabAdapter> implements vr5, vq5, tx5, up4.b, gs5, Observer<OobeStatusBean>, i46, i8e {

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int C = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final LockSortTreeSet<d61<?>> deviceList;
    public final /* synthetic */ k46 t;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public y83 clickRecord;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public String currDeviceMac;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final List<kxl> supportedModels;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Map<UserDeviceInfo, Boolean> tempTerminalMap;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Map<UserDeviceInfo, BitSet> tempAbilityMap;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController$a;", "", "<init>", "()V", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfo", "Lcom/oplus/aiunit/vision/xq5;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Lcom/oplus/aiunit/vision/xq5;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.device.tab.controller.DeviceTabAdapterController$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final xq5 a(@Nullable UserDeviceInfo deviceInfo) {
            if (deviceInfo != null) {
                return new xq5(deviceInfo.getFirmwareVersion(), deviceInfo.getModel(), deviceInfo.getDeviceSn(), deviceInfo.getMac());
            }
            return null;
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceTabAdapterController(@NotNull Context context, @NotNull FragmentActivity activity, @NotNull List<k61<?>> data, @NotNull DeviceTabAdapter adapter, @NotNull RecyclerView recyclerView) {
        super("DeviceTab", context, activity, data, adapter, recyclerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.t = new k46();
        this.TAG = "DeviceTabAdapterController";
        this.currDeviceMac = "";
        this.supportedModels = new ArrayList();
        this.tempTerminalMap = new LinkedHashMap();
        this.tempAbilityMap = new LinkedHashMap();
        final Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.a56
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(DeviceTabAdapterController.F0((d61) obj, (d61) obj2));
            }
        };
        this.deviceList = new LockSortTreeSet<>(new Comparator() { // from class: com.oplus.aiunit.vision.b56
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DeviceTabAdapterController.G0(function2, obj, obj2);
            }
        });
        d26 d26Var = lo4.devicePrimary;
        d26Var.nodeApi.b(this);
        ip4 ip4Var = lo4.managerApi;
        ip4Var.e(this);
        ip4Var.q(this);
        ip4Var.o(this);
        lo4.businessApi.l(this);
        this.clickRecord = new y83(getContext(), new Runnable() { // from class: com.oplus.aiunit.vision.c56
            @Override // java.lang.Runnable
            public final void run() {
                DeviceTabAdapterController.A0(this.i);
            }
        });
        d26Var.nodeApi.c().observeForever(this);
    }

    public static final void A0(DeviceTabAdapterController deviceTabAdapterController) {
        UserDeviceInfo userDeviceInfoD = deviceTabAdapterController.d();
        if (userDeviceInfoD != null) {
            deviceTabAdapterController.H0(userDeviceInfoD, "ClickRecord Retry Click");
        } else {
            gp4.b(deviceTabAdapterController.TAG, "ClickRecord Retry Click not find wearable device");
        }
    }

    public static final int F0(d61 d61Var, d61 d61Var2) {
        if (d61Var.e() && d61Var2.e()) {
            return d61Var.a().c().getBindingTime() - d61Var2.a().c().getBindingTime() > 0 ? -1 : 1;
        }
        if (d61Var.e()) {
            return -1;
        }
        d61Var2.e();
        return 1;
    }

    public static final int G0(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public static final Unit I0(UserDeviceInfo userDeviceInfo, DeviceTabAdapterController deviceTabAdapterController) {
        userDeviceInfo.setConnectionState(103);
        deviceTabAdapterController.m(8);
        return Unit.INSTANCE;
    }

    public static final void O0(DeviceTabAdapterController deviceTabAdapterController, UserDeviceInfo userDeviceInfo, int i) {
        y83 y83Var = deviceTabAdapterController.clickRecord;
        if (y83Var != null) {
            y83Var.f(userDeviceInfo.getMac(), userDeviceInfo.getConnectionState());
        }
        String mac = userDeviceInfo.getMac();
        Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
        UserDeviceInfo userDeviceInfoM0 = deviceTabAdapterController.M0(mac);
        if (userDeviceInfoM0 == null) {
            gp4.b(deviceTabAdapterController.TAG, d7b.a(userDeviceInfo.getMac()) + " notifyConnectionState not find");
            return;
        }
        gp4.d(deviceTabAdapterController.TAG, d7b.a(userDeviceInfo.getMac()) + " notifyConnectionState to " + i + ",currDeviceMac:" + d7b.a(deviceTabAdapterController.currDeviceMac));
        userDeviceInfoM0.setConnectionState(i);
        if (Intrinsics.areEqual(deviceTabAdapterController.currDeviceMac, userDeviceInfoM0.getMac())) {
            deviceTabAdapterController.Z("notifyConnectionState", new Function1() { // from class: com.oplus.aiunit.vision.u46
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeviceTabAdapterController.P0((k61) obj);
                }
            });
        }
    }

    public static final Unit P0(k61 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.B0();
        return Unit.INSTANCE;
    }

    public static final void Q0(DeviceTabAdapterController deviceTabAdapterController, UserDeviceInfo userDeviceInfo, int i) {
        String mac = userDeviceInfo.getMac();
        Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
        UserDeviceInfo userDeviceInfoM0 = deviceTabAdapterController.M0(mac);
        if (userDeviceInfoM0 == null) {
            gp4.b(deviceTabAdapterController.TAG, d7b.a(userDeviceInfo.getMac()) + " notifyUpdateBattery not find");
            return;
        }
        gp4.d(deviceTabAdapterController.TAG, d7b.a(userDeviceInfo.getMac()) + " notifyUpdateBattery to " + i + ",chargeStatus:" + userDeviceInfo.getChargeStatus() + ",currDeviceMac:" + d7b.a(deviceTabAdapterController.currDeviceMac));
        userDeviceInfoM0.setCapacityPercent(i);
        userDeviceInfoM0.setChargeStatus(userDeviceInfo.getChargeStatus());
        if (Intrinsics.areEqual(deviceTabAdapterController.currDeviceMac, userDeviceInfoM0.getMac())) {
            deviceTabAdapterController.Z("notifyUpdateBattery", new Function1() { // from class: com.oplus.aiunit.vision.z46
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeviceTabAdapterController.R0((k61) obj);
                }
            });
        }
    }

    public static final Unit R0(k61 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.A0();
        return Unit.INSTANCE;
    }

    public static final void S0(DeviceTabAdapterController deviceTabAdapterController, List list) {
        List<kxl> listEmptyList;
        if (deviceTabAdapterController.J0(new Function1() { // from class: com.oplus.aiunit.vision.q46
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DeviceTabAdapterController.T0((d61) obj));
            }
        }) == null) {
            Object objNavigation = u1.c().a("/devicemanager/IDeviceVersionUtilService").navigation();
            IDeviceVersionUtilService iDeviceVersionUtilService = objNavigation instanceof IDeviceVersionUtilService ? (IDeviceVersionUtilService) objNavigation : null;
            if (iDeviceVersionUtilService == null || (listEmptyList = iDeviceVersionUtilService.e0()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            deviceTabAdapterController.f1(list, listEmptyList, "DM refresh");
        } else {
            deviceTabAdapterController.C0();
            LockSortTreeSet<d61<?>> lockSortTreeSet = deviceTabAdapterController.deviceList;
            try {
                lockSortTreeSet.writeLock();
                final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.r46
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(DeviceTabAdapterController.U0((d61) obj));
                    }
                };
                lockSortTreeSet.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.s46
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return DeviceTabAdapterController.V0(function1, obj);
                    }
                });
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    UserDeviceInfo userDeviceInfo = (UserDeviceInfo) it.next();
                    if (w56.e(userDeviceInfo.getDeviceType())) {
                        lockSortTreeSet.add(new n6p(userDeviceInfo));
                        deviceTabAdapterController.q1(userDeviceInfo);
                    }
                }
                Unit unit = Unit.INSTANCE;
                lockSortTreeSet.writeUnLock();
            } catch (Throwable th) {
                lockSortTreeSet.writeUnLock();
                throw th;
            }
        }
        deviceTabAdapterController.Z("notityUpdateDeviceInfo", new Function1() { // from class: com.oplus.aiunit.vision.t46
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceTabAdapterController.W0((k61) obj);
            }
        });
    }

    public static final boolean T0(d61 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof n6p;
    }

    public static final boolean U0(d61 d61Var) {
        return d61Var.e();
    }

    public static final boolean V0(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final Unit W0(k61 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.C0();
        return Unit.INSTANCE;
    }

    public static final void X0(DeviceTabAdapterController deviceTabAdapterController) {
        deviceTabAdapterController.X(w07.c.a);
    }

    public static final Unit a1(k61 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.s0();
        return Unit.INSTANCE;
    }

    public static final Unit b1(k61 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.t0();
        return Unit.INSTANCE;
    }

    public static final Unit c1(k61 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.u0();
        return Unit.INSTANCE;
    }

    public static final Unit d1(Node node, k61 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String nodeId = node.getNodeId();
        Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
        String model = node.getModel();
        Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
        it.v0(nodeId, model);
        return Unit.INSTANCE;
    }

    public static final boolean g1(d61 d61Var) {
        return d61Var.e();
    }

    public static final boolean h1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean j1(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.F7();
    }

    public static final boolean l1(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.F7();
    }

    public static final String n1(LockSortTreeSet<d61<?>> lockSortTreeSet, DeviceTabAdapterController deviceTabAdapterController, String str) {
        Object objM4889constructorimpl;
        Object obj = "";
        try {
            Result.Companion companion = Result.INSTANCE;
            ArrayList arrayList = new ArrayList();
            for (d61<?> d61Var : lockSortTreeSet) {
                d61<?> d61Var2 = d61Var;
                if (d61Var2.e() && !deviceTabAdapterController.e(d61Var2.a().c())) {
                    arrayList.add(d61Var);
                }
            }
            String currDeviceMac = ((d61) CollectionsKt.first((List) arrayList)).getCurrDeviceMac();
            ip4 ip4Var = lo4.managerApi;
            ip4Var.setCurrActiveMac(currDeviceMac, str);
            ip4Var.y("");
            gp4.d(deviceTabAdapterController.TAG, "getFirstActiveWearableDeviceMac " + d7b.a(currDeviceMac) + ",reason:" + str);
            objM4889constructorimpl = Result.m4889constructorimpl(currDeviceMac);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            obj = objM4889constructorimpl;
        } else {
            gp4.b(deviceTabAdapterController.TAG, "getFirstActiveWearableDeviceMac fail " + thM4892exceptionOrNullimpl.getMessage() + ",reason:" + str);
        }
        return (String) obj;
    }

    public boolean B0(@NotNull String model) {
        Object next;
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.supportedModels.isEmpty()) {
            return true;
        }
        Iterator<T> it = this.supportedModels.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((kxl) next).getModel(), model)) {
                break;
            }
        }
        return next != null;
    }

    public final void C0() {
        this.tempTerminalMap.clear();
        this.tempAbilityMap.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002f, code lost:
    
        r1.remove();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
    
        r1 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0(@NotNull String deleteMac) {
        boolean z;
        Intrinsics.checkNotNullParameter(deleteMac, "deleteMac");
        LockSortTreeSet<d61<?>> lockSortTreeSet = this.deviceList;
        try {
            lockSortTreeSet.writeLock();
            Iterator<d61<?>> it = lockSortTreeSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                d61<?> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (Intrinsics.areEqual(deleteMac, next.getCurrDeviceMac())) {
                    break;
                }
            }
            lockSortTreeSet.writeUnLock();
            gp4.d(this.TAG, " delete unbinded device in mUserDeviceInfoList remove:" + z + " mac:" + d7b.a(deleteMac));
            m1();
            X(w07.c.a);
            o(0);
        } catch (Throwable th) {
            lockSortTreeSet.writeUnLock();
            throw th;
        }
    }

    public final List<UserDeviceInfo> E0(List<? extends UserDeviceInfo> resultList) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = resultList.size();
        for (int i = 0; i < size; i++) {
            UserDeviceInfo userDeviceInfo = resultList.get(i);
            if (!arrayList2.contains(userDeviceInfo.getDeviceUniqueId())) {
                String deviceUniqueId = userDeviceInfo.getDeviceUniqueId();
                Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
                arrayList2.add(deviceUniqueId);
                arrayList.add(userDeviceInfo);
            }
        }
        return arrayList;
    }

    public final void H0(@NotNull final UserDeviceInfo deviceInfo, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(reason, "reason");
        y83 y83Var = this.clickRecord;
        if (y83Var != null) {
            y83Var.g(deviceInfo.getMac());
        }
        k56.a.f(getContext(), deviceInfo, reason, new Function0() { // from class: com.oplus.aiunit.vision.n46
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeviceTabAdapterController.I0(deviceInfo, this);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.up4.b
    public void J(@NotNull final Node node, @NotNull mvc nodeStatus) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
        super.J(node, nodeStatus);
        if (Intrinsics.areEqual(node.getNodeId(), this.currDeviceMac)) {
            mvc.a aVar = mvc.a.e;
            if (Intrinsics.areEqual(aVar, nodeStatus) || Intrinsics.areEqual(mvc.b.e, nodeStatus)) {
                Z("BondConn " + d7b.a(node.getNodeId()), new Function1() { // from class: com.oplus.aiunit.vision.d56
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceTabAdapterController.a1((k61) obj);
                    }
                });
                if (Intrinsics.areEqual(aVar, nodeStatus)) {
                    i1();
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(mvc.e.e, nodeStatus)) {
                Z("NodeConn " + d7b.a(node.getNodeId()), new Function1() { // from class: com.oplus.aiunit.vision.e56
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceTabAdapterController.b1((k61) obj);
                    }
                });
                pee.s();
                return;
            }
            if (Intrinsics.areEqual(mvc.f.e, nodeStatus)) {
                Z("NodeDis " + d7b.a(node.getNodeId()), new Function1() { // from class: com.oplus.aiunit.vision.f56
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceTabAdapterController.c1((k61) obj);
                    }
                });
                k1();
                return;
            }
            if (Intrinsics.areEqual(mvc.j.e, nodeStatus)) {
                Z("UnBond " + d7b.a(node.getNodeId()), new Function1() { // from class: com.oplus.aiunit.vision.g56
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceTabAdapterController.d1(node, (k61) obj);
                    }
                });
            }
        }
    }

    @Nullable
    public d61<?> J0(@NotNull Function1<? super d61<?>, Boolean> filter) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(filter, "filter");
        try {
            Result.Companion companion = Result.INSTANCE;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        for (d61<?> d61Var : this.deviceList) {
            if (filter.invoke(d61Var).booleanValue()) {
                objM4889constructorimpl = Result.m4889constructorimpl(d61Var);
                if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
                    objM4889constructorimpl = null;
                }
                return (d61) objM4889constructorimpl;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // com.oplus.aiunit.vision.kw7
    public void K() {
        super.K();
        E("guide", CollectionsKt.listOf((Object[]) new k61[]{new ju(this), new GmsCacheDevicesItem(this)}));
        E("ID", CollectionsKt.listOf((Object[]) new k61[]{new DeviceInfoItem(this), new PermissionItem(this)}));
        E("WF", CollectionsKt.listOf((Object[]) new k61[]{new DeviceWatchFaceItem(this), new z3c(this), new y3c(this)}));
        E("DeviceSetting", CollectionsKt.listOf((Object[]) new mf1[]{new z2c(this), new o2c(this), new MenuMoreItem(this), new e3c(this), new q3c(this), new d3c(this), new f3c(this)}));
        E("AppSetting", CollectionsKt.listOf((Object[]) new mf1[]{new n2c(this), new i2c(this), new j2c(this), new m2c(this), new h3c(this), new q2c(this), new s2c(this), new k2c(this), new l2c(this), new g3c(this), new r2c(this), new m3c(this), new v2c(this), new n3c(this)}));
        E("dev", CollectionsKt.listOf((Object[]) new mf1[]{new w2c(this), new o3c(this)}));
        E("second", CollectionsKt.listOf((Object[]) new mf1[]{new k3c(this), new j3c(this), new i3c(this), new l3c(this)}));
    }

    @Nullable
    public final d61<?> K0(@NotNull String mac) {
        d61<?> d61Var;
        Intrinsics.checkNotNullParameter(mac, "mac");
        LockSortTreeSet<d61<?>> lockSortTreeSet = this.deviceList;
        try {
            lockSortTreeSet.readLock();
            Iterator<d61<?>> it = lockSortTreeSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    d61Var = null;
                    break;
                }
                d61<?> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                d61Var = next;
                if (Intrinsics.areEqual(d61Var.getCurrDeviceMac(), mac)) {
                    gp4.d(this.TAG, "getDeviceByMac find " + d7b.a(mac) + ",result:" + d61Var);
                    break;
                }
            }
            if (d61Var == null) {
                gp4.b(this.TAG, "getDeviceByMac not find " + d7b.a(mac));
            }
            lockSortTreeSet.readUnLock();
            return d61Var;
        } catch (Throwable th) {
            lockSortTreeSet.readUnLock();
            throw th;
        }
    }

    @NotNull
    public List<d61<?>> L0() {
        return CollectionsKt.toList(this.deviceList);
    }

    public final UserDeviceInfo M0(String mac) {
        d61<?> d61VarK0 = K0(mac);
        if (d61VarK0 == null || !d61VarK0.e()) {
            return null;
        }
        return d61VarK0.a().c();
    }

    @Override // com.oplus.aiunit.vision.vr5
    public void M6(@NotNull final UserDeviceInfo info, final int state) {
        Intrinsics.checkNotNullParameter(info, "info");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.p46
            @Override // java.lang.Runnable
            public final void run() {
                DeviceTabAdapterController.O0(this.i, info, state);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<UserDeviceInfo> N0(List<? extends UserDeviceInfo> deviceList) {
        List<UserDeviceInfo> listN = n();
        if (listN.isEmpty()) {
            return deviceList;
        }
        for (UserDeviceInfo userDeviceInfo : deviceList) {
            for (UserDeviceInfo userDeviceInfo2 : listN) {
                if (UserDeviceInfo.isSameDevice(userDeviceInfo2, userDeviceInfo)) {
                    userDeviceInfo.setCapacityPercent(userDeviceInfo2.getCapacityPercent());
                    userDeviceInfo.setDeviceIcon(userDeviceInfo2.getDeviceIcon());
                    userDeviceInfo.setConnectionState(userDeviceInfo2.getConnectionState());
                    userDeviceInfo.setClickable(userDeviceInfo2.isClickable());
                }
            }
        }
        return deviceList;
    }

    @Override // com.oplus.aiunit.vision.kw7
    public void X(@NotNull w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        gp4.a(this.TAG, "refreshView type:" + type + " deviceList:" + this.deviceList + " supportedModels:" + this.supportedModels);
        super.X(type);
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull OobeStatusBean value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Z0(value, this);
    }

    public void Z0(@NotNull OobeStatusBean oobeStatusBean, @NotNull i46 deviceStatusCallback) {
        Intrinsics.checkNotNullParameter(oobeStatusBean, "oobeStatusBean");
        Intrinsics.checkNotNullParameter(deviceStatusCallback, "deviceStatusCallback");
        this.t.c(oobeStatusBean, deviceStatusCallback);
    }

    @Override // com.oplus.aiunit.vision.i46
    public void a(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
    }

    @Override // com.oplus.aiunit.vision.i46
    public void b(@NotNull String mac, boolean isReset, boolean isOobeFinish) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        f2b.o(this.TAG, "onConnect isReset = " + isReset + " isOobeFinish = " + isOobeFinish);
    }

    @Override // com.oplus.aiunit.vision.kw7
    public void b0() {
        super.b0();
        y83 y83Var = this.clickRecord;
        if (y83Var != null) {
            y83Var.h();
        }
        ip4 ip4Var = lo4.managerApi;
        ip4Var.t(this);
        ip4Var.B(this);
        ip4Var.n(this);
        lo4.businessApi.h(this);
        lo4.devicePrimary.nodeApi.c().removeObserver(this);
    }

    @Override // com.oplus.aiunit.vision.gs5
    public boolean c() {
        return this.deviceList.size() > 1;
    }

    @Override // com.oplus.aiunit.vision.gs5
    @Nullable
    public UserDeviceInfo d() {
        d61<?> d61VarG = g();
        if (d61VarG != null) {
            UserDeviceInfo userDeviceInfoC = d61VarG instanceof n6p ? ((n6p) d61VarG).c() : null;
            if (userDeviceInfoC != null) {
                return userDeviceInfoC;
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.gs5
    public boolean e(@Nullable UserDeviceInfo data) {
        boolean zIsCurrTerminal;
        if (data == null) {
            gp4.b(this.TAG, "checkDeviceIsDisable data is null");
            return true;
        }
        Boolean bool = this.tempTerminalMap.get(data);
        if (bool != null) {
            zIsCurrTerminal = bool.booleanValue();
        } else {
            zIsCurrTerminal = data.isCurrTerminal();
            this.tempTerminalMap.put(data, Boolean.valueOf(zIsCurrTerminal));
        }
        String model = data.getModel();
        Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
        boolean zB0 = B0(model);
        gp4.a(this.TAG, "checkDeviceIsDisable " + d7b.a(data.getMac()) + " currTerminal:" + zIsCurrTerminal + " isSupport:" + zB0);
        return (zIsCurrTerminal && zB0) ? false : true;
    }

    public final void e1(@NotNull String selectedMac) {
        Intrinsics.checkNotNullParameter(selectedMac, "selectedMac");
        if (Intrinsics.areEqual(this.currDeviceMac, selectedMac)) {
            return;
        }
        this.currDeviceMac = selectedMac;
        d61<?> d61VarG = g();
        if (d61VarG != null) {
            if (d61VarG.d()) {
                lo4.managerApi.y(d61VarG.getCurrDeviceMac());
                gp4.d(this.TAG, "onWearableSelect Thirdparty mac:" + d7b.a(selectedMac));
            } else if (d61VarG.e()) {
                UserDeviceInfo userDeviceInfoC = d61VarG.a().c();
                gp4.d(this.TAG, "onWearableSelect Wearable mac:" + d7b.a(selectedMac) + " model:" + userDeviceInfoC.getModel());
                ip4 ip4Var = lo4.managerApi;
                ip4Var.y("");
                String mac = userDeviceInfoC.getMac();
                Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
                ip4Var.setCurrActiveMac(mac, "onWearableSelect");
                if (!e(userDeviceInfoC)) {
                    if (!UserDeviceInfo.isConnected(userDeviceInfoC.getConnectionState())) {
                        userDeviceInfoC.setConnectionState(101);
                        m(8);
                    }
                    H0(userDeviceInfoC, "onWearableSelect");
                }
            }
        }
        y83 y83Var = this.clickRecord;
        if (y83Var != null) {
            y83Var.i();
        }
        X(w07.c.a);
        o(0);
    }

    public final void f1(@NotNull List<? extends UserDeviceInfo> resultList, @NotNull List<kxl> curVersionSupportedModels, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        Intrinsics.checkNotNullParameter(curVersionSupportedModels, "curVersionSupportedModels");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!resultList.isEmpty()) {
            resultList = E0(o1(N0(resultList)));
        }
        this.supportedModels.clear();
        this.supportedModels.addAll(curVersionSupportedModels);
        if (ml0.n() && !resultList.isEmpty()) {
            gp4.a(this.TAG, "updateWearableDeviceList");
            for (UserDeviceInfo userDeviceInfo : resultList) {
                gp4.a(this.TAG, "device:" + userDeviceInfo);
            }
        }
        LockSortTreeSet<d61<?>> lockSortTreeSet = this.deviceList;
        try {
            lockSortTreeSet.writeLock();
            final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.m46
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DeviceTabAdapterController.g1((d61) obj));
                }
            };
            lockSortTreeSet.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.x46
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return DeviceTabAdapterController.h1(function1, obj);
                }
            });
            C0();
            for (UserDeviceInfo userDeviceInfo2 : resultList) {
                if (w56.e(userDeviceInfo2.getDeviceType())) {
                    lockSortTreeSet.add(new n6p(userDeviceInfo2));
                    q1(userDeviceInfo2);
                }
            }
            Unit unit = Unit.INSTANCE;
            lockSortTreeSet.writeUnLock();
            gp4.d(this.TAG, "updateViewBean devicesize:" + resultList.size() + " reason:" + reason);
            m1();
            X(w07.a.a);
        } catch (Throwable th) {
            lockSortTreeSet.writeUnLock();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.gs5
    @Nullable
    public d61<?> g() {
        gp4.a(this.TAG, "getCurrSelectDevice " + d7b.a(this.currDeviceMac));
        return K0(this.currDeviceMac);
    }

    @Override // com.oplus.aiunit.vision.up4.b
    public void getInterestingStatus(@NotNull ArraySet<mvc> interests) {
        Intrinsics.checkNotNullParameter(interests, "interests");
        interests.add(mvc.f.e);
        interests.add(mvc.e.e);
        interests.add(mvc.a.e);
        interests.add(mvc.j.e);
        interests.add(mvc.b.e);
    }

    @Override // com.oplus.aiunit.vision.gs5
    public void h(@Nullable Context context) {
    }

    public final void i1() {
        UserDeviceInfo userDeviceInfoD = d();
        if (userDeviceInfoD != null) {
            HashMap map = new HashMap();
            map.put(DBTableConstants.ECGRecordTable.DEVICE_VERSION, userDeviceInfoD.getFirmwareVersion());
            map.put("device_model", userDeviceInfoD.getModel());
            map.put("device_sn", userDeviceInfoD.getDeviceSn());
            map.put("device_mac", userDeviceInfoD.getMac());
            map.put("connect_time", Long.valueOf(System.currentTimeMillis()));
            map.put("connect_os", Integer.valueOf(((Boolean) ur5.b(userDeviceInfoD).a(new Function1() { // from class: com.oplus.aiunit.vision.y46
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DeviceTabAdapterController.j1((uv5) obj));
                }
            })).booleanValue() ? 2 : 1));
            u1o.j("2008", map);
        }
    }

    public final void k1() {
        UserDeviceInfo userDeviceInfoD = d();
        if (userDeviceInfoD != null) {
            HashMap map = new HashMap();
            map.put(DBTableConstants.ECGRecordTable.DEVICE_VERSION, userDeviceInfoD.getFirmwareVersion());
            map.put("device_model", userDeviceInfoD.getModel());
            map.put("device_sn", userDeviceInfoD.getDeviceSn());
            map.put("device_mac", userDeviceInfoD.getMac());
            map.put("disconnect_time", Long.valueOf(System.currentTimeMillis()));
            map.put("disconnect_os", Integer.valueOf(((Boolean) ur5.b(userDeviceInfoD).a(new Function1() { // from class: com.oplus.aiunit.vision.w46
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DeviceTabAdapterController.l1((uv5) obj));
                }
            })).booleanValue() ? 2 : 1));
            map.put("disconnect_reason", Integer.valueOf(yx1.a.o() ? 2 : 1));
            u1o.j("2009", map);
        }
    }

    @Override // com.oplus.aiunit.vision.gs5
    public boolean l() {
        boolean z;
        LockSortTreeSet<d61<?>> lockSortTreeSet = this.deviceList;
        try {
            lockSortTreeSet.readLock();
            Iterator<d61<?>> it = lockSortTreeSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                d61<?> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (next.e()) {
                    z = true;
                    break;
                }
            }
            return z;
        } finally {
            lockSortTreeSet.readUnLock();
        }
    }

    public final void m1() {
        d61<?> d61VarK0;
        Object objM4889constructorimpl;
        ip4 ip4Var = lo4.managerApi;
        String strI = ip4Var.i();
        String strP = TextUtils.isEmpty(strI) ? ip4Var.p(tq5.a.c) : strI;
        gp4.d(this.TAG, "resetCurrSelectDevice start " + d7b.a(strP));
        LockSortTreeSet<d61<?>> lockSortTreeSet = this.deviceList;
        try {
            lockSortTreeSet.readLock();
            if (lockSortTreeSet.isEmpty()) {
                gp4.d(this.TAG, "resetCurrSelectDevice devicelist is empty");
                ip4Var.setCurrActiveMac("", "resetCurrSelectDevice devicelist is empty");
                ip4Var.y("");
            } else {
                if (strP.length() == 0) {
                    strP = n1(lockSortTreeSet, this, "reset first wearable device active");
                    Unit unit = Unit.INSTANCE;
                } else {
                    d61<?> d61VarK02 = K0(strP);
                    if (d61VarK02 != null) {
                        if (d61VarK02.e()) {
                            if (e(d61VarK02.a().c())) {
                                strP = n1(lockSortTreeSet, this, "pre select device is disable");
                            }
                            ip4Var.y("");
                        }
                    } else if (strI.length() <= 0 || (d61VarK0 = K0((strP = ip4Var.p(tq5.a.c)))) == null) {
                        strP = n1(lockSortTreeSet, this, "pre select device not exist,reset first wearable device active");
                        Unit unit2 = Unit.INSTANCE;
                    } else if (d61VarK0.e()) {
                        ip4Var.y("");
                    }
                }
                if (strP.length() == 0) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        d61<?> d61VarFirst = lockSortTreeSet.first();
                        strP = d61VarFirst.getCurrDeviceMac();
                        if (d61VarFirst.d()) {
                            ip4Var.y(strP);
                        } else {
                            ip4Var.setCurrActiveMac(strP, "resetCurrSelectDevice end");
                            ip4Var.y("");
                        }
                        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl != null) {
                        gp4.b(this.TAG, "resetCurrSelectDevice end fail " + thM4892exceptionOrNullimpl.getMessage());
                        strP = "";
                    }
                }
                this.currDeviceMac = strP;
                if (!TextUtils.isEmpty(strI) && !TextUtils.equals(strI, this.currDeviceMac)) {
                    lo4.managerApi.y("");
                }
            }
            Unit unit3 = Unit.INSTANCE;
            lockSortTreeSet.readUnLock();
            gp4.d(this.TAG, "resetCurrSelectDevice " + d7b.a(this.currDeviceMac));
        } catch (Throwable th2) {
            lockSortTreeSet.readUnLock();
            throw th2;
        }
    }

    @Override // com.oplus.aiunit.vision.gs5
    @NotNull
    public List<UserDeviceInfo> n() {
        LockSortTreeSet<d61<?>> lockSortTreeSet = this.deviceList;
        try {
            lockSortTreeSet.readLock();
            ArrayList arrayList = new ArrayList();
            Iterator<d61<?>> it = lockSortTreeSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                d61<?> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                d61<?> d61Var = next;
                if (d61Var.e()) {
                    arrayList.add(d61Var.a().c());
                }
            }
            return arrayList;
        } finally {
            lockSortTreeSet.readUnLock();
        }
    }

    @Override // com.oplus.aiunit.vision.vq5
    public void notifyUpdateBattery(@NotNull final UserDeviceInfo info, final int battery) {
        Intrinsics.checkNotNullParameter(info, "info");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.v46
            @Override // java.lang.Runnable
            public final void run() {
                DeviceTabAdapterController.Q0(this.i, info, battery);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<UserDeviceInfo> o1(List<? extends UserDeviceInfo> deviceList) {
        List<UserDeviceInfo> boundDeviceInfos = lo4.managerApi.getBoundDeviceInfos();
        if (boundDeviceInfos.isEmpty()) {
            gp4.b(this.TAG, " updateConnectedStateToList, managerApi deviceinfo is empty");
            return deviceList;
        }
        boolean z = false;
        for (UserDeviceInfo userDeviceInfo : deviceList) {
            for (UserDeviceInfo userDeviceInfo2 : boundDeviceInfos) {
                if (UserDeviceInfo.isSameDevice(userDeviceInfo, userDeviceInfo2)) {
                    int connectionState = userDeviceInfo2.getConnectionState();
                    int capacityPercent = userDeviceInfo2.getCapacityPercent();
                    userDeviceInfo.setConnectionState(connectionState);
                    userDeviceInfo.setCapacityPercent(capacityPercent);
                    gp4.d(this.TAG, "[updateConnectedStateToList] --> mac:" + d7b.a(userDeviceInfo.getMac()) + " connectedState:" + connectionState);
                    if (UserDeviceInfo.isConnected(connectionState)) {
                        gp4.a(this.TAG, " updateConnectedStateToList, has connected device " + connectionState);
                        ip4 ip4Var = lo4.managerApi;
                        String mac = userDeviceInfo.getMac();
                        Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
                        ip4Var.setCurrActiveMac(mac, "devicefragment update deviceinfo");
                        z = true;
                    }
                }
            }
        }
        if (!z) {
            gp4.a(this.TAG, " connected device not in manager list");
        }
        return deviceList;
    }

    @Override // com.oplus.aiunit.vision.i8e
    public void onChange(boolean enable) {
        gp4.d(this.TAG, "ParentalControlEnable onChange " + enable);
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.h56
            @Override // java.lang.Runnable
            public final void run() {
                DeviceTabAdapterController.X0(this.i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gs5
    @NotNull
    public BitSet p(@Nullable UserDeviceInfo data) {
        if (data != null) {
            BitSet bitSetQ1 = this.tempAbilityMap.get(data);
            if (bitSetQ1 == null) {
                bitSetQ1 = bt5.a(data).q1();
                this.tempAbilityMap.put(data, bitSetQ1);
            }
            if (bitSetQ1 != null) {
                return bitSetQ1;
            }
        }
        return new BitSet();
    }

    public final void p1(@NotNull List<GmsCacheDeviceWrapper> devices) {
        Intrinsics.checkNotNullParameter(devices, "devices");
        gp4.d(this.TAG, "updateGmsCacheDevices size:" + devices.size());
        GmsCacheDevicesItem gmsCacheDevicesItem = (GmsCacheDevicesItem) k(GmsCacheDevicesItem.class);
        if (gmsCacheDevicesItem != null) {
            gmsCacheDevicesItem.Z(devices);
            gmsCacheDevicesItem.Q();
        }
    }

    @Override // com.oplus.aiunit.vision.tx5
    public void q(@NotNull final List<? extends UserDeviceInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        gp4.d(this.TAG, "notityUpdateDeviceInfo");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.o46
            @Override // java.lang.Runnable
            public final void run() {
                DeviceTabAdapterController.S0(this.i, list);
            }
        });
    }

    public final void q1(UserDeviceInfo device) {
        boolean zIsCurrTerminal = device.isCurrTerminal();
        this.tempTerminalMap.put(device, Boolean.valueOf(zIsCurrTerminal));
        if (zIsCurrTerminal) {
            this.tempAbilityMap.put(device, bt5.a(device).q1());
        }
    }

    @Override // com.oplus.aiunit.vision.gs5
    public boolean r() {
        LockSortTreeSet<d61<?>> lockSortTreeSet = this.deviceList;
        try {
            lockSortTreeSet.readLock();
            return !lockSortTreeSet.isEmpty();
        } finally {
            lockSortTreeSet.readUnLock();
        }
    }

    @Override // com.oplus.aiunit.vision.gs5
    @Nullable
    public xq5 t() {
        return INSTANCE.a(d());
    }
}
