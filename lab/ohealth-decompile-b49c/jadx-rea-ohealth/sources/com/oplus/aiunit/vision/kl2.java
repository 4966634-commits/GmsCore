package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.calendar.aidl.ICalendarSync;
import com.heytap.health.watch.calendar.bean.CalendarBean;
import com.heytap.health.watch.calendar.proto.Proto;
import com.heytap.health.watch.calendar.service.CalendarApi;
import com.oplus.aiunit.vision.an2;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001NB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u001d\u0010 \u001a\u00020\u00052\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J%\u0010&\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0$H\u0002¢\u0006\u0004\b&\u0010'J5\u0010,\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0$2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J!\u00101\u001a\u0004\u0018\u0001002\u0006\u0010.\u001a\u00020\"2\u0006\u0010/\u001a\u00020*H\u0002¢\u0006\u0004\b1\u00102J)\u00107\u001a\u00020\u00052\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020(2\b\u00106\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020:2\u0006\u00109\u001a\u00020(H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020:2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00052\u0006\u0010A\u001a\u00020(H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0005H\u0016¢\u0006\u0004\bD\u0010\u0004J\u000f\u0010E\u001a\u00020\u0005H\u0016¢\u0006\u0004\bE\u0010\u0004J\u000f\u0010F\u001a\u00020\u0005H\u0016¢\u0006\u0004\bF\u0010\u0004J\u000f\u0010G\u001a\u00020\u0005H\u0016¢\u0006\u0004\bG\u0010\u0004J\u000f\u0010H\u001a\u00020\u0005H\u0016¢\u0006\u0004\bH\u0010\u0004J\u001f\u0010L\u001a\u00020\u00052\u0006\u0010I\u001a\u00020(2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020:H\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0005H\u0016¢\u0006\u0004\bP\u0010\u0004R\u0016\u0010S\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001b\u0010Y\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001b\u0010]\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010V\u001a\u0004\b[\u0010\\R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00070^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010_R\u001b\u0010d\u001a\u00020a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010V\u001a\u0004\bb\u0010cR\u001b\u0010h\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010V\u001a\u0004\bf\u0010g¨\u0006i"}, d2 = {"Lcom/oplus/aiunit/vision/kl2;", "Landroid/os/Handler$Callback;", "Lcom/oplus/aiunit/vision/pp9;", "<init>", "()V", "", "G", "Lcom/heytap/health/watch/calendar/proto/Proto$CalendarInfo;", "calendarInfo", UserInfo.SEX_FEMALE, "(Lcom/heytap/health/watch/calendar/proto/Proto$CalendarInfo;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/watch/calendar/proto/Proto$CommandSyncInfo;", "syncInfo", "C", "(Lcom/heytap/health/watch/calendar/proto/Proto$CommandSyncInfo;)V", "B", "Lcom/heytap/health/watch/calendar/proto/Proto$HolidayVersion;", "holidayVersion", ExifInterface.LONGITUDE_EAST, "(Lcom/heytap/health/watch/calendar/proto/Proto$HolidayVersion;)V", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watch/calendar/proto/Proto$CommandClearInfo;", "clearInfo", "D", "(Lcom/heytap/health/watch/calendar/proto/Proto$CommandClearInfo;)V", "I", "n", "J", "Ljava/util/ArrayList;", "Lcom/heytap/health/watch/calendar/bean/CalendarBean;", "syncList", TtmlNode.TAG_P, "(Ljava/util/ArrayList;)V", "Lcom/heytap/health/watch/calendar/proto/Proto$CalendarProtoBean;", "item", "", "responseList", "o", "(Lcom/heytap/health/watch/calendar/proto/Proto$CalendarProtoBean;Ljava/util/List;)V", "", "calendarName", "", "calendarColor", "u", "(Lcom/heytap/health/watch/calendar/proto/Proto$CalendarProtoBean;Ljava/util/List;Ljava/lang/String;I)V", "calendarProtoBean", "calendarId", "Landroid/net/Uri;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watch/calendar/proto/Proto$CalendarProtoBean;I)Landroid/net/Uri;", "Landroid/content/ContentValues;", "cv", "key", "value", "H", "(Landroid/content/ContentValues;Ljava/lang/String;Ljava/lang/String;)V", "macAddress", "", "v", "(Ljava/lang/String;)Z", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "handleMessage", "(Landroid/os/Message;)Z", IDeviceEvent.FLAG_MAC, "b", "(Ljava/lang/String;)V", "c", "g", "d", "f", "e", "nodeId", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "messageEvent", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "onDestroy", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "mSyncing", "Lcom/oplus/aiunit/vision/oy4;", "j", "Lkotlin/Lazy;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/oplus/aiunit/vision/oy4;", "mDataModel", "k", "q", "()I", "mCalendarId", "Ljava/util/LinkedList;", "Ljava/util/LinkedList;", "mPhoneSyncList", "Landroid/os/Handler;", "t", "()Landroid/os/Handler;", "mWorkHandler", "Landroid/content/ContentResolver;", "r", "()Landroid/content/ContentResolver;", "mContentResolver", "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalSyncNew.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalSyncNew.kt\ncom/heytap/health/watch/calendar/manager/CalSyncNew\n+ 2 CalHealthUtils.kt\ncom/heytap/health/watch/calendar/utils/CalHealthUtils\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,666:1\n379#2,6:667\n379#2,6:676\n387#2,6:684\n387#2,6:690\n387#2,6:696\n387#2,6:702\n1869#3:673\n1870#3:675\n1869#3,2:682\n1#4:674\n*S KotlinDebug\n*F\n+ 1 CalSyncNew.kt\ncom/heytap/health/watch/calendar/manager/CalSyncNew\n*L\n87#1:667,6\n182#1:676,6\n638#1:684,6\n642#1:690,6\n646#1:696,6\n650#1:702,6\n106#1:673\n106#1:675\n351#1:682,2\n*E\n"})
/* loaded from: classes2.dex */
public final class kl2 implements Handler.Callback, pp9 {

