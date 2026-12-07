package com.heytap.health.device.tab;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseReportFragment;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.device.tab.NewDeviceFragment;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import com.heytap.health.device.tab.itemview.wearable.DeviceWatchFaceItem;
import com.heytap.health.device.tab.utils.RequestDeviceListHelper;
import com.heytap.health.device_settings.impl.R$layout;
import com.heytap.health.device_settings.impl.R$menu;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.ayo;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.h3o;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.k61;
import com.oplus.aiunit.vision.kxl;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.np4;
import com.oplus.aiunit.vision.o26;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.ow7;
import com.oplus.aiunit.vision.rb1;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.vzd;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u0080\u00012\u00020\u00012\u00020\u0002:\b\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u0019\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J-\u0010(\u001a\u0004\u0018\u00010\b2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0014¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b0\u0010\u000bJ\u000f\u00101\u001a\u00020\u0005H\u0016¢\u0006\u0004\b1\u0010\u0004J\r\u00102\u001a\u00020\u0005¢\u0006\u0004\b2\u0010\u0004J\u0015\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J1\u0010;\u001a\u00020\u00052\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u0011072\f\u0010:\u001a\b\u0012\u0004\u0012\u000209072\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b;\u0010<J)\u0010>\u001a\u00020\u00052\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u0011072\f\u0010:\u001a\b\u0012\u0004\u0012\u00020907¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0005H\u0016¢\u0006\u0004\b@\u0010\u0004J\u000f\u0010A\u001a\u00020\u0005H\u0016¢\u0006\u0004\bA\u0010\u0004J\u000f\u0010B\u001a\u00020\u0005H\u0016¢\u0006\u0004\bB\u0010\u0004J\u0017\u0010E\u001a\u00020\u00052\u0006\u0010D\u001a\u00020CH\u0014¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0005H\u0016¢\u0006\u0004\bG\u0010\u0004J\u000f\u0010H\u001a\u00020\u0005H\u0016¢\u0006\u0004\bH\u0010\u0004R\u0014\u0010K\u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010X\u001a\u00020U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u001e\u0010a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030^0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010i\u001a\u00020f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010k\u001a\u00020f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bj\u0010hR\u0016\u0010n\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010p\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010mR\u0016\u0010t\u001a\u00020q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010sR\u001c\u0010x\u001a\b\u0018\u00010uR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u001c\u0010{\u001a\b\u0018\u00010yR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010zR\u0018\u0010\u007f\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~¨\u0006\u0085\u0001"}, d2 = {"Lcom/heytap/health/device/tab/NewDeviceFragment;", "Lcom/heytap/health/base/base/BaseReportFragment;", "", "<init>", "()V", "", "I0", "V0", "Landroid/view/View;", "root", "M0", "(Landroid/view/View;)V", "a1", "Lcom/oplus/aiunit/vision/h3o;", "updateType", "A0", "(Lcom/oplus/aiunit/vision/h3o;)V", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfo", "F0", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "y0", "f1", "D0", "B0", "Z0", "R0", "", ServiceNodeBundleKeys.DEVICE_NAME, "c1", "(Ljava/lang/String;)V", "Q0", "X0", "e1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "h0", "()I", "initView", "initData", "G0", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$c;", "requestType", "H0", "(Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$c;)V", "", "deviceList", "Lcom/oplus/aiunit/vision/kxl;", "curVersionSupportedModels", "b1", "(Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/h3o;)V", "resultList", "U0", "(Ljava/util/List;Ljava/util/List;)V", "k0", "onStart", Constants.JS_ACTION_ON_RESUME, "", "visible", "j0", "(Z)V", "onPause", "onDestroy", "r", "Ljava/lang/String;", "TAG", CmcdData.STREAMING_FORMAT_SS, "Z", "alreadyGetData", "t", "isResume", "Landroidx/recyclerview/widget/RecyclerView;", "u", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "v", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "mDevicePageLayout", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "w", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "mToolbar", "", "Lcom/oplus/aiunit/vision/k61;", "x", "Ljava/util/List;", "dataList", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "y", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "toolbarScrollListener", "", "z", UserInfo.SEX_FEMALE, "startFadeInDp", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "endFadeInDp", "B", "I", "startFadeInPx", "C", "endFadeInPx", "Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;", "D", "Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;", "controller", "Lcom/heytap/health/device/tab/NewDeviceFragment$c;", ExifInterface.LONGITUDE_EAST, "Lcom/heytap/health/device/tab/NewDeviceFragment$c;", "mRequestRefreshListReceiver", "Lcom/heytap/health/device/tab/NewDeviceFragment$d;", "Lcom/heytap/health/device/tab/NewDeviceFragment$d;", "mPushListener", "Lcom/heytap/health/device/tab/NewDeviceFragment$b;", "G", "Lcom/heytap/health/device/tab/NewDeviceFragment$b;", "currDeviceStatus", "H", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "d", "b", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNewDeviceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewDeviceFragment.kt\ncom/heytap/health/device/tab/NewDeviceFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,801:1\n1#2:802\n1869#3,2:803\n*S KotlinDebug\n*F\n+ 1 NewDeviceFragment.kt\ncom/heytap/health/device/tab/NewDeviceFragment\n*L\n431#1:803,2\n*E\n"})
/* loaded from: classes10.dex */
public final class NewDeviceFragment extends BaseReportFragment {
    public static final int I = 8;

    /* renamed from: B, reason: from kotlin metadata */
    public int startFadeInPx;

    /* renamed from: C, reason: from kotlin metadata */
    public int endFadeInPx;

    /* renamed from: D, reason: from kotlin metadata */
    public DeviceTabAdapterController controller;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public c mRequestRefreshListReceiver;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public d mPushListener;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public DeviceStatus currDeviceStatus;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean alreadyGetData;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean isResume;

    /* renamed from: u, reason: from kotlin metadata */
    public RecyclerView mRecyclerView;

    /* renamed from: v, reason: from kotlin metadata */
    public DevicePageLayout mDevicePageLayout;

    /* renamed from: w, reason: from kotlin metadata */
    public COUIToolbar mToolbar;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public RecyclerView.OnScrollListener toolbarScrollListener;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "NewDeviceFragment";

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final List<k61<?>> dataList = new ArrayList();

    /* renamed from: z, reason: from kotlin metadata */
    public final float startFadeInDp = 270.0f;

    /* renamed from: A, reason: from kotlin metadata */
    public final float endFadeInDp = 330.0f;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/device/tab/NewDeviceFragment$b;", "", "", IDeviceEvent.FLAG_MAC, "model", "", ServiceNodeBundleKeys.CONNECT_STATE, "", "isCurr", "isSecondary", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "I", "d", "Z", "e", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.device.tab.NewDeviceFragment$b, reason: from toString */
    public static final /* data */ class DeviceStatus {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String mac;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String model;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int connectState;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean isCurr;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean isSecondary;

        public DeviceStatus(@NotNull String mac, @NotNull String model, int i, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(model, "model");
            this.mac = mac;
            this.model = model;
            this.connectState = i;
            this.isCurr = z;
            this.isSecondary = z2;
        }

        /* renamed from: a, reason: from getter */
        public final int getConnectState() {
            return this.connectState;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getMac() {
            return this.mac;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceStatus)) {
                return false;
            }
            DeviceStatus deviceStatus = (DeviceStatus) other;
            return Intrinsics.areEqual(this.mac, deviceStatus.mac) && Intrinsics.areEqual(this.model, deviceStatus.model) && this.connectState == deviceStatus.connectState && this.isCurr == deviceStatus.isCurr && this.isSecondary == deviceStatus.isSecondary;
        }

        public int hashCode() {
            return (((((((this.mac.hashCode() * 31) + this.model.hashCode()) * 31) + Integer.hashCode(this.connectState)) * 31) + Boolean.hashCode(this.isCurr)) * 31) + Boolean.hashCode(this.isSecondary);
        }

        @NotNull
        public String toString() {
            return "DeviceStatus(mac=" + this.mac + ", model=" + this.model + ", connectState=" + this.connectState + ", isCurr=" + this.isCurr + ", isSecondary=" + this.isSecondary + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/device/tab/NewDeviceFragment$c;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lcom/heytap/health/device/tab/NewDeviceFragment;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            gp4.a(NewDeviceFragment.this.TAG, NewDeviceFragment.this.hashCode() + " ListRefreshReceiver");
            NewDeviceFragment.this.H0(RequestDeviceListHelper.c.C0339c.a);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/device/tab/NewDeviceFragment$d;", "Lcom/oplus/aiunit/vision/o26;", "<init>", "(Lcom/heytap/health/device/tab/NewDeviceFragment;)V", "", "refreshClould", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class d implements o26 {
        public d() {
        }

        public static final void c(NewDeviceFragment newDeviceFragment, boolean z) {
            if (newDeviceFragment.getView() != null) {
                newDeviceFragment.H0(z ? RequestDeviceListHelper.c.a.a : RequestDeviceListHelper.c.b.a);
                return;
            }
            gp4.b(newDeviceFragment.TAG, newDeviceFragment.hashCode() + " push refresh fail,view is null");
        }

        @Override // com.oplus.aiunit.vision.o26
        public void a(final boolean refreshClould) {
            gp4.a(NewDeviceFragment.this.TAG, NewDeviceFragment.this.hashCode() + " device refresh:" + refreshClould);
            final NewDeviceFragment newDeviceFragment = NewDeviceFragment.this;
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.csc
                @Override // java.lang.Runnable
                public final void run() {
                    NewDeviceFragment.d.c(newDeviceFragment, refreshClould);
                }
            });
        }
    }

    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u0019"}, d2 = {"com/heytap/health/device/tab/NewDeviceFragment$initView$2", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getDp32", "()I", "dp32", "b", "getDp10", "dp10", "c", "getDp12", "dp12", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.device.tab.NewDeviceFragment$initView$2, reason: invalid class name */
    public static final class AnonymousClass2 extends RecyclerView.ItemDecoration {

        /* renamed from: a, reason: from kotlin metadata */
        public final int dp32;

        /* renamed from: b, reason: from kotlin metadata */
        public final int dp10;

        /* renamed from: c, reason: from kotlin metadata */
        public final int dp12;

        public AnonymousClass2() {
            this.dp32 = oth.a(NewDeviceFragment.this.getContext(), 24.0f);
            this.dp10 = oth.a(NewDeviceFragment.this.getContext(), 10.0f);
            this.dp12 = oth.a(NewDeviceFragment.this.getContext(), 12.0f);
        }

        public static final boolean b(k61 k61Var, ow7 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ow7.FlexItemMetadata metadata = it.getMetadata();
            String group = metadata != null ? metadata.getGroup() : null;
            ow7.FlexItemMetadata metadata2 = k61Var.getMetadata();
            return Intrinsics.areEqual(group, metadata2 != null ? metadata2.getGroup() : null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            int i;
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            super.getItemOffsets(outRect, view, parent, state);
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            if (childAdapterPosition == -1 || NewDeviceFragment.this.controller == null) {
                return;
            }
            DeviceTabAdapterController deviceTabAdapterController = NewDeviceFragment.this.controller;
            DeviceTabAdapterController deviceTabAdapterController2 = null;
            if (deviceTabAdapterController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controller");
                deviceTabAdapterController = null;
            }
            final k61<?> k61VarH = deviceTabAdapterController.H(childAdapterPosition);
            if (k61VarH == null) {
                gp4.b(NewDeviceFragment.this.TAG, NewDeviceFragment.this.hashCode() + " getViewBeanByPosition " + childAdapterPosition + " is null");
                return;
            }
            Rect rectP = k61VarH.P();
            int iR = k61VarH.r();
            gp4.a(NewDeviceFragment.this.TAG, NewDeviceFragment.this.hashCode() + " getItemOffsets type:" + iR + " margins:" + rectP);
            if ((k61VarH instanceof rb1) || (k61VarH instanceof DeviceWatchFaceItem)) {
                DeviceTabAdapterController deviceTabAdapterController3 = NewDeviceFragment.this.controller;
                if (deviceTabAdapterController3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("controller");
                    deviceTabAdapterController3 = null;
                }
                if (deviceTabAdapterController3.u(iR, new Function1() { // from class: com.oplus.aiunit.vision.dsc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(NewDeviceFragment.AnonymousClass2.b(k61VarH, (ow7) obj));
                    }
                })) {
                    i = this.dp12;
                } else {
                    DeviceTabAdapterController deviceTabAdapterController4 = NewDeviceFragment.this.controller;
                    if (deviceTabAdapterController4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("controller");
                        deviceTabAdapterController4 = null;
                    }
                    i = deviceTabAdapterController4.P(iR) ? this.dp32 : 0;
                }
                rectP.bottom = i;
            }
            DeviceTabAdapterController deviceTabAdapterController5 = NewDeviceFragment.this.controller;
            if (deviceTabAdapterController5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controller");
            } else {
                deviceTabAdapterController2 = deviceTabAdapterController5;
            }
            if (deviceTabAdapterController2.N(iR)) {
                rectP.top = this.dp10;
            }
            outRect.set(rectP);
        }
    }

    private final void I0() {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.bsc
            @Override // java.lang.Runnable
            public final void run() {
                NewDeviceFragment.L0(this.i);
            }
        });
    }

    public static final void L0(NewDeviceFragment newDeviceFragment) {
        Object objM4889constructorimpl;
        c cVar = newDeviceFragment.new c();
        try {
            Result.Companion companion = Result.INSTANCE;
            LocalBroadcastManager.getInstance(newDeviceFragment.requireContext()).registerReceiver(cVar, new IntentFilter("pair_success_action"));
            newDeviceFragment.mRequestRefreshListReceiver = cVar;
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b(newDeviceFragment.TAG, "registerReceiver fail " + thM4892exceptionOrNullimpl.getMessage());
        }
        d dVar = newDeviceFragment.new d();
        newDeviceFragment.mPushListener = dVar;
        lo4.businessApi.n(dVar);
    }

    private final void M0(View root) {
        View viewG0 = g0(R$id.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewG0;
        this.mToolbar = cOUIToolbar;
        COUIToolbar cOUIToolbar2 = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolbar");
            cOUIToolbar = null;
        }
        cOUIToolbar.clearMenu();
        COUIToolbar cOUIToolbar3 = this.mToolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolbar");
            cOUIToolbar3 = null;
        }
        cOUIToolbar3.inflateMenu(R$menu.device_menu);
        R0();
        COUIToolbar cOUIToolbar4 = this.mToolbar;
        if (cOUIToolbar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolbar");
        } else {
            cOUIToolbar2 = cOUIToolbar4;
        }
        cOUIToolbar2.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.zrc
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return NewDeviceFragment.P0(this.a, menuItem);
            }
        });
    }

    public static final boolean P0(NewDeviceFragment newDeviceFragment, MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != com.heytap.health.device_settings.impl.R$id.device_add) {
            return false;
        }
        newDeviceFragment.a1();
        return true;
    }

    public static final boolean S0(NewDeviceFragment newDeviceFragment, DevicePageLayout devicePageLayout) {
        newDeviceFragment.initData();
        return true;
    }

    public static final Unit T0(NewDeviceFragment newDeviceFragment) {
        DeviceStatus deviceStatus;
        gp4.d(newDeviceFragment.TAG, newDeviceFragment.hashCode() + " refresh");
        newDeviceFragment.alreadyGetData = true;
        newDeviceFragment.Z0();
        DeviceStatus deviceStatus2 = newDeviceFragment.currDeviceStatus;
        DeviceTabAdapterController deviceTabAdapterController = newDeviceFragment.controller;
        if (deviceTabAdapterController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
            deviceTabAdapterController = null;
        }
        d61<?> d61VarG = deviceTabAdapterController.g();
        if (d61VarG == null || !d61VarG.e()) {
            newDeviceFragment.currDeviceStatus = null;
            newDeviceFragment.c1("");
        } else {
            UserDeviceInfo userDeviceInfoC = d61VarG.a().c();
            String mac = userDeviceInfoC.getMac();
            Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
            String model = userDeviceInfoC.getModel();
            Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
            newDeviceFragment.currDeviceStatus = new DeviceStatus(mac, model, userDeviceInfoC.getConnectionState(), userDeviceInfoC.isCurrTerminal(), userDeviceInfoC.isSecondary());
            newDeviceFragment.c1(userDeviceInfoC.getDeviceName());
        }
        DeviceStatus deviceStatus3 = newDeviceFragment.currDeviceStatus;
        if ((deviceStatus3 == null || !Intrinsics.areEqual(deviceStatus2, deviceStatus3)) && (deviceStatus = newDeviceFragment.currDeviceStatus) != null && UserDeviceInfo.isConnected(deviceStatus.getConnectState())) {
            np4 np4Var = lo4.deviceMultiple.messageApi;
            tq5.a aVar = tq5.a.c;
            String mac2 = deviceStatus.getMac();
            MessageEvent messageEventL = d5c.L();
            Intrinsics.checkNotNullExpressionValue(messageEventL, "getOobeStatus(...)");
            np4Var.n(aVar, mac2, messageEventL);
        }
        return Unit.INSTANCE;
    }

    public static final void W0(NewDeviceFragment newDeviceFragment) {
        Object objM4889constructorimpl;
        c cVar = newDeviceFragment.mRequestRefreshListReceiver;
        if (cVar != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                LocalBroadcastManager.getInstance(newDeviceFragment.requireContext()).unregisterReceiver(cVar);
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                gp4.b(newDeviceFragment.TAG, "unregisterReceiver fail " + thM4892exceptionOrNullimpl.getMessage());
            }
        }
        d dVar = newDeviceFragment.mPushListener;
        if (dVar != null) {
            lo4.businessApi.m(dVar);
        }
    }

    private final void Z0() {
        DevicePageLayout devicePageLayout = this.mDevicePageLayout;
        if (devicePageLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDevicePageLayout");
            devicePageLayout = null;
        }
        devicePageLayout.setCurrentPageType(DevicePageType.NORMAL);
    }

    public final void A0(h3o updateType) {
        DeviceTabAdapterController deviceTabAdapterController = this.controller;
        if (deviceTabAdapterController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
            deviceTabAdapterController = null;
        }
        Iterator<T> it = deviceTabAdapterController.L0().iterator();
        while (it.hasNext()) {
            d61 d61Var = (d61) it.next();
            if (d61Var.e()) {
                F0(d61Var.a().c());
            }
        }
        U0(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        b1(CollectionsKt.emptyList(), CollectionsKt.emptyList(), updateType);
    }

    public final void B0() {
        this.isResume = false;
        DeviceTabAdapterController deviceTabAdapterController = this.controller;
        if (deviceTabAdapterController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
            deviceTabAdapterController = null;
        }
        deviceTabAdapterController.S();
    }

    public final void D0() {
        this.isResume = true;
        DeviceTabAdapterController deviceTabAdapterController = this.controller;
        if (deviceTabAdapterController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
            deviceTabAdapterController = null;
        }
        deviceTabAdapterController.T();
        H0(RequestDeviceListHelper.c.C0339c.a);
    }

    public final void F0(UserDeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return;
        }
        gp4.a(this.TAG, hashCode() + "  start disconnect device " + deviceInfo.getMac());
        lo4.managerApi.disconnectDeviceByMac(new DMPairParams(deviceInfo.getMac(), deviceInfo.getModel(), "clean all device and Disconnect", 0, null, null, null, 120, null));
    }

    public final void G0() {
        H0(RequestDeviceListHelper.c.a.a);
    }

    public final void H0(@NotNull RequestDeviceListHelper.c requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        if (iln.d()) {
            gp4.d(this.TAG, hashCode() + " getUserDeviceList tourist mode, return");
            U0(new LinkedList(), new LinkedList());
            return;
        }
        boolean z = getView() == null;
        gp4.d(this.TAG, hashCode() + " getUserDeviceListByType:" + requestType + " viewIsNull:" + z);
        if (z) {
            gp4.b(this.TAG, "");
            return;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        RequestDeviceListHelper.d(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), requestType, new NewDeviceFragment$getUserDeviceListByType$1(this));
    }

    public final void Q0() {
        this.toolbarScrollListener = new RecyclerView.OnScrollListener() { // from class: com.heytap.health.device.tab.NewDeviceFragment$initToolbarScrollListener$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                this.a.e1();
            }
        };
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        RecyclerView.OnScrollListener onScrollListener = this.toolbarScrollListener;
        Intrinsics.checkNotNull(onScrollListener);
        recyclerView.addOnScrollListener(onScrollListener);
    }

    public final void R0() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.startFadeInPx = oth.a(contextRequireContext, this.startFadeInDp);
        this.endFadeInPx = oth.a(contextRequireContext, this.endFadeInDp);
        COUIToolbar cOUIToolbar = this.mToolbar;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolbar");
            cOUIToolbar = null;
        }
        View titleView = cOUIToolbar.getTitleView();
        if (titleView != null) {
            titleView.setAlpha(0.0f);
        }
    }

    public final void U0(@NotNull List<? extends UserDeviceInfo> resultList, @NotNull List<kxl> curVersionSupportedModels) {
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        Intrinsics.checkNotNullParameter(curVersionSupportedModels, "curVersionSupportedModels");
        DeviceTabAdapterController deviceTabAdapterController = this.controller;
        if (deviceTabAdapterController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
            deviceTabAdapterController = null;
        }
        deviceTabAdapterController.f1(resultList, curVersionSupportedModels, "fragment refresh");
    }

    public final void V0() {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.asc
            @Override // java.lang.Runnable
            public final void run() {
                NewDeviceFragment.W0(this.i);
            }
        });
    }

    public final void X0() {
        RecyclerView.OnScrollListener onScrollListener = this.toolbarScrollListener;
        if (onScrollListener != null) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView = null;
            }
            recyclerView.removeOnScrollListener(onScrollListener);
            this.toolbarScrollListener = null;
        }
    }

    public final void a1() {
        vzd vzdVar = vzd.a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        vzdVar.H(contextRequireContext);
    }

    public final void b1(@NotNull List<? extends UserDeviceInfo> deviceList, @NotNull List<kxl> curVersionSupportedModels, @NotNull h3o updateType) {
        Object next;
        Intrinsics.checkNotNullParameter(deviceList, "deviceList");
        Intrinsics.checkNotNullParameter(curVersionSupportedModels, "curVersionSupportedModels");
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        for (UserDeviceInfo userDeviceInfo : deviceList) {
            String mac = userDeviceInfo.getMac();
            if (mac != null) {
                if (userDeviceInfo.isCurrTerminal()) {
                    Iterator<T> it = curVersionSupportedModels.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((kxl) next).getModel(), userDeviceInfo.getModel())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next == null) {
                        lo4.managerApi.setInterceptDevice(mac, true, "updateListToTryService curr device not support");
                    }
                } else {
                    lo4.managerApi.setInterceptDevice(mac, true, "updateListToTryService check terminal");
                }
            }
        }
        lo4.managerApi.updateDeviceInfos(deviceList, "updateListToTryService");
    }

    public final void c1(String deviceName) {
        COUIToolbar cOUIToolbar = null;
        if (TextUtils.isEmpty(deviceName)) {
            COUIToolbar cOUIToolbar2 = this.mToolbar;
            if (cOUIToolbar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mToolbar");
            } else {
                cOUIToolbar = cOUIToolbar2;
            }
            cOUIToolbar.setTitle("");
            return;
        }
        COUIToolbar cOUIToolbar3 = this.mToolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolbar");
        } else {
            cOUIToolbar = cOUIToolbar3;
        }
        cOUIToolbar.setTitle(deviceName);
    }

    public final void e1() {
        float fCoerceIn;
        RecyclerView recyclerView = this.mRecyclerView;
        COUIToolbar cOUIToolbar = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        if (linearLayoutManager.findFirstVisibleItemPosition() > 0) {
            COUIToolbar cOUIToolbar2 = this.mToolbar;
            if (cOUIToolbar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mToolbar");
            } else {
                cOUIToolbar = cOUIToolbar2;
            }
            View titleView = cOUIToolbar.getTitleView();
            if (titleView != null) {
                titleView.setAlpha(1.0f);
                return;
            }
            return;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(0);
        if (viewFindViewByPosition == null) {
            COUIToolbar cOUIToolbar3 = this.mToolbar;
            if (cOUIToolbar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mToolbar");
            } else {
                cOUIToolbar = cOUIToolbar3;
            }
            View titleView2 = cOUIToolbar.getTitleView();
            if (titleView2 != null) {
                titleView2.setAlpha(0.0f);
                return;
            }
            return;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(-viewFindViewByPosition.getTop(), 0);
        if (iCoerceAtLeast < this.startFadeInPx) {
            fCoerceIn = 0.0f;
        } else {
            fCoerceIn = iCoerceAtLeast < this.endFadeInPx ? RangesKt.coerceIn((iCoerceAtLeast - r2) / (r6 - r2), 0.0f, 1.0f) : 1.0f;
        }
        COUIToolbar cOUIToolbar4 = this.mToolbar;
        if (cOUIToolbar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToolbar");
        } else {
            cOUIToolbar = cOUIToolbar4;
        }
        View titleView3 = cOUIToolbar.getTitleView();
        if (titleView3 != null) {
            titleView3.setAlpha(RangesKt.coerceIn(fCoerceIn, 0.0f, 1.0f));
        }
    }

    public final void f1() {
        DeviceTabAdapterController deviceTabAdapterController;
        Bundle arguments = getArguments();
        gp4.a(this.TAG, hashCode() + "  updateViewAferOobeOrUnbind(),bundle = " + arguments);
        if (arguments != null) {
            String string = arguments.getString("unbinded_node_id", "");
            boolean z = arguments.getBoolean("from_oobe", false);
            String string2 = arguments.getString("currentMac", "");
            if (!TextUtils.isEmpty(string2) && (deviceTabAdapterController = this.controller) != null) {
                if (deviceTabAdapterController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("controller");
                    deviceTabAdapterController = null;
                }
                Intrinsics.checkNotNull(string2);
                deviceTabAdapterController.e1(string2);
            }
            if (z) {
                gp4.a(this.TAG, hashCode() + "  from OOBE, then start request device list again");
                g5d.l(false);
                G0();
                gp4.d(this.TAG, hashCode() + " [updateViewAferOobeOrUnbind] --> getWatchFacePreview()");
                ayo.e(true);
                DeviceTabAdapterController deviceTabAdapterController2 = this.controller;
                if (deviceTabAdapterController2 != null) {
                    if (deviceTabAdapterController2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("controller");
                        deviceTabAdapterController2 = null;
                    }
                    deviceTabAdapterController2.o(0);
                }
            }
            if (!TextUtils.isEmpty(string)) {
                y0();
                iin.e(getString(R$string.device_settings_unbind_device_success_new));
                DeviceTabAdapterController deviceTabAdapterController3 = this.controller;
                if (deviceTabAdapterController3 != null) {
                    if (deviceTabAdapterController3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("controller");
                        deviceTabAdapterController3 = null;
                    }
                    Intrinsics.checkNotNull(string);
                    deviceTabAdapterController3.D0(string);
                }
                lo4.managerApi.deleteDeviceByMac(string);
            }
        }
        setArguments(null);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R$layout.device_settings_fragment_device;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        G0();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View root) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(root, "root");
        M0(root);
        View viewG0 = g0(com.heytap.health.device_settings.impl.R$id.rv_me);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewG0;
        this.mRecyclerView = recyclerView2;
        DeviceTabAdapterController deviceTabAdapterController = null;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setClipToPadding(false);
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView3 = null;
        }
        rlo.d(this, recyclerView3);
        View viewG02 = g0(com.heytap.health.device_settings.impl.R$id.dpl_layout);
        Intrinsics.checkNotNullExpressionValue(viewG02, "findViewById(...)");
        DevicePageLayout devicePageLayout = (DevicePageLayout) viewG02;
        this.mDevicePageLayout = devicePageLayout;
        if (devicePageLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDevicePageLayout");
            devicePageLayout = null;
        }
        devicePageLayout.setOnRetryListener(new hgd() { // from class: com.oplus.aiunit.vision.xrc
            @Override // com.oplus.aiunit.vision.hgd
            public final boolean e3(DevicePageLayout devicePageLayout2) {
                return NewDeviceFragment.S0(this.i, devicePageLayout2);
            }
        });
        RecyclerView recyclerView4 = this.mRecyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView4 = null;
        }
        recyclerView4.addItemDecoration(new AnonymousClass2());
        RecyclerView recyclerView5 = this.mRecyclerView;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView5 = null;
        }
        RecyclerView.ItemAnimator itemAnimator = recyclerView5.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setRemoveDuration(0L);
            if (itemAnimator instanceof SimpleItemAnimator) {
                ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            }
        } else {
            gp4.a(this.TAG, hashCode() + " itemAnimator is null");
        }
        RecyclerView recyclerView6 = this.mRecyclerView;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView6 = null;
        }
        recyclerView6.setLayoutManager(new LinearLayoutManager(getContext()));
        DeviceTabAdapter deviceTabAdapter = new DeviceTabAdapter(this.TAG, this.dataList);
        RecyclerView recyclerView7 = this.mRecyclerView;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView7 = null;
        }
        recyclerView7.setAdapter(deviceTabAdapter);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        List<k61<?>> list = this.dataList;
        RecyclerView recyclerView8 = this.mRecyclerView;
        if (recyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        } else {
            recyclerView = recyclerView8;
        }
        DeviceTabAdapterController deviceTabAdapterController2 = new DeviceTabAdapterController(contextRequireContext, fragmentActivityRequireActivity, list, deviceTabAdapter, recyclerView);
        this.controller = deviceTabAdapterController2;
        deviceTabAdapterController2.I();
        DeviceTabAdapterController deviceTabAdapterController3 = this.controller;
        if (deviceTabAdapterController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
        } else {
            deviceTabAdapterController = deviceTabAdapterController3;
        }
        deviceTabAdapterController.d0(new Function0() { // from class: com.oplus.aiunit.vision.yrc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NewDeviceFragment.T0(this.i);
            }
        });
        I0();
        Q0();
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, com.heytap.health.base.base.BaseFragment
    public void j0(boolean visible) {
        super.j0(visible);
        gp4.a(this.TAG, hashCode() + " onVisibleChange " + visible);
        if (this.controller == null) {
            return;
        }
        if (visible) {
            D0();
        } else {
            B0();
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void k0() {
        super.k0();
        f1();
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        gp4.a(this.TAG, hashCode() + " onCreateView");
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        gp4.a(this.TAG, hashCode() + " onDestroy");
        g5d.l(false);
        V0();
        X0();
        DeviceTabAdapterController deviceTabAdapterController = this.controller;
        DeviceTabAdapterController deviceTabAdapterController2 = null;
        if (deviceTabAdapterController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
            deviceTabAdapterController = null;
        }
        deviceTabAdapterController.d0(null);
        DeviceTabAdapterController deviceTabAdapterController3 = this.controller;
        if (deviceTabAdapterController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
            deviceTabAdapterController3 = null;
        }
        deviceTabAdapterController3.R();
        DeviceTabAdapterController deviceTabAdapterController4 = this.controller;
        if (deviceTabAdapterController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
        } else {
            deviceTabAdapterController2 = deviceTabAdapterController4;
        }
        deviceTabAdapterController2.b0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        gp4.a(this.TAG, hashCode() + " onpause " + isHidden() + " " + isVisible());
        if (isVisible()) {
            B0();
        }
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        gp4.a(this.TAG, hashCode() + " onResume " + isHidden() + " " + isVisible());
        if (this.controller != null && isVisible()) {
            D0();
        }
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.controller != null) {
            f1();
        }
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        gp4.a(this.TAG, hashCode() + " onViewCreated");
    }

    public final void y0() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), fw8.a.e(), null, new NewDeviceFragment$checkGmsCacheDevices$1(this, null), 2, null);
    }
}
