package com.heytap.health.watch.notification.impl.ui;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.heytap.health.watch.notification.impl.R$drawable;
import com.oplus.aiunit.vision.AppLocalInfo;
import com.oplus.aiunit.vision.FluidAppItem;
import com.oplus.aiunit.vision.NotificationFluidUIBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mwc;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.tq5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/yxc;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/yxc;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watch.notification.impl.ui.NotificationFluidViewModel$loadData$2", f = "NotificationFluidActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nNotificationFluidActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationFluidActivity.kt\ncom/heytap/health/watch/notification/impl/ui/NotificationFluidViewModel$loadData$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 4 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,256:1\n1869#2:257\n1870#2:261\n76#3,2:258\n28#4:260\n*S KotlinDebug\n*F\n+ 1 NotificationFluidActivity.kt\ncom/heytap/health/watch/notification/impl/ui/NotificationFluidViewModel$loadData$2\n*L\n166#1:257\n166#1:261\n170#1:258,2\n170#1:260\n*E\n"})
/* loaded from: classes2.dex */
public final class NotificationFluidViewModel$loadData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super NotificationFluidUIBean>, Object> {
    int label;
    final /* synthetic */ NotificationFluidViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationFluidViewModel$loadData$2(NotificationFluidViewModel notificationFluidViewModel, Continuation<? super NotificationFluidViewModel$loadData$2> continuation) {
        super(2, continuation);
        this.this$0 = notificationFluidViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotificationFluidViewModel$loadData$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        int iQ4;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmapCreateScaledBitmap;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        NotificationFluidViewModel notificationFluidViewModel = this.this$0;
        try {
            Result.Companion companion = Result.INSTANCE;
            List<AppLocalInfo> listF0 = notificationFluidViewModel.f0(new ArrayList());
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            List<ResolveInfo> listQueryIntentActivities = jf8.a().getPackageManager().queryIntentActivities(intent, 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            Resources resources = jf8.a().getResources();
            int iA = oth.a(jf8.a(), 32.0f);
            ArrayList arrayList = new ArrayList();
            for (AppLocalInfo appLocalInfo : listF0) {
                String strG0 = notificationFluidViewModel.g0(appLocalInfo.getPkg(), listQueryIntentActivities);
                if (strG0 != null && !StringsKt.isBlank(strG0)) {
                    Bitmap bitmapA = appLocalInfo.a();
                    if (bitmapA == null || (bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapA, iA, iA, true)) == null) {
                        bitmapDrawable = null;
                    } else {
                        Intrinsics.checkNotNull(resources);
                        bitmapDrawable = new BitmapDrawable(resources, bitmapCreateScaledBitmap);
                    }
                    arrayList.add(new FluidAppItem(appLocalInfo.getPkg(), strG0, bitmapDrawable, hnh.m("NTF_SP").h(com.heytap.health.watch.notification.impl.whitelist.a.a.j(appLocalInfo.getPkg()), true)));
                }
            }
            try {
                iQ4 = mwc.a(lo4.managerApi.p(tq5.a.c)).q4();
            } catch (Exception e) {
                f2b.g(notificationFluidViewModel.tag, "getFluidTipsImage: " + e.getMessage());
                iQ4 = R$drawable.notification_fluid_tips_r;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(new NotificationFluidUIBean(arrayList, iQ4));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        NotificationFluidViewModel notificationFluidViewModel2 = this.this$0;
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return objM4889constructorimpl;
        }
        f2b.g(notificationFluidViewModel2.tag, "loadData: " + thM4892exceptionOrNullimpl.getMessage());
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super NotificationFluidUIBean> continuation) {
        return ((NotificationFluidViewModel$loadData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