    /* renamed from: i, reason: from kotlin metadata */
    public boolean mSyncing;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy mDataModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gl2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return kl2.y();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy mCalendarId = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hl2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(kl2.w());
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final LinkedList<Proto.CalendarInfo> mPhoneSyncList = new LinkedList<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy mWorkHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.il2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return kl2.z(this.i);
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy mContentResolver = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jl2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return kl2.x();
        }
    });

    public static final int w() {
        el2 el2Var = el2.a;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        return el2Var.b(contextA);
    }

    public static final ContentResolver x() {
        return jf8.a().getContentResolver();
    }

    public static final oy4 y() {
        oy4 oy4Var = new oy4();
        oy4Var.h(jf8.a());
        return oy4Var;
    }

    public static final Handler z(kl2 kl2Var) {
        HandlerThread handlerThread = new HandlerThread("calendar_sync_thread");
        handlerThread.start();
        return new Handler(handlerThread.getLooper(), kl2Var);
    }

    public final void A() {
        f2b.c("CalHealth.CalSyncNew", "onPhoneRequestSync");
        if (lo4.managerApi.isStubModule()) {
            f2b.v("CalHealth.CalSyncNew", "onPhoneRequestSync isStubModule ignore");
            return;
        }
        if (a()) {
            f2b.g("CalHealth.CalSyncNew", "onPhoneRequestSync is syncing");
            return;
        }
        el2 el2Var = el2.a;
        if (!el2Var.h() || !el2Var.i()) {
            f2b.g("CalHealth.CalSyncNew", "onPhoneRequestSync no permission");
            return;
        }
        this.mSyncing = true;
        z5c.b().f(1);
        n();
        try {
            ICalendarSync iCalendarSyncB = CalendarApi.INSTANCE.b();
            if (iCalendarSyncB != null) {
                iCalendarSyncB.onAction(4);
            }
        } catch (RemoteException e) {
            f2b.g("CalHealth.CalUtils", "tryRemoteException " + e.getMessage());
        }
    }

    public final void B(Proto.CalendarInfo calendarInfo) {
        Object next;
        f2b.c("CalHealth.CalSyncNew", "onPhoneRequestWatchResponse calendarInfo " + calendarInfo);
        if (this.mPhoneSyncList.isEmpty()) {
            f2b.g("CalHealth.CalSyncNew", "onPhoneRequestWatchResponse phoneSyncList is empty");
            return;
        }
        Proto.CalendarInfo calendarInfoRemoveFirst = this.mPhoneSyncList.removeFirst();
        Intrinsics.checkNotNullExpressionValue(calendarInfoRemoveFirst, "removeFirst(...)");
        Proto.CalendarInfo calendarInfo2 = calendarInfoRemoveFirst;
        List<Proto.CalendarProtoBean> calendarBeanList = calendarInfo2.getCalendarBeanList();
        List<Proto.CalendarProtoBean> calendarBeanList2 = calendarInfo.getCalendarBeanList();
        f2b.o("CalHealth.CalSyncNew", "onPhoneSyncResponse send count " + this.mPhoneSyncList.size() + " end");
        for (Proto.CalendarProtoBean calendarProtoBean : calendarBeanList) {
            Intrinsics.checkNotNull(calendarBeanList2);
            Iterator<T> it = calendarBeanList2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (TextUtils.equals(calendarProtoBean.getPhoneEventId(), ((Proto.CalendarProtoBean) next).getPhoneEventId())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Proto.CalendarProtoBean calendarProtoBean2 = (Proto.CalendarProtoBean) next;
            el2 el2Var = el2.a;
            Intrinsics.checkNotNull(calendarProtoBean);
            CalendarBean calendarBeanM = el2Var.m(calendarProtoBean);
            if (calendarProtoBean2 != null) {
                calendarBeanM.setOperateTime(calendarInfo2.getRequestTime());
                calendarBeanM.setWatchEventId(calendarProtoBean2.getWatchEventId());
                if (ml0.n()) {
                    f2b.c("CalHealth.CalSyncNew", "onPhoneRequestWatchResponse watch sync success title is " + calendarProtoBean.getTitle() + " time is " + i55.a(calendarProtoBean.getStartTime(), "yyyy-MM-dd HH:mm"));
                } else {
                    f2b.o("CalHealth.CalSyncNew", "onPhoneRequestWatchResponse watch sync success id is " + calendarProtoBean.getPhoneEventId() + " watch_id is " + calendarProtoBean.getWatchEventId());
                }
                calendarBeanM.setOperateStatus(1);
                int operateType = calendarProtoBean.getOperateType();
                if (operateType == 1) {
                    s().i(calendarBeanM);
                } else if (operateType == 2) {
                    s().j(calendarBeanM);
                } else if (operateType == 3) {
                    s().b(calendarBeanM);
                }
            } else if (ml0.n()) {
                f2b.c("CalHealth.CalSyncNew", "onPhoneRequestWatchResponse watch sync fail title is " + calendarProtoBean.getTitle() + " time is " + i55.a(calendarProtoBean.getStartTime(), "yyyy-MM-dd HH:mm"));
            } else {
                f2b.g("CalHealth.CalSyncNew", "onPhoneRequestWatchResponse watch sync fail id is " + calendarProtoBean.getPhoneEventId());
            }
        }
        J();
    }

    public final void C(Proto.CommandSyncInfo syncInfo) {
        f2b.c("CalHealth.CalSyncNew", "onWatchRequestSync syncInfo " + syncInfo);
        I();
        f2b.o("CalHealth.CalSyncNew", "onPhoneSyncCheckResponse syncFlag " + syncInfo.getSyncFlag());
        int syncFlag = syncInfo.getSyncFlag();
        if (syncFlag != 0) {
            if (syncFlag == 1) {
                this.mPhoneSyncList.clear();
                ArrayList<CalendarBean> arrayListF = s().f();
                ArrayList<CalendarBean> arrayListG = s().g();
                if (arrayListF == null || arrayListG == null) {
                    f2b.g("CalHealth.CalSyncNew", "local or remote is null.");
                    return;
                }
                Map<Integer, CalendarBean> mapD = s().d(arrayListF);
                Map<Integer, CalendarBean> mapD2 = s().d(arrayListG);
                oy4 oy4VarS = s();
                Intrinsics.checkNotNull(mapD, "null cannot be cast to non-null type java.util.HashMap<kotlin.Int, com.heytap.health.watch.calendar.bean.CalendarBean>");
                Intrinsics.checkNotNull(mapD2, "null cannot be cast to non-null type java.util.HashMap<kotlin.Int, com.heytap.health.watch.calendar.bean.CalendarBean>");
                ArrayList<CalendarBean> arrayListE = oy4VarS.e((HashMap) mapD, (HashMap) mapD2);
                if (arrayListE == null || arrayListE.isEmpty()) {
                    f2b.o("CalHealth.CalSyncNew", "onPhoneSyncCheckResponse  syncList is empty");
                    this.mSyncing = false;
                    z5c.b().e();
                    CalendarApi.INSTANCE.f();
                    return;
                }
                f2b.o("CalHealth.CalSyncNew", "onPhoneSyncCheckResponse  syncList size " + arrayListE.size());
                p(arrayListE);
                J();
                return;
            }
            if (syncFlag != 2 && syncFlag != 3) {
                return;
            }
        }
        this.mSyncing = false;
        this.mPhoneSyncList.clear();
        CalendarApi.INSTANCE.d(syncInfo.getSyncFlag());
    }

    public final void D(Proto.CommandClearInfo clearInfo) {
        f2b.c("CalHealth.CalSyncNew", "onWatchClearResponse clearInfo " + clearInfo);
        I();
        if (!clearInfo.getClearFlag()) {
            CalendarApi.INSTANCE.d(clearInfo.getSyncFlag());
        } else {
            s().a();
            A();
        }
    }

    public final void E(Proto.HolidayVersion holidayVersion) {
        f2b.o("CalHealth.CalSyncNew", "onWatchRequestHolidayVersion " + holidayVersion);
    }

    public final void F(Proto.CalendarInfo calendarInfo) throws NumberFormatException {
        CalendarBean calendarBean;
        Object next;
        f2b.c("CalHealth.CalSyncNew", "onWatchRequestSync calendarInfo " + calendarInfo);
        I();
        f2b.o("CalHealth.CalSyncNew", "onWatchRequestSync syncFlag " + calendarInfo.getSyncFlag());
        int syncFlag = calendarInfo.getSyncFlag();
        if (syncFlag == 0) {
            this.mSyncing = false;
            A();
            return;
        }
        if (syncFlag != 1) {
            if (syncFlag == 2 || syncFlag == 3) {
                this.mSyncing = false;
                this.mPhoneSyncList.clear();
                CalendarApi.INSTANCE.d(calendarInfo.getSyncFlag());
                return;
            }
            return;
        }
        Pair pairE = el2.e(q(), null, 2, null);
        String str = (String) pairE.component1();
        int iIntValue = ((Number) pairE.component2()).intValue();
        ArrayList<CalendarBean> arrayListF = s().f();
        Integer numValueOf = arrayListF != null ? Integer.valueOf(arrayListF.size()) : null;
        f2b.o("CalHealth.CalSyncNew", "onWatchRequestSync\nlocalData size = " + numValueOf + " \nwatchsize = " + calendarInfo.getCalendarBeanList().size());
        List<Proto.CalendarProtoBean> arrayList = new ArrayList<>();
        List<Proto.CalendarProtoBean> calendarBeanList = calendarInfo.getCalendarBeanList();
        Intrinsics.checkNotNullExpressionValue(calendarBeanList, "getCalendarBeanList(...)");
        for (Proto.CalendarProtoBean calendarProtoBean : calendarBeanList) {
            f2b.o("CalHealth.CalSyncNew", "onWatchRequestSync watchItem: watchEventId " + calendarProtoBean.getWatchEventId() + " \nphoneEventId " + calendarProtoBean.getPhoneEventId() + " \noperateType " + calendarProtoBean.getOperateType());
            el2 el2Var = el2.a;
            if (!el2Var.h() || !el2Var.i()) {
                f2b.g("CalHealth.CalSyncNew", "onWatchRequestSync error no permission");
                return;
            }
            if (calendarProtoBean.getOperateType() == 3) {
                Intrinsics.checkNotNull(calendarProtoBean);
                o(calendarProtoBean, arrayList);
            } else {
                if (arrayListF != null) {
                    Iterator<T> it = arrayListF.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((CalendarBean) next).getWatchEventId() == calendarProtoBean.getWatchEventId()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    calendarBean = (CalendarBean) next;
                } else {
                    calendarBean = null;
                }
                f2b.o("CalHealth.CalSyncNew", "onWatchRequestSync localItem watchEventId " + (calendarBean != null ? Integer.valueOf(calendarBean.getWatchEventId()) : null));
                if (calendarBean != null) {
                    Proto.CalendarProtoBean calendarProtoBeanBuild = Proto.CalendarProtoBean.newBuilder().setOperateType(1).setPhoneEventId(calendarBean.getPhoneEventId()).setDataType(calendarProtoBean.getDataType()).setWatchEventId(calendarProtoBean.getWatchEventId()).setCalendarId(q()).setCalendarName(str).setCalendarColor(iIntValue).build();
                    Intrinsics.checkNotNullExpressionValue(calendarProtoBeanBuild, "build(...)");
                    arrayList.add(calendarProtoBeanBuild);
                } else {
                    Intrinsics.checkNotNull(calendarProtoBean);
                    u(calendarProtoBean, arrayList, str, iIntValue);
                }
            }
        }
        z5c.b().c(Proto.CalendarInfo.newBuilder().setSyncFlag(1).setCommandId(25).addAllCalendarBean(arrayList).setRequestTime(System.currentTimeMillis()).build());
        n();
    }

    public final void G() {
        el2 el2Var = el2.a;
        if (!el2Var.h() || !el2Var.i()) {
            f2b.g("CalHealth.CalSyncNew", "onWatchRequestSync no permission");
            z5c.b().i(0);
            return;
        }
        if (a()) {
            f2b.g("CalHealth.CalSyncNew", "onWatchRequestSync is syncing");
            z5c.b().i(0);
            return;
        }
        this.mSyncing = true;
        z5c.b().i(1);
        n();
        try {
            ICalendarSync iCalendarSyncB = CalendarApi.INSTANCE.b();
            if (iCalendarSyncB != null) {
                iCalendarSyncB.onAction(4);
            }
        } catch (RemoteException e) {
            f2b.g("CalHealth.CalUtils", "tryRemoteException " + e.getMessage());
        }
    }

    public final void H(ContentValues cv, String key, String value) {
        try {
            if (TextUtils.isEmpty(value)) {
                return;
            }
            if (Intrinsics.areEqual(value, AbstractJsonLexerKt.NULL)) {
                cv.put(key, (String) null);
            } else {
                cv.put(key, value);
            }
        } catch (IllegalArgumentException e) {
            f2b.g("CalHealth.CalSyncNew", "putStringContentValues " + e.getMessage());
        }
    }

    public final void I() {
        f2b.o("CalHealth.CalSyncNew", "removeCommandTimeout");
        t().removeMessages(1);
    }

    public final void J() {
        if (this.mPhoneSyncList.isEmpty()) {
            f2b.o("CalHealth.CalSyncNew", "trySendDataToWatch send finish");
            this.mSyncing = false;
            z5c.b().e();
            I();
            CalendarApi.INSTANCE.f();
            return;
        }
        Proto.CalendarInfo calendarInfo = (Proto.CalendarInfo) CollectionsKt.first((List) this.mPhoneSyncList);
        z5c.b().c(Proto.CalendarInfo.newBuilder().setSyncFlag(1).setCommandId(27).addAllCalendarBean(calendarInfo.getCalendarBeanList()).setRequestTime(System.currentTimeMillis()).build());
        n();
        f2b.o("CalHealth.CalSyncNew", "onPhoneSyncResponse send count " + this.mPhoneSyncList.size() + " start pack size " + calendarInfo.getSerializedSize());
    }

    @Override // com.oplus.aiunit.vision.pp9
    public boolean a() {
        if (this.mSyncing && !t().hasMessages(1)) {
            f2b.g("CalHealth.CalSyncNew", "isSyncing in wrong sync state just reset");
            this.mSyncing = false;
        }
        return this.mSyncing;
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void b(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        if (!v(mac)) {
            A();
            return;
        }
        f2b.o("CalHealth.CalSyncNew", "onConnect device switched, clear and full resync");
        xmh.d(mac, 0L);
        s().a();
        m();
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void c() {
        this.mSyncing = false;
        this.mPhoneSyncList.clear();
        I();
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void d() {
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void e() {
        m();
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void f() {
        el2 el2Var = el2.a;
        if (!el2Var.h() || !el2Var.i()) {
            f2b.o("CalHealth.CalSyncNew", "onPermissionGranted ignore");
        } else {
            xmh.d(lo4.managerApi.getCurrActiveMac(), 0L);
            m();
        }
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void g() {
        A();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NotNull Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what != 1) {
            return false;
        }
        this.mSyncing = false;
        this.mPhoneSyncList.clear();
        f2b.g("CalHealth.CalSyncNew", "SYNC_TIMEOUT_WHAT");
        CalendarApi.Companion.e(CalendarApi.INSTANCE, 0, 1, null);
        return true;
    }

    public final Uri l(Proto.CalendarProtoBean calendarProtoBean, int calendarId) {
        f2b.o("CalHealth.CalSyncNew", "addCalendarEvent begin");
        an2 an2VarK = new an2.a().l(calendarProtoBean.getDescription()).m(calendarProtoBean.getDuration()).n(String.valueOf(calendarProtoBean.getEndTime())).o(calendarProtoBean.getLocation()).p(calendarProtoBean.getRepeatType()).q(String.valueOf(calendarProtoBean.getStartTime())).r(calendarProtoBean.getTitle()).k();
        an2VarK.a().put("allDay", Integer.valueOf(calendarProtoBean.getAllDay()));
        an2VarK.a().put("hasAlarm", Integer.valueOf(calendarProtoBean.getHasAlarm()));
        an2VarK.a().put("eventStatus", Integer.valueOf(calendarProtoBean.getEventStatus()));
        ContentValues contentValuesA = an2VarK.a();
        Intrinsics.checkNotNullExpressionValue(contentValuesA, "getContentValues(...)");
        H(contentValuesA, "rdate", calendarProtoBean.getRDate());
        ContentValues contentValuesA2 = an2VarK.a();
        Intrinsics.checkNotNullExpressionValue(contentValuesA2, "getContentValues(...)");
        H(contentValuesA2, "exrule", calendarProtoBean.getExRule());
        ContentValues contentValuesA3 = an2VarK.a();
        Intrinsics.checkNotNullExpressionValue(contentValuesA3, "getContentValues(...)");
        H(contentValuesA3, "exdate", calendarProtoBean.getExDate());
        ContentValues contentValuesA4 = an2VarK.a();
        Intrinsics.checkNotNullExpressionValue(contentValuesA4, "getContentValues(...)");
        H(contentValuesA4, "original_id", calendarProtoBean.getOriginalId());
        ContentValues contentValuesA5 = an2VarK.a();
        Intrinsics.checkNotNullExpressionValue(contentValuesA5, "getContentValues(...)");
        H(contentValuesA5, "originalInstanceTime", calendarProtoBean.getOriginalInstanceTime());
        ContentValues contentValuesA6 = an2VarK.a();
        Intrinsics.checkNotNullExpressionValue(contentValuesA6, "getContentValues(...)");
        H(contentValuesA6, "originalAllDay", calendarProtoBean.getOriginalAllDay());
        an2VarK.a().put("calendar_id", Integer.valueOf(calendarId));
        an2VarK.a().put("eventTimezone", TimeZone.getDefault().getID());
        f2b.o("CalHealth.CalSyncNew", "addCalendarEvent event contentValues:" + an2VarK.a());
        String strG = el2.a.g();
        String str = "content://" + strG + "/events";
        String str2 = "content://" + strG + "/reminders";
        Uri uriInsert = r().insert(Uri.parse(str), an2VarK.a());
        if (uriInsert == null) {
            f2b.g("CalHealth.CalSyncNew", "addCalendarEvent insert uri is null");
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("event_id", Long.valueOf(ContentUris.parseId(uriInsert)));
        contentValues.put("minutes", Integer.valueOf(calendarProtoBean.getMinute()));
        contentValues.put(HttpHeaders.METHOD, Integer.valueOf(calendarProtoBean.getReminderMethod()));
        f2b.o("CalHealth.CalSyncNew", "addCalendarEvent reminder contentValues:" + contentValues);
        Uri uriInsert2 = jf8.a().getContentResolver().insert(Uri.parse(str2), contentValues);
        if (uriInsert2 == null) {
            f2b.g("CalHealth.CalSyncNew", "addCalendarEvent reminder uri is null");
            return null;
        }
        f2b.c("CalHealth.CalSyncNew", "addCalendarEvent success event uri is " + uriInsert + " ,reminder uri is " + uriInsert2);
        return uriInsert;
    }

    public final void m() {
        f2b.o("CalHealth.CalSyncNew", "clearAllData");
        z5c.b().d();
        n();
    }

    public final void n() {
        f2b.o("CalHealth.CalSyncNew", "commandTimeout");
        t().removeMessages(1);
        t().sendEmptyMessageDelayed(1, 30000L);
    }

    public final void o(Proto.CalendarProtoBean item, List<Proto.CalendarProtoBean> responseList) throws NumberFormatException {
        try {
            String phoneEventId = item.getPhoneEventId();
            Intrinsics.checkNotNullExpressionValue(phoneEventId, "getPhoneEventId(...)");
            int i = Integer.parseInt(phoneEventId);
            int i2 = i > 1000000000 ? i - 1000000000 : i;
            Uri uriWithAppendedId = ContentUris.withAppendedId(Uri.parse("content://" + el2.a.g() + "/events"), i2);
            Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
            int iDelete = r().delete(uriWithAppendedId, null, null);
            f2b.o("CalHealth.CalSyncNew", "deleteFromCalendar eventid " + item.getPhoneEventId() + " with deletecount " + iDelete);
            if (iDelete > 0) {
                oy4 oy4VarS = s();
                CalendarBean calendarBean = new CalendarBean();
                calendarBean.setEventId(i);
                oy4VarS.b(calendarBean);
            }
            Proto.CalendarProtoBean calendarProtoBeanBuild = Proto.CalendarProtoBean.newBuilder().setOperateType(3).setDataType(item.getDataType()).setPhoneEventId(item.getPhoneEventId()).setWatchEventId(item.getWatchEventId()).build();
            Intrinsics.checkNotNullExpressionValue(calendarProtoBeanBuild, "build(...)");
            responseList.add(calendarProtoBeanBuild);
        } catch (Exception e) {
            f2b.g("CalHealth.CalSyncNew", "deleteFromCalendar error " + e.getMessage());
        }
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void onDestroy() {
        c();
    }

    @Override // com.oplus.aiunit.vision.pp9
    public void onMessageReceived(@NotNull String nodeId, @NotNull MessageEvent messageEvent) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        int commandId = messageEvent.getCommandId();
        f2b.o("CalHealth.CalSyncNew", "[onMessageReceived] --> messageEvent=" + messageEvent);
        switch (commandId) {
            case 23:
                G();
                break;
            case 24:
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Proto.CalendarInfo from = Proto.CalendarInfo.parseFrom(messageEvent.getData());
                    Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
                    F(from);
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                    f2b.o("CalHealth.CalSyncNew", "onMessageReceived error " + thM4892exceptionOrNullimpl.getMessage());
                    break;
                }
                break;
            case 26:
                el2 el2Var = el2.a;
                try {
                    Proto.CommandSyncInfo from2 = Proto.CommandSyncInfo.parseFrom(messageEvent.getData());
                    Intrinsics.checkNotNullExpressionValue(from2, "parseFrom(...)");
                    C(from2);
                    break;
                } catch (InvalidProtocolBufferException e) {
                    f2b.g("CalHealth.CalUtils", "tryPbException " + e.getMessage());
                    return;
                }
            case 28:
                el2 el2Var2 = el2.a;
                try {
                    Proto.CalendarInfo from3 = Proto.CalendarInfo.parseFrom(messageEvent.getData());
                    Intrinsics.checkNotNullExpressionValue(from3, "parseFrom(...)");
                    B(from3);
                    break;
                } catch (InvalidProtocolBufferException e2) {
                    f2b.g("CalHealth.CalUtils", "tryPbException " + e2.getMessage());
                    return;
                }
            case 29:
                el2 el2Var3 = el2.a;
                try {
                    Proto.CommandClearInfo from4 = Proto.CommandClearInfo.parseFrom(messageEvent.getData());
                    Intrinsics.checkNotNullExpressionValue(from4, "parseFrom(...)");
                    D(from4);
                    break;
                } catch (InvalidProtocolBufferException e3) {
                    f2b.g("CalHealth.CalUtils", "tryPbException " + e3.getMessage());
                    return;
                }
            case 30:
                el2 el2Var4 = el2.a;
                try {
                    Proto.HolidayVersion from5 = Proto.HolidayVersion.parseFrom(messageEvent.getData());
                    Intrinsics.checkNotNullExpressionValue(from5, "parseFrom(...)");
                    E(from5);
                    break;
                } catch (InvalidProtocolBufferException e4) {
                    f2b.g("CalHealth.CalUtils", "tryPbException " + e4.getMessage());
                    return;
                }
        }
    }

    public final void p(ArrayList<CalendarBean> syncList) {
        ArrayList arrayList = new ArrayList();
        int iM3 = ol2.a(lo4.managerApi.getCurrentConnectId()).m3();
        int i = 0;
        for (CalendarBean calendarBean : syncList) {
            Proto.CalendarProtoBean calendarProtoBeanF = el2.a.f(calendarBean);
            int serializedSize = calendarProtoBeanF.getSerializedSize();
            if (serializedSize <= iM3) {
                int i2 = i + serializedSize;
                if (i2 > iM3) {
                    this.mPhoneSyncList.add(Proto.CalendarInfo.newBuilder().setRequestTime(System.currentTimeMillis()).setCommandId(27).addAllCalendarBean(arrayList).setCommandFlag(TtmlNode.END).build());
                    f2b.o("CalHealth.CalSyncNew", "dividerSyncList pack size " + arrayList.size());
                    arrayList.clear();
                } else {
                    serializedSize = i2;
                }
                if (ml0.n()) {
                    f2b.c("CalHealth.CalSyncNew", "dividerSyncList current item id " + calendarBean.getPhoneEventId() + " title is " + calendarBean.getMTitle() + " time is " + i55.a(calendarProtoBeanF.getStartTime(), "yyyy-MM-dd HH:mm"));
                }
                arrayList.add(calendarProtoBeanF);
                i = serializedSize;
            } else if (ml0.n()) {
                f2b.c("CalHealth.CalSyncNew", "dividerSyncList single calendar is too large id " + calendarBean.getPhoneEventId() + " title is " + calendarProtoBeanF.getTitle());
            } else {
                f2b.g("CalHealth.CalSyncNew", "dividerSyncList single calendar is too large " + serializedSize);
            }
        }
        if (i <= 0 || arrayList.isEmpty()) {
            return;
        }
        this.mPhoneSyncList.add(Proto.CalendarInfo.newBuilder().setRequestTime(System.currentTimeMillis()).setCommandId(27).addAllCalendarBean(arrayList).setCommandFlag(TtmlNode.END).build());
    }

    public final int q() {
        return ((Number) this.mCalendarId.getValue()).intValue();
    }

    public final ContentResolver r() {
        Object value = this.mContentResolver.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ContentResolver) value;
    }

    public final oy4 s() {
        return (oy4) this.mDataModel.getValue();
    }

    public final Handler t() {
        return (Handler) this.mWorkHandler.getValue();
    }

    public final void u(Proto.CalendarProtoBean item, List<Proto.CalendarProtoBean> responseList, String calendarName, int calendarColor) {
        List<Integer> reminderTime;
        Uri uriL = l(item, q());
        if (uriL != null) {
            long id = ContentUris.parseId(uriL);
            CalendarBean calendarBeanM = el2.a.m(item);
            calendarBeanM.setCalendarName(calendarName);
            calendarBeanM.setCalendarColor(calendarColor);
            calendarBeanM.setCalendarId(q());
            calendarBeanM.setEventId((int) id);
            calendarBeanM.setPhoneEventId(String.valueOf(calendarBeanM.getEventId()));
            calendarBeanM.setOperateStatus(1);
            if (calendarBeanM.getMMinutes() >= 0 && ((reminderTime = calendarBeanM.getReminderTime()) == null || reminderTime.isEmpty())) {
                calendarBeanM.setReminderTime(CollectionsKt.listOf(Integer.valueOf(calendarBeanM.getMMinutes())));
            }
            f2b.o("CalHealth.CalSyncNew", "insertTo local Calendar event\n" + calendarBeanM + "\nwith insertResult " + s().i(calendarBeanM));
            Proto.CalendarProtoBean calendarProtoBeanBuild = Proto.CalendarProtoBean.newBuilder().setOperateType(1).setPhoneEventId(String.valueOf(id)).setDataType(item.getDataType()).setWatchEventId(item.getWatchEventId()).setCalendarId(q()).setCalendarName(calendarName).setCalendarColor(calendarColor).build();
            Intrinsics.checkNotNullExpressionValue(calendarProtoBeanBuild, "build(...)");
            responseList.add(calendarProtoBeanBuild);
        }
    }

    public final boolean v(String macAddress) {
        String strA = sl2.a();
        if (TextUtils.isEmpty(strA)) {
            sl2.d(macAddress);
            return false;
        }
        if (Intrinsics.areEqual(strA, macAddress)) {
            return false;
        }
        sl2.d(macAddress);
        return true;
    }
}
