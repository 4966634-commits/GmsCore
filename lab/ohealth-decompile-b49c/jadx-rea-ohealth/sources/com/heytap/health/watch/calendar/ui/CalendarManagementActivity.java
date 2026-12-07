package com.heytap.health.watch.calendar.ui;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.SpannableString;
import android.text.format.DateUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.processor.bean.AppListBean;
import com.heytap.health.watch.calendar.R$id;
import com.heytap.health.watch.calendar.R$layout;
import com.heytap.health.watch.calendar.R$string;
import com.heytap.health.watch.calendar.aidl.ICalendarSync;
import com.heytap.health.watch.calendar.aidl.ICalendarSyncListener;
import com.heytap.health.watch.calendar.service.CalendarApi;
import com.heytap.health.watch.calendar.ui.CalendarManagementActivity;
import com.oplus.aiunit.vision.al0;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.el2;
import com.oplus.aiunit.vision.es5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fn2;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mq5;
import com.oplus.aiunit.vision.ol2;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ub2;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.xmh;
import com.oplus.aiunit.vision.zde;
import com.oplus.wearable.linkservice.sdk.Node;
import com.platform.account.webview.constant.Constants;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/calendar/CalendarManagementActivity")
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 L2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001MB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\b2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u0005R\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010!R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010+R\u0016\u00100\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010!R\u0016\u00102\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u0010!R\u0016\u00104\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u0010!R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010>\u001a\u0002098\u0002X\u0082D¢\u0006\u0006\n\u0004\b=\u0010;R\u0018\u0010C\u001a\u00060?j\u0002`@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0016\u0010K\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010;¨\u0006N"}, d2 = {"Lcom/heytap/health/watch/calendar/ui/CalendarManagementActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/oplus/aiunit/vision/mq5;", "Lcom/oplus/aiunit/vision/up4$a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "onDestroy", "Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "appListBean", "appListChange", "(Lcom/heytap/health/devicemanager/processor/bean/AppListBean;)V", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "set", "m5", "(Ljava/util/HashSet;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "Ka", "Fa", "Ia", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "mTvDesc", "Lcom/coui/appcompat/button/COUIButton;", "j", "Lcom/coui/appcompat/button/COUIButton;", "mBtSync", "k", "mTvSyncTime", "Landroid/view/View;", CmcdData.STREAM_TYPE_LIVE, "Landroid/view/View;", "mLayoutContent", CmcdData.OBJECT_TYPE_MANIFEST, "mLayoutState", "n", "mTvStateTitle", "o", "mTvStateDesc", TtmlNode.TAG_P, "mTvStateBt", "Landroid/widget/ImageView;", "q", "Landroid/widget/ImageView;", "mIvState", "", "r", "Z", "mNeedShowToast", CmcdData.STREAMING_FORMAT_SS, "mIsLinkageRom", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "t", "Ljava/lang/Runnable;", "mSyncSuccessRunnable", "Lcom/heytap/health/watch/calendar/aidl/ICalendarSyncListener;", "u", "Lkotlin/Lazy;", "Ja", "()Lcom/heytap/health/watch/calendar/aidl/ICalendarSyncListener;", "mListener", "v", "mShouldRefreshWhenResume", "w", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CalendarManagementActivity extends BaseActivity implements mq5, up4.a {

    /* renamed from: i, reason: from kotlin metadata */
    public TextView mTvDesc;

    /* renamed from: j, reason: from kotlin metadata */
    public COUIButton mBtSync;

    /* renamed from: k, reason: from kotlin metadata */
    public TextView mTvSyncTime;

    /* renamed from: l, reason: from kotlin metadata */
    public View mLayoutContent;

    /* renamed from: m, reason: from kotlin metadata */
    public View mLayoutState;

    /* renamed from: n, reason: from kotlin metadata */
    public TextView mTvStateTitle;

    /* renamed from: o, reason: from kotlin metadata */
    public TextView mTvStateDesc;

    /* renamed from: p, reason: from kotlin metadata */
    public TextView mTvStateBt;

    /* renamed from: q, reason: from kotlin metadata */
    public ImageView mIvState;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean mNeedShowToast;

    /* renamed from: s, reason: from kotlin metadata */
    public final boolean mIsLinkageRom;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Runnable mSyncSuccessRunnable = new Runnable() { // from class: com.oplus.aiunit.vision.bm2
        @Override // java.lang.Runnable
        public final void run() {
            CalendarManagementActivity.Ma(this.i);
        }
    };

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy mListener = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cm2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CalendarManagementActivity.La(this.i);
        }
    });

    /* renamed from: v, reason: from kotlin metadata */
    public boolean mShouldRefreshWhenResume;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/watch/calendar/ui/CalendarManagementActivity$b", "Lcom/oplus/aiunit/vision/ub2$a;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements ub2.a {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.ub2.a
        public void a() {
            if (!CalendarManagementActivity.this.mIsLinkageRom) {
                u1.c().a("/settings/SportPermissionActivity").navigation();
                return;
            }
            try {
                CalendarManagementActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("calendar://add_calendar_page.sub")));
            } catch (Exception e) {
                f2b.g("CalHealth.CMA", "jump to calendar error " + e.getMessage());
                iin.e(CalendarManagementActivity.this.getString(R$string.calendar_management_unsupport_jump_to_calendar));
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watch.calendar.ui.CalendarManagementActivity$onCreate$3", f = "CalendarManagementActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCalendarManagementActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarManagementActivity.kt\ncom/heytap/health/watch/calendar/ui/CalendarManagementActivity$onCreate$3\n+ 2 CalHealthUtils.kt\ncom/heytap/health/watch/calendar/utils/CalHealthUtils\n*L\n1#1,391:1\n379#2,6:392\n*S KotlinDebug\n*F\n+ 1 CalendarManagementActivity.kt\ncom/heytap/health/watch/calendar/ui/CalendarManagementActivity$onCreate$3\n*L\n194#1:392,6\n*E\n"})
    /* renamed from: com.heytap.health.watch.calendar.ui.CalendarManagementActivity$onCreate$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CalendarManagementActivity.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            el2 el2Var = el2.a;
            CalendarManagementActivity calendarManagementActivity = CalendarManagementActivity.this;
            try {
                ICalendarSync iCalendarSyncB = CalendarApi.INSTANCE.b();
                if (iCalendarSyncB != null) {
                    iCalendarSyncB.addSyncListener(calendarManagementActivity.Ja());
                }
                f2b.o("CalHealth.CMA", "addSyncListener");
            } catch (RemoteException e) {
                f2b.g("CalHealth.CalUtils", "tryRemoteException " + e.getMessage());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watch.calendar.ui.CalendarManagementActivity$onDestroy$1", f = "CalendarManagementActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCalendarManagementActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarManagementActivity.kt\ncom/heytap/health/watch/calendar/ui/CalendarManagementActivity$onDestroy$1\n+ 2 CalHealthUtils.kt\ncom/heytap/health/watch/calendar/utils/CalHealthUtils\n*L\n1#1,391:1\n379#2,6:392\n*S KotlinDebug\n*F\n+ 1 CalendarManagementActivity.kt\ncom/heytap/health/watch/calendar/ui/CalendarManagementActivity$onDestroy$1\n*L\n222#1:392,6\n*E\n"})
    /* renamed from: com.heytap.health.watch.calendar.ui.CalendarManagementActivity$onDestroy$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CalendarManagementActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            el2 el2Var = el2.a;
            CalendarManagementActivity calendarManagementActivity = CalendarManagementActivity.this;
            try {
                f2b.o("CalHealth.CMA", "removeSyncListener");
                ICalendarSync iCalendarSyncB = CalendarApi.INSTANCE.b();
                if (iCalendarSyncB != null) {
                    iCalendarSyncB.removeSyncListener(calendarManagementActivity.Ja());
                }
            } catch (RemoteException e) {
                f2b.g("CalHealth.CalUtils", "tryRemoteException " + e.getMessage());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void Ea(CalendarManagementActivity calendarManagementActivity) {
        calendarManagementActivity.Fa();
    }

    public static final boolean Ga(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.e8() || applyInfo.D8(es5.BaseDevice.a.c.c);
    }

    public static final boolean Ha(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.e8() || applyInfo.D8(es5.BaseDevice.a.c.c);
    }

    public static final CalendarManagementActivity$mListener$2$1 La(CalendarManagementActivity calendarManagementActivity) {
        return new CalendarManagementActivity$mListener$2$1(calendarManagementActivity);
    }

    public static final void Ma(CalendarManagementActivity calendarManagementActivity) {
        COUIButton cOUIButton = calendarManagementActivity.mBtSync;
        COUIButton cOUIButton2 = null;
        if (cOUIButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtSync");
            cOUIButton = null;
        }
        cOUIButton.setEnabled(true);
        COUIButton cOUIButton3 = calendarManagementActivity.mBtSync;
        if (cOUIButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtSync");
        } else {
            cOUIButton2 = cOUIButton3;
        }
        cOUIButton2.setText(calendarManagementActivity.getString(R$string.calendar_management_sync));
        if (calendarManagementActivity.mNeedShowToast) {
            iin.e(calendarManagementActivity.getString(R$string.calendar_management_sync_end));
        }
        calendarManagementActivity.Ia();
        calendarManagementActivity.mNeedShowToast = false;
    }

    public static final void Na(final CalendarManagementActivity calendarManagementActivity, View view) {
        boolean zA = al0.a("com.coloros.calendar");
        calendarManagementActivity.mShouldRefreshWhenResume = true;
        if (zA || !calendarManagementActivity.mIsLinkageRom) {
            new zde.d(calendarManagementActivity, 11).o(new String[]{"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"}).n(new zde.f() { // from class: com.heytap.health.watch.calendar.ui.CalendarManagementActivity$onCreate$1$1
                @Override // com.oplus.aiunit.vision.zde.f
                public void a() {
                    this.a.mShouldRefreshWhenResume = false;
                    this.a.Fa();
                    COUIButton cOUIButton = this.a.mBtSync;
                    if (cOUIButton == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBtSync");
                        cOUIButton = null;
                    }
                    cOUIButton.setEnabled(false);
                    COUIButton cOUIButton2 = this.a.mBtSync;
                    if (cOUIButton2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBtSync");
                        cOUIButton2 = null;
                    }
                    cOUIButton2.setText(this.a.getString(R$string.calendar_management_syncing));
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.a), fw8.a.e(), null, new CalendarManagementActivity$onCreate$1$1$hasPermissions$1(null), 2, null);
                }

                @Override // com.oplus.aiunit.vision.zde.f
                public void b() {
                }
            }).t();
            return;
        }
        try {
            calendarManagementActivity.startActivity(new Intent("com.oplus.apprecover.APPRECOVER_DISPLAY_LIST"));
        } catch (Exception e) {
            f2b.g("CalHealth.CMA", "jump to recover list error " + e.getMessage());
        }
    }

    public static final void Oa(CalendarManagementActivity calendarManagementActivity, View view) {
        if (lo4.managerApi.getCurrentConnectId() != null) {
            COUIButton cOUIButton = calendarManagementActivity.mBtSync;
            if (cOUIButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBtSync");
                cOUIButton = null;
            }
            cOUIButton.setEnabled(false);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(calendarManagementActivity), fw8.a.e(), null, new CalendarManagementActivity$onCreate$2$1$1(calendarManagementActivity, null), 2, null);
        }
    }

    public static final void Pa(CalendarManagementActivity calendarManagementActivity) {
        calendarManagementActivity.Fa();
    }

    public static final void Qa(CalendarManagementActivity calendarManagementActivity) {
        calendarManagementActivity.Fa();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [android.view.View] */
    public final void Fa() {
        this.mShouldRefreshWhenResume = false;
        boolean zA = al0.a("com.coloros.calendar");
        ip4 ip4Var = lo4.managerApi;
        String currActiveMac = ip4Var.getCurrActiveMac();
        boolean zI2 = ol2.a(currActiveMac).i2();
        boolean zH4 = ol2.a(currActiveMac).h4();
        boolean zIsCurrentConnected = ip4Var.isCurrentConnected();
        StringBuilder sb = new StringBuilder();
        sb.append("changeStateView isPhoneAppInstall");
        sb.append(zA);
        sb.append(" isWatchAppInstall");
        sb.append(zI2);
        sb.append("\nisWatchStubMode ");
        sb.append(zH4);
        sb.append(" isDisconnect ");
        sb.append(!zIsCurrentConnected);
        f2b.o("CalHealth.CMA", sb.toString());
        View view = this.mLayoutContent;
        ImageView imageView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutContent");
            view = null;
        }
        view.setVisibility(8);
        View view2 = this.mLayoutState;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutState");
            view2 = null;
        }
        view2.setVisibility(0);
        if (!zIsCurrentConnected) {
            TextView textView = this.mTvStateTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateTitle");
                textView = null;
            }
            textView.setText(com.heytap.health.base.R$string.lib_base_disconnect_error);
            TextView textView2 = this.mTvStateDesc;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateDesc");
                textView2 = null;
            }
            textView2.setText(com.heytap.health.base.R$string.lib_base_disconnect_error_tips);
            TextView textView3 = this.mTvStateDesc;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateDesc");
                textView3 = null;
            }
            textView3.setVisibility(0);
            TextView textView4 = this.mTvStateBt;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateBt");
                textView4 = null;
            }
            textView4.setVisibility(8);
            ImageView imageView2 = this.mIvState;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvState");
            } else {
                imageView = imageView2;
            }
            imageView.setImageResource(R$drawable.lib_base_device_disconnet);
            return;
        }
        if (this.mIsLinkageRom && !zA) {
            TextView textView5 = this.mTvStateTitle;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateTitle");
                textView5 = null;
            }
            textView5.setText(R$string.calendar_app_uninstalled);
            TextView textView6 = this.mTvStateDesc;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateDesc");
                textView6 = null;
            }
            textView6.setVisibility(8);
            TextView textView7 = this.mTvStateBt;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateBt");
                textView7 = null;
            }
            textView7.setVisibility(0);
            TextView textView8 = this.mTvStateBt;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateBt");
                textView8 = null;
            }
            textView8.setText(R$string.calendar_app_install);
            ImageView imageView3 = this.mIvState;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvState");
            } else {
                imageView = imageView3;
            }
            imageView.setImageResource(com.heytap.health.watch.calendar.R$drawable.calendar_ic_app_install);
            return;
        }
        el2 el2Var = el2.a;
        if (!el2Var.h() || !el2Var.i()) {
            TextView textView9 = this.mTvStateTitle;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateTitle");
                textView9 = null;
            }
            textView9.setText(R$string.calendar_no_permission);
            TextView textView10 = this.mTvStateBt;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateBt");
                textView10 = null;
            }
            textView10.setText(R$string.calendar_no_permission_bt);
            TextView textView11 = this.mTvStateDesc;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateDesc");
                textView11 = null;
            }
            textView11.setVisibility(8);
            TextView textView12 = this.mTvStateBt;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateBt");
                textView12 = null;
            }
            textView12.setVisibility(0);
            ImageView imageView4 = this.mIvState;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvState");
            } else {
                imageView = imageView4;
            }
            imageView.setImageResource(com.heytap.health.watch.calendar.R$drawable.calendar_ic_app_install);
            return;
        }
        if (!this.mIsLinkageRom) {
            if (!zI2) {
                TextView textView13 = this.mTvStateTitle;
                if (textView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvStateTitle");
                    textView13 = null;
                }
                textView13.setText(R$string.calendar_app_watch_uninstalled);
                boolean zBooleanValue = ((Boolean) ur5.d(currActiveMac).a(new Function1() { // from class: com.oplus.aiunit.vision.xl2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CalendarManagementActivity.Ga((uv5) obj));
                    }
                })).booleanValue();
                TextView textView14 = this.mTvStateDesc;
                if (textView14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvStateDesc");
                    textView14 = null;
                }
                textView14.setText(zBooleanValue ? R$string.calendar_app_watch_uninstalled_desc_columbus : R$string.calendar_app_watch_uninstalled_desc);
                TextView textView15 = this.mTvStateDesc;
                if (textView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvStateDesc");
                    textView15 = null;
                }
                textView15.setVisibility(0);
                TextView textView16 = this.mTvStateBt;
                if (textView16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvStateBt");
                    textView16 = null;
                }
                textView16.setVisibility(8);
            }
            View view3 = this.mLayoutContent;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutContent");
                view3 = null;
            }
            view3.setVisibility(zI2 ? 0 : 8);
            View view4 = this.mLayoutState;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutState");
                view4 = null;
            }
            view4.setVisibility(zI2 ? 8 : 0);
            ImageView imageView5 = this.mIvState;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvState");
            } else {
                imageView = imageView5;
            }
            imageView.setImageResource(com.heytap.health.watch.calendar.R$drawable.calendar_ic_app_install);
            return;
        }
        if (Build.VERSION.SDK_INT < 30) {
            TextView textView17 = this.mTvStateTitle;
            if (textView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateTitle");
                textView17 = null;
            }
            textView17.setText(R$string.calendar_system_low_version);
            TextView textView18 = this.mTvStateDesc;
            if (textView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateDesc");
                textView18 = null;
            }
            textView18.setVisibility(8);
            TextView textView19 = this.mTvStateBt;
            if (textView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateBt");
                textView19 = null;
            }
            textView19.setVisibility(8);
            ImageView imageView6 = this.mIvState;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvState");
            } else {
                imageView = imageView6;
            }
            imageView.setImageResource(com.heytap.health.watch.calendar.R$drawable.calendar_ic_app_update);
            return;
        }
        if (fn2.b(this) < 7001002) {
            TextView textView20 = this.mTvStateTitle;
            if (textView20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateTitle");
                textView20 = null;
            }
            textView20.setText(R$string.calendar_app_low_version);
            TextView textView21 = this.mTvStateDesc;
            if (textView21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateDesc");
                textView21 = null;
            }
            textView21.setText(R$string.calendar_app_low_version_desc);
            TextView textView22 = this.mTvStateDesc;
            if (textView22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateDesc");
                textView22 = null;
            }
            textView22.setVisibility(0);
            TextView textView23 = this.mTvStateBt;
            if (textView23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStateBt");
                textView23 = null;
            }
            textView23.setVisibility(8);
            ImageView imageView7 = this.mIvState;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvState");
            } else {
                imageView = imageView7;
            }
            imageView.setImageResource(com.heytap.health.watch.calendar.R$drawable.calendar_ic_app_update);
            return;
        }
        if (zI2) {
            View view5 = this.mLayoutContent;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutContent");
                view5 = null;
            }
            view5.setVisibility(0);
            ?? r13 = this.mLayoutState;
            if (r13 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutState");
            } else {
                imageView = r13;
            }
            imageView.setVisibility(8);
            return;
        }
        TextView textView24 = this.mTvStateTitle;
        if (textView24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStateTitle");
            textView24 = null;
        }
        textView24.setText(R$string.calendar_app_watch_uninstalled);
        boolean zBooleanValue2 = ((Boolean) ur5.d(currActiveMac).a(new Function1() { // from class: com.oplus.aiunit.vision.yl2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CalendarManagementActivity.Ha((uv5) obj));
            }
        })).booleanValue();
        TextView textView25 = this.mTvStateDesc;
        if (textView25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStateDesc");
            textView25 = null;
        }
        textView25.setText(zBooleanValue2 ? R$string.calendar_app_watch_uninstalled_desc_columbus : R$string.calendar_app_watch_uninstalled_desc);
        TextView textView26 = this.mTvStateDesc;
        if (textView26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStateDesc");
            textView26 = null;
        }
        textView26.setVisibility(0);
        TextView textView27 = this.mTvStateBt;
        if (textView27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStateBt");
            textView27 = null;
        }
        textView27.setVisibility(8);
        ImageView imageView8 = this.mIvState;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvState");
        } else {
            imageView = imageView8;
        }
        imageView.setImageResource(com.heytap.health.watch.calendar.R$drawable.calendar_ic_app_install);
    }

    public final void Ia() {
        long jA = xmh.a(lo4.managerApi.getCurrActiveMac());
        TextView textView = null;
        if (jA == 0) {
            TextView textView2 = this.mTvSyncTime;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvSyncTime");
            } else {
                textView = textView2;
            }
            textView.setText(getString(R$string.calendar_management_sync_time, "--"));
            return;
        }
        TextView textView3 = this.mTvSyncTime;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvSyncTime");
        } else {
            textView = textView3;
        }
        textView.setText(getString(R$string.calendar_management_sync_time, DateUtils.formatDateTime(this, jA, 25)));
    }

    public final ICalendarSyncListener Ja() {
        return (ICalendarSyncListener) this.mListener.getValue();
    }

    public final void Ka() {
        View viewFindViewById = findViewById(R$id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mTvDesc = (TextView) viewFindViewById;
        Pair pair = this.mIsLinkageRom ? TuplesKt.to(Integer.valueOf(R$string.calendar_management_desc), Integer.valueOf(R$string.calendar_management_desc_hyperlink)) : TuplesKt.to(Integer.valueOf(R$string.calendar_management_desc_third), Integer.valueOf(R$string.calendar_management_desc__third_hyperlink));
        int iIntValue = ((Number) pair.component1()).intValue();
        String string = getString(((Number) pair.component2()).intValue());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(getString(iIntValue, string));
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) spannableString, string, 0, false, 6, (Object) null);
        ub2 ub2Var = new ub2(this);
        ub2Var.a(ColorStateList.valueOf(getColor(R$color.lib_base_colorPrimary)));
        ub2Var.b(new b());
        spannableString.setSpan(ub2Var, iIndexOf$default, string.length() + iIndexOf$default, 33);
        TextView textView = this.mTvDesc;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvDesc");
            textView = null;
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        TextView textView3 = this.mTvDesc;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvDesc");
        } else {
            textView2 = textView3;
        }
        textView2.setText(spannableString);
    }

    @Override // com.oplus.aiunit.vision.mq5
    public void appListChange(@NotNull AppListBean appListBean) {
        Intrinsics.checkNotNullParameter(appListBean, "appListBean");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.fm2
            @Override // java.lang.Runnable
            public final void run() {
                CalendarManagementActivity.Ea(this.i);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.mq5
    public void m5(@NotNull HashSet<Integer> set) {
        Intrinsics.checkNotNullParameter(set, "set");
        set.add(5);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.calendar_activity_management);
        initToolbar(this, (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar), true);
        setTitle(getString(R$string.calendar_management));
        View viewFindViewById = findViewById(R$id.tv_sync_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mTvSyncTime = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.layout_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mLayoutContent = viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.layout_state);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mLayoutState = viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.tv_state_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.mTvStateTitle = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.tv_state_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.mTvStateDesc = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.tv_state_bt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.mTvStateBt = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.iv_state);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.mIvState = (ImageView) viewFindViewById7;
        TextView textView = this.mTvStateBt;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStateBt");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zl2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CalendarManagementActivity.Na(this.i, view);
            }
        });
        View viewFindViewById8 = findViewById(R$id.bt_sync);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        COUIButton cOUIButton = (COUIButton) viewFindViewById8;
        this.mBtSync = cOUIButton;
        if (cOUIButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtSync");
            cOUIButton = null;
        }
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.am2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CalendarManagementActivity.Oa(this.i, view);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), fw8.a.e(), null, new AnonymousClass3(null), 2, null);
        lo4.devicePrimary.nodeApi.h(this);
        lo4.businessApi.c(lo4.managerApi.getCurrActiveMac(), this);
        Ka();
        Ia();
        Fa();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        lo4.businessApi.b(this);
        lo4.devicePrimary.nodeApi.e(this);
        this.mNeedShowToast = false;
        COUIButton cOUIButton = null;
        BuildersKt__Builders_commonKt.launch$default(dl2.j, null, null, new AnonymousClass1(null), 3, null);
        COUIButton cOUIButton2 = this.mBtSync;
        if (cOUIButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtSync");
        } else {
            cOUIButton = cOUIButton2;
        }
        cOUIButton.removeCallbacks(this.mSyncSuccessRunnable);
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.dm2
            @Override // java.lang.Runnable
            public final void run() {
                CalendarManagementActivity.Pa(this.i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.em2
            @Override // java.lang.Runnable
            public final void run() {
                CalendarManagementActivity.Qa(this.i);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.mShouldRefreshWhenResume) {
            f2b.o("CalHealth.CMA", "refresh when resume");
            Fa();
        }
    }
}
